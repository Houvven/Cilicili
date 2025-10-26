package com.houvven.cilicili.network

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.darwin.Darwin

internal actual val httpClientEngine: HttpClientEngineFactory<*>
    get() = Darwin