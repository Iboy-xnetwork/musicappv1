package com.iboy.musicappv1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.iboy.musicappv1.ui.theme.Musicappv1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Musicappv1Theme {
                GrooveZAApp()
            }
        }
    }
}

@Composable
fun GrooveZAApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var currentSong by remember { mutableStateOf<MusicItem?>(null) }
    var isPlaying by remember { mutableStateOf(false) }
    var showFullPlayer by remember { mutableStateOf(false) }

    if (showFullPlayer && currentSong != null) {
        PlayerScreen(
            song = currentSong!!,
            onBackClick = { showFullPlayer = false }
        )
    } else {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                Column {
                    // Mini Player
                    MiniPlayer(
                        currentSong = currentSong,
                        isPlaying = isPlaying,
                        onClick = { showFullPlayer = true },
                        onPlayPause = { isPlaying = !isPlaying }
                    )

                    // Bottom Navigation
                    NavigationBar(containerColor = Color(0xFF0A0A0A)) {
                        val tabs = listOf(
                            TabItem("Home", Icons.Filled.Home),
                            TabItem("Search", Icons.Filled.Search),
                            TabItem("Library", Icons.Filled.List),
                            TabItem("Favorites", Icons.Filled.Favorite)
                        )

                        tabs.forEachIndexed { index, tab ->
                            NavigationBarItem(
                                icon = { Icon(tab.icon, contentDescription = tab.title) },
                                label = { Text(tab.title) },
                                selected = selectedTab == index,
                                onClick = { selectedTab = index }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {
                when (selectedTab) {
                    0 -> HomeScreen(onSongClick = { song ->
                        currentSong = song
                        isPlaying = true
                        showFullPlayer = false
                    })
                    1 -> SearchScreen(onSongClick = { song ->
                        currentSong = song
                        isPlaying = true
                        showFullPlayer = false
                    })
                    2 -> LibraryScreen()
                    3 -> FavoritesScreen()
                }
            }
        }
    }
}

data class TabItem(val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)