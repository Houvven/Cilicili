package com.houvven.cilicili.toolkit.format

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.intl.Locale


@Composable
fun rememberNumberFormat(locale: Locale = Locale.current): NumberFormat {
    return remember {
        NumberFormat(LocaleInfo(locale.region, locale.language))
    }
}