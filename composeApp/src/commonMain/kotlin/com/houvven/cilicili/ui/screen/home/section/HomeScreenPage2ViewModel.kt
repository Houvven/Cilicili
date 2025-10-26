package com.houvven.cilicili.ui.screen.home.section

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.houvven.cilicili.network.api.VideoRcmdApi
import com.houvven.cilicili.paging.VideoRcmdSource


class HomeScreenPage2ViewModel(
    savedStateHandle: SavedStateHandle,
    private val videoRcmdApi: VideoRcmdApi
) : ViewModel() {

    private val pager = Pager(
        config = PagingConfig(
            pageSize = 16,
            enablePlaceholders = false,
            prefetchDistance = 4,
            initialLoadSize = 16
        )
    ) { VideoRcmdSource(videoRcmdApi) }

    val rcmdVideoFlow = pager.flow.cachedIn(viewModelScope)
}