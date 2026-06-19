package com.iboy.musicappv1

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar

@Composable
fun HomeScreen(onSongClick: (MusicItem) -> Unit) {
    val scrollState = rememberScrollState()
    val greeting = getGreeting()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(bottom = 80.dp)
    ) {
        // Greeting
        Text(
            text = "$greeting, ${getUserName()}",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp)
        )

        // Recently Played
        SectionTitle("Recently Played")
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(recentlyPlayed) { item ->
                SmallMusicCard(item = item, onClick = { onSongClick(item) })
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle("Popular Playlists")
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(popularPlaylists) { item ->
                BigMusicCard(item)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle("Made For You")
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(madeForYou) { item ->
                BigMusicCard(item)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
    )
}

// Small Card - Clickable
@Composable
fun SmallMusicCard(item: MusicItem, onClick: (() -> Unit)? = null) {
    Column(
        modifier = Modifier
            .width(140.dp)
            .clickable(enabled = onClick != null) { onClick?.invoke() }
    ) {
        Card(
            modifier = Modifier.size(140.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = item.title, maxLines = 1, fontWeight = FontWeight.Medium)
        Text(text = item.artist, fontSize = 12.sp, color = Color.Gray, maxLines = 1)
    }
}

@Composable
fun BigMusicCard(item: MusicItem) {
    Column(modifier = Modifier.width(160.dp)) {
        Card(
            modifier = Modifier.size(160.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = item.title, fontWeight = FontWeight.Medium)
        Text(text = item.artist, fontSize = 13.sp, color = Color.Gray)
    }
}

// Dummy Data for Home
val recentlyPlayed = listOf(
    MusicItem("Blinding Lights", "The Weeknd"),
    MusicItem("Levitating", "Dua Lipa"),
    MusicItem("Save Your Tears", "The Weeknd"),
    MusicItem("Peaches", "Justin Bieber")
)

val popularPlaylists = listOf(
    MusicItem("Today's Top Hits", "Playlist"),
    MusicItem("RapCaviar", "GrooveZA"),
    MusicItem("All Out 2010s", "GrooveZA")
)

val madeForYou = listOf(
    MusicItem("Daily Mix 1", "Made for you"),
    MusicItem("Release Radar", "New music"),
    MusicItem("Chill Hits", "Relax")
)

fun getGreeting(): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 5..11 -> "Good morning"
        in 12..16 -> "Good afternoon"
        else -> "Good evening"
    }
}

fun getUserName(): String = "Iboy"