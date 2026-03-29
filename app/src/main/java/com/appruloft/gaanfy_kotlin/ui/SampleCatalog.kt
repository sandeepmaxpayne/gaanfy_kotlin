package com.appruloft.gaanfy_kotlin.ui

import androidx.compose.ui.graphics.Color

object SampleCatalog {
    private fun song(
        id: String,
        title: String,
        artist: String,
        album: String,
        durationSeconds: Int,
        sourceLabel: String,
        genre: String,
        colors: List<Color>,
        isOffline: Boolean = false
    ) = Song(
        id = id,
        title = title,
        artist = artist,
        album = album,
        durationSeconds = durationSeconds,
        sourceLabel = sourceLabel,
        genre = genre,
        artworkColors = colors,
        isOffline = isOffline
    )

    val discoverSections = listOf(
        MusicSection(
            title = "Late Night Glow",
            caption = "Bright ambient picks with the same futuristic library mood as the Flutter version.",
            songs = listOf(
                song("s1", "Neon Rain", "Mira Vale", "Skyline Echo", 214, "StreamFlow", "Ambient Pop", listOf(Color(0xFFFFB86B), Color(0xFFFF7A59), Color(0xFFFFE0B2))),
                song("s2", "Glass Room", "Theo North", "Refractions", 198, "Pulse Radio", "Chillwave", listOf(Color(0xFF6EE7F9), Color(0xFF2563EB), Color(0xFFBDEAFE))),
                song("s3", "Signal Hearts", "Ari Sol", "Blue Frequency", 242, "CloudMix", "Synth Soul", listOf(Color(0xFFFF9ECF), Color(0xFFFB7185), Color(0xFFFDE2E4)))
            )
        ),
        MusicSection(
            title = "Focus Capsules",
            caption = "Instrumentals and slow-motion textures for long listening sessions.",
            songs = listOf(
                song("s4", "Drift Theory", "Kian Morrow", "Vectors", 264, "Aurora Beats", "Instrumental", listOf(Color(0xFF93C5FD), Color(0xFF4F46E5), Color(0xFFC7D2FE))),
                song("s5", "Soft Voltage", "Nina Ray", "Midnight Circuit", 228, "Beat Archive", "Downtempo", listOf(Color(0xFFA7F3D0), Color(0xFF10B981), Color(0xFFD1FAE5))),
                song("s6", "Static Bloom", "Rhea June", "Polaroid Pulse", 236, "Vista FM", "Dream Pop", listOf(Color(0xFFF9A8D4), Color(0xFFDB2777), Color(0xFFFCE7F3)))
            )
        ),
        MusicSection(
            title = "Weekend Motion",
            caption = "Bigger hooks, colorful artwork cards, and quick jump-back playback.",
            songs = listOf(
                song("s7", "Faster Than Light", "Koda Lane", "Drive Mode", 206, "Top Charts", "Electro Pop", listOf(Color(0xFFFDE68A), Color(0xFFF59E0B), Color(0xFFFEF3C7))),
                song("s8", "Runway Heat", "Lex Harper", "Glow State", 192, "Hit List", "Dance", listOf(Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFFEE2E2))),
                song("s9", "Cinema Blue", "Maya Voss", "Afterimage", 251, "Prime Audio", "Indie", listOf(Color(0xFFBFDBFE), Color(0xFF0EA5E9), Color(0xFFE0F2FE)))
            )
        )
    )

    private val offlineSongs = listOf(
        song("o1", "Local Horizon", "Device Files", "Downloaded Mix", 205, "Stored on device", "MP3", listOf(Color(0xFF34D399), Color(0xFF0F766E), Color(0xFFA7F3D0)), true),
        song("o2", "Pocket Echo", "Device Files", "Downloaded Mix", 188, "Stored on device", "MP3", listOf(Color(0xFF60A5FA), Color(0xFF1D4ED8), Color(0xFFDBEAFE)), true),
        song("o3", "Offline Bloom", "Studio Cache", "Evening Files", 232, "Stored on device", "AAC", listOf(Color(0xFFF9A8D4), Color(0xFFBE185D), Color(0xFFFCE7F3)), true),
        song("o4", "Archive Lights", "Studio Cache", "Evening Files", 215, "Stored on device", "AAC", listOf(Color(0xFFFCD34D), Color(0xFFD97706), Color(0xFFFFF7ED)), true)
    )

    val offlineCollections = listOf(
        OfflineCollection(
            title = "Downloaded Mix",
            subtitle = "2 tracks • Synced to device",
            songs = offlineSongs.take(2),
            isAlbumGroup = true
        ),
        OfflineCollection(
            title = "Evening Files",
            subtitle = "2 tracks • Cached library",
            songs = offlineSongs.drop(2),
            isAlbumGroup = false
        )
    )
}
