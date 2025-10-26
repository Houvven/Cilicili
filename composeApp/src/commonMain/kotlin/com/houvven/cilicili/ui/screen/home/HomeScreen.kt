package com.houvven.cilicili.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import cilicili.composeapp.generated.resources.Res
import cilicili.composeapp.generated.resources.home_tab1
import cilicili.composeapp.generated.resources.home_tab2
import cilicili.composeapp.generated.resources.home_tab3
import cilicili.composeapp.generated.resources.home_tab4
import cilicili.composeapp.generated.resources.home_tab5
import cilicili.composeapp.generated.resources.login
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.Destination
import com.houvven.cilicili.LocalNavController
import com.houvven.cilicili.components.CiliTabRow
import com.houvven.cilicili.icons.CiliIcons
import com.houvven.cilicili.icons.Message
import com.houvven.cilicili.icons.Search
import com.houvven.cilicili.ui.screen.home.section.HomeScreenPage1
import com.houvven.cilicili.ui.screen.home.section.HomeScreenPage2
import com.houvven.cilicili.ui.screen.home.section.HomeScreenPage3
import com.houvven.cilicili.ui.screen.home.section.HomeScreenPage4
import com.houvven.cilicili.ui.screen.home.section.HomeScreenPage5
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

private val tabs = listOf(
    Res.string.home_tab1,
    Res.string.home_tab2,
    Res.string.home_tab3,
    Res.string.home_tab4,
    Res.string.home_tab5
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val pagerState = rememberPagerState(initialPage = 1) { tabs.size }
    val coroutineScope = rememberCoroutineScope { Dispatchers.Default }

    Scaffold(
        topBar = {
            HomeScreenTopBar(
                defaultSearch = state.defaultSearch,
                selectedTabIndex = pagerState.currentPage,
                onTabSelected = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(it)
                    }
                },
                onTabDoubleClicked = viewModel::onTabDoubleClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) {
                when (it) {
                    0 -> HomeScreenPage1()
                    1 -> HomeScreenPage2()
                    2 -> HomeScreenPage3()
                    3 -> HomeScreenPage4()
                    4 -> HomeScreenPage5()
                }
            }
        }
    }
}

@Composable
private fun HomeScreenTopBar(
    defaultSearch: String,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    onTabDoubleClicked: (Int) -> Unit,
    navController: NavController? = LocalNavController.current
) {
    Column(
        modifier = Modifier
            .background(CiliciliTheme.colorScheme.surface)
            .statusBarsPadding()
    ) {

        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(CiliciliTheme.colorScheme.primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.login),
                    fontSize = 12.sp,
                    letterSpacing = (-0.75).sp,
                    fontWeight = FontWeight.Bold,
                    color = CiliciliTheme.colorScheme.primary,
                )
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .clickable {
                        navController?.navigate(Destination.Search(defaultSearch))
                    }
                    .border(
                        width = (0.75).dp,
                        color = CiliciliTheme.colorScheme.inactive,
                        shape = CircleShape
                    )
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    modifier = Modifier.size(16.dp),
                    imageVector = CiliIcons.Search,
                    contentDescription = null,
                    tint = CiliciliTheme.colorScheme.inactive
                )

                Text(
                    text = defaultSearch,
                    color = CiliciliTheme.colorScheme.inactive,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Icon(
                modifier = Modifier.size(28.dp),
                imageVector = CiliIcons.Message,
                contentDescription = null,
                tint = CiliciliTheme.colorScheme.inactive
            )
        }

        CiliTabRow(
            tabs = tabs.map { stringResource(it) },
            selectedTabIndex = selectedTabIndex,
            onTabSelected = onTabSelected,
            onTabDoubleClicked = onTabDoubleClicked
        )
    }
}