package com.houvven.cilicili.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.houvven.cilicili.CiliciliTheme

@Composable
fun CiliTabRow(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    onTabDoubleClicked: (Int) -> Unit = {},
    colors: CiliTabRowColors = CiliTabRowDefaults.colors(),
    scrollState: ScrollState = rememberScrollState()
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.containerColor)
            .horizontalScroll(scrollState),
        verticalAlignment = Alignment.CenterVertically
    ) {
        tabs.forEachIndexed { index, title ->
            CiliTabItem(
                modifier = Modifier.combinedClickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = { onTabSelected(index) },
                    onDoubleClick = { onTabDoubleClicked(index) }
                ),
                title = title,
                isSelected = index == selectedTabIndex,
                colors = colors,
            )
        }
    }
}

class CiliTabRowColors internal constructor(
    val containerColor: Color,
    val selectedTextColor: Color,
    val unselectedTextColor: Color,
)

object CiliTabRowDefaults {
    @Composable
    fun colors(
        containerColor: Color = CiliciliTheme.colorScheme.surface,
        selectedColor: Color = CiliciliTheme.colorScheme.primary,
        unselectedColor: Color = CiliciliTheme.colorScheme.inactive
    ): CiliTabRowColors = CiliTabRowColors(
        containerColor = containerColor,
        selectedTextColor = selectedColor,
        unselectedTextColor = unselectedColor,
    )
}

@Composable
private fun CiliTabItem(
    title: String,
    isSelected: Boolean,
    colors: CiliTabRowColors,
    modifier: Modifier = Modifier,
) {
    val textColor by animateColorAsState(
        targetValue = if (isSelected) colors.selectedTextColor else colors.unselectedTextColor,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
    )
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.05f else 1f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
    )
    val indicatorWidth by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
    )

    Column(
        modifier =
            modifier
                .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.scale(scale),
            text = title,
            color = textColor,
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Box(
            modifier = Modifier
                .width(16.dp * indicatorWidth)
                .height(2.dp)
                .clip(RoundedCornerShape(50))
                .background(colors.selectedTextColor)
        )
    }
}
