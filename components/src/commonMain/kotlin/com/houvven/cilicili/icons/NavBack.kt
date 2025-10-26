package com.houvven.cilicili.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CiliIcons.NavBack: ImageVector
    get() {
        if (_NavBack != null) {
            return _NavBack!!
        }
        _NavBack = ImageVector.Builder(
            name = "NavBack",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 1024f,
            viewportHeight = 1024f
        ).apply {
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(360f, 512f)
                lineToRelative(419.2f, 419.2f)
                arcToRelative(53.9f, 53.9f, 0f, isMoreThanHalf = false, isPositiveArc = true, -76.2f, 76.2f)
                lineTo(245.6f, 550.1f)
                arcTo(53.7f, 53.7f, 0f, isMoreThanHalf = false, isPositiveArc = true, 229.8f, 512f)
                curveToRelative(0f, -13.8f, 5.3f, -27.6f, 15.8f, -38.1f)
                lineTo(702.9f, 16.6f)
                arcToRelative(53.9f, 53.9f, 0f, isMoreThanHalf = true, isPositiveArc = true, 76.3f, 76.2f)
                lineTo(359.9f, 512f)
                close()
            }
        }.build()

        return _NavBack!!
    }

@Suppress("ObjectPropertyName")
private var _NavBack: ImageVector? = null
