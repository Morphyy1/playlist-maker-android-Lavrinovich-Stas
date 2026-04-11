package com.example.yandexcompose.domain

data class Playlist(
    val id: Long,
    val name: String,
    val description: String,
    val tracks: List<Track>
)