package com.houvven.cilicili.ui.screen.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import cilicili.composeapp.generated.resources.Res
import cilicili.composeapp.generated.resources.discover_more
import cilicili.composeapp.generated.resources.hot_topics
import cilicili.composeapp.generated.resources.search
import cilicili.composeapp.generated.resources.search_history
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.LocalNavController
import com.houvven.cilicili.components.SearchBox
import com.houvven.cilicili.icons.CiliIcons
import com.houvven.cilicili.icons.NavBack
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
                onSearchRequest = { viewModel.submitSearch() }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            if (state.suggestions.isEmpty()) {
                SearchEmptyContent(state)
            } else {
                SearchSuggestItemsContent(state)
            }
        }
    }
}

@Composable
private fun SearchScreenTopBar(
    query: String,
    defaultQuery: String,
    onQueryChange: (String) -> Unit,
    onSearchRequest: () -> Unit,
    navController: NavController? = LocalNavController.current
) {
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Row(
        modifier = Modifier
            .height(TopAppBarDefaults.MediumAppBarExpandedHeight)
            .background(CiliciliTheme.colorScheme.surface)
            .statusBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        IconButton(onClick = {
            navController?.popBackStack()
        }) {
            Icon(
                modifier = Modifier.size(16.dp),
                imageVector = CiliIcons.NavBack,
                contentDescription = null,
                tint = CiliciliTheme.colorScheme.inactive
            )
        }

        SearchBox(
            modifier = Modifier
                .weight(1f)
                .focusRequester(focusRequester),
            query = query,
            onQueryChange = onQueryChange,
            placeholder = defaultQuery
        )

        TextButton(onClick = onSearchRequest) {
            Text(text = stringResource(Res.string.search))
        }
    }
}


@Composable
private fun SearchEmptyContent(state: SearchState) {
    Column {
        Text(text = stringResource(Res.string.hot_topics))

        if (state.searchHistories.isNotEmpty()) {
            Text(text = stringResource(Res.string.search_history))
            FlowRow {
                state.searchHistories.forEach { history ->
                }
            }
        }

        Text(text = stringResource(Res.string.discover_more))
    }
}


@Composable
private fun SearchSuggestItemsContent(state: SearchState) {
    LazyColumn(
        modifier = Modifier.background(CiliciliTheme.colorScheme.surface)
    ) {
        itemsIndexed(state.suggestions) { index, suggestion ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {

                    }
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