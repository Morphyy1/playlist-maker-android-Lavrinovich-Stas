package com.example.yandexcompose.Entities

import androidx.room3.*

@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey
    val id: Long,
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    val favorite: Boolean = false,
    val playlistId: Long = 0L
)