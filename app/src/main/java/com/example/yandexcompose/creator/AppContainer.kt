package com.example.yandexcompose.creator

import android.content.Context
import com.example.yandexcompose.data.AppDatabase
import com.example.yandexcompose.data.repository.TracksRepositoryImpl
import com.example.yandexcompose.data.repository.PlaylistsRepositoryImpl
import com.example.yandexcompose.data.repository.SearchHistoryRepositoryImpl
import com.example.yandexcompose.uiModel.search.SearchHistoryPreferences

class AppContainer(private val context: Context) {
    private val database = AppDatabase.getDatabase(context)
    private val searchHistoryPreferences = SearchHistoryPreferences(context)

    val tracksRepository = TracksRepositoryImpl(database)
    val playlistsRepository = PlaylistsRepositoryImpl(database)
    val searchHistoryRepository = SearchHistoryRepositoryImpl(searchHistoryPreferences)
}