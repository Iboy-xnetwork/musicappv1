package com.iboy.musicappv1

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FavoritesScreen(onSongClick: (MusicItem) -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = "Favorites",
                tint = Color(0xFF1DB954), // Green like Spotify
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Favorites",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Divider(color = Color(0xFF333333), thickness = 1.dp)

        if (favoriteSongs.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("No favorites yet", color = Color.Gray, style = MaterialTheme.typography.titleMedium)
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(favoriteSongs) { song ->
                    FavoriteSongItem(song = song, onClick = { onSongClick(song) })
                }
            }
        }
    }
}

@Composable
fun FavoriteSongItem(song: MusicItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Album Art
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(id = song.imageRes),
            contentDescription = null,
            modifier = Modifier.size(64.dp)
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = song.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = song.artist,
                color = Color.Gray,
                fontSize = 14.sp
            )
        }

        // Heart Icon
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Liked",
            tint = Color(0xFF1DB954),
            modifier = Modifier.size(24.dp)
        )
    }
}

// Dummy Favorites
val favoriteSongs = listOf(
    MusicItem("Water", "Tyla"),
    MusicItem("Good Days", "SZA"),
    MusicItem("Tshwala Bam", "Tyla & TitoM"),
    MusicItem("Blinding Lights", "The Weeknd"),
    MusicItem("Not Like Us", "Kendrick Lamar"),
    MusicItem("Kill Bill", "SZA")
)