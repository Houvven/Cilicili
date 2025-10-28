package com.houvven.cilicili.ui.screen.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import cilicili.composeapp.generated.resources.Res
import cilicili.composeapp.generated.resources.hot_topics
import cilicili.composeapp.generated.resources.search
import cilicili.composeapp.generated.resources.search_history
import coil3.compose.AsyncImage
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.LocalNavController
import com.houvven.cilicili.components.NavBackButton
import com.houvven.cilicili.components.SearchBox
import com.houvven.cilicili.utils.buildHighlightedText
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SearchScreen() {
    val viewModel = koinViewModel<SearchViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            SearchScreenTopBar(
                query = state.query,
                defaultQuery = state.defaultQuery,
                onQueryChange = viewModel::updateQuery,
                onSearchSubmitRequest = { viewModel.submitSearch() }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            if (state.isSearching) {
                //
            } else if (state.suggestions.isEmpty()) {
                SearchScreenContent(state = state, onSearchSubmitRequest = viewModel::submitSearch)
            } else {
                SearchSuggestItemsContent(
                    state = state,
                    onSearchSubmitRequest = viewModel::submitSearch
                )
            }
        }
    }
}

@Composable
private fun SearchScreenTopBar(
    query: String,
    defaultQuery: String,
    onQueryChange: (String) -> Unit,
    onSearchSubmitRequest: () -> Unit,
    navController: NavController? = LocalNavController.current
) {
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Row(
        modifier = Modifier
            .background(CiliciliTheme.colorScheme.surface)
            .statusBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        NavBackButton(navController)

        SearchBox(
            modifier = Modifier
                .weight(1f)
                .focusRequester(focusRequester),
            query = query,
            onQueryChange = onQueryChange,
            placeholder = defaultQuery
        )

        TextButton(onClick = onSearchSubmitRequest) {
            Text(text = stringResource(Res.string.search))
        }
    }
}


@Composable
private fun SearchScreenContent(state: SearchState, onSearchSubmitRequest: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CiliciliTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = stringResource(Res.string.hot_topics),
            fontWeight = FontWeight.Bold
        )
        FlowRow(
            maxItemsInEachRow = 2,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            state.hotSearches.forEach { topic ->
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable {
                            onSearchSubmitRequest(topic.showName)
                        }
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = topic.showName,
                        fontSize = 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.width(4.dp))
                    topic.icon?.let { icon ->
                        AsyncImage(
                            modifier = Modifier.weight(1f, fill = false)
                                .size(16.dp),
                            model = icon,
                            contentDescription = null
                        )
                    }
                }
            }
        }

        if (state.searchHistories.isNotEmpty()) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = stringResource(Res.string.search_history),
                fontWeight = FontWeight.Bold
            )
            FlowRow(
                modifier = Modifier.padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.searchHistories.forEach { history ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(CiliciliTheme.colorScheme.surfaceContainer)
                            .clickable {
                                onSearchSubmitRequest(history.query)
                            }
                    ) {
                        Text(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            text = history.query,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}


@Composable
private fun SearchSuggestItemsContent(
    state: SearchState,
    onSearchSubmitRequest: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.background(CiliciliTheme.colorScheme.surface)
    ) {
        itemsIndexed(state.suggestions) { index, suggestion ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSearchSubmitRequest(suggestion.term) }
                    .padding(vertical = 8.dp, horizontal = 16.dp)
            ) {
                Text(
                    text = buildHighlightedText(suggestion.term, state.query),
                    fontSize = 14.sp
                )
            }
            if (index < state.suggestions.size - 1) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = (0.5).dp
                )
            }
        }
    }
}