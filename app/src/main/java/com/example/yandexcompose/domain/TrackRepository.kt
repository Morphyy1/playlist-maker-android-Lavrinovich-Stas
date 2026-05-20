package com.example.yandexcompose.domain

import kotlinx.coroutines.flow.Flow


interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
    fun getFavoriteTracks(): Flow<List<Track>>
    suspend fun addToPlaylist(track: Track, playlistId: Long)
    suspend fun toggleFavorite(track: Track, isFavorite: Boolean)
}