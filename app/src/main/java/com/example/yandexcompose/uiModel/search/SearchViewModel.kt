package com.example.yandexcompose.uiModel.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandexcompose.creator.AppContainer
import com.example.yandexcompose.domain.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {
    private val repository = AppContainer().tracksRepository

    private val _searchResults = MutableStateFlow<List<Track>>(emptyList())
    val searchResults: StateFlow<List<Track>> = _searchResults

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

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
        }
    }
}