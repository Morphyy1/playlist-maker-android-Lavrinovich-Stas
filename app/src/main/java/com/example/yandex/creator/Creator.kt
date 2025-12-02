package com.example.yandex.creator

import com.example.yandex.data.repository.RetrofitNetworkClient
import com.example.yandex.data.repository.TracksRepositoryImpl

object Creator {
    fun getTracksRepository(): TracksRepositoryImpl {
        val storage = Storage()
        val networkClient = RetrofitNetworkClient(storage)
        return TracksRepositoryImpl(networkClient)
    }
}