package com.houvven.cilicili.network.api

import com.houvven.cilicili.network.json
import com.houvven.cilicili.network.model.HotSearch
import com.houvven.cilicili.network.model.HotSearchesResult
import com.houvven.cilicili.network.model.SearchSuggest
import com.houvven.cilicili.network.model.result.ResponseResult
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonObject

interface SearchApi {

    @GET("x/web-interface/wbi/search/default")
    suspend fun getDefault(): ResponseResult<HotSearch>


    @GET("https://s.search.bilibili.com/main/suggest")
    suspend fun getSearchSuggest(@Query term: String): HttpResponse

    /**
     * @param limit default: 20, max: 100
     */
    @GET("x/v2/search/trending/ranking")
    suspend fun getHotSearches(@Query limit: Int? = null): ResponseResult<HotSearchesResult>
}

suspend fun SearchApi.getSearchSuggestWrapper(term: String): List<SearchSuggest> {
    val responseBody = getSearchSuggest(term).bodyAsText()
    val jsonObject = json.decodeFromString<JsonObject>(responseBody)
    return json.decodeFromJsonElement<List<SearchSuggest>>(requireNotNull(jsonObject["result"]?.jsonObject["tag"]))
}