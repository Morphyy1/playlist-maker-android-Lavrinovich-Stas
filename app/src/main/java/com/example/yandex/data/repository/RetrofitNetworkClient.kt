package com.example.yandex.data.repository

import com.example.yandex.creator.Storage
import com.example.yandex.data.dto.TracksSearchRequest
import com.example.yandex.data.dto.TracksSearchResponse
import com.example.yandex.domain.repository.NetworkClient

class RetrofitNetworkClient(private val storage: Storage) : NetworkClient {
    override fun doRequest(dto: Any): TracksSearchResponse {
        val request = dto as TracksSearchRequest
        val searchList = storage.search(request.expression)
        return TracksSearchResponse(searchList).apply { resultCode = 200 }
    }
}