package com.example.yandexcompose.domain

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
}