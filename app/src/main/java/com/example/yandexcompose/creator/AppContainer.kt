package com.example.yandexcompose.creator

import com.example.yandexcompose.data.repository.RetrofitNetworkClient
import com.example.yandexcompose.data.repository.TracksRepositoryImpl
import com.example.yandexcompose.data.repository.DatabaseMock
import com.example.yandexcompose.data.repository.PlaylistsRepositoryImpl

class AppContainer {
    private val database = DatabaseMock()
    val tracksRepository = TracksRepositoryImpl(database)
    val playlistsRepository = PlaylistsRepositoryImpl(database)
}