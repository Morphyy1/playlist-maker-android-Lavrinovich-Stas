package com.example.yandexcompose.domain

data class Track(
    val id: Long = System.currentTimeMillis(),
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    var favorite: Boolean = false,
    var playlistId: Long = 0L
)