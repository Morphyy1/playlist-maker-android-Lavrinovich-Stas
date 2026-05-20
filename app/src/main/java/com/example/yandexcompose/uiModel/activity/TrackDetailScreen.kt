package com.example.yandexcompose.uiModel.activity

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.yandexcompose.domain.Track
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.yandexcompose.domain.Playlist
import com.example.yandexcompose.uiModel.playlist.PlaylistsViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackDetailScreen(
    track: Track,
    onBackClick: () -> Unit,
    onToggleFavorite: (Track, Boolean) -> Unit,
    onAddToPlaylist: (Track) -> Unit,
    viewModel: PlaylistsViewModel = viewModel()
) {
    var isFavorite by remember { mutableStateOf(track.favorite) }
    var showPlaylistSheet by remember { mutableStateOf(false) }

    val playlists by viewModel.playlists.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(track.trackName) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(track.artistName, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(24.dp))
            Text("Время: ${track.trackTime}", color = Color.Gray)

            Spacer(Modifier.height(32.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Outlined.Favorite,
                    contentDescription = "Избранное",
                    tint = if (isFavorite) Color.Red else Color.Gray,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.width(16.dp))
                Text("Добавить в избранное", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.weight(1f))
                Switch(
                    checked = isFavorite,
                    onCheckedChange = {
                        isFavorite = it
                        onToggleFavorite(track, it)
                    }
                )
            }

            Spacer(Modifier.height(16.dp))
            Divider()

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { showPlaylistSheet = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Добавить в плейлист")
            }
        }

        if (showPlaylistSheet) {
            ModalBottomSheet(onDismissRequest = { showPlaylistSheet = false }) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Выберите плейлист", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(16.dp))

                    LazyColumn {
                        items(playlists) { playlist ->
                            PlaylistItemInSheet(
                                playlist = playlist,
                                onClick = {
                                    viewModel.addTrackToPlaylist(track, playlist.id)
                                    showPlaylistSheet = false
                                }
                            )
                            Spacer(Modifier.height(8.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PlaylistItemInSheet(playlist: Playlist, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Filled.MusicNote,
            contentDescription = null,
            tint = Color.Gray
        )
        Spacer(Modifier.width(16.dp))
        Text(playlist.name, style = MaterialTheme.typography.bodyMedium)
    }
}
