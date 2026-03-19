package com.example.yandexcompose.domain

data class Playlist(
    val id: Long = System.currentTimeMillis(),
    val name: String,
    val description: String,
    val tracks: List<Track> = emptyList()
)