package com.houvven.cilicili.network.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Owner(
    @SerialName("face")
    val face: String,
    @SerialName("mid")
    val mid: Long,
    @SerialName("name")
    val name: String
)