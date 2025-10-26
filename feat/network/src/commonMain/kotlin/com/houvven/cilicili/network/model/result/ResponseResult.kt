package com.houvven.cilicili.network.model.result

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResponseResult<T>(

    @SerialName("code")
    val code: Int,

    @SerialName("message")
    val message: String = "",

    @SerialName("ttl")
    val ttl: Int? = null,

    @SerialName("data")
    val `data`: T? = null
)