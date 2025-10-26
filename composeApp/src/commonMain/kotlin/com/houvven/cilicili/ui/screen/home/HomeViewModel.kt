package com.houvven.cilicili.ui.screen.home

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.houvven.cilicili.network.api.SearchApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeScreenState(
    val defaultSearch: String = ""
)

class HomeViewModel(
    savedStateHandle: SavedStateHandle,
    private val hotSearchApi: SearchApi
) : ViewModel() {

    private val _state = MutableStateFlow(HomeScreenState())
    val state get() = _state.asStateFlow()

    private val _tabDoubleClickFlow = MutableSharedFlow<Int>()

    val tabDoubleClickFlow get() = _tabDoubleClickFlow.asSharedFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            val defaultSearch = requireNotNull(hotSearchApi.getDefault().data).showName
            _state.emit(HomeScreenState(defaultSearch))
        }
    }

    fun onTabDoubleClick(tabIndex: Int) {
        viewModelScope.launch(Dispatchers.Default) {
            _tabDoubleClickFlow.emit(tabIndex)
        }
    }
}