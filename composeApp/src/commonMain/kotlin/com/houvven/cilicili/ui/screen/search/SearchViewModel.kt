package com.houvven.cilicili.ui.screen.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.houvven.cilicili.Destination
import com.houvven.cilicili.network.api.SearchApi
import com.houvven.cilicili.network.api.getSearchSuggestWrapper
import com.houvven.cilicili.network.model.HotSearch
import com.houvven.cilicili.network.model.SearchSuggest
import com.houvven.cilicili.store.SearchHistoryStore
import com.houvven.cilicili.store.SearchItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SearchState(
    val query: String = "",
    val defaultQuery: String = "",
    val hotSearches: List<HotSearch> = emptyList(),
    val suggestions: List<SearchSuggest> = emptyList(),
    val searchHistories: List<SearchItem> = SearchHistoryStore.getHistory(),

    val isSearching: Boolean = false,
)

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class SearchViewModel(
    savedStateHandle: SavedStateHandle,
    private val searchApi: SearchApi
) : ViewModel() {

    private val route = savedStateHandle.toRoute<Destination.Search>()

    private val _state = MutableStateFlow(SearchState(defaultQuery = route.default))
    val state get() = _state.asStateFlow()

    init {
        viewModelScope.launch {
            launch(Dispatchers.IO) { fetchHotSearchList() }
            launch { bindQueryToSuggestions() }
        }
    }

    fun updateQuery(query: String) {
        _state.value = _state.value.copy(
            query = query,
            suggestions = if (query.isBlank()) emptyList() else _state.value.suggestions
        )
    }

    fun submitSearch(query: String? = null) {
        val query = query ?: _state.value.query

        if (query.isBlank()) return

        // set searching
        _state.value = _state.value.copy(isSearching = true)

        if (query != _state.value.query) {
            _state.value = _state.value.copy(query = query)
        }

        SearchHistoryStore.add(query)

        // todo: impl submit search

        // set not searching
        _state.value = _state.value.copy(isSearching = false)
    }

    private suspend fun fetchHotSearchList() {
        // todo: mem cache hot searches
        val result = requireNotNull(searchApi.getHotSearches().data)
        _state.update { it.copy(hotSearches = result.list) }
    }

    private suspend fun bindQueryToSuggestions() {
        _state
            .map { it.query }
            .distinctUntilChanged()
            .debounce(300L)
            .filter { it.isNotBlank() }
            .flatMapLatest { query ->
                flow { emit(searchApi.getSearchSuggestWrapper(query)) }
            }
            .flowOn(Dispatchers.IO)
            .collect { suggestions ->
                _state.value = _state.value.copy(suggestions = suggestions)
            }
    }
}