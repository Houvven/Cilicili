package com.houvven.cilicili.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CiliIcons.UP: ImageVector
    get() {
        if (_UP != null) {
            return _UP!!
        }
        _UP = ImageVector.Builder(
            name = "UP",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 1024f,
            viewportHeight = 1024f
        ).apply {
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(262.4f, 351.9f)
                arcToRelative(32f, 32f, 0f, isMoreThanHalf = false, isPositiveArc = true, 32f, 32f)
                verticalLineToRelative(161.1f)
                arcToRelative(62.9f, 62.9f, 0f, isMoreThanHalf = false, isPositiveArc = false, 125.8f, 0f)
                lineTo(420.2f, 383.9f)
                arcToRelative(32f, 32f, 0f, isMoreThanHalf = false, isPositiveArc = true, 64f, 0f)
                verticalLineToRelative(161.1f)
                arcToRelative(126.9f, 126.9f, 0f, isMoreThanHalf = true, isPositiveArc = true, -253.8f, 0f)
                lineTo(230.4f, 383.9f)
                arcToRelative(32f, 32f, 0f, isMoreThanHalf = false, isPositiveArc = true, 32f, -32f)
                close()
                moveTo(539.8f, 383.9f)
                arcToRelative(32f, 32f, 0f, isMoreThanHalf = false, isPositiveArc = true, 32f, -32f)
                horizontalLineToRelative(99.1f)
                arcToRelative(122.7f, 122.7f, 0f, isMoreThanHalf = true, isPositiveArc = true, 0f, 245.3f)
                horizontalLineToRelative(-67.1f)
                verticalLineToRelative(42.7f)
                arcToRelative(32f, 32f, 0f, isMoreThanHalf = false, isPositiveArc = true, -64f, 0f)
                verticalLineToRelative(-256f)
                close()
                moveTo(603.8f, 533.2f)
                horizontalLineToRelative(67.1f)
                arcToRelative(58.7f, 58.7f, 0f, isMoreThanHalf = true, isPositiveArc = false, 0f, -117.3f)
                horizontalLineToRelative(-67.1f)
                verticalLineToRelative(117.3f)
                close()
            }
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(512f, 213.2f)
                curveToRelative(-107.4f, 0f, -201.3f, 5.5f, -267.5f, 10.8f)
                arcToRelative(92.7f, 92.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, -85.8f, 84.5f)
                arcToRelative(2301.7f, 2301.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, -9.4f, 203.3f)
                curveToRelative(0f, 78f, 4.5f, 149.2f, 9.4f, 203.3f)
                arcToRelative(92.7f, 92.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, 85.8f, 84.5f)
                arcToRelative(3354f, 3354f, 0f, isMoreThanHalf = false, isPositiveArc = false, 267.5f, 10.8f)
                curveToRelative(107.4f, 0f, 201.3f, -5.5f, 267.5f, -10.8f)
                arcToRelative(92.7f, 92.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, 85.8f, -84.5f)
                arcToRelative(2301.4f, 2301.4f, 0f, isMoreThanHalf = false, isPositiveArc = false, 9.4f, -203.3f)
                curveToRelative(0f, -78f, -4.5f, -149.3f, -9.4f, -203.3f)
                arcToRelative(92.7f, 92.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, -85.8f, -84.5f)
                arcTo(3352.7f, 3352.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, 512f, 213.2f)
                close()
                moveTo(239.4f, 160.3f)
                arcTo(3416.6f, 3416.6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 512f, 149.2f)
                curveToRelative(109.6f, 0f, 205.1f, 5.5f, 272.6f, 11.1f)
                arcToRelative(156.7f, 156.7f, 0f, isMoreThanHalf = false, isPositiveArc = true, 144.4f, 142.5f)
                curveToRelative(5f, 55.5f, 9.6f, 128.7f, 9.6f, 209.1f)
                reflectiveCurveToRelative(-4.7f, 153.6f, -9.6f, 209.1f)
                arcToRelative(156.7f, 156.7f, 0f, isMoreThanHalf = false, isPositiveArc = true, -144.3f, 142.5f)
                arcToRelative(3416.7f, 3416.7f, 0f, isMoreThanHalf = false, isPositiveArc = true, -272.7f, 11.1f)
                arcToRelative(3417.6f, 3417.6f, 0f, isMoreThanHalf = false, isPositiveArc = true, -272.6f, -11.1f)
                arcToRelative(156.7f, 156.7f, 0f, isMoreThanHalf = false, isPositiveArc = true, -144.4f, -142.5f)
                arcToRelative(2365.6f, 2365.6f, 0f, isMoreThanHalf = false, isPositiveArc = true, -9.6f, -209.1f)
                curveToRelative(0f, -80.3f, 4.7f, -153.6f, 9.6f, -209.1f)
                arcTo(156.7f, 156.7f, 0f, isMoreThanHalf = false, isPositiveArc = true, 239.4f, 160.3f)
                close()
            }
        }.build()

        return _UP!!
    }

@Suppress("ObjectPropertyName")
private var _UP: ImageVector? = null
