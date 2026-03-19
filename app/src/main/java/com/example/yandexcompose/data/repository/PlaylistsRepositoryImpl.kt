package com.example.yandexcompose.data.repository

import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.domain.PlaylistsRepository
import kotlinx.coroutines.flow.Flow


class PlaylistsRepositoryImpl(private val database: DatabaseMock) : PlaylistsRepository {
    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return database.getAllPlaylists()
    }

    override suspend fun createPlaylist(name: String, description: String) {
        database.addPlaylist(name, description)
    }
}