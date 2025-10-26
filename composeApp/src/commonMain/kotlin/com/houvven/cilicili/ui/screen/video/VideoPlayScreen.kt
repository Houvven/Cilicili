package com.houvven.cilicili.ui.screen.video

import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import chaintech.videoplayer.host.MediaPlayerHost
import chaintech.videoplayer.model.VideoPlayerConfig
import chaintech.videoplayer.ui.video.VideoPlayerComposable
import cilicili.composeapp.generated.resources.Res
import cilicili.composeapp.generated.resources.comments
import cilicili.composeapp.generated.resources.summary
import com.diamondedge.logging.logging
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.Destination
import com.houvven.cilicili.LocalNavController
import com.houvven.cilicili.components.CiliTabRow
import com.houvven.cilicili.components.CiliTabRowDefaults
import com.houvven.cilicili.components.HorizontalVideoCard
import com.houvven.cilicili.ui.screen.video.components.VideoSummary
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

val log = logging()

@Composable
fun VideoPlayScreen() {
    val viewModel = koinViewModel<VideoPlayViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    val navController = LocalNavController.current
    val pagerState = rememberPagerState { 2 }
    var mediaPlayerHost by remember { mutableStateOf(MediaPlayerHost()) }

    LaunchedEffect(state.videoStream) {
        state.videoStream?.let {
            mediaPlayerHost = MediaPlayerHost(
                mediaUrl = it.durl.first().url,
                headers = mapOf(
                    "Referer" to "https://www.bilibili.com/",
                    "User-Agent" to "i_m_a_handsome_guy"
                ),
            )
        }
    }

    LaunchedEffect(state.selectedTabIndex) {
        // todo: remove state 's selectedTabIndex, use pagerState only
        pagerState.animateScrollToPage(state.selectedTabIndex)
    }

    LaunchedEffect(pagerState.currentPage) {
        if (state.selectedTabIndex != pagerState.currentPage) {
            viewModel.selectTab(pagerState.currentPage)
        }
    }

    Scaffold { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Box(
                modifier = Modifier
                    .aspectRatio(16f / 9f)
                    .fillMaxWidth()
                    .combinedClickable(
                        onClick = {
                            log.info { "VideoPlayScreen onClick" }
                            mediaPlayerHost.togglePlayPause()
                        },
                        onDoubleClick = {
                        }
                    )
            ) {
                VideoPlayerComposable(
                    modifier = Modifier
                        .aspectRatio(16f / 9f)
                        .fillMaxWidth(),
                    playerHost = mediaPlayerHost,
                    playerConfig = VideoPlayerConfig(showControls = false)
                )
            }

            CiliTabRow(
                tabs = listOf(
                    Res.string.summary,
                    Res.string.comments
                ).map { stringResource(it) },
                selectedTabIndex = state.selectedTabIndex,
                onTabSelected = viewModel::selectTab,
                colors = CiliTabRowDefaults.colors(containerColor = CiliciliTheme.colorScheme.background)
            )
            HorizontalDivider(
                thickness = (0.5).dp
            )

            HorizontalPager(state = pagerState) { pageIndex ->
                when (pageIndex) {
                    0 -> VideoSummaryPage(state, navController)
                    1 -> VideoCommentsPage()
                }
            }
        }
    }
}

@Composable
private fun VideoSummaryPage(
    state: VideoPlayState,
    navController: NavController?
) {
    LazyColumn {
        item {
            state.videoDetail?.let { VideoSummary(it) }
        }
        itemsIndexed(items = state.rcmdVideos) { index, item ->
            HorizontalDivider(
                thickness = (0.5).dp
            )
            HorizontalVideoCard(
                modifier = Modifier
                    .clickable {
                        navController?.navigate(Destination.VideoPlay(item.id, item.cid))
                    },
                item = item
            )
        }
    }
}

@Composable
private fun VideoCommentsPage() {

}