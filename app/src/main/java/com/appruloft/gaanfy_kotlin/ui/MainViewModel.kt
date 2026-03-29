package com.appruloft.gaanfy_kotlin.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    var darkMode by mutableStateOf(false)
        private set

    var isAuthenticated by mutableStateOf(false)
        private set

    var infoMessage by mutableStateOf("Explore the Kotlin version with local sample playback and native Android UI.")
        private set

    var selectedTab by mutableStateOf(HomeTab.DISCOVER)
        private set

    var query by mutableStateOf("")
        private set

    var userProfile by mutableStateOf(
        UserProfile(
            name = "Guest Listener",
            email = "guest@gaanfy.app",
            isGuest = true
        )
    )
        private set

    val discoverSections = SampleCatalog.discoverSections
    val offlineCollections = SampleCatalog.offlineCollections

    private val queueState = mutableStateListOf<Song>()
    val queue: List<Song> = queueState

    var currentIndex by mutableIntStateOf(0)
        private set

    var isPlaying by mutableStateOf(false)
        private set

    var playbackSource by mutableStateOf(PlaybackSource.ONLINE)
        private set

    var shuffleEnabled by mutableStateOf(false)
        private set

    var positionSeconds by mutableIntStateOf(0)
        private set

    private var progressJob: Job? = null

    val currentSong: Song?
        get() = queueState.getOrNull(currentIndex)

    val searchResults: List<Song>
        get() {
            if (query.isBlank()) return emptyList()
            return discoverSections
                .flatMap { it.songs }
                .filter {
                    val needle = query.trim().lowercase()
                    it.title.lowercase().contains(needle) ||
                        it.artist.lowercase().contains(needle) ||
                        it.album.lowercase().contains(needle)
                }
        }

    fun finishSplash() {
        infoMessage = "Native Android version of the Flutter Gaanfy concept is ready to explore."
    }

    fun signIn(email: String) {
        val cleanEmail = email.ifBlank { "listener@gaanfy.app" }
        userProfile = UserProfile(
            name = cleanEmail.substringBefore('@').replaceFirstChar { it.uppercase() },
            email = cleanEmail,
            isGuest = false
        )
        isAuthenticated = true
        infoMessage = "Signed in locally. Firebase and streaming APIs can be wired in next if you want parity beyond UI."
    }

    fun continueAsGuest() {
        userProfile = UserProfile("Guest Listener", "guest@gaanfy.app", true)
        isAuthenticated = true
        infoMessage = "Guest mode enabled."
    }

    fun signOut() {
        isAuthenticated = false
        selectedTab = HomeTab.DISCOVER
        stopPlayback()
        infoMessage = "Signed out."
    }

    fun selectTab(tab: HomeTab) {
        selectedTab = tab
    }

    fun toggleTheme(enabled: Boolean) {
        darkMode = enabled
    }

    fun updateQuery(value: String) {
        query = value
    }

    fun playOnlineQueue(songs: List<Song>, startSong: Song) {
        startQueue(songs = songs, startSong = startSong, source = PlaybackSource.ONLINE)
    }

    fun playOfflineQueue(songs: List<Song>, startSong: Song = songs.first()) {
        startQueue(songs = songs, startSong = startSong, source = PlaybackSource.OFFLINE)
    }

    private fun startQueue(songs: List<Song>, startSong: Song, source: PlaybackSource) {
        queueState.clear()
        queueState.addAll(songs)
        currentIndex = songs.indexOfFirst { it.id == startSong.id }.coerceAtLeast(0)
        playbackSource = source
        positionSeconds = 0
        isPlaying = true
        startProgress()
    }

    fun togglePlayPause() {
        if (currentSong == null) return
        isPlaying = !isPlaying
        if (isPlaying) startProgress() else progressJob?.cancel()
    }

    fun playNext() {
        if (queueState.isEmpty()) return
        currentIndex = if (currentIndex >= queueState.lastIndex) 0 else currentIndex + 1
        positionSeconds = 0
        isPlaying = true
        startProgress()
    }

    fun playPrevious() {
        if (queueState.isEmpty()) return
        currentIndex = if (currentIndex <= 0) queueState.lastIndex else currentIndex - 1
        positionSeconds = 0
        isPlaying = true
        startProgress()
    }

    fun toggleShuffle() {
        shuffleEnabled = !shuffleEnabled
        infoMessage = if (shuffleEnabled) "Shuffle enabled." else "Shuffle disabled."
    }

    fun seekTo(progress: Float) {
        val song = currentSong ?: return
        positionSeconds = (song.durationSeconds * progress).toInt().coerceIn(0, song.durationSeconds)
    }

    fun stopPlayback() {
        progressJob?.cancel()
        isPlaying = false
        positionSeconds = 0
        queueState.clear()
        currentIndex = 0
    }

    private fun startProgress() {
        progressJob?.cancel()
        progressJob = viewModelScope.launch {
            while (isPlaying) {
                delay(1000)
                val song = currentSong ?: break
                if (positionSeconds >= song.durationSeconds) {
                    playNext()
                    break
                } else {
                    positionSeconds += 1
                }
            }
        }
    }

    override fun onCleared() {
        progressJob?.cancel()
        super.onCleared()
    }
}
