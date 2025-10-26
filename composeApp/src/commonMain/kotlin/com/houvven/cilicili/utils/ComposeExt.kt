package com.houvven.cilicili.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.houvven.cilicili.CiliciliTheme

@Composable
fun buildHighlightedText(text: String, key: String) = buildAnnotatedString {
    if (key.isEmpty()) {
        append(text)
        return@buildAnnotatedString
    }

    val lowercaseText = text.lowercase()
    val lowercaseQuery = key.lowercase()

    val highlightIndices = mutableSetOf<Int>()

    var startIndex = 0
    while (startIndex < text.length) {
        val matchIndex = lowercaseText.indexOf(lowercaseQuery, startIndex)
        if (matchIndex == -1) break

        for (i in matchIndex until matchIndex + key.length) {
            highlightIndices.add(i)
        }
        startIndex = matchIndex + 1
    }

    if (highlightIndices.isEmpty()) {
        var textIndex = 0
        for (queryChar in lowercaseQuery) {
            val matchIndex = lowercaseText.indexOf(queryChar, textIndex)
            if (matchIndex != -1) {
                highlightIndices.add(matchIndex)
                textIndex = matchIndex + 1
            }
        }
    }

    text.forEachIndexed { index, char ->
        if (index in highlightIndices) {
            withStyle(style = SpanStyle(color = CiliciliTheme.colorScheme.primary)) {
                append(char)
            }
        } else {
            append(char)
        }
    }
}