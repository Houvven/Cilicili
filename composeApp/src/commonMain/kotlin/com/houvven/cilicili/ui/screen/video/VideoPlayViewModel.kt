package com.houvven.cilicili.ui.screen.video

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.houvven.cilicili.Destination
import com.houvven.cilicili.network.api.VideoApi
import com.houvven.cilicili.network.api.VideoRcmdApi
import com.houvven.cilicili.network.model.VideoInfo
import com.houvven.cilicili.network.model.VideoStream
import com.houvven.cilicili.network.model.result.VideoDetailResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class VideoPlayState(
    val videoDetail: VideoDetailResult? = null,
    val videoStream: VideoStream? = null,
    val selectedTabIndex: Int = 0,
    val rcmdVideos: List<VideoInfo> = emptyList()
)

class VideoPlayViewModel(
    savedStateHandle: SavedStateHandle,
    private val videoApi: VideoApi,
    private val videoRcmdApi: VideoRcmdApi,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<Destination.VideoPlay>()

    private val _state = MutableStateFlow(VideoPlayState())
    val state get() = _state.asStateFlow()

    init {
        start()
    }

    fun start() = with(route) {
        viewModelScope.launch(Dispatchers.IO) {
            launch {
                val detail = requireNotNull(videoApi.getVideoDetailInfo(aid = id).data)
                val rcmdVideos = requireNotNull(videoRcmdApi.getSingleVideoRcmds(aid = id).data)
                _state.update { it.copy(videoDetail = detail, rcmdVideos = rcmdVideos) }
            }
            launch {
                _state.update {
                    it.copy(
                        videoStream = requireNotNull(
                            videoApi.getPlayUrl(avid = id, cid = cid, gaiaSource = "pre-load").data
                        )
                    )
                }
            }
        }
    }

    fun selectTab(index: Int) {
        _state.update { it.copy(selectedTabIndex = index) }
    }
}