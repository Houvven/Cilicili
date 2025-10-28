package com.houvven.cilicili.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HotSearch(
    @SerialName("show_name")
    val showName: String,

    @SerialName("icon")
    val icon: String? = null
)

@Serializable
data class HotSearchesResult(
    @SerialName("list")
    val list: List<HotSearch>
)

@Serializable
data class SearchSuggest(
    @SerialName("term")
    val term: String
)

@Serializable
data class SearchSuggestResult(
    @SerialName("tag")
    val tag: List<SearchSuggest>
)