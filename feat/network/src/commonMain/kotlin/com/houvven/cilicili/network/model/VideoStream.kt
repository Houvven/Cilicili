package com.houvven.cilicili.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class VideoStream(
    @SerialName("quality")
    val quality: Int,
    @SerialName("format")
    val format: String,
    @SerialName("timelength")
    val timelength: Long,
    @SerialName("accept_format")
    val acceptFormat: String,
    @SerialName("accept_description")
    val acceptDescription: List<String>,
    @SerialName("accept_quality")
    val acceptQuality: List<Int>,
    @SerialName("video_codecid")
    val videoCodecid: Int,
    @SerialName("seek_param")
    val seekParam: String,
    @SerialName("seek_type")
    val seekType: String,
    @SerialName("durl")
    val durl: List<Durl>,
    @SerialName("support_formats")
    val supportFormats: List<SupportFormat>,
    @SerialName("last_play_time")
    val lastPlayTime: Int,
    @SerialName("last_play_cid")
    val lastPlayCid: Int
) {
    @Serializable
    data class Durl(
        @SerialName("order")
        val order: Int,
        @SerialName("length")
        val length: Int,
        @SerialName("size")
        val size: Int,
        @SerialName("url")
        val url: String,
        @SerialName("backup_url")
        val backupUrl: List<String>
    )

    @Serializable
    data class SupportFormat(
        @SerialName("quality")
        val quality: Int,
        @SerialName("format")
        val format: String,
        @SerialName("new_description")
        val newDescription: String,
        @SerialName("display_desc")
        val displayDesc: String
    )
}