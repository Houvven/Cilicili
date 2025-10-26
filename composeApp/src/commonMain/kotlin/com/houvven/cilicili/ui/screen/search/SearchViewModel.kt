package com.houvven.cilicili.ui.screen.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.houvven.cilicili.Destination
import com.houvven.cilicili.network.api.SearchApi
import com.houvven.cilicili.network.api.getSearchSuggestWrapper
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
import kotlinx.coroutines.launch

data class SearchState(
    val query: String = "",
    val defaultQuery: String = "",
    val suggestions: List<SearchSuggest> = emptyList(),
    val searchHistories: List<SearchItem> = SearchHistoryStore.getHistory()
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

    fun updateQuery(query: String) {
        _state.value = _state.value.copy(
            query = query,
            suggestions = if (query.isBlank()) emptyList() else _state.value.suggestions
        )
    }

    fun submitSearch() {

    }
}