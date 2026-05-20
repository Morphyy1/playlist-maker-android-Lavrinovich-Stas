package com.example.yandexcompose.uiModel.favorite

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandexcompose.creator.AppContainer
import com.example.yandexcompose.domain.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val appContainer = AppContainer(application.applicationContext)
    private val repository = appContainer.tracksRepository

    private val _favoriteTracks = MutableStateFlow<List<Track>>(emptyList())
    val favoriteTracks: StateFlow<List<Track>> = _favoriteTracks

    init {
        loadFavoriteTracks()
    }

    private fun loadFavoriteTracks() {
        viewModelScope.launch {
            repository.getFavoriteTracks().collect { favorites ->
                _favoriteTracks.value = favorites
            }
        }
    }

    fun refreshFavorites() {
        loadFavoriteTracks()
    }
}