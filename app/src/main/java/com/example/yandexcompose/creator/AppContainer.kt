package com.example.yandexcompose.creator

import com.example.yandexcompose.data.repository.RetrofitNetworkClient
import com.example.yandexcompose.data.repository.TracksRepositoryImpl
import com.example.yandexcompose.data.repository.DatabaseMock
import com.example.yandexcompose.data.repository.PlaylistsRepositoryImpl

object AppContainer {
    val tracksRepository = TracksRepositoryImpl(database = DatabaseMock)
    val playlistsRepository = PlaylistsRepositoryImpl()
}