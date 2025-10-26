package com.houvven.cilicili.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CiliIcons.Following: ImageVector
    get() {
        if (_Following != null) {
            return _Following!!
        }
        _Following = ImageVector.Builder(
            name = "Following",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 1024f,
            viewportHeight = 1024f
        ).apply {
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(872.8f, 756f)
                lineTo(872.9f, 756f)
                lineTo(872.9f, 755.6f)
                close()
            }
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(809.9f, 214.1f)
                curveToRelative(-164.3f, -164.3f, -431.5f, -164.3f, -595.8f, 0f)
                curveToRelative(-164.3f, 164.3f, -164.3f, 431.5f, 0f, 595.8f)
                curveToRelative(164.3f, 164.3f, 431.5f, 164.3f, 595.8f, 0f)
                curveTo(974.2f, 645.6f, 974.2f, 378.4f, 809.9f, 214.1f)
                moveTo(767.1f, 767.1f)
                curveToRelative(-140.7f, 140.7f, -369.6f, 140.7f, -510.3f, 0f)
                curveToRelative(-140.7f, -140.7f, -140.7f, -369.6f, 0f, -510.3f)
                curveToRelative(140.7f, -140.7f, 369.6f, -140.7f, 510.3f, 0f)
                curveTo(907.8f, 397.5f, 907.8f, 626.5f, 767.1f, 767.1f)
            }
            path(fill = SolidColor(Color(0xFF2C2C2C))) {
                moveTo(602.5f, 338.7f)
                curveToRelative(-32.3f, 0f, -64f, 16.6f, -90.5f, 47.1f)
                curveToRelative(-26.5f, -30.5f, -58.2f, -47.1f, -90.5f, -47.1f)
                curveToRelative(-75.3f, 0f, -136.5f, 66.1f, -136.5f, 147.3f)
                curveToRelative(0f, 38.6f, 24.1f, 89.7f, 55.1f, 117.9f)
                curveToRelative(28.5f, 35.2f, 144.2f, 140.6f, 172.3f, 140.6f)
                curveToRelative(26.8f, 0f, 139.6f, -100.8f, 170.3f, -139.4f)
                curveToRelative(32.1f, -29.3f, 56.4f, -80.6f, 56.4f, -119.2f)
                curveTo(739.1f, 404.8f, 677.8f, 338.7f, 602.5f, 338.7f)
                moveTo(644.6f, 563.5f)
                lineToRelative(-3.3f, 3f)
                lineToRelative(-2.8f, 3.5f)
                curveToRelative(-23.6f, 29.6f, -93.1f, 91.1f, -126.2f, 113f)
                curveToRelative(-34f, -22.6f, -106.2f, -87.3f, -128.3f, -114.6f)
                lineToRelative(-2.7f, -3.3f)
                lineToRelative(-3.2f, -2.9f)
                curveToRelative(-21f, -19.1f, -36.6f, -56f, -36.6f, -76.1f)
                curveToRelative(0f, -50.1f, 35.9f, -90.8f, 80f, -90.8f)
                curveToRelative(15.3f, 0f, 32.3f, 9.8f, 47.8f, 27.6f)
                lineToRelative(42.6f, 49.1f)
                lineToRelative(42.7f, -49.1f)
                curveToRelative(15.5f, -17.8f, 32.5f, -27.7f, 47.9f, -27.7f)
                curveToRelative(44.1f, 0f, 80.1f, 40.7f, 80.1f, 90.8f)
                curveTo(682.5f, 506.3f, 666.9f, 543.1f, 644.6f, 563.5f)
            }
        }.build()

        return _Following!!
    }

@Suppress("ObjectPropertyName")
private var _Following: ImageVector? = null
