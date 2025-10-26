package com.houvven.cilicili

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

@Composable
fun CiliciliTheme(
    colorScheme: ColorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme(),
    content: @Composable () -> Unit
) {
    val isSystemInDarkTheme = isSystemInDarkTheme()
    CompositionLocalProvider(
        LocalColorScheme provides colorScheme
    ) {
        MaterialTheme(colorScheme.toMaterial3ColorScheme(isSystemInDarkTheme)) {
            content()
        }
    }
}


object CiliciliTheme {

    val colorScheme: ColorScheme
        @Composable @ReadOnlyComposable get() = LocalColorScheme.current
}