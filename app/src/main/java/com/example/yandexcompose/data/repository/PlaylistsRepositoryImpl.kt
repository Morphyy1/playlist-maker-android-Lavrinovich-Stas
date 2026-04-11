package com.example.yandexcompose.data.repository

import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.domain.PlaylistsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow


class PlaylistsRepositoryImpl : PlaylistsRepository {
    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return flow { emit(DatabaseMock.getAllPlaylists()) }
    }

    override suspend fun addNewPlaylist(name: String, description: String) {
        DatabaseMock.addNewPlaylist(name, description)
    }

    override fun getPlaylist(playlistId: Long): Flow<com.example.yandexcompose.domain.Playlist?> {
        return flow {
            emit(DatabaseMock.getAllPlaylists().find { it.id == playlistId })
        }
    }

    override suspend fun deletePlaylistById(id: Long) {
        // Реализуйте при необходимости
    }
}