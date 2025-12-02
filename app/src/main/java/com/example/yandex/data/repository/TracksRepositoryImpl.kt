package com.example.yandex.data.repository

import com.example.yandex.data.dto.TracksSearchRequest
import com.example.yandex.data.dto.TracksSearchResponse
import com.example.yandex.domain.model.Track
import com.example.yandex.domain.repository.NetworkClient
import com.example.yandex.domain.repository.TracksRepository
import kotlinx.coroutines.delay

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        delay(1000) // эмуляция сети
        return if (response.resultCode == 200) {
            (response as TracksSearchResponse).results.map { dto ->
                val seconds = dto.trackTimeMillis / 1000
                val minutes = seconds / 60
                val time = "%02d:%02d".format(minutes, seconds - minutes * 60)
                Track(dto.trackName, dto.artistName, time)
            }
        } else {
            emptyList()
        }
    }
}