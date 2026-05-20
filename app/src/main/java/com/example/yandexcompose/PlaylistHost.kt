package com.example.yandexcompose

import FavoritesScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.yandexcompose.domain.CurrentTrackState
import com.example.yandexcompose.uiModel.activity.NewPlaylistScreen
import com.example.yandexcompose.uiModel.activity.PlaylistDetailsScreen
import com.example.yandexcompose.uiModel.activity.PlaylistsScreen
import com.example.yandexcompose.uiModel.activity.SearchScreen
import com.example.yandexcompose.uiModel.activity.TrackDetailScreen
import com.example.yandexcompose.uiModel.playlist.PlaylistsViewModel
import com.example.yandexcompose.uiModel.search.SearchViewModel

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
                onBackClick = { navController.popBackStack() },
                onTrackClick = { track ->
                    navController.navigate(Screen.TrackDetail.route)
                }
            )
        }

        composable(Screen.TrackDetail.route) {
            val currentTrack = CurrentTrackState.currentTrack
            val searchViewModel: SearchViewModel = viewModel()

            if (currentTrack != null) {
                TrackDetailScreen(
                    track = currentTrack,
                    onBackClick = {
                        navController.popBackStack()
                        CurrentTrackState.currentTrack = null
                    },
                    onToggleFavorite = { track, isFavorite ->
                        searchViewModel.toggleFavorite(track, isFavorite)
                    },
                    onAddToPlaylist = { track ->
                        // TODO: реализовать добавление в плейлист
                    }
                )
            } else {
                LaunchedEffect(Unit) {
                    navController.popBackStack()
                }
            }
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
            val viewModel: PlaylistsViewModel = viewModel()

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