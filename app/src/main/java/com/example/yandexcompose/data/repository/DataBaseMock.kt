package com.example.yandexcompose.data.repository

import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.domain.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map


object DatabaseMock {
    private val playlists = mutableListOf<Playlist>()
    private val tracks = mutableListOf<Track>()

    init {
        tracks.addAll(listOf(
            Track(trackName = "Владивосток 2000", artistName = "Мумий Троль", trackTime = "2:38"),
            Track(trackName = "Группа крови", artistName = "Кино", trackTime = "4:43"),
            Track(trackName = "Не смотри назад", artistName = "Ария", trackTime = "5:12"),
            Track(trackName = "Звезда по имени Солнце", artistName = "Кино", trackTime = "3:45"),
            Track(trackName = "Лондон", artistName = "Аквариум", trackTime = "4:32"),
            Track(trackName = "На заре", artistName = "Альянс", trackTime = "3:50"),
            Track(trackName = "Перемен", artistName = "Кино", trackTime = "4:56"),
            Track(trackName = "Розовый фламинго", artistName = "Сплин", trackTime = "3:15"),
            Track(trackName = "Танцевать", artistName = "Мельница", trackTime = "3:42"),
            Track(trackName = "Чёрный бумер", artistName = "Серега", trackTime = "4:01")
        ))
    }

    fun getAllPlaylists(): List<Playlist> {
        return playlists.map { playlist ->
            playlist.copy(tracks = tracks.filter { it.playlistId == playlist.id })
        }
    }

    fun addNewPlaylist(name: String, description: String) {
        val newPlaylist = Playlist(
            id = System.currentTimeMillis(),
            name = name,
            description = description,
            tracks = emptyList()
        )
        playlists.add(newPlaylist)
    }

    fun getFavoriteTracks(): List<Track> {
        return tracks.filter { it.favorite }
    }

    fun searchTracks(expression: String): List<Track> {
        return tracks.filter { it.trackName.contains(expression, ignoreCase = true) }
    }

    fun addTrackToPlaylist(track: Track, playlistId: Long) {
        val existingTrack = tracks.find { it.id == track.id }
        if (existingTrack != null) {
            tracks.remove(existingTrack)
            tracks.add(existingTrack.copy(playlistId = playlistId))
        } else {
            tracks.add(track.copy(playlistId = playlistId))
        }
    }

    fun toggleFavorite(track: Track, isFavorite: Boolean) {
        val existingTrack = tracks.find { it.id == track.id }
        if (existingTrack != null) {
            tracks.remove(existingTrack)
            tracks.add(existingTrack.copy(favorite = isFavorite))
        }
    }
}