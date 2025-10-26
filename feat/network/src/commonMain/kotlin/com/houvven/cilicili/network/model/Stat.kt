package com.houvven.cilicili.network.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Stat(
    @SerialName("danmaku")
    val danmaku: Int,
    @SerialName("like")
    val like: Int,
    @SerialName("view")
    val view: Int,
    @SerialName("vt")
    val vt: Int
)