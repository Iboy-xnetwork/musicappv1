package com.iboy.musicappv1

import com.iboy.musicappv1.R
import androidx.compose.ui.res.painterResource

data class MusicItem(
    val title: String,
    val artist: String,
    val imageRes: Int = R.drawable.ic_launcher_foreground
)

// Shared dummy songs (you can use in both Home and Search)
val dummySongs = listOf(
    MusicItem("Water", "Tyla"),
    MusicItem("Push Ups", "Drake"),
    MusicItem("Good Days", "SZA"),
    MusicItem("Tshwala Bam", "Tyla & TitoM"),
    MusicItem("Not Like Us", "Kendrick Lamar"),
    MusicItem("Afrobeat Mix", "Burna Boy"),
    MusicItem("Kill Bill", "SZA"),
    MusicItem("Snooze", "SZA"),
    MusicItem("Blinding Lights", "The Weeknd")
)