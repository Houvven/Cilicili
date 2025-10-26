package com.houvven.cilicili.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CiliIcons.Message: ImageVector
    get() {
        if (_Message != null) {
            return _Message!!
        }
        _Message = ImageVector.Builder(
            name = "Message",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 1024f,
            viewportHeight = 1024f
        ).apply {
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(835.6f, 756f)
                horizontalLineTo(260f)
                curveToRelative(-57.4f, 0f, -104.1f, -46.7f, -104.1f, -104.2f)
                verticalLineTo(274.2f)
                curveToRelative(0f, -57.4f, 46.7f, -104.1f, 104.1f, -104.1f)
                horizontalLineToRelative(575.6f)
                curveToRelative(57.4f, 0f, 104.2f, 46.7f, 104.2f, 104.1f)
                verticalLineToRelative(377.6f)
                curveToRelative(0f, 57.5f, -46.8f, 104.2f, -104.2f, 104.2f)
                close()
                moveTo(260f, 218.3f)
                curveToRelative(-30.8f, 0f, -55.8f, 25f, -55.8f, 55.8f)
                verticalLineToRelative(377.6f)
                curveToRelative(0f, 30.8f, 25f, 55.9f, 55.8f, 55.9f)
                horizontalLineToRelative(575.6f)
                curveToRelative(30.8f, 0f, 55.9f, -25.1f, 55.9f, -55.9f)
                verticalLineTo(274.2f)
                curveToRelative(0f, -30.8f, -25.1f, -55.8f, -55.9f, -55.8f)
                horizontalLineTo(260f)
                close()
            }
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(547.8f, 476.1f)
                curveToRelative(-14.6f, 0f, -29.1f, -4.4f, -41.3f, -13.3f)
                lineTo(193f, 234.1f)
                lineToRelative(28.5f, -39f)
                lineTo(535f, 423.8f)
                curveToRelative(7.3f, 5.4f, 18.3f, 5.3f, 25.6f, 0f)
                lineTo(874.2f, 195f)
                lineToRelative(28.5f, 39f)
                lineToRelative(-313.6f, 228.8f)
                curveToRelative(-12.2f, 8.9f, -26.7f, 13.3f, -41.3f, 13.3f)
                close()
            }
        }.build()

        return _Message!!
    }

@Suppress("ObjectPropertyName")
private var _Message: ImageVector? = null
