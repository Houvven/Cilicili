package com.houvven.cilicili.network.model

import com.houvven.cilicili.network.serializer.RcmdReasonSerializer
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonNames

@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class VideoInfo(
    @JsonNames("aid", "id")
    val id: Long,
    @SerialName("bvid")
    val bvid: String,
    @SerialName("cid")
    val cid: Long,
    @SerialName("duration")
    val duration: Long,
    @SerialName("owner")
    val owner: Owner,
    @SerialName("pic")
    val pic: String,
    @SerialName("pubdate")
    val pubdate: Int,
    @SerialName("rcmd_reason")
    @Serializable(with = RcmdReasonSerializer::class)
    val rcmdReason: RcmdReason? = null,
    @SerialName("stat")
    val stat: Stat,
    @SerialName("title")
    val title: String,
    @SerialName("desc")
    val desc: String? = null
) {

    @Serializable
    data class RcmdReason(
        @SerialName("content") val content: String? = null,
        @SerialName("reason_type") val reasonType: Int
    )
}