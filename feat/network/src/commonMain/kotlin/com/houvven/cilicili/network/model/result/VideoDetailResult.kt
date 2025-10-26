package com.houvven.cilicili.network.model.result

import com.houvven.cilicili.network.model.Tag
import com.houvven.cilicili.network.model.VideoInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoDetailResult(

    @SerialName("View")
    val view: VideoInfo,

    @SerialName("Tags")
    val tags: List<Tag>
)