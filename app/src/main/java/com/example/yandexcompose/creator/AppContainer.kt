package com.example.yandexcompose.creator

import com.example.yandexcompose.data.repository.RetrofitNetworkClient
import com.example.yandexcompose.data.repository.TracksRepositoryImpl

class AppContainer {
    private val storage = Storage()
    private val networkClient = RetrofitNetworkClient(storage)
    val tracksRepository = TracksRepositoryImpl(networkClient)
}