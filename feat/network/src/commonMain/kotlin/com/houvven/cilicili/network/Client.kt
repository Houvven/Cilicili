package com.houvven.cilicili.network

import com.diamondedge.logging.logging
import com.houvven.cilicili.network.auth.WbiSigner
import de.jensklingenberg.ktorfit.Ktorfit
import de.jensklingenberg.ktorfit.ktorfit
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.plugins.HttpSend
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.plugin
import io.ktor.client.request.header
import io.ktor.client.statement.request
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json


internal val json = Json {
    ignoreUnknownKeys = true
}

internal expect val httpClientEngine: HttpClientEngineFactory<*>

private val log by lazy { logging("KtorClient") }

fun createKtorfit(): Ktorfit = ktorfit {
    baseUrl("https://api.bilibili.com/")
    httpClient(createHttpClient())
}

fun createHttpClient() = HttpClient(httpClientEngine) {
    install(DefaultRequest) {
        header("Referer", "https://www.bilibili.com/")
        header(
            "User-Agent",
            """Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36"""
        )
    }
    install(ContentNegotiation) {
        json(json = json)
    }
    install(Logging) {
        logger = object : Logger {
            override fun log(message: String) {
                log.debug { message }
            }
        }
        level = LogLevel.HEADERS
    }

    HttpResponseValidator {
        validateResponse { response ->
            if (response.headers["Content-Type"] == null) {
                log.warn { "Response with no Content-Type: ${response.request.url}" }
            }
        }
    }
}.apply {
    plugin(HttpSend).intercept { request ->
        val url = request.url.encodedPath
        if (WbiSigner.requiresWbiAuth(url)) {
            log.debug { "WbiAuth applied for ${request.url}" }
            WbiSigner.sign(request.url.parameters)
        }
        execute(request)
    }
}