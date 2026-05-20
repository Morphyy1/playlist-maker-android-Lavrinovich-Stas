package com.example.yandexcompose.data.repository

import com.example.yandexcompose.Entities.TrackEntity
import com.example.yandexcompose.data.AppDatabase
import com.example.yandexcompose.domain.Track
import com.example.yandexcompose.domain.TracksRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TracksRepositoryImpl(
    private val database: AppDatabase
) : TracksRepository {
    private val trackDao = database.trackDao()

    override suspend fun searchTracks(expression: String): List<Track> {
        return trackDao.searchTracks(expression).map { entity ->
            Track(
                id = entity.id,
                trackName = entity.trackName,
                artistName = entity.artistName,
                trackTime = entity.trackTime,
                favorite = entity.favorite,
                playlistId = entity.playlistId
            )
        }
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return trackDao.getFavoriteTracks().map { entities ->
            entities.map { entity ->
                Track(
                    id = entity.id,
                    trackName = entity.trackName,
                    artistName = entity.artistName,
                    trackTime = entity.trackTime,
                    favorite = entity.favorite,
                    playlistId = entity.playlistId
                )
            }
        }
    }

    override suspend fun addToPlaylist(track: Track, playlistId: Long) {
        trackDao.insertTrack(
            TrackEntity(
                id = track.id,
                trackName = track.trackName,
                artistName = track.artistName,
                trackTime = track.trackTime,
                favorite = track.favorite,
                playlistId = playlistId
            )
        )
    }

    override suspend fun toggleFavorite(track: Track, isFavorite: Boolean) {
        trackDao.updateTrack(
            TrackEntity(
                id = track.id,
                trackName = track.trackName,
                artistName = track.artistName,
                trackTime = track.trackTime,
                favorite = isFavorite,
                playlistId = track.playlistId
            )
        )
    }
}