package com.example.yandex.domain.repository
import com.example.yandex.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}