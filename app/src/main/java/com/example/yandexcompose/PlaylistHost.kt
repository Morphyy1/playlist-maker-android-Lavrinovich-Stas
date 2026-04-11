package com.example.yandexcompose

import FavoritesScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.yandexcompose.domain.Track
import com.example.yandexcompose.uiModel.playlist.PlaylistsViewModel

@Composable
fun PlaylistHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            PlaylistMakerApp(
                onSearchClick = { navController.navigate(Screen.Search.route) },
                onPlaylistsClick = { navController.navigate(Screen.Playlists.route) },
                onFavoritesClick = { navController.navigate(Screen.Favorites.route) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.Search.route) {
            SearchScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Playlists.route) {
            PlaylistsScreen(
                onBackClick = { navController.popBackStack() },
                onAddPlaylistClick = { navController.navigate(Screen.NewPlaylist.route) },
                onPlaylistClick = { playlist ->
                    navController.navigate("playlist_details/${playlist.id}")
                }
            )
        }

        composable("playlist_details/{playlistId}") { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getString("playlistId")?.toLongOrNull() ?: 0L
            val viewModel = PlaylistsViewModel()

            val playlist = viewModel.getPlaylistById(playlistId)

            if (playlist != null) {
                PlaylistDetailsScreen(
                    playlist = playlist,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
        composable(Screen.NewPlaylist.route) {
            NewPlaylistScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(onBackClick = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBackClick = { navController.popBackStack() })
        }
    }
}