package com.houvven.cilicili.network

import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.okhttp.OkHttp

internal actual val httpClientEngine: HttpClientEngineFactory<*>
    get() = OkHttp