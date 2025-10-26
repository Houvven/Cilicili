package com.houvven.cilicili.ui.screen.home.section

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.houvven.cilicili.Destination
import com.houvven.cilicili.LocalNavController
import com.houvven.cilicili.components.VerticalVideoCard
import com.houvven.cilicili.ui.screen.home.HomeViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, FlowPreview::class)
@Composable
internal fun HomeScreenPage2() {
    val viewModel = koinViewModel<HomeScreenPage2ViewModel>()
    val parentViewModel = koinViewModel<HomeViewModel>()
    val navController = LocalNavController.current

    val lazyPagingItems = viewModel.rcmdVideoFlow.collectAsLazyPagingItems()
    val isRefreshing = lazyPagingItems.loadState.refresh is LoadState.Loading

    val pullToRefreshState = rememberPullToRefreshState()
    val lazyGridState = rememberLazyGridState()

    LaunchedEffect(parentViewModel.tabDoubleClickFlow) {
        parentViewModel.tabDoubleClickFlow.collectLatest {
            if (it == 1) {
                lazyGridState.animateScrollToItem(0)
                lazyPagingItems.refresh()
            }
        }
    }

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = { lazyPagingItems.refresh() },
        state = pullToRefreshState
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            state = lazyGridState,
            contentPadding = PaddingValues(6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            items(lazyPagingItems.itemCount) { index ->
                val item = requireNotNull(lazyPagingItems[index])
                VerticalVideoCard(
                    modifier = Modifier.clickable {
                        navController?.navigate(Destination.VideoPlay(id = item.id, cid = item.cid))
                    },
                    item = item,
                )
            }

            item(span = { GridItemSpan(2) }) {
                // todo: handle append state
            }
        }
    }
}