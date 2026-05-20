package com.example.yandexcompose.data

import android.content.Context
import androidx.room3.*
import androidx.room3.RoomDatabase
import com.example.yandexcompose.Entities.PlaylistEntity
import com.example.yandexcompose.Entities.TrackEntity
import com.example.yandexcompose.RoomDAO.*

@Database(
    entities = [PlaylistEntity::class, TrackEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun playlistDao(): PlaylistDao
    abstract fun trackDao(): TrackDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "playlist_maker_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}