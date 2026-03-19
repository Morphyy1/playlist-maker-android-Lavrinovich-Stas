package com.example.yandexcompose

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Search : Screen("search")
    object Playlists : Screen("playlists")
    object Favorites : Screen("favorites")
    object NewPlaylist : Screen("new_playlist")
    object Settings : Screen("settings")
    data class TrackDetail(val id: Long) : Screen("track_detail/{$id}")
}