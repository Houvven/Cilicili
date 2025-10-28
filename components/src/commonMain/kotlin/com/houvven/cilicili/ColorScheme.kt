package com.houvven.cilicili

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme as material3DarkColorScheme
import androidx.compose.material3.lightColorScheme as material3LightColorScheme

@ConsistentCopyVisibility
data class ColorScheme internal constructor(
    val primary: Color,
    val background: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceContainer: Color,
    val inactive: Color,
    val outline: Color,
) {

    fun toMaterial3ColorScheme(dark: Boolean): androidx.compose.material3.ColorScheme {
        return if (dark) {
            material3DarkColorScheme(
                primary = primary,
                background = background,
                surface = surface,
                onSurface = onSurface,
                outline = outline,
                surfaceContainer = surfaceContainer
            )
        } else {
            material3LightColorScheme(
                primary = primary,
                background = background,
                surface = surface,
                onSurface = onSurface,
                outline = outline,
                surfaceContainer = surfaceContainer
            )
        }
    }
}

fun lightColorScheme(
    primary: Color = Color(65, 136, 255),
    background: Color = Color(244, 244, 244),
    surface: Color = Color(255, 255, 255),
    onSurface: Color = Color(0, 0, 0),
    surfaceLow: Color = Color(249, 250, 251),
    inactive: Color = Color(100, 100, 100),
    outline: Color = Color(200, 200, 200)
) = ColorScheme(
    primary = primary,
    background = background,
    surface = surface,
    onSurface = onSurface,
    surfaceContainer = surfaceLow,
    inactive = inactive,
    outline = outline
)

fun darkColorScheme(
    primary: Color = Color(60, 130, 250),
    background: Color = Color(20, 20, 20),
    surface: Color = Color(40, 40, 40),
    onSurface: Color = Color(255, 255, 255),
    surfaceLow: Color = Color(30, 30, 30),
    inactive: Color = Color(150, 150, 150),
    outline: Color = Color(80, 80, 80)
) = ColorScheme(
    primary = primary,
    background = background,
    surface = surface,
    onSurface = onSurface,
    surfaceContainer = surfaceLow,
    inactive = inactive,
    outline = outline
)

internal val LocalColorScheme = staticCompositionLocalOf { lightColorScheme() }
