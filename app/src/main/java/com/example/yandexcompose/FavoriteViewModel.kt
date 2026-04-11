package com.example.yandexcompose

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandexcompose.creator.AppContainer
import com.example.yandexcompose.domain.Track
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class FavoritesViewModel : ViewModel() {
    private val repository = AppContainer.tracksRepository

    val favoriteTracks: StateFlow<List<Track>> = repository.getFavoriteTracks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}