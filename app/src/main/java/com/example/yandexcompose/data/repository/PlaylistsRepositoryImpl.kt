package com.example.yandexcompose.data.repository

import com.example.yandexcompose.Entities.PlaylistEntity
import com.example.yandexcompose.data.AppDatabase
import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.domain.PlaylistsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


class PlaylistsRepositoryImpl(
    private val database: AppDatabase
) : PlaylistsRepository {
    private val dao = database.playlistDao()
    private val trackDao = database.trackDao()

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return dao.getAllPlaylists().map { playlistEntities ->
            playlistEntities.map { entity ->
                Playlist(
                    id = entity.id,
                    name = entity.name,
                    description = entity.description,
                    tracks = emptyList()
                )
            }
        }
    }

    override suspend fun addNewPlaylist(name: String, description: String) {
        dao.insertPlaylist(
            PlaylistEntity(
                name = name,
                description = description
            )
        )
    }

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> {
        return dao.getPlaylistById(playlistId).map { entity ->
            entity?.let {
                Playlist(
                    id = it.id,
                    name = it.name,
                    description = it.description,
                    tracks = emptyList()
                )
            }
        }
    }

    override suspend fun deletePlaylistById(id: Long) {
        val playlist = dao.getPlaylistById(id).first()
        playlist?.let { dao.deletePlaylist(it) }
    }
}