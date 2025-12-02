package com.example.yandex

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yandex.creator.Creator
import com.example.yandex.domain.model.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class SearchState {
    object Idle : SearchState()
    object Loading : SearchState()
    data class Success(val tracks: List<Track>) : SearchState()
    data class Error(val message: String) : SearchState()
}

class SearchViewModel : ViewModel() {
    private val _searchState = MutableStateFlow<SearchState>(SearchState.Idle)
    val searchState: StateFlow<SearchState> = _searchState

    private val repository = Creator.getTracksRepository()

    fun searchTracks(query: String) {
        if (query.isBlank()) {
            _searchState.value = SearchState.Idle
            return
        }

        viewModelScope.launch {
            _searchState.value = SearchState.Loading
            try {
                val tracks = repository.searchTracks(query)
                _searchState.value = if (tracks.isEmpty()) {
                    SearchState.Success(emptyList())
                } else {
                    SearchState.Success(tracks)
                }
            } catch (e: Exception) {
                _searchState.value = SearchState.Error(e.message ?: "Ошибка поиска")
            }
    }
    }
}