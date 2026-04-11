package com.example.yandexcompose.data.repository

import com.example.yandexcompose.creator.Storage
import com.example.yandexcompose.data.dto.TracksSearchRequest
import com.example.yandexcompose.data.dto.TracksSearchResponse
import com.example.yandexcompose.domain.NetworkClient

class RetrofitNetworkClient(private val storage: Storage) : NetworkClient {
    override fun doRequest(dto: Any): com.example.yandexcompose.data.dto.BaseResponse {
        val request = dto as TracksSearchRequest
        val searchList = storage.search(request.expression)
        return TracksSearchResponse(searchList).apply { resultCode = 200 }
    }
}