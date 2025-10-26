package com.houvven.cilicili.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.disk.DiskCache
import coil3.network.ktor3.KtorNetworkFetcherFactory
import coil3.request.ImageRequest
import coil3.size.Dimension
import coil3.size.Precision
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.icons.CiliIcons
import com.houvven.cilicili.icons.DanmakuCount
import com.houvven.cilicili.icons.UP
import com.houvven.cilicili.icons.VideoViews
import com.houvven.cilicili.network.model.VideoInfo
import com.houvven.cilicili.toolkit.format.DurationFormat
import com.houvven.cilicili.toolkit.format.NumberFormat
import com.houvven.cilicili.toolkit.format.rememberNumberFormat
import okio.FileSystem
import okio.SYSTEM


@Composable
fun VerticalVideoCard(
    item: VideoInfo,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(CiliciliTheme.colorScheme.surface)
    ) {
        VerticalVideoCardCover(item = item)
        VerticalVideoCardContent(item = item)
    }
}

@Composable
private fun VerticalVideoCardCover(
    item: VideoInfo
) {
    val numberFormat = rememberNumberFormat()

    Box {
        AsyncCoverImage(item.pic, 1.5f / 1f)

        Row(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f))
                    )
                )
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconText(
                icon = CiliIcons.VideoViews,
                text = numberFormat.simple(item.stat.view)
            )
            IconText(
                icon = CiliIcons.DanmakuCount,
                text = numberFormat.simple(item.stat.danmaku)
            )
            Spacer(modifier = Modifier.weight(1f))
            ProvideCoverFooterTextStyle {
                Text(DurationFormat.format(item.duration))
            }
        }
    }
}

@Composable
private fun VerticalVideoCardContent(item: VideoInfo) {
    Column(
        modifier = Modifier.padding(6.dp)
    ) {
        VideoTitle(item.title)

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (item.rcmdReason?.content.isNullOrBlank()) {
                Icon(
                    imageVector = CiliIcons.UP,
                    contentDescription = null,
                    tint = CiliciliTheme.colorScheme.inactive
                )
                Text(
                    text = item.owner.name,
                    color = CiliciliTheme.colorScheme.inactive,
                    fontSize = 12.sp,
                )
            } else {
                Box(modifier = Modifier.background(CiliciliTheme.colorScheme.primary.copy(alpha = 0.5f))) {
                    Text(
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                        text = item.rcmdReason!!.content!!,
                        color = CiliciliTheme.colorScheme.primary,
                        fontSize = 12.sp,
                    )
                }
            }
        }
    }
}

@Composable
fun HorizontalVideoCard(
    item: VideoInfo,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        HorizontalVideoCardCover(
            modifier = Modifier.weight(1.25f),
            item = item
        )
        HorizontalVideoCardContent(
            modifier = Modifier.weight(2f),
            item = item
        )
    }
}

@Composable
private fun HorizontalVideoCardCover(
    item: VideoInfo,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        AsyncCoverImage(
            modifier = Modifier
                .clip(RoundedCornerShape(4.dp)),
            data = item.pic,
            aspectRatio = 16f / 9f
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color.Black.copy(alpha = 0.5f))
        ) {
            ProvideCoverFooterTextStyle {
                Text(
                    modifier = Modifier.padding(2.dp),
                    text = DurationFormat.format(item.duration),
                )
            }
        }
    }
}

@Composable
private fun HorizontalVideoCardContent(
    item: VideoInfo,
    modifier: Modifier = Modifier,
    numberFormat: NumberFormat = rememberNumberFormat()
) {
    Column(modifier = modifier) {
        VideoTitle(item.title)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = CiliIcons.UP,
                contentDescription = null,
                tint = CiliciliTheme.colorScheme.inactive
            )
            Text(
                text = item.owner.name,
                color = CiliciliTheme.colorScheme.inactive,
                fontSize = 12.sp,
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconText(
                icon = CiliIcons.VideoViews,
                text = numberFormat.simple(item.stat.view),
                color = CiliciliTheme.colorScheme.inactive
            )
            IconText(
                icon = CiliIcons.DanmakuCount,
                text = numberFormat.simple(item.stat.danmaku),
                color = CiliciliTheme.colorScheme.inactive
            )
        }
    }
}

@Composable
private fun AsyncCoverImage(
    data: String,
    aspectRatio: Float,
    modifier: Modifier = Modifier
) {
    val context = LocalPlatformContext.current

    val imageLoader = ImageLoader.Builder(context)
        .components {
            add(KtorNetworkFetcherFactory())
        }
        .diskCache(
            DiskCache.Builder()
                .fileSystem(FileSystem.SYSTEM)
                .directory(FileSystem.SYSTEM_TEMPORARY_DIRECTORY.resolve("covers"))
                .maxSizeBytes(512 * 1024 * 1024)
                .build()
        )
        .build()

    val imageRequest = ImageRequest.Builder(context)
        .data(data)
        .size(Dimension(480), Dimension.Undefined)
        .precision(Precision.INEXACT)
        .build()

    AsyncImage(
        modifier = modifier
            .aspectRatio(aspectRatio),
        model = imageRequest,
        contentDescription = null,
        imageLoader = imageLoader,
        contentScale = ContentScale.Crop,
    )
}

@Composable
private fun VideoTitle(title: String) {
    Text(
        text = title,
        fontSize = 14.sp,
        minLines = 2,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        lineHeight = 20.sp
    )
}

@Composable
private fun ProvideCoverFooterTextStyle(content: @Composable () -> Unit) {
    val style = TextStyle(
        color = Color.White,
        fontSize = 10.sp,
        lineHeight = 12.sp
    )
    ProvideTextStyle(value = style, content = content)
}

@Composable
private fun IconText(
    icon: ImageVector,
    text: String,
    color: Color = Color.White
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            modifier = Modifier.size(14.dp),
            imageVector = icon,
            contentDescription = null,
            tint = color
        )
        Spacer(Modifier.width(4.dp))
        ProvideCoverFooterTextStyle {
            Text(text = text, color = color)
        }
    }
}