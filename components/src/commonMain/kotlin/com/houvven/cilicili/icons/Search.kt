package com.houvven.cilicili.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CiliIcons.Search: ImageVector
    get() {
        if (_Search != null) {
            return _Search!!
        }
        _Search = ImageVector.Builder(
            name = "Search",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 1024f,
            viewportHeight = 1024f
        ).apply {
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(512f, 858.3f)
                curveToRelative(-194.8f, 0f, -352f, -166.2f, -352f, -370.5f)
                reflectiveCurveTo(317.2f, 117.4f, 512f, 117.4f)
                reflectiveCurveToRelative(352f, 166.2f, 352f, 370.5f)
                reflectiveCurveToRelative(-157.2f, 370.5f, -352f, 370.5f)
                close()
                moveTo(512f, 794.3f)
                curveToRelative(158.7f, 0f, 288f, -136.9f, 288f, -306.5f)
                curveToRelative(0f, -169.7f, -129.3f, -306.5f, -288f, -306.5f)
                reflectiveCurveTo(224f, 318.2f, 224f, 487.8f)
                curveToRelative(0f, 169.6f, 129.3f, 306.5f, 288f, 306.5f)
                close()
                moveTo(717.3f, 799.9f)
                arcToRelative(32f, 32f, 0f, isMoreThanHalf = false, isPositiveArc = true, 46.5f, -44f)
                lineToRelative(91.4f, 96.7f)
                arcToRelative(32f, 32f, 0f, isMoreThanHalf = false, isPositiveArc = true, -46.5f, 44f)
                lineToRelative(-91.4f, -96.8f)
                close()
            }
        }.build()

        return _Search!!
    }

@Suppress("ObjectPropertyName")
private var _Search: ImageVector? = null
