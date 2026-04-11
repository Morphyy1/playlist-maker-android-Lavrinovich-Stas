package com.example.yandexcompose.data.repository

import com.example.yandexcompose.domain.Track
import com.example.yandexcompose.domain.TracksRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class TracksRepositoryImpl(private val database: DatabaseMock) : TracksRepository {
    override suspend fun searchTracks(expression: String): List<Track> {
        return database.searchTracks(expression)
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return flow { emit(database.getFavoriteTracks()) }
    }

    override suspend fun addToPlaylist(track: Track, playlistId: Long) {
        database.addTrackToPlaylist(track, playlistId)
    }

    override suspend fun toggleFavorite(track: Track, isFavorite: Boolean) {
        database.toggleFavorite(track, isFavorite)
    }
}