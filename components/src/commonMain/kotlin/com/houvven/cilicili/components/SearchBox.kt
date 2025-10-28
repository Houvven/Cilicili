package com.houvven.cilicili.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.icons.CiliIcons
import com.houvven.cilicili.icons.Search

@Composable
fun SearchBox(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    placeholder: String? = null,
) {
    val textStyle = TextStyle(
        color = CiliciliTheme.colorScheme.inactive,
        fontSize = 14.sp
    )

    BasicTextField(
        modifier = modifier,
        enabled = enabled,
        value = query,
        onValueChange = onQueryChange,
        textStyle = textStyle,
        singleLine = true,
    ) { innerContent ->
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .border(
                    width = (0.75).dp,
                    color = CiliciliTheme.colorScheme.inactive,
                    shape = CircleShape
                )
                .padding(8.dp)
        ) {
            Row(
                modifier = Modifier.height(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    modifier = Modifier.size(16.dp).padding(start = 2.dp),
                    imageVector = CiliIcons.Search,
                    contentDescription = null,
                    tint = CiliciliTheme.colorScheme.inactive
                )
                Box(modifier = Modifier.weight(1f)) {
                    if (query.isEmpty() && !(placeholder.isNullOrBlank())) {
                        Text(
                            text = placeholder,
                            style = textStyle.copy(color = textStyle.color.copy(alpha = 0.5f))
                        )
                    }
                    innerContent()
                }
                if (query.isNotEmpty()) {
                    Icon(
                        modifier = Modifier
                            .size(16.dp)
                            .padding(end = 2.dp)
                            .clickable(indication = null, interactionSource = null) {
                                onQueryChange("")
                            },
                        imageVector = Icons.Default.Clear,
                        contentDescription = null,
                        tint = CiliciliTheme.colorScheme.inactive
                    )
                }
            }
        }
    }
}