package com.houvven.cilicili.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Tag(
    @SerialName("tag_id")
    val tagId: Int,
    @SerialName("tag_name")
    val tagName: String,
    @SerialName("music_id")
    val musicId: String,
    @SerialName("tag_type")
    val tagType: String
)