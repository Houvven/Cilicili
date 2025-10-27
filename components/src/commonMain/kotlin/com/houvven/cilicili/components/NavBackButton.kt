package com.houvven.cilicili.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.icons.CiliIcons
import com.houvven.cilicili.icons.NavBack
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun NavBackButton(
    navController: NavController?,
    debounce: Long = 500
) {
    var lastClickTime by remember { mutableStateOf(0L) }

    IconButton(onClick = {
        val now = Clock.System.now().toEpochMilliseconds()
        if (now - lastClickTime >= debounce) {
            lastClickTime = now
            navController?.popBackStack()
        }
    }) {
        Icon(
            modifier = Modifier.size(16.dp),
            imageVector = CiliIcons.NavBack,
            contentDescription = null,
            tint = CiliciliTheme.colorScheme.inactive
        )
    }
}