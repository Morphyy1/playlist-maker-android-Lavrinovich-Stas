package com.example.yandexcompose.domain
import com.example.yandexcompose.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}