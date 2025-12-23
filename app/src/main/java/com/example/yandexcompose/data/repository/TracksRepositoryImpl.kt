package com.example.yandexcompose.data.repository

import com.example.yandexcompose.domain.Track
import com.example.yandexcompose.domain.TracksRepository
import com.example.yandexcompose.domain.NetworkClient
import kotlinx.coroutines.delay

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(
            com.example.yandexcompose.data.dto.TracksSearchRequest(expression)
        )
        delay(1000) // эмуляция задержки

        if (response.resultCode == 200) {
            val tracks = (response as com.example.yandexcompose.data.dto.TracksSearchResponse).results
            return tracks.map { dto ->
                val totalSeconds = dto.trackTimeMillis / 1000
                val minutes = totalSeconds / 60
                val seconds = totalSeconds % 60
                val trackTime = "%02d:%02d".format(minutes, seconds)
                Track(dto.trackName, dto.artistName, trackTime)
            }
        }
        return emptyList()
    }
}