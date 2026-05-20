package com.example.yandexcompose.uiModel.playlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandexcompose.creator.AppContainer
import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.domain.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlaylistsViewModel(application: Application) : AndroidViewModel(application) {
    private val appContainer = AppContainer(application.applicationContext)
    private val repository = appContainer.playlistsRepository
    private val tracksRepository = appContainer.tracksRepository
    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    val playlists: StateFlow<List<Playlist>> = _playlists

    init {
        loadPlaylists()
    }

    fun loadPlaylists() {
        viewModelScope.launch {
            repository.getAllPlaylists().collect { list ->
                _playlists.value = list
            }
        }
    }

    fun getPlaylistById(playlistId: Long): Playlist? {
        return playlists.value.find { it.id == playlistId }
    }

    fun createNewPlayList(name: String, description: String) {
        viewModelScope.launch {
            repository.addNewPlaylist(name, description)
            loadPlaylists()
        }
    }

    fun addTrackToPlaylist(track: Track, playlistId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.addToPlaylist(track, playlistId)
            // Обновляем список плейлистов, чтобы отобразить изменения
            loadPlaylists()
        }
    }
}