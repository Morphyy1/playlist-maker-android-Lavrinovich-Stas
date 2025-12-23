@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.yandexcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.PlaylistPlay
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PlaylistHost()
        }
    }
}

@Composable
fun PlaylistMakerApp(
    onSearchClick: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    val context = LocalContext.current

    // Основной фон — белый
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column {
            // Шапка (App Bar) — синяя
            TopAppBar(
                title = { Text("Playlist maker", color = Color.White) },
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = Color(0xFF3772E7), // Синий цвет как на скриншоте
                    titleContentColor = Color.White
                )
            )

            // Список элементов
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MenuItem(
                    icon = Icons.Default.Search,
                    title = "Поиск",
                    onClick = onSearchClick
                )
                MenuItem(
                    icon = Icons.Default.PlaylistPlay,
                    title = "Плейлисты",
                    onClick = { }
                )
                MenuItem(
                    icon = Icons.Default.Favorite,
                    title = "Избранное",
                    onClick = { }
                )
                MenuItem(
                    icon = Icons.Default.Settings,
                    title = "Настройки",
                    onClick = onSettingsClick
                )
            }
        }
    }
}
