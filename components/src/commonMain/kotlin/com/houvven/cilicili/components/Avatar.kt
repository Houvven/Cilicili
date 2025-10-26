package com.houvven.cilicili.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.disk.DiskCache
import coil3.network.ktor3.KtorNetworkFetcherFactory
import coil3.request.ImageRequest
import coil3.size.Dimension
import coil3.size.Precision
import okio.FileSystem
import okio.SYSTEM

@Composable
fun Avatar(
    url: String,
    size: Dp = 40.dp
) {
    val context = LocalPlatformContext.current

    val imageLoader = ImageLoader.Builder(context)
        .components {
            add(KtorNetworkFetcherFactory())
        }
        .diskCache(
            DiskCache.Builder()
                .fileSystem(FileSystem.SYSTEM)
                .directory(FileSystem.SYSTEM_TEMPORARY_DIRECTORY.resolve("avatar"))
                .maxSizeBytes(512 * 1024 * 1024)
                .build()
        )
        .build()

    val imageRequest = ImageRequest.Builder(context)
        .data(url)
        .size(Dimension(240), Dimension.Undefined)
        .precision(Precision.INEXACT)
        .build()

    AsyncImage(
        modifier = Modifier
            .size(size)
            .clip(CircleShape),
        model = imageRequest,
        contentDescription = null,
        imageLoader = imageLoader,
    )
}