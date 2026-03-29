package com.appruloft.gaanfy_kotlin.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Brightness4
import androidx.compose.material.icons.rounded.Brightness7
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Facebook
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material3.AssistChip
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

private object Routes {
    const val Splash = "splash"
    const val Login = "login"
    const val Home = "home"
    const val Player = "player"
}

@Composable
fun GaanfyApp(viewModel: MainViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Splash,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(Routes.Splash) {
            SplashScreen {
                viewModel.finishSplash()
                navController.navigate(if (viewModel.isAuthenticated) Routes.Home else Routes.Login) {
                    popUpTo(Routes.Splash) { inclusive = true }
                }
            }
        }
        composable(Routes.Login) {
            LoginScreen(viewModel = viewModel) {
                navController.navigate(Routes.Home) {
                    popUpTo(Routes.Login) { inclusive = true }
                }
            }
        }
        composable(Routes.Home) {
            HomeScreen(viewModel = viewModel, onOpenPlayer = { navController.navigate(Routes.Player) })
        }
        composable(Routes.Player) {
            PlayerScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
        }
    }
}

@Composable
private fun AppBackground(modifier: Modifier = Modifier, content: @Composable BoxWithConstraintsScope.() -> Unit) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f)
                    )
                )
            )
    ) {
        Box(
            modifier = Modifier
                .size(maxWidth * 0.9f)
                .align(Alignment.TopEnd)
                .alpha(0.22f)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(MaterialTheme.colorScheme.primary.copy(alpha = 0.8f), Color.Transparent)
                    ),
                    shape = CircleShape
                )
        )
        Box(
            modifier = Modifier
                .size(maxWidth * 0.8f)
                .align(Alignment.BottomStart)
                .alpha(0.18f)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.75f), Color.Transparent)
                    ),
                    shape = CircleShape
                )
        )
        content()
    }
}

@Composable
private fun SplashScreen(onFinished: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "logo")
    val scale by transition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1300, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    LaunchedEffect(Unit) {
        delay(1800)
        onFinished()
    }

    AppBackground(Modifier.statusBarsPadding()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(124.dp)
                    .scale(scale)
                    .clip(RoundedCornerShape(38.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.tertiary,
                                MaterialTheme.colorScheme.secondary
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Headphones, null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(54.dp))
            }
            Spacer(Modifier.height(22.dp))
            Text("Gaanfy", style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Black)
            Spacer(Modifier.height(8.dp))
            Text(
                "Native Kotlin remake of the Flutter music app concept",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LoginScreen(viewModel: MainViewModel, onContinue: () -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }

    AppBackground(Modifier.statusBarsPadding()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Spacer(Modifier.height(16.dp))
                Text("Welcome back", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Black)
                Spacer(Modifier.height(10.dp))
                Text(
                    "This Kotlin build mirrors the Flutter Gaanfy app with a local auth mock, native home tabs, and a playable sample catalog.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            item {
                GlassCard {
                    Text("Email", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        leadingIcon = { Icon(Icons.Rounded.Email, null) },
                        placeholder = { Text("you@example.com") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Button(
                        onClick = {
                            viewModel.signIn(email)
                            onContinue()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Email me a sign-in link")
                    }
                    Text(viewModel.infoMessage, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            item { AuthOptionButton("Continue with Google", Icons.Rounded.Explore) { viewModel.signIn(email.ifBlank { "google.user@gaanfy.app" }); onContinue() } }
            item { AuthOptionButton("Continue with Apple", Icons.Rounded.Headphones) { viewModel.signIn(email.ifBlank { "apple.user@gaanfy.app" }); onContinue() } }
            item { AuthOptionButton("Continue with Phone number", Icons.Rounded.PhoneAndroid) { viewModel.signIn(email.ifBlank { "phone.user@gaanfy.app" }); onContinue() } }
            item { AuthOptionButton("Continue with Facebook", Icons.Rounded.Facebook) { viewModel.signIn(email.ifBlank { "facebook.user@gaanfy.app" }); onContinue() } }
            item {
                TextButton(
                    onClick = {
                        viewModel.continueAsGuest()
                        onContinue()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Continue anonymously")
                }
            }
        }
    }
}

@Composable
private fun AuthOptionButton(label: String, icon: ImageVector, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 56.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
    ) {
        Icon(icon, null)
        Spacer(Modifier.width(12.dp))
        Text(label)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(viewModel: MainViewModel, onOpenPlayer: () -> Unit) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        when (viewModel.selectedTab) {
                            HomeTab.DISCOVER -> "Your Music Library"
                            HomeTab.OFFLINE -> "Offline Library"
                            HomeTab.PROFILE -> "Profile"
                        }
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            Column {
                AnimatedVisibility(visible = viewModel.currentSong != null) {
                    viewModel.currentSong?.let { song ->
                        MiniPlayer(
                            song = song,
                            isPlaying = viewModel.isPlaying,
                            onToggle = viewModel::togglePlayPause,
                            onOpenPlayer = onOpenPlayer
                        )
                    }
                }
                NavigationBar {
                    HomeTab.entries.forEach { tab ->
                        val icon = when (tab) {
                            HomeTab.DISCOVER -> Icons.Rounded.Explore
                            HomeTab.OFFLINE -> Icons.Rounded.Folder
                            HomeTab.PROFILE -> Icons.Rounded.Person
                        }
                        NavigationBarItem(
                            selected = viewModel.selectedTab == tab,
                            onClick = { viewModel.selectTab(tab) },
                            icon = { Icon(icon, tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        },
        contentWindowInsets = WindowInsets(0.dp)
    ) { padding ->
        AppBackground(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .statusBarsPadding()
        ) {
            AnimatedContent(viewModel.selectedTab, label = "tab") { tab ->
                when (tab) {
                    HomeTab.DISCOVER -> DiscoverTab(viewModel, onOpenPlayer)
                    HomeTab.OFFLINE -> OfflineTab(viewModel, onOpenPlayer)
                    HomeTab.PROFILE -> ProfileTab(viewModel, onOpenPlayer)
                }
            }
        }
    }
}

@Composable
private fun DiscoverTab(viewModel: MainViewModel, onOpenPlayer: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Text(
                "Curated playlists, layered glass cards, and a bright listening room inspired by the Flutter app.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item { HeroBlendCard(viewModel.currentSong) }
        item {
            OutlinedTextField(
                value = viewModel.query,
                onValueChange = viewModel::updateQuery,
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Rounded.Search, null) },
                placeholder = { Text("Search songs, artists, albums...") },
                singleLine = true
            )
        }
        if (viewModel.query.isNotBlank()) {
            item {
                Text("Search results", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
            }
            items(viewModel.searchResults) { song ->
                SongRow(song = song, badge = song.genre) {
                    viewModel.playOnlineQueue(viewModel.searchResults, song)
                    onOpenPlayer()
                }
            }
        } else {
            items(viewModel.discoverSections) { section ->
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(section.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                    Text(section.caption, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        items(section.songs) { song ->
                            SongPoster(song = song) {
                                viewModel.playOnlineQueue(section.songs, song)
                                onOpenPlayer()
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(10.dp)) }
    }
}

@Composable
private fun HeroBlendCard(currentSong: Song?) {
    Card(shape = RoundedCornerShape(30.dp), colors = CardDefaults.cardColors(containerColor = Color.Transparent)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(
                            MaterialTheme.colorScheme.tertiary,
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.secondary
                        )
                    )
                )
                .padding(22.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AssistChip(onClick = {}, label = { Text("Unique Mode") })
                Text(
                    "Discover weekly",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.Black
                )
                Text(
                    currentSong?.let { "Resume your last stream from ${it.title} instantly." }
                        ?: "Original slow instrumentals, glowing blends, and elegant browsing in one ambient hub.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.86f)
                )
            }
        }
    }
}

@Composable
private fun SongPoster(song: Song, onTap: () -> Unit) {
    GlassCard(
        modifier = Modifier
            .width(184.dp)
            .clickable(onClick = onTap)
    ) {
        ArtworkBlock(song, Modifier.fillMaxWidth().aspectRatio(1.08f))
        Text(song.title, maxLines = 2, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold)
        Text(song.artist, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.MusicNote, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text(song.sourceLabel, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun OfflineTab(viewModel: MainViewModel, onOpenPlayer: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Scan-like offline sections, separate local playback, and resume cards modeled after the Flutter library screen.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.secondary
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.LibraryMusic, null, tint = MaterialTheme.colorScheme.onPrimary)
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${viewModel.offlineCollections.size} collections • ${viewModel.offlineCollections.sumOf { it.songs.size }} tracks", fontWeight = FontWeight.Bold)
                        Text(
                            viewModel.currentSong?.let { "Resume ${it.title}" } ?: "Nothing resumed yet",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Rounded.Sync, null)
                    }
                }
            }
        }
        items(viewModel.offlineCollections) { collection ->
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(collection.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f))
                    FilledIconButton(onClick = {
                        viewModel.playOfflineQueue(collection.songs)
                        onOpenPlayer()
                    }) {
                        Icon(Icons.Rounded.PlayArrow, null)
                    }
                }
                Text(collection.subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                collection.songs.forEach { song ->
                    SongRow(song = song, badge = song.sourceLabel) {
                        viewModel.playOfflineQueue(collection.songs, song)
                        onOpenPlayer()
                    }
                }
            }
        }
        item { Spacer(Modifier.height(10.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfileTab(viewModel: MainViewModel, onOpenPlayer: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            GlassCard {
                Surface(modifier = Modifier.size(68.dp), shape = CircleShape, color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            viewModel.userProfile.name.take(1),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Black
                        )
                    }
                }
                Text(viewModel.userProfile.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                Text(viewModel.userProfile.email, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.tertiary
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (viewModel.darkMode) Icons.Rounded.Brightness4 else Icons.Rounded.Brightness7,
                            null,
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Dark mode", fontWeight = FontWeight.Bold)
                        Text("Toggle the native Kotlin theme while keeping the glassy Gaanfy look.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = viewModel.darkMode, onCheckedChange = viewModel::toggleTheme)
                }
            }
        }
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("Firebase-ready layout", "Native Compose navigation", "Local sample playback").forEach {
                    AssistChip(onClick = {}, label = { Text(it) })
                }
            }
        }
        item {
            InfoCard(
                title = "Playback status",
                description = viewModel.currentSong?.let {
                    "Currently playing ${it.title} from ${viewModel.playbackSource.label.lowercase()} mode."
                } ?: "Nothing queued right now. Start a song from Discover or Offline to see the player."
            )
        }
        item {
            InfoCard(
                title = "Scale path",
                description = "If you want closer parity with the Flutter build, the next step is wiring Firebase Auth, media playback, and local storage behind this UI shell."
            )
        }
        item {
            Button(
                onClick = {
                    if (viewModel.currentSong == null) {
                        val first = viewModel.discoverSections.first().songs.first()
                        viewModel.playOnlineQueue(viewModel.discoverSections.first().songs, first)
                    }
                    onOpenPlayer()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Open now playing")
            }
        }
        item {
            OutlinedButton(onClick = viewModel::signOut, modifier = Modifier.fillMaxWidth()) {
                Text(if (viewModel.userProfile.isGuest) "Sign out anonymous user" else "Sign out")
            }
        }
        item { Spacer(Modifier.height(10.dp)) }
    }
}

@Composable
private fun InfoCard(title: String, description: String) {
    GlassCard {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun PlayerScreen(viewModel: MainViewModel, onBack: () -> Unit) {
    val song = viewModel.currentSong
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("${viewModel.playbackSource.label} Now Playing") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Back") } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        AppBackground(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            if (song == null) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Nothing queued yet.", style = MaterialTheme.typography.titleLarge)
                }
            } else {
                BoxWithConstraints(Modifier.fillMaxSize()) {
                    val wide = maxWidth > 920.dp
                    if (wide) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            Column(modifier = Modifier.weight(1.15f), verticalArrangement = Arrangement.spacedBy(18.dp)) {
                                ArtworkHero(song)
                                SongMeta(song, viewModel)
                            }
                            Column(modifier = Modifier.weight(0.9f), verticalArrangement = Arrangement.spacedBy(18.dp)) {
                                PlaybackControls(viewModel, song)
                                QueuePreview(viewModel)
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(20.dp),
                            verticalArrangement = Arrangement.spacedBy(18.dp)
                        ) {
                            item { ArtworkHero(song) }
                            item { SongMeta(song, viewModel) }
                            item { PlaybackControls(viewModel, song) }
                            item { QueuePreview(viewModel) }
                            item { Spacer(Modifier.height(10.dp)) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ArtworkHero(song: Song) {
    GlassCard {
        ArtworkBlock(song, Modifier.fillMaxWidth().aspectRatio(1f))
        Text(song.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Black)
        Text(song.subtitle, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SongMeta(song: Song, viewModel: MainViewModel) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        AssistChip(onClick = {}, label = { Text(song.sourceLabel) })
        AssistChip(onClick = {}, label = { Text(song.genre) })
        AssistChip(onClick = {}, label = { Text("${song.durationSeconds / 60}:${(song.durationSeconds % 60).toString().padStart(2, '0')}") })
        AssistChip(onClick = {}, label = { Text("${viewModel.playbackSource.label} mode") })
    }
}

@Composable
private fun PlaybackControls(viewModel: MainViewModel, song: Song) {
    GlassCard {
        val progress = if (song.durationSeconds == 0) 0f else viewModel.positionSeconds.toFloat() / song.durationSeconds.toFloat()
        androidx.compose.material3.Slider(value = progress.coerceIn(0f, 1f), onValueChange = viewModel::seekTo)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(formatDuration(viewModel.positionSeconds), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(formatDuration(song.durationSeconds), color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = viewModel::toggleShuffle) {
                Icon(
                    Icons.Rounded.Shuffle,
                    null,
                    tint = if (viewModel.shuffleEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = viewModel::playPrevious) {
                Icon(Icons.Rounded.SkipPrevious, null, modifier = Modifier.size(36.dp))
            }
            FilledIconButton(onClick = viewModel::togglePlayPause, modifier = Modifier.size(84.dp)) {
                Icon(
                    if (viewModel.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                    null,
                    modifier = Modifier.size(38.dp)
                )
            }
            IconButton(onClick = viewModel::playNext) {
                Icon(Icons.Rounded.SkipNext, null, modifier = Modifier.size(36.dp))
            }
            IconButton(onClick = {}) {
                Icon(Icons.Rounded.Headphones, null)
            }
        }
        Text(
            "Queue position, progress and playback mode are handled natively in this Kotlin build. Hooking in ExoPlayer and Room would make this fully persistent.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun QueuePreview(viewModel: MainViewModel) {
    GlassCard {
        Text("Up next", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
        viewModel.queue.take(5).forEachIndexed { index, song ->
            val label = if (index == viewModel.currentIndex) "Now" else "#${index + 1}"
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(label, modifier = Modifier.width(42.dp), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Column(modifier = Modifier.weight(1f)) {
                    Text(song.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.SemiBold)
                    Text(song.artist, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.16f))
        }
    }
}

@Composable
private fun SongRow(song: Song, badge: String, onTap: () -> Unit) {
    GlassCard(modifier = Modifier.clickable(onClick = onTap)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ArtworkBlock(song, Modifier.size(74.dp))
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(song.title, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(song.artist, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(badge, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            FilledIconButton(onClick = onTap) {
                Icon(Icons.Rounded.PlayArrow, null)
            }
        }
    }
}

@Composable
private fun MiniPlayer(song: Song, isPlaying: Boolean, onToggle: () -> Unit, onOpenPlayer: () -> Unit) {
    BottomAppBar(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onOpenPlayer),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ArtworkBlock(song, Modifier.size(52.dp))
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(song.title, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(song.artist, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            IconButton(onClick = onToggle) {
                Icon(if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, null)
            }
        }
    }
}

@Composable
private fun ArtworkBlock(song: Song, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(song.artworkColors)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            if (song.isOffline) Icons.Rounded.Folder else Icons.Rounded.MusicNote,
            null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.size(34.dp)
        )
    }
}

@Composable
private fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.82f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.16f))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
    }
}

private fun formatDuration(totalSeconds: Int): String {
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%02d:%02d".format(minutes, seconds)
}
