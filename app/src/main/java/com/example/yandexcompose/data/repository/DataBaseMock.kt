package com.example.yandexcompose.data.repository

import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.domain.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object DatabaseMock {
    private val playlists = mutableListOf<Playlist>()
    private val tracks = mutableListOf<Track>()

    private val _playlistsState = MutableStateFlow<List<Playlist>>(emptyList())
    val playlistsState: StateFlow<List<Playlist>> = _playlistsState.asStateFlow()

    init {
        tracks.addAll(listOf(
            Track(id = 1L, trackName = "Владивосток 2000", artistName = "Мумий Троль", trackTime = "2:38"),
            Track(id = 2L, trackName = "Группа крови", artistName = "Кино", trackTime = "4:43"),
            Track(id = 3L, trackName = "Не смотри назад", artistName = "Ария", trackTime = "5:12"),
            Track(id = 4L, trackName = "Звезда по имени Солнце", artistName = "Кино", trackTime = "3:45"),
            Track(id = 5L, trackName = "Лондон", artistName = "Аквариум", trackTime = "4:32"),
            Track(id = 6L, trackName = "На заре", artistName = "Альянс", trackTime = "3:50"),
            Track(id = 7L, trackName = "Перемен", artistName = "Кино", trackTime = "4:56"),
            Track(id = 8L, trackName = "Розовый фламинго", artistName = "Сплин", trackTime = "3:15"),
            Track(id = 9L, trackName = "Танцевать", artistName = "Мельница", trackTime = "3:42"),
            Track(id = 10L, trackName = "Чёрный бумер", artistName = "Серега", trackTime = "4:01")
        ))

        _playlistsState.value = emptyList()
    }

    fun getAllPlaylists(): List<Playlist> {
        return playlists.map { playlist ->
            playlist.copy(tracks = tracks.filter { it.playlistId == playlist.id })
        }
    }

    fun getPlaylistsFlow(): StateFlow<List<Playlist>> {
        return playlistsState
    }

    fun addNewPlaylist(name: String, description: String) {
        val newPlaylist = Playlist(
            id = System.currentTimeMillis(),
            name = name,
            description = description,
            tracks = emptyList()
        )
        playlists.add(newPlaylist)
        _playlistsState.value = getAllPlaylists()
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

        _playlistsState.value = getAllPlaylists()
    }

    fun toggleFavorite(track: Track, isFavorite: Boolean) {
        val existingTrack = tracks.find { it.id == track.id }
        if (existingTrack != null) {
            tracks.remove(existingTrack)
            tracks.add(existingTrack.copy(favorite = isFavorite))
        }
    }
}