package com.houvven.cilicili.store

import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.serialization.decodeValueOrNull
import com.russhwolf.settings.serialization.encodeValue
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import settingsFactory
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@Serializable
data class SearchItem(
    val query: String,
    val timestamp: Long
)

object SearchHistoryStore {

    private const val HISTORY_KEY = "history"

    private val store by lazy { settingsFactory.create("search_history") }

    private val serializer = ListSerializer(SearchItem.serializer())

    @OptIn(ExperimentalSerializationApi::class, ExperimentalSettingsApi::class)
    fun getHistory(): List<SearchItem> {
        return (store.decodeValueOrNull(serializer, HISTORY_KEY) ?: emptyList())
            .sortedBy { -it.timestamp }
    }

    @OptIn(
        ExperimentalTime::class,
        ExperimentalSerializationApi::class,
        ExperimentalSettingsApi::class
    )
    fun add(query: String) {
        val now = Clock.System.now().toEpochMilliseconds()
        val current = getHistory().toMutableList()

        val existingIndex = current.indexOfFirst { it.query == query }
        if (existingIndex != -1) {
            current.removeAt(existingIndex)
        }
        current.add(0, SearchItem(query, now))
        store.encodeValue(serializer, HISTORY_KEY, current)
    }

    fun clear() {
        store.clear()
    }
}
