package com.houvven.cilicili

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.houvven.cilicili.ui.screen.MainScreen
import com.houvven.cilicili.ui.screen.login.LoginScreen
import com.houvven.cilicili.ui.screen.search.SearchScreen
import com.houvven.cilicili.ui.screen.video.VideoPlayScreen
import kotlinx.serialization.Serializable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication

val LocalNavController = staticCompositionLocalOf<NavHostController?> { null }

@Serializable
sealed interface Destination {

    @Serializable
    data object Main : Destination

    @Serializable
    data object Login : Destination

    @Serializable
    data class VideoPlay(val id: Long, val cid: Long) : Destination

    @Serializable
    data class Search(val default: String = "") : Destination

    @Serializable
    data object SearchResult : Destination
}

@Composable
@Preview
fun App() {
    val navController = rememberNavController()

    KoinApplication(application = {
        modules(viewModelModule, apiModule, pagingModule)
    }) {
        CompositionLocalProvider(LocalNavController provides navController) {
            CiliciliTheme {
                NavHost(navController = navController, startDestination = Destination.Main) {
                    composable<Destination.Main> { MainScreen() }
                    composable<Destination.Login> { LoginScreen() }
                    composable<Destination.VideoPlay> { VideoPlayScreen() }
                    composable<Destination.Search> { SearchScreen() }
                }
            }
        }
    }
}