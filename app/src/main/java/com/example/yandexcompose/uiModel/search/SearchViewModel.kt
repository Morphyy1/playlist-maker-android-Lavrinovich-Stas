package com.example.yandexcompose.uiModel.search

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandexcompose.creator.AppContainer
import com.example.yandexcompose.domain.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SearchViewModel(application: Application) : AndroidViewModel(application) {
    private val appContainer = AppContainer(application.applicationContext)
    private val repository = appContainer.tracksRepository
    private val searchHistoryRepository = appContainer.searchHistoryRepository

    private val _searchResults = MutableStateFlow<List<Track>>(emptyList())
    val searchResults: StateFlow<List<Track>> = _searchResults

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _favoriteTracks = MutableStateFlow<List<Track>>(emptyList())
    val favoriteTracks: StateFlow<List<Track>> = _favoriteTracks


    private val _searchHistory = MutableStateFlow<List<String>>(emptyList())
    val searchHistory: StateFlow<List<String>> = _searchHistory

    init {
        loadFavoriteTracks()
        loadSearchHistory()
    }

    fun search(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            val results = repository.searchTracks(query)
            _searchResults.value = results
            _isLoading.value = false

            addToHistory(query)
        }
    }

    fun addToHistory(query: String) {
        if (query.isNotBlank()) {
            searchHistoryRepository.addToHistory(query)
            loadSearchHistory()
        }
    }

    private fun loadSearchHistory() {
        viewModelScope.launch {
            try {
                val history = searchHistoryRepository.getHistory()
                _searchHistory.value = history
            } catch (e: Exception) {
                _searchHistory.value = emptyList()
            }
        }
    }

    fun clearSearchHistory() {
        viewModelScope.launch {
            searchHistoryRepository.clearHistory()
            loadSearchHistory()
        }
    }

    fun refreshFavorites() {
        loadFavoriteTracks()
    }

    private fun loadFavoriteTracks() {
        viewModelScope.launch {
            repository.getFavoriteTracks().collect { favorites ->
                _favoriteTracks.value = favorites
            }
        }
    }

    fun toggleFavorite(track: Track, isFavorite: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.toggleFavorite(track, isFavorite)
        }
    }
}