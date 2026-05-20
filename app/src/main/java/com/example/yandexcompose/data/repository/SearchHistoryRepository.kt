package com.example.yandexcompose.data.repository

import com.example.yandexcompose.uiModel.search.SearchHistoryPreferences

interface SearchHistoryRepository {
    fun addToHistory(query: String)
    suspend fun getHistory(): List<String>
    suspend fun clearHistory()
}

class SearchHistoryRepositoryImpl(
    private val searchHistoryPreferences: SearchHistoryPreferences
) : SearchHistoryRepository {
    override fun addToHistory(query: String) {
        searchHistoryPreferences.addEntry(query)
    }

    override suspend fun getHistory(): List<String> {
        return searchHistoryPreferences.getEntries()
    }

    override suspend fun clearHistory() {
        searchHistoryPreferences.clearHistory()
    }
}