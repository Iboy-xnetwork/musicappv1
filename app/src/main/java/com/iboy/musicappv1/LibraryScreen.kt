package com.iboy.musicappv1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LibraryScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Your Library",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(libraryItems) { item ->
                LibraryItemRow(item)
            }
        }
    }
}

@Composable
fun LibraryItemRow(item: LibraryItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(id = item.imageRes),
            contentDescription = null,
            modifier = Modifier.size(64.dp)
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(text = item.title, fontWeight = FontWeight.Medium)
            Text(text = item.subtitle, color = Color.Gray, fontSize = 14.sp)
        }
    }
}

data class LibraryItem(
    val title: String,
    val subtitle: String,
    val imageRes: Int = R.drawable.ic_launcher_foreground
)

val libraryItems = listOf(
    LibraryItem("Liked Songs", "250 songs"),
    LibraryItem("GrooveZA Mix", "Daily Mix"),
    LibraryItem("Afrobeats Hits", "Playlist • Burna Boy, Wizkid..."),
    LibraryItem("Amapiano 2026", "Playlist"),
    LibraryItem("Recently Played", "80 songs"),
    LibraryItem("Downloads", "Offline"),
)