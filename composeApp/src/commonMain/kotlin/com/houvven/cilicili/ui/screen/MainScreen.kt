package com.houvven.cilicili.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import cilicili.composeapp.generated.resources.Res
import cilicili.composeapp.generated.resources.following
import cilicili.composeapp.generated.resources.home
import cilicili.composeapp.generated.resources.me
import com.composables.icons.lucide.House
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.User
import com.houvven.cilicili.CiliciliTheme
import com.houvven.cilicili.icons.CiliIcons
import com.houvven.cilicili.icons.Following
import com.houvven.cilicili.ui.screen.following.FollowingScreen
import com.houvven.cilicili.ui.screen.home.HomeScreen
import com.houvven.cilicili.ui.screen.me.MeScreen
import kotlinx.serialization.Serializable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

val LocalMainScreenNavController = compositionLocalOf<NavHostController?> { null }

@Serializable
sealed interface MainScreenDestination {
    @Serializable
    data object Home : MainScreenDestination

    @Serializable
    data object Following : MainScreenDestination

    @Serializable
    data object Me : MainScreenDestination
}

enum class MainScreenDestinationItem(
    val destination: MainScreenDestination,
    val icon: ImageVector,
    val label: StringResource,
) {
    Home(
        destination = MainScreenDestination.Home,
        icon = Lucide.House,
        label = Res.string.home,
    ),
    Following(
        destination = MainScreenDestination.Following,
        icon = CiliIcons.Following,
        label = Res.string.following,
    ),
    Me(
        destination = MainScreenDestination.Me,
        icon = Lucide.User,
        label = Res.string.me,
    )
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    CompositionLocalProvider(LocalMainScreenNavController provides navController) {
        Scaffold(
            bottomBar = { MainScreenBottomBar() }
        ) { innerPadding ->
            NavHost(
                modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()),
                navController = navController,
                startDestination = MainScreenDestination.Home
            ) {
                composable<MainScreenDestination.Home> { HomeScreen() }
                composable<MainScreenDestination.Following> { FollowingScreen() }
                composable<MainScreenDestination.Me> { MeScreen() }
            }
        }
    }
}


@Composable
private fun MainScreenBottomBar() {
    val navController = requireNotNull(LocalMainScreenNavController.current)
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStackEntry?.destination

    Column(
        modifier = Modifier.background(CiliciliTheme.colorScheme.surface)
    ) {
        HorizontalDivider(
            thickness = (0.5).dp
        )
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            MainScreenDestinationItem.entries.forEach { item ->
                val isSelected = currentDestination?.hasRoute(item.destination::class) == true
                BottomBarItem(
                    item = item,
                    selected = isSelected,
                ) { destination ->
                    if (isSelected) return@BottomBarItem
                    navController.navigate(destination) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }
        }
    }
}

@Composable
private fun RowScope.BottomBarItem(
    item: MainScreenDestinationItem,
    selected: Boolean,
    onClick: (MainScreenDestination) -> Unit
) {
    val contentColor = if (selected) {
        CiliciliTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Column(
        modifier = Modifier
            .weight(1f)
            .clickable { onClick(item.destination) }
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            modifier = Modifier.size(24.dp),
            imageVector = item.icon,
            contentDescription = stringResource(item.label),
            tint = contentColor
        )
        Text(
            text = stringResource(item.label),
            fontSize = 12.sp,
            color = contentColor
        )
    }
}