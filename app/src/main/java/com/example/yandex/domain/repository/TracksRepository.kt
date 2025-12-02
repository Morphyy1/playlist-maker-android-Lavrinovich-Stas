package com.example.yandex.domain.repository

import com.example.yandex.domain.model.Track

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
}