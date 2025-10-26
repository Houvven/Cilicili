package com.houvven.cilicili.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HotSearch(
    @SerialName("show_name")
    val showName: String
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