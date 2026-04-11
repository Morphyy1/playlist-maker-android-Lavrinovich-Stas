package com.example.yandexcompose.uiModel.playlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandexcompose.creator.AppContainer
import com.example.yandexcompose.data.repository.PlaylistsRepositoryImpl
import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.domain.PlaylistsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PlaylistsViewModel : ViewModel() {
    private val repository = AppContainer.playlistsRepository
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
            // Принудительно перезагружаем список
            loadPlaylists()
        }
    }
}