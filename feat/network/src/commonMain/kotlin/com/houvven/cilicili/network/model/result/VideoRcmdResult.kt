package com.houvven.cilicili.network.model.result

import com.houvven.cilicili.network.model.VideoInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoRcmdResult(
    @SerialName("item") val items: List<VideoInfo>
)