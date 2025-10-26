package com.houvven.cilicili.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CiliIcons.DanmakuCount: ImageVector
    get() {
        if (_DanmakuCount != null) {
            return _DanmakuCount!!
        }
        _DanmakuCount = ImageVector.Builder(
            name = "DanmakuCount",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 1024f,
            viewportHeight = 1024f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(800f, 128f)
                lineTo(224f, 128f)
                curveTo(134.4f, 128f, 64f, 198.4f, 64f, 288f)
                verticalLineToRelative(448f)
                curveToRelative(0f, 89.6f, 70.4f, 160f, 160f, 160f)
                horizontalLineToRelative(576f)
                curveToRelative(89.6f, 0f, 160f, -70.4f, 160f, -160f)
                lineTo(960f, 288f)
                curveToRelative(0f, -89.6f, -70.4f, -160f, -160f, -160f)
                close()
                moveTo(896f, 736f)
                curveToRelative(0f, 54.4f, -41.6f, 96f, -96f, 96f)
                lineTo(224f, 832f)
                curveToRelative(-54.4f, 0f, -96f, -41.6f, -96f, -96f)
                lineTo(128f, 288f)
                curveToRelative(0f, -54.4f, 41.6f, -96f, 96f, -96f)
                horizontalLineToRelative(576f)
                curveToRelative(54.4f, 0f, 96f, 41.6f, 96f, 96f)
                verticalLineToRelative(448f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(240f, 384f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(-64f)
                close()
                moveTo(368f, 384f)
                horizontalLineToRelative(384f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(-384f)
                close()
                moveTo(432f, 576f)
                horizontalLineToRelative(352f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(-352f)
                close()
                moveTo(304f, 576f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(-64f)
                close()
            }
        }.build()

        return _DanmakuCount!!
    }

@Suppress("ObjectPropertyName")
private var _DanmakuCount: ImageVector? = null
