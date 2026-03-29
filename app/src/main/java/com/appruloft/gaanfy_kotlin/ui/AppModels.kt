package com.appruloft.gaanfy_kotlin.ui

import androidx.compose.ui.graphics.Color

enum class PlaybackSource(val label: String) {
    ONLINE("Online"),
    OFFLINE("Offline")
}

enum class HomeTab(val label: String) {
    DISCOVER("Discover"),
    OFFLINE("Offline"),
    PROFILE("Profile")
}

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val durationSeconds: Int,
    val sourceLabel: String,
    val artworkColors: List<Color>,
    val genre: String,
    val isOffline: Boolean = false
) {
    val subtitle: String
        get() = "$artist • $album"
}

data class MusicSection(
    val title: String,
    val caption: String,
    val songs: List<Song>
)

data class OfflineCollection(
    val title: String,
    val subtitle: String,
    val songs: List<Song>,
    val isAlbumGroup: Boolean
)

data class UserProfile(
    val name: String,
    val email: String,
    val isGuest: Boolean
)
