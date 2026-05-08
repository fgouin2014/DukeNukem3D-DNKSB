package com.lastchance.dukesoundboard

import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import android.graphics.BitmapFactory
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.delay
import java.io.InputStreamReader
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.selection.SelectionContainer

enum class SequenceLoopMode { NONE, ALL, ONE }

// --- Fuzzy Search Extension ---
fun String.fuzzyMatch(query: String): Boolean {
    if (query.isBlank()) return true
    val cleanQuery = query.trim().lowercase()
    val cleanText = this.lowercase().replace("_", " ") // Normalize underscores to spaces
    
    // 1. Exact contains (best)
    if (cleanText.contains(cleanQuery)) return true
    
    // 2. Word-based matching (split query into words)
    val queryWords = cleanQuery.split(" ").filter { it.isNotBlank() }
    if (queryWords.isEmpty()) return true
    
    // All query words must be present in some form
    return queryWords.all { word ->
        cleanText.contains(word)
    }
}

// --- Theme Colors ---
val DukeYellow = Color(0xFFFFD700)
val DukeDark = Color(0xFF1A1A1A)
val DukeGray = Color(0xFF333333)

// --- Settings Persistence ---
object SettingsManager {
    private const val PREFS_NAME = "duke_prefs"
    private const val KEY_SHOW_VIDEO = "show_video_intro"
    private const val KEY_FAVORITES = "favorites_list"
    private const val KEY_SEQUENCES = "saved_sequences"

    fun shouldShowVideo(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_SHOW_VIDEO, true)
    }

    fun setShowVideo(context: Context, show: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_SHOW_VIDEO, show).apply()
    }

    fun getFavorites(context: Context): Set<String> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
    }

    fun toggleFavorite(context: Context, resName: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val favs = prefs.getStringSet(KEY_FAVORITES, emptySet())?.toMutableSet() ?: mutableSetOf()
        val isNowFavorite = if (favs.contains(resName)) {
            favs.remove(resName)
            false
        } else {
            favs.add(resName)
            true
        }
        prefs.edit().putStringSet(KEY_FAVORITES, favs).apply()
        return isNowFavorite
    }

    fun saveSequence(context: Context, name: String, steps: List<SequenceStep>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val sequences = getSequences(context).toMutableMap()
        sequences[name] = steps
        val json = Gson().toJson(sequences)
        prefs.edit().putString(KEY_SEQUENCES, json).apply()
    }

    fun deleteSequence(context: Context, name: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val sequences = getSequences(context).toMutableMap()
        sequences.remove(name)
        val json = Gson().toJson(sequences)
        prefs.edit().putString(KEY_SEQUENCES, json).apply()
    }

    fun getSequences(context: Context): Map<String, List<SequenceStep>> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_SEQUENCES, null) ?: return emptyMap()
        val type = object : com.google.gson.reflect.TypeToken<Map<String, List<SequenceStep>>>() {}.type
        return Gson().fromJson(json, type) ?: emptyMap()
    }

    fun exportBackup(context: Context): String {
        return Gson().toJson(getSequences(context))
    }

    fun importBackup(context: Context, json: String): Boolean {
        return try {
            val type = object : com.google.gson.reflect.TypeToken<Map<String, List<SequenceStep>>>() {}.type
            val imported: Map<String, List<SequenceStep>> = Gson().fromJson(json, type)
            val current = getSequences(context).toMutableMap()
            current.putAll(imported)
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            prefs.edit().putString(KEY_SEQUENCES, Gson().toJson(current)).apply()
            true
        } catch (e: Exception) {
            false
        }
    }

    private const val KEY_METADATA_OVERRIDES = "metadata_overrides"

    fun saveAssetMetadata(context: Context, assetName: String, metadata: JsonObject) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_METADATA_OVERRIDES, "{}")
        val overrides = Gson().fromJson(json, JsonObject::class.java)
        overrides.add(assetName, metadata)
        prefs.edit().putString(KEY_METADATA_OVERRIDES, Gson().toJson(overrides)).apply()
    }

    fun getAssetMetadata(context: Context, assetName: String): JsonObject? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_METADATA_OVERRIDES, "{}")
        val overrides = Gson().fromJson(json, JsonObject::class.java)
        return if (overrides.has(assetName)) overrides.getAsJsonObject(assetName) else null
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Load dynamic mapping
        SoundRegistry.applyMapping(this)

        // Only show intro if this is the first time the Activity is created in this task
        val isFirstRun = savedInstanceState == null

        setContent {
            val context = LocalContext.current
            var showIntro by rememberSaveable { 
                mutableStateOf(isFirstRun && SettingsManager.shouldShowVideo(context)) 
            }
            
            MaterialTheme {
                Surface(color = DukeDark) {
                    if (showIntro) {
                        VideoSplashScreen(onFinished = { showIntro = false })
                    } else {
                        DukeSoundboardApp(onReplayVideo = { showIntro = true })
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideoSplashScreen(onFinished: () -> Unit) {
    val context = LocalContext.current
    val videoUri = Uri.parse("android.resource://${context.packageName}/${R.raw.intro_video}")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        AndroidView(
            factory = { ctx ->
                VideoView(ctx).apply {
                    setVideoURI(videoUri)
                    setOnCompletionListener { onFinished() }
                    start()
                }
            },
            modifier = Modifier.fillMaxSize()
        )
        
        // Skip Button (Discreet)
        TextButton(
            onClick = onFinished,
            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp).alpha(0.6f)
        ) {
            Text("SKIP", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DukeSoundboardApp(onReplayVideo: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = SoundCategory.entries
    val context = LocalContext.current
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var showSettings by remember { mutableStateOf(false) }
    var gridColumns by remember { mutableStateOf(2) }

    var sequence by remember { mutableStateOf(listOf<SequenceStep>()) }

    fun playSound(resId: Int) {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(context, resId)
        mediaPlayer?.start()
    }

    fun stopSound() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    if (showSettings) {
        SettingsDialog(onDismiss = { showSettings = false })
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.duke_nukem_3d_fond_d_ecranp2),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.4f)
        )

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { 
                        Text("DUKE NUKEM SOUNDBOARD", 
                            fontWeight = FontWeight.Black,
                            color = DukeYellow
                        ) 
                    },
                    actions = {
                                                IconButton(onClick = { gridColumns = if (gridColumns == 2) 1 else 2 }) {
                            Icon(
                                imageVector = if (gridColumns == 2) androidx.compose.material.icons.Icons.Default.List else androidx.compose.material.icons.Icons.Default.Menu, 
                                contentDescription = "Toggle Grid Columns", 
                                tint = DukeYellow
                            )
                        }
                        IconButton(onClick = { showSettings = true }) {
                            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = DukeYellow)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = DukeDark.copy(alpha = 0.85f))
                )
            },
            containerColor = Color.Transparent

    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Tab Row
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,

                contentColor = DukeYellow,
                edgePadding = 0.dp
            ) {
                tabs.forEachIndexed { index, category ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index; searchQuery = "" },
                        icon = {
                            Icon(
                                imageVector = category.icon,
                                contentDescription = null,
                                tint = if (selectedTab == index) DukeYellow else Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        text = {
                            Text(
                                category.label,
                                fontWeight = FontWeight.Black,
                                fontSize = 10.sp,
                                color = if (selectedTab == index) DukeYellow else Color.Gray
                            )
                        }
                    )
                }
            }

            // Search Bar
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                placeholder = { Text("Search quotes...", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = DukeYellow) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = DukeGray.copy(alpha = 0.6f),
                    unfocusedContainerColor = DukeGray.copy(alpha = 0.6f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedIndicatorColor = DukeYellow
                ),
                shape = RoundedCornerShape(12.dp)
            )

            // Grid of Sounds filtered by tab + search
            when (tabs[selectedTab]) {
                SoundCategory.SHOWROOM -> ShowroomGrid(searchQuery, gridColumns)
                SoundCategory.SCANNER -> ScannerGrid(searchQuery, sequence, gridColumns, onUpdateSequence = { sequence = it })
                SoundCategory.LAB -> LabGrid(searchQuery, gridColumns, onSoundClick = { playSound(it) }, onSoundStop = { stopSound() })
                SoundCategory.CREATIONS -> CreationsGrid(searchQuery, gridColumns, onEditSequence = { sequence = it; selectedTab = tabs.indexOf(SoundCategory.SEQUENCER) })
                SoundCategory.SEQUENCER -> SequencerGrid(sequence, gridColumns, onUpdate = { sequence = it })
                SoundCategory.VACATION -> VacationGrid(searchQuery, gridColumns, onSoundClick = { playSound(it) }, onSoundStop = { stopSound() })
                SoundCategory.FAVORITES -> {
                    var favorites by remember { mutableStateOf(SettingsManager.getFavorites(context)) }
                    val filteredSounds = SoundRegistry.sounds.filter {
                        favorites.contains(it.resName) &&
                        it.text.fuzzyMatch(searchQuery)
                    }
                    if (filteredSounds.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text("No favorites yet.\nLong press a sound to add it!", color = Color.Gray, textAlign = TextAlign.Center)
                        }
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(gridColumns),
                            contentPadding = PaddingValues(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(filteredSounds) { sound ->
                                SoundCard(
                                    sound = sound,
                                    isFavorite = favorites.contains(sound.resName),
                                    onToggleFavorite = {
                                        SettingsManager.toggleFavorite(context, sound.resName)
                                        favorites = SettingsManager.getFavorites(context)
                                    },
                                    onStop = { stopSound() },
                                    onClick = {
                                        val resId = context.resources.getIdentifier(sound.resName, "raw", context.packageName)
                                        if (resId != 0) playSound(resId)
                                    }
                                )
                            }
                        }
                    }
                }
                else -> {
                    var favorites by remember { mutableStateOf(SettingsManager.getFavorites(context)) }
                    val filteredSounds = SoundRegistry.sounds.filter {
                        it.category == tabs[selectedTab] &&
                        it.text.fuzzyMatch(searchQuery)
                    }

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(gridColumns),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (selectedTab == 0 && searchQuery.isEmpty()) {
                            item {
                                VideoCard(onClick = onReplayVideo)
                            }
                        }

                        items(filteredSounds) { sound ->
                            SoundCard(
                                sound = sound,
                                isFavorite = favorites.contains(sound.resName),
                                onToggleFavorite = {
                                    SettingsManager.toggleFavorite(context, sound.resName)
                                    favorites = SettingsManager.getFavorites(context)
                                },
                                onStop = { stopSound() },
                                onClick = {
                                    val resId = context.resources.getIdentifier(sound.resName, "raw", context.packageName)
                                    if (resId != 0) playSound(resId)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
}

@Composable
fun VideoCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DukeYellow.copy(alpha = 0.2f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        border = androidx.compose.foundation.BorderStroke(2.dp, DukeYellow)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.PlayArrow, contentDescription = null, tint = DukeYellow, modifier = Modifier.size(48.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text("REPLAY INTRO", color = DukeYellow, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun SettingsDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    var playIntroBySetting by remember { mutableStateOf(SettingsManager.shouldShowVideo(context)) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DukeGray.copy(alpha = 0.9f),
        title = { Text("Settings", color = DukeYellow, fontWeight = FontWeight.Bold) },
        text = {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Checkbox(
                        checked = playIntroBySetting,
                        onCheckedChange = { 
                            playIntroBySetting = it
                            SettingsManager.setShowVideo(context, it)
                        },
                        colors = CheckboxDefaults.colors(checkedColor = DukeYellow)
                    )
                    Text("Show intro on startup", color = Color.White, fontSize = 14.sp)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("CLOSE", color = DukeYellow)
            }
        }
    )
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun SoundCard(sound: SoundQuote, isFavorite: Boolean = false, onToggleFavorite: () -> Unit = {}, onStop: () -> Unit, onClick: () -> Unit) {
    var isPlaying by remember { mutableStateOf(false) }
    var isLoopingOverride by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp) // Match Showroom height
            .combinedClickable(
                onClick = {
                    if (isPlaying) {
                        isPlaying = false
                        onStop()
                    } else {
                        isPlaying = true
                        isLoopingOverride = true
                        onClick()
                    }
                },
                onLongClick = {
                    onToggleFavorite()
                }
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DukeGray.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, DukeGray)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                if (sound.animation != null) {
                    AnimatedSprite(
                        assetBase = sound.animation,
                        isPlaying = isPlaying,
                        isLooping = isLoopingOverride,
                        onAnimationEnd = { isPlaying = false },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    // Fallback to original image if no animation
                    val context = LocalContext.current
                    val imageResId = context.resources.getIdentifier(sound.imageName, "drawable", context.packageName)
                    if (imageResId != 0) {
                        Image(
                            painter = painterResource(id = imageResId),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize().alpha(0.6f),
                            contentScale = ContentScale.Fit
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = DukeYellow.copy(alpha = 0.3f),
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }
                
                // Favorite Icon
                if (isFavorite) {
                    Text(
                        text = "☢️",
                        modifier = Modifier.align(Alignment.TopEnd).padding(4.dp),
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = sound.text,
                color = DukeYellow, // Showroom theme color
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            if (isPlaying && sound.animation == null) {
                LaunchedEffect(isPlaying) {
                    delay(3000) 
                    isPlaying = false
                }
            }
        }
    }
}

data class SequenceStep(
    val assetName: String,
    val durationMs: Int = 100,
    val frameCount: Int = 4,
    val startFrame: Int = 0,
    val loopCount: Int = 1,
    val isMirrored: Boolean = false,
    val isReversed: Boolean = false,
    val soundResName: String? = null
)

enum class SoundCategory(val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    THE_KING("THE KING", Icons.Default.Face),
    BABES("BABES", Icons.Default.Favorite),
    ALIEN_SCUM("ALIEN SCUM", Icons.Default.Warning),
    KABOOM("KABOOM", Icons.Default.Notifications),
    SHOWROOM("SHOWROOM", Icons.Default.PlayArrow),
    LAB("LAB", Icons.Default.Build),
    FAVORITES("FAVORITES", Icons.Default.Star),
    CREATIONS("MY CREATIONS", Icons.Default.Create),
    SCANNER("SCANNER", Icons.Default.Search),
    SEQUENCER("SEQUENCER", Icons.Default.List),
    VACATION("VACATION", Icons.Default.Place)
}

data class SoundQuote(
    val text: String, 
    val resName: String, 
    val imageName: String, 
    val category: SoundCategory = SoundCategory.THE_KING,
    val animation: String? = null,
    val isLooping: Boolean = true
)

object SoundRegistry {
    private val K = SoundCategory.THE_KING
    private val B = SoundCategory.BABES
    private val A = SoundCategory.ALIEN_SCUM
    private val S = SoundCategory.KABOOM

    var sounds = listOf<SoundQuote>(
        // ... (original list below)
        // ── THE KING (77) ─────────────────────────────────────────
        SoundQuote("After a few days of R&R, I'll be ready for more action!", "rnr", "dukeicon", K),
        SoundQuote("Ahhh, Much better!", "ahmuch", "dukeicon", K),
        SoundQuote("Bitchin'", "bitchn", "dukeicon", K),
        SoundQuote("Blow it out your ass!", "blowit", "dukeicon", K),
        SoundQuote("Born to be wiiiild...", "born", "dukeicon", K),
        SoundQuote("Come get some!", "getsom", "dukeicon", K),
        SoundQuote("Come on!", "comeon", "dukeicon", K),
        SoundQuote("Damn!", "damn", "dukeicon", K),
        SoundQuote("Damn that was annoying!", "damnano", "dukeicon", K),
        SoundQuote("Damn I'm good!", "imgood", "dukeicon", K),
        SoundQuote("Damn, that's the second time those alien bastards shot up my ride!", "s_2ride", "dukeicon", K),
        SoundQuote("Damn, those alien bastards are gonna pay for shooting up my ride.", "pay", "dukeicon", K),
        SoundQuote("Duke having fun", "laniduk", "dukeicon", K),
        SoundQuote("Eat shit and die", "eatsht", "dukeicon", K),
        SoundQuote("Game Over!", "gmeovr", "dukeicon", K),
        SoundQuote("Get that crap out of here!", "getcrap", "dukeicon", K),
        SoundQuote("Gonna rip him a new one.", "ripem", "dukeicon", K),
        SoundQuote("Groovy!", "groovy", "dukeicon", K),
        SoundQuote("Hail to the king baby!", "hail", "dukes", K),
        SoundQuote("Hay! ya! ya!", "dscrem38", "dukeicon", K),
        SoundQuote("Hmm, don't have time to play with myself!", "myself", "dukeicon", K),
        SoundQuote("Holy cow!", "holycw", "dukeicon", K),
        SoundQuote("Holy shit!", "holysh", "dukeicon", K),
        SoundQuote("Hum! My kind of party!", "party", "dukeicon", K),
        SoundQuote("I ain't afraid of no quake!", "quake", "dukeicon", K),
        SoundQuote("I think I'll climb aboard.", "rides", "dukeicon", K),
        SoundQuote("Damn. Those alien maggots booby-trapped the sub!", "boosub", "dukeicon", K),
        SoundQuote("I'll rip your head off and shit down your neck!", "rip", "dukeicon", K),
        SoundQuote("I'm Duke Nukem. And I'm coming to get the rest of you alien bastards!", "duknuk", "dukes", K),
        SoundQuote("I'm not crying over this.", "cry", "dukeicon", K),
        SoundQuote("It's time to abort your whole friggin' species!", "abort", "dukeicon", K),
        SoundQuote("It's time to kick ass and chew bubble gum. And I'm all out of gum.", "chew", "dukeicon", K),
        SoundQuote("Let god sort 'em out.", "letgod", "dukeicon", K),
        SoundQuote("Let's Rock!", "letsrk", "dukeicon", K),
        SoundQuote("Looks like it's time for me to go POSTAL!", "postal", "dukeicon", K),
        SoundQuote("My name's Duke Nukem", "name", "dukes", K),
        SoundQuote("No Way I'm eating this shit!", "eat08", "dukeicon", K),
        SoundQuote("Nobody jacks with our Independence!", "indpnc", "dukeicon", K),
        SoundQuote("Nobody messes with my meat!", "meat", "dukeicon", K),
        SoundQuote("Nobody steals our chicks... and lives!", "nobody", "dukeicon", K),
        SoundQuote("Now this is a force to be reckoned with!", "force", "dukeicon", K),
        SoundQuote("Ow, I needed that.", "needed", "dukeicon", K),
        SoundQuote("Ready for action!", "ready2a", "dukeicon", K),
        SoundQuote("Rockin'!", "rockin", "dukeicon", K),
        SoundQuote("See you in hell!", "inhell", "dukeicon", K),
        SoundQuote("Shake it, baby!", "shake", "dukeicon", K),
        SoundQuote("Shit happens!", "happen", "dukeicon", K),
        SoundQuote("So help me Duke", "shelpd", "dukeicon", K),
        SoundQuote("Suck it down", "sukit", "dukeicon", K),
        SoundQuote("Terminated", "termin", "dukeicon", K),
        SoundQuote("This is K-T-I-T. KTIT. Playing the breast... Uh... The best tunes in town!", "ktitx", "dukeicon", K),
        SoundQuote("This really pissin' me off!", "pisse", "dukeicon", K),
        SoundQuote("Uhm, book 'em Danno!", "bookem", "dukeicon", K),
        SoundQuote("Uhm, looks like I got the conn.", "con03", "dukeicon", K),
        SoundQuote("We meet again, Doctor Jones!", "jones", "dukeicon", K),
        SoundQuote("What are you waiting for? Christmas?", "waitin", "dukeicon", K),
        SoundQuote("What? There's only one of you!", "onlyon", "dukeicon", K),
        SoundQuote("Where is it?", "whrsit", "dukeicon", K),
        SoundQuote("Whistle Theme", "whistle", "dukeicon", K),
        SoundQuote("Yeah! Piece of cake.", "piece", "dukeicon", K),
        SoundQuote("Yeah, this sucks!", "thsuk", "dukeicon", K),
        SoundQuote("You guys suck!", "guysuk", "dukeicon", K),
        SoundQuote("You pissin' me off!", "pissin", "dukeicon", K),
        SoundQuote("You wanna dance?", "dance", "dukeicon", K),
        SoundQuote("Your face your ass, what the difference?", "face", "dukeicon", K),
        SoundQuote("Duke, we got a new problem here.", "s_089", "dukeicon", K),
        SoundQuote("Duke Screem 1", "s_001", "dukeicon", K),
        SoundQuote("Duke hurt 01", "s_005", "dukeicon", K),
        SoundQuote("Duke's pain 1", "s_112", "dukeicon", K),
        SoundQuote("Duke hurt 02", "s_dagony01", "dukeicon", K),
        SoundQuote("Duke's Screem 2", "dukefall", "dukeicon", K),
        SoundQuote("Haaaa!", "s_034", "dukeicon", K),
        SoundQuote("Ow!", "s_043", "dukeicon", K),
        SoundQuote("Cool!", "s_099", "dukeicon", K),

        // ── BABES (13) ────────────────────────────────────────────
        SoundQuote("Aww, come back to bed, Duke!", "combk", "babe", B),
        SoundQuote("Come on in!", "comeonin", "dukeicon", B),
        SoundQuote("God, you're pathetic.", "godpath", "babe2", B),
        SoundQuote("Oh! We gonna have a beatyfull day!", "s_002", "dukeicon", B),
        SoundQuote("Hi! Wanna have a picture with me?", "s_004", "dukeicon", B),
        SoundQuote("You and what army?", "s_014", "dukeicon", B),
        SoundQuote("You would shoot a ladie?", "s_019", "dukeicon", B),
        SoundQuote("What brought you here?", "s_023", "dukeicon", B),
        SoundQuote("Oh! Spank me!", "s_037", "dukeicon", B),
        SoundQuote("Girl Suffering 1", "s_087", "dukeicon", B),
        SoundQuote("Girl Suffering 2", "s_088", "dukeicon", B),
        SoundQuote("Kill me! (girl)", "s_101", "dukeicon", B),
        SoundQuote("I am ready for some action, nowww!", "s_107", "dukeicon", B),

        // ── ALIEN SCUM (14) ───────────────────────────────────────
        SoundQuote("Die, Human.", "diehum", "assaultcommander", A),
        SoundQuote("Duke Nukem Must Die.", "dkmd", "assaultcommander", A),
        SoundQuote("Monster babbling", "s_077", "dukeicon", A),
        SoundQuote("Suck it down. (monster)", "s_093", "dukeicon", A),
        SoundQuote("Your going to die human.", "s_057", "dukeicon", A),
        SoundQuote("Human's attack force, defeated!", "s_108", "dukeicon", A),
        SoundQuote("Laugh (monster)", "s_095", "dukeicon", A),
        SoundQuote("Monster growl 1", "s_011", "dukeicon", A),
        SoundQuote("PigCop Grunt 1", "s_031", "pigc", A),
        SoundQuote("PigCop Grunt 2", "s_033", "pigc", A),
        SoundQuote("Monster growl 4", "s_055", "dukeicon", A),
        SoundQuote("Monster growl 5", "s_066", "dukeicon", A),
        SoundQuote("Monster growl 6", "s_071", "dukeicon", A),
        SoundQuote("Monster growl 7", "s_111", "dukeicon", A),

        // ── KABOOM (9) ────────────────────────────────────────────
        SoundQuote("Flip Switch", "s_015", "dukeicon", S),
        SoundQuote("Beep (sound)", "s_016", "dukeicon", S),
        SoundQuote("Squiching", "s_018", "dukeicon", S),
        SoundQuote("Squish", "s_081", "dukeicon", S),
        SoundQuote("Secret Level", "s_090", "dukeicon", S),
        SoundQuote("Shooting 1", "s_072", "dukeicon", S),
        SoundQuote("Lift 1", "s_079", "dukeicon", S),
        SoundQuote("Lift 2", "s_096", "dukeicon", S),
        SoundQuote("Arcade music", "arcam", "dukeicon", S)
    )

    fun applyMapping(context: Context) {
        try {
            val assetManager = context.assets
            val inputStream = assetManager.open("sound_mapping.json")
            val reader = InputStreamReader(inputStream)
            val type = object : com.google.gson.reflect.TypeToken<Map<String, JsonObject>>() {}.type
            val mapping: Map<String, JsonObject> = Gson().fromJson(reader, type)

            sounds = sounds.map { quote ->
                val config = mapping[quote.resName]
                if (config != null) {
                    quote.copy(
                        animation = config.get("animation").asString,
                        isLooping = config.get("isLooping").asBoolean
                    )
                } else {
                    quote
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

@Composable
fun ShowroomGrid(searchQuery: String, gridColumns: Int = 2) {
    // Extract unique animations from SoundRegistry that have been mapped
    val mappedAnimations = SoundRegistry.sounds
        .filter { it.animation != null }
        .map { it.animation!! }
        .distinct()
        .filter { it.fuzzyMatch(searchQuery) } // Apply fuzzy search
        .map { anim -> anim to anim.replace("_", " ").uppercase() }

    if (mappedAnimations.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
            Text("No animations mapped yet.\nEdit sound_animation_mapping.md\nand run auto_build.py!", 
                 color = Color.Gray, textAlign = TextAlign.Center, fontSize = 14.sp)
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(gridColumns),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(mappedAnimations) { (anim, label) ->
                AnimationCard(anim, label)
            }
        }
    }
}

@Composable
fun LabGrid(searchQuery: String, gridColumns: Int = 2, onSoundClick: (Int) -> Unit, onSoundStop: () -> Unit) {
    val context = LocalContext.current
    // text, animation, isLoop, staticImage, resName
    val tests = listOf(
        TestSpec("Shake it, baby!", "vaca_3670_3684", true, "babe", "shake"),
        TestSpec("Shake it, baby!", "duke_1317_1320", true, "babe2", "shake"),
        TestSpec("Your going to die human.", "pig_cop_shoot", false, "pigc", "s_057"),
        TestSpec("Yeah! Piece of cake.", "duke_classic_walk", true, "dukeicon", "piece"),
        TestSpec("Explosion (Test)", "explosion_2", false, "dukeicon", "s_072") 
    ).filter { it.text.fuzzyMatch(searchQuery) || it.anim.fuzzyMatch(searchQuery) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(gridColumns),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(tests) { spec ->
            val finalQuote = SoundQuote(
                text = spec.text, 
                resName = spec.resName, 
                imageName = spec.image, 
                category = SoundCategory.LAB, 
                animation = spec.anim, 
                isLooping = spec.isLoop
            )
            
            SoundCard(
                sound = finalQuote,
                onStop = onSoundStop,
                onClick = {
                    val resId = context.resources.getIdentifier(finalQuote.resName, "raw", context.packageName)
                    if (resId != 0) onSoundClick(resId)
                }
            )
        }
    }
}

@Composable
fun VacationGrid(searchQuery: String, gridColumns: Int = 2, onSoundClick: (Int) -> Unit, onSoundStop: () -> Unit) {
    val context = LocalContext.current
    val tests = listOf(
        // ---- Monsters (Vacation skins from VACATION.GRP) ----
        TestSpec("Pig Cop", "vacation/engine_brutes/apigwalk", true, "dukeicon", "s_072"),
        TestSpec("Octabrain", "vacation/engine_brutes/aoctawalk", true, "dukeicon", "s_072"),
        TestSpec("Liz Troop", "vacation/engine_brutes/atroopwalking", true, "dukeicon", "s_072"),
        TestSpec("Enforcer", "vacation/engine_brutes/alizwalking", true, "dukeicon", "s_072"),
        TestSpec("Boss 1", "vacation/engine_brutes/aboss1walk", true, "dukeicon", "s_072"),
        TestSpec("Boss 2", "vacation/engine_brutes/aboss2walk", true, "dukeicon", "s_072"),
        TestSpec("Pig Cop Dying", "vacation/engine_brutes/apigdying", false, "dukeicon", "s_072"),
        TestSpec("Pig Cop (Walk Right)", "vacation/engine_brutes/apig_walk_front_right", true, "dukeicon", "s_072")
    ).filter { it.text.fuzzyMatch(searchQuery) || it.anim.fuzzyMatch(searchQuery) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(gridColumns),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(tests) { spec ->
            val finalQuote = SoundQuote(
                text = spec.text,
                resName = spec.resName,
                imageName = spec.image,
                category = SoundCategory.VACATION,
                animation = spec.anim,
                isLooping = spec.isLoop
            )
            SoundCard(
                sound = finalQuote,
                onStop = onSoundStop,
                onClick = {
                    val resId = context.resources.getIdentifier(finalQuote.resName, "raw", context.packageName)
                    if (resId != 0) onSoundClick(resId)
                }
            )
        }
    }
}

@Composable
fun MediaStopIcon(color: Color, size: androidx.compose.ui.unit.Dp = 18.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .background(color, RoundedCornerShape(2.dp))
    )
}

@Composable
fun MediaRepeatIcon(color: Color, isOne: Boolean = false, size: androidx.compose.ui.unit.Dp = 24.dp) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        // Draw a Rectangular Repeat Icon manually
        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize().padding(2.dp)) {
            val stroke = size.toPx() * 0.08f
            val w = size.toPx() - 4.dp.toPx()
            val h = size.toPx() - 4.dp.toPx()
            
            // Draw rectangle path
            val rectH = h * 0.5f
            val top = (h - rectH) / 2
            val rectW = w * 0.8f
            val left = (w - rectW) / 2
            
            // Top and Bottom lines
            drawLine(color, androidx.compose.ui.geometry.Offset(left, top), androidx.compose.ui.geometry.Offset(left + rectW, top), strokeWidth = stroke)
            drawLine(color, androidx.compose.ui.geometry.Offset(left, top + rectH), androidx.compose.ui.geometry.Offset(left + rectW, top + rectH), strokeWidth = stroke)
            
            // Sides
            drawLine(color, androidx.compose.ui.geometry.Offset(left, top), androidx.compose.ui.geometry.Offset(left, top + rectH), strokeWidth = stroke)
            drawLine(color, androidx.compose.ui.geometry.Offset(left + rectW, top), androidx.compose.ui.geometry.Offset(left + rectW, top + rectH), strokeWidth = stroke)
            
            // Arrow heads (Simplified)
            // Top Right
            drawLine(color, androidx.compose.ui.geometry.Offset(left + rectW - 4.dp.toPx(), top - 3.dp.toPx()), androidx.compose.ui.geometry.Offset(left + rectW, top), strokeWidth = stroke)
            // Bottom Left
            drawLine(color, androidx.compose.ui.geometry.Offset(left + 4.dp.toPx(), top + rectH + 3.dp.toPx()), androidx.compose.ui.geometry.Offset(left, top + rectH), strokeWidth = stroke)
        }
        if (isOne) {
            Text(
                "1", 
                color = color, 
                fontSize = (size.value * 0.35f).sp, 
                fontWeight = FontWeight.Black,
                modifier = Modifier.padding(top = 1.dp)
            )
        }
    }
}

@Composable
fun SequencerGrid(sequence: List<SequenceStep>, gridColumns: Int = 2, onUpdate: (List<SequenceStep>) -> Unit) {
    val context = LocalContext.current
    var showAssetPicker by remember { mutableStateOf(false) }
    var showExportDialog by remember { mutableStateOf(false) }
    var isPreviewPlaying by remember { mutableStateOf(false) }
    var previewLoopMode by remember { mutableStateOf(SequenceLoopMode.NONE) }

    var showSaveDialog by remember { mutableStateOf(false) }
    var saveName by remember { mutableStateOf("") }
    
    var showSoundPicker by remember { mutableStateOf(false) }
    var soundStepIndex by remember { mutableStateOf(-1) }

    if (showSoundPicker && soundStepIndex != -1) {
        SoundPickerDialog(
            onDismiss = { showSoundPicker = false },
            onSoundSelected = { resName ->
                val newList = sequence.toMutableList()
                newList[soundStepIndex] = newList[soundStepIndex].copy(soundResName = resName)
                onUpdate(newList)
                showSoundPicker = false
            }
        )
    }

    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            title = { Text("Save Creation", color = DukeYellow) },
            containerColor = DukeDark,
            text = {
                TextField(
                    value = saveName,
                    onValueChange = { saveName = it },
                    placeholder = { Text("Enter name (e.g. Boss Dance)") },
                    colors = TextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (saveName.isNotBlank()) {
                            SettingsManager.saveSequence(context, saveName, sequence)
                            showSaveDialog = false
                            saveName = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DukeYellow)
                ) {
                    Text("SAVE", color = Color.Black)
                }
            }
        )
    }

    if (showAssetPicker) {
        AssetPickerDialog(
            onDismiss = { showAssetPicker = false },
            onAssetSelected = { asset ->
                try {
                    val override = SettingsManager.getAssetMetadata(context, asset)
                    val newStep = if (override != null) {
                        SequenceStep(
                            assetName = asset,
                            durationMs = override.get("duration")?.asInt ?: 600,
                            frameCount = override.get("frame_count")?.asInt ?: 4,
                            startFrame = override.get("start_frame")?.asInt ?: 0,
                            isReversed = override.get("is_reversed")?.asBoolean ?: false
                        )
                    } else {
                        val jsonString = context.assets.open("animations/$asset.json").bufferedReader().use { it.readText() }
                        val json = Gson().fromJson(jsonString, JsonObject::class.java)
                        SequenceStep(
                            assetName = asset,
                            durationMs = json.get("duration")?.asInt ?: 600,
                            frameCount = json.get("frame_count")?.asInt ?: 4
                        )
                    }
                    onUpdate(sequence.toMutableList().apply { add(newStep) })
                } catch (e: Exception) {
                    onUpdate(sequence.toMutableList().apply { add(SequenceStep(asset)) })
                }
                showAssetPicker = false
            }
        )
    }

    if (showExportDialog) {
        ExportDialog(
            sequence = sequence,
            onDismiss = { showExportDialog = false }
        )
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Preview Area
        Card(
            modifier = Modifier.fillMaxWidth().height(200.dp),
            colors = CardDefaults.cardColors(containerColor = DukeGray.copy(alpha = 0.6f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                if (sequence.isEmpty()) {
                    Text("Empty Sequence", color = Color.Gray)
                } else {
                    SequenceSprite(
                        sequence = sequence,
                        isPlaying = isPreviewPlaying,
                        loopMode = previewLoopMode,
                        onFinished = { isPreviewPlaying = false },
                        modifier = Modifier.fillMaxSize()
                    )
                }
                
                // Play/Stop Overlay
                IconButton(
                    onClick = { isPreviewPlaying = !isPreviewPlaying },
                    modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp)
                ) {
                    if (isPreviewPlaying) {
                        MediaStopIcon(Color.Red, size = 22.dp)
                    } else {
                        Icon(
                            Icons.Default.PlayArrow, 
                            contentDescription = "Play",
                            tint = DukeYellow, 
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }

                // Loop Mode Toggle (Strictly One <-> All)
                IconButton(
                    onClick = { 
                        previewLoopMode = when(previewLoopMode) {
                            SequenceLoopMode.NONE -> SequenceLoopMode.ONE
                            SequenceLoopMode.ONE -> SequenceLoopMode.ALL
                            SequenceLoopMode.ALL -> SequenceLoopMode.ONE // Skip NONE, return to ONE
                        }
                    },
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                ) {
                    // Vivid color always, as requested
                    MediaRepeatIcon(color = DukeYellow, isOne = previewLoopMode == SequenceLoopMode.ONE, size = 32.dp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Controls
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { showAssetPicker = true },
                colors = ButtonDefaults.buttonColors(containerColor = DukeYellow),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black)
                Spacer(modifier = Modifier.width(4.dp))
                Text("ADD", color = Color.Black, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { showSaveDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = DukeYellow),
                shape = RoundedCornerShape(8.dp),
                enabled = sequence.isNotEmpty(),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.Black)
                Spacer(modifier = Modifier.width(4.dp))
                Text("SAVE", color = Color.Black, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { showExportDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = DukeGray),
                shape = RoundedCornerShape(8.dp),
                enabled = sequence.isNotEmpty(),
                modifier = Modifier.weight(1f)
            ) {
                Text("JSON", color = DukeYellow, fontSize = 10.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Steps List
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(sequence.size) { index ->
                val step = sequence[index]
                SequenceStepItem(
                    step = step,
                    onDelete = { onUpdate(sequence.toMutableList().apply { removeAt(index) }) },
                    onUpdate = { newStep -> 
                        onUpdate(sequence.toMutableList().apply { set(index, newStep) })
                    },
                    onPickSound = {
                        soundStepIndex = index
                        showSoundPicker = true
                    },
                    onMoveUp = {
                        if (index > 0) {
                            val list = sequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(index - 1, item)
                            onUpdate(list)
                        }
                    },
                    onMoveDown = {
                        if (index < sequence.size - 1) {
                            val list = sequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(index + 1, item)
                            onUpdate(list)
                        }
                    },
                    onMoveToTop = {
                        if (index > 0) {
                            val list = sequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(0, item)
                            onUpdate(list)
                        }
                    },
                    onMoveToBottom = {
                        if (index < sequence.size - 1) {
                            val list = sequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(item)
                            onUpdate(list)
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun SequenceStepItem(
    step: SequenceStep, 
    onDelete: () -> Unit, 
    onUpdate: (SequenceStep) -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onMoveToTop: () -> Unit,
    onMoveToBottom: () -> Unit,
    onPickSound: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DukeGray.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, DukeGray.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Top Row: Title and Delete
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    // Reorder Handle Icon
                    Icon(Icons.Default.List, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(step.assetName.uppercase(), color = DukeYellow, fontWeight = FontWeight.Black, fontSize = 12.sp)
                }
                IconButton(onClick = onDelete, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red.copy(alpha = 0.7f), modifier = Modifier.size(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Middle Row: Core Controls (Order, Sound, Loops, Mirror, Rev)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Reorder controls grouped
                Row {
                    IconButton(onClick = onMoveUp, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Up", tint = Color.White)
                    }
                    IconButton(onClick = onMoveDown, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Down", tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Sound Picker
                IconButton(
                    onClick = onPickSound, 
                    modifier = Modifier
                        .size(32.dp)
                        .background(if (step.soundResName != null) DukeYellow.copy(alpha = 0.2f) else Color.Transparent, CircleShape)
                ) {
                    Icon(
                        Icons.Default.Notifications, 
                        contentDescription = "Sound", 
                        tint = if (step.soundResName != null) DukeYellow else Color.White.copy(alpha = 0.4f),
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Loop Counter
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(4.dp))) {
                    IconButton(onClick = { onUpdate(step.copy(loopCount = (step.loopCount - 1).coerceAtLeast(1))) }, modifier = Modifier.size(24.dp)) {
                        Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null, tint = Color.White)
                    }
                    Text("${step.loopCount}", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    IconButton(onClick = { onUpdate(step.copy(loopCount = step.loopCount + 1)) }, modifier = Modifier.size(24.dp)) {
                        Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Mirror & Reverse
                IconButton(onClick = { onUpdate(step.copy(isMirrored = !step.isMirrored)) }, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Default.Refresh, contentDescription = "Mirror", tint = if (step.isMirrored) DukeYellow else Color.White.copy(alpha = 0.3f), modifier = Modifier.size(18.dp))
                }
                IconButton(onClick = { onUpdate(step.copy(isReversed = !step.isReversed)) }, modifier = Modifier.size(28.dp)) {
                    Icon(
                        Icons.Default.PlayArrow, 
                        contentDescription = "Reverse", 
                        tint = if (step.isReversed) DukeYellow else Color.White.copy(alpha = 0.3f), 
                        modifier = Modifier.size(18.dp).graphicsLayer { rotationY = if (step.isReversed) 180f else 0f }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Bottom Row: Surgical Controls (Full width scrollable if needed)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SurgicalControl(label = "START", value = step.startFrame, modifier = Modifier.weight(1f), onValueChange = { onUpdate(step.copy(startFrame = it.coerceAtLeast(0))) })
                SurgicalControl(label = "COUNT", value = step.frameCount, modifier = Modifier.weight(1f), onValueChange = { onUpdate(step.copy(frameCount = it.coerceAtLeast(1))) })
                SurgicalControl(label = "DUR", value = step.durationMs, step = 50, modifier = Modifier.weight(1f), onValueChange = { onUpdate(step.copy(durationMs = it.coerceAtLeast(50))) })
            }
        }
    }
}

@Composable
fun SurgicalControl(label: String, value: Int, modifier: Modifier = Modifier, step: Int = 1, onValueChange: (Int) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically, 
        modifier = modifier
            .background(Color.Black.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
            .padding(2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = DukeYellow, fontSize = 7.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { onValueChange(value - step) }, modifier = Modifier.size(18.dp)) {
                Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
            Text("$value", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            IconButton(onClick = { onValueChange(value + step) }, modifier = Modifier.size(18.dp)) {
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        }
    }
}

@Composable
fun CreationsGrid(searchQuery: String, gridColumns: Int = 2, onEditSequence: (List<SequenceStep>) -> Unit) {
    val context = LocalContext.current
    var savedSequences by remember { mutableStateOf(SettingsManager.getSequences(context)) }
    var showImportDialog by remember { mutableStateOf(false) }
    var importJson by remember { mutableStateOf("") }
    
    val filtered = savedSequences.filter { it.key.fuzzyMatch(searchQuery) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Backup Controls
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { showImportDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = DukeGray),
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("IMPORT", fontSize = 10.sp)
            }
            
            Button(
                onClick = {
                    val json = SettingsManager.exportBackup(context)
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, json)
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, "Export Creations Backup")
                    context.startActivity(shareIntent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = DukeYellow),
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Share, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("BACKUP", color = Color.Black, fontSize = 10.sp)
            }
        }

        if (showImportDialog) {
            AlertDialog(
                onDismissRequest = { showImportDialog = false },
                title = { Text("Import Backup", color = DukeYellow) },
                containerColor = DukeDark,
                text = {
                    Column {
                        Text("Paste your backup JSON here:", color = Color.Gray, fontSize = 12.sp)
                        TextField(
                            value = importJson,
                            onValueChange = { importJson = it },
                            modifier = Modifier.fillMaxWidth().height(150.dp),
                            colors = TextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
                        )
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        if (SettingsManager.importBackup(context, importJson)) {
                            savedSequences = SettingsManager.getSequences(context)
                            showImportDialog = false
                            importJson = ""
                        }
                    }, colors = ButtonDefaults.buttonColors(containerColor = DukeYellow)) {
                        Text("RESTORE", color = Color.Black)
                    }
                }
            )
        }

        if (filtered.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("No creations saved yet.\nBuild one in the Sequencer!", color = Color.Gray, textAlign = TextAlign.Center)
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(gridColumns),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filtered.keys.toList()) { name ->
                    val sequence = filtered[name]!!
                    CreationCard(
                        name = name,
                        sequence = sequence,
                        onEdit = { onEditSequence(sequence) },
                        onDelete = {
                            SettingsManager.deleteSequence(context, name)
                            savedSequences = SettingsManager.getSequences(context)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CreationCard(name: String, sequence: List<SequenceStep>, onEdit: () -> Unit, onDelete: () -> Unit) {
    var isPlaying by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DukeGray.copy(alpha = 0.6f)),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, DukeGray)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(name.uppercase(), color = DukeYellow, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                    Text("${sequence.size} steps | ${sequence.sumOf { it.durationMs * it.loopCount }}ms total", color = Color.Gray, fontSize = 10.sp)
                }
                Row {
                    IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.White) }
                    IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red.copy(alpha = 0.6f)) }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Large Preview Box (same as Sequencer)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.Black.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                SequenceSprite(
                    sequence = sequence,
                    isPlaying = isPlaying,
                    onFinished = { isPlaying = false },
                    modifier = Modifier.fillMaxSize()
                )
                
                IconButton(
                    onClick = { isPlaying = !isPlaying },
                    modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp)
                ) {
                    Icon(
                        if (isPlaying) Icons.Default.Close else Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = DukeYellow,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SoundPickerDialog(onDismiss: () -> Unit, onSoundSelected: (String) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val filteredSounds = SoundRegistry.sounds.filter { it.text.fuzzyMatch(searchQuery) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("PICK A SOUND", color = DukeYellow, fontWeight = FontWeight.ExtraBold) },
        containerColor = DukeDark,
        text = {
            Column {
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search sound...") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    colors = TextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
                )
                LazyColumn(modifier = Modifier.height(300.dp)) {
                    items(filteredSounds) { sound ->
                        Text(
                            text = sound.text,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSoundSelected(sound.resName) }
                                .padding(12.dp)
                        )
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("CANCEL", color = Color.Gray) } }
    )
}

@Composable
fun AssetPickerDialog(onDismiss: () -> Unit, onAssetSelected: (String) -> Unit) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    
    val animations = remember {
        val root = context.assets.list("animations")?.filter { it.endsWith(".json") }?.map { it.removeSuffix(".json") } ?: emptyList()
        val monsters = context.assets.list("animations/monsters")?.filter { it.endsWith(".json") }?.map { "monsters/" + it.removeSuffix(".json") } ?: emptyList()
        (root + monsters).sorted()
    }

    val filtered = animations.filter { it.fuzzyMatch(searchQuery) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("SELECT ANIMATION", color = DukeYellow, fontWeight = FontWeight.ExtraBold) },
        containerColor = DukeDark,
        text = {
            Column {
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search animation...") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    colors = TextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
                )
                LazyColumn(modifier = Modifier.height(400.dp)) {
                    items(filtered) { asset ->
                        Text(
                            text = asset.split("/").last().replace("_", " ").uppercase(),
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onAssetSelected(asset) }
                                .padding(12.dp)
                        )
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("CANCEL", color = Color.Gray) } }
    )
}


@Composable
fun ExportDialog(sequence: List<SequenceStep>, onDismiss: () -> Unit) {
    val json = Gson().toJson(sequence)
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Export Sequence", color = DukeYellow) },
        containerColor = DukeDark,
        text = {
            Column {
                Text("Copy this JSON into your mapping:", color = Color.Gray, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
                SelectionContainer {
                    Text(
                        json,
                        color = Color.White,
                        modifier = Modifier
                            .background(Color.Black, RoundedCornerShape(4.dp))
                            .padding(8.dp)
                            .fillMaxWidth(),
                        fontSize = 10.sp
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("OK", color = DukeYellow) }
        }
    )
}

@Composable
fun SequenceSprite(
    sequence: List<SequenceStep>,
    isPlaying: Boolean,
    loopMode: SequenceLoopMode = SequenceLoopMode.NONE,
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentStepIndex by remember { mutableStateOf(0) }
    var currentLoopCount by remember { mutableStateOf(0) }
    val context = LocalContext.current
    
    if (isPlaying && sequence.isNotEmpty()) {
        val currentStep = sequence[currentStepIndex]
        
        LaunchedEffect(currentStepIndex, currentLoopCount, isPlaying) {
            // Trigger sound if present
            currentStep.soundResName?.let { resName ->
                val resId = context.resources.getIdentifier(resName, "raw", context.packageName)
                if (resId != 0) {
                    MediaPlayer.create(context, resId).start()
                }
            }
            
            delay(currentStep.durationMs.toLong())
            if (currentLoopCount + 1 < currentStep.loopCount) {
                currentLoopCount++
            } else {
                if (loopMode == SequenceLoopMode.ONE) {
                    // Repeat current step indefinitely
                    currentLoopCount = 0
                } else if (currentStepIndex + 1 < sequence.size) {
                    currentStepIndex++
                    currentLoopCount = 0
                } else {
                    if (loopMode == SequenceLoopMode.ALL) {
                        currentStepIndex = 0
                        currentLoopCount = 0
                    } else {
                        onFinished()
                        currentStepIndex = 0
                        currentLoopCount = 0
                    }
                }
            }
        }

        AnimatedSprite(
            assetBase = sequence[currentStepIndex].assetName,
            isPlaying = true,
            isLooping = true, // We handle the loops externally
            isMirrored = sequence[currentStepIndex].isMirrored,
            isReversed = sequence[currentStepIndex].isReversed,
            startFrameOverride = sequence[currentStepIndex].startFrame,
            frameCountOverride = sequence[currentStepIndex].frameCount,
            durationOverride = sequence[currentStepIndex].durationMs,
            modifier = modifier
        )
    } else {
        // Show static first frame
        if (sequence.isNotEmpty()) {
            AnimatedSprite(
                assetBase = sequence[0].assetName,
                isPlaying = false,
                isMirrored = sequence[0].isMirrored,
                isReversed = sequence[0].isReversed,
                startFrameOverride = sequence[0].startFrame,
                frameCountOverride = sequence[0].frameCount,
                durationOverride = sequence[0].durationMs,
                modifier = modifier
            )
        }
    }
}

@Composable
fun ScannerGrid(searchQuery: String, sequence: List<SequenceStep>, gridColumns: Int = 2, onUpdateSequence: (List<SequenceStep>) -> Unit) {
    val context = LocalContext.current
    var editingAsset by remember { mutableStateOf<String?>(null) }
    
    // Navigation States
    var selectedCategory by remember { mutableStateOf("monsters") }
    var selectedMonster by remember { mutableStateOf("ALL") }
    var selectedSubDir by remember { mutableStateOf<String?>(null) }
    var isPreviewPlaying by remember { mutableStateOf(false) }
    var loopMode by remember { mutableStateOf(SequenceLoopMode.NONE) }

    // Dynamic Discovery of Categories
    val categories: List<String> = remember {
        try {
            val root = context.assets.list("animations") ?: emptyArray()
            root.filter { !it.contains(".") }.sorted()
        } catch (e: Exception) {
            listOf("monsters", "vacation")
        }
    }

    // Dynamic Discovery of Assets based on selection
    val animations: List<String> = remember(searchQuery, selectedCategory, selectedSubDir, selectedMonster) {
        try {
            val path = if (selectedSubDir != null) "animations/$selectedCategory/$selectedSubDir" else "animations/$selectedCategory"
            val allFiles = context.assets.list(path)
                ?.filter { it.endsWith(".json") }
                ?.map { if (selectedSubDir != null) "$selectedCategory/$selectedSubDir/${it.removeSuffix(".json")}" else "$selectedCategory/${it.removeSuffix(".json")}" }
                ?: emptyList()

            allFiles.filter { asset ->
                val fileName = asset.split("/").last()
                val matchesMonster = selectedMonster == "ALL" || fileName.startsWith(selectedMonster, ignoreCase = true)
                val matchesSearch = asset.fuzzyMatch(searchQuery)
                matchesMonster && matchesSearch
            }.sorted()
        } catch (e: Exception) {
            emptyList<String>()
        }
    }

    // Extract Monster names for sub-filtering
    val monsterNames: List<String> = remember(selectedCategory, selectedSubDir) {
        if (selectedCategory == "monsters" || (selectedCategory == "vacation" && selectedSubDir == "engine_brutes")) {
            try {
                val path = if (selectedSubDir != null) "animations/$selectedCategory/$selectedSubDir" else "animations/$selectedCategory"
                context.assets.list(path)
                    ?.filter { it.endsWith(".json") }
                    ?.map { 
                        val name = it.removeSuffix(".json")
                        if (name.contains("_")) {
                            val parts = name.split("_")
                            if (name.startsWith("pig_cop")) "pig_cop"
                            else if (name.startsWith("liz_troop")) "liz_troop"
                            else parts[0]
                        } else name
                    }
                    ?.distinct()
                    ?.sorted()
                    ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        } else emptyList()
    }

    if (editingAsset != null) {
        MetadataEditorDialog(
            assetBase = editingAsset!!,
            onDismiss = { editingAsset = null }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // --- Level 1: Main Category Tabs ---
        ScrollableTabRow(
            selectedTabIndex = categories.indexOf(selectedCategory).coerceAtLeast(0),
            containerColor = Color.Black.copy(alpha = 0.3f),
            contentColor = DukeYellow,
            edgePadding = 16.dp,
            divider = {},
            indicator = { tabPositions ->
                val idx = categories.indexOf(selectedCategory).coerceAtLeast(0)
                if (idx < tabPositions.size) {
                    TabRowDefaults.Indicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[idx]),
                        color = DukeYellow
                    )
                }
            }
        ) {
            categories.forEach { cat ->
                Tab(
                    selected = selectedCategory == cat,
                    onClick = { 
                        selectedCategory = cat
                        selectedSubDir = null
                        selectedMonster = "ALL"
                    },
                    text = { Text(cat.uppercase(), fontSize = 10.sp, fontWeight = FontWeight.Black) }
                )
            }
        }

        // --- Level 2 & 3: Sub-filtering Row ---
        val subDirs = remember(selectedCategory) {
            try {
                context.assets.list("animations/$selectedCategory")?.filter { !it.contains(".") } ?: emptyList()
            } catch (e: Exception) { emptyList<String>() }
        }

        if (subDirs.isNotEmpty() || monsterNames.isNotEmpty()) {
            LazyRow(
                modifier = Modifier.fillMaxWidth().background(Color.Black.copy(alpha = 0.2f)).padding(vertical = 4.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (subDirs.isNotEmpty()) {
                    item {
                        FilterChip(
                            selected = selectedSubDir == null,
                            onClick = { selectedSubDir = null; selectedMonster = "ALL" },
                            label = { Text("ALL", fontSize = 9.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = DukeYellow)
                        )
                    }
                    items(subDirs) { sub ->
                        FilterChip(
                            selected = selectedSubDir == sub,
                            onClick = { selectedSubDir = sub; selectedMonster = "ALL" },
                            label = { Text(sub.uppercase(), fontSize = 9.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = DukeYellow)
                        )
                    }
                }
                
                if (monsterNames.isNotEmpty()) {
                    item { Box(modifier = Modifier.width(1.dp).height(24.dp).background(Color.Gray.copy(alpha = 0.3f))) }
                    items(monsterNames) { name ->
                        FilterChip(
                            selected = selectedMonster == name,
                            onClick = { selectedMonster = name },
                            label = { Text(name.replace("_", " ").uppercase(), fontSize = 9.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color.White.copy(alpha = 0.3f))
                        )
                    }
                }
            }
        }

        // --- Asset Grid ---
        LazyVerticalGrid(
            columns = GridCells.Fixed(gridColumns),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(animations) { anim ->
                val count = sequence.count { it.assetName == anim }
                AnimationCard(
                    assetBase = anim, 
                    title = anim.split("/").last().replace("_", " ").uppercase(),
                    iterationCount = count,
                    onLongClick = { editingAsset = anim },
                    onAddClick = {
                        try {
                            val override = SettingsManager.getAssetMetadata(context, anim)
                            val newStep = if (override != null) {
                                SequenceStep(
                                    assetName = anim,
                                    durationMs = override.get("duration")?.asInt ?: 600,
                                    frameCount = override.get("frame_count")?.asInt ?: 4,
                                    startFrame = override.get("start_frame")?.asInt ?: 0,
                                    isReversed = override.get("is_reversed")?.asBoolean ?: false
                                )
                            } else {
                                val jsonString = context.assets.open("animations/$anim.json").bufferedReader().use { it.readText() }
                                val json = Gson().fromJson(jsonString, JsonObject::class.java)
                                SequenceStep(
                                    assetName = anim,
                                    durationMs = json.get("duration")?.asInt ?: 600,
                                    frameCount = json.get("frame_count")?.asInt ?: 4
                                )
                            }
                            onUpdateSequence(sequence.toMutableList().apply { add(newStep) })
                        } catch (e: Exception) {
                            onUpdateSequence(sequence.toMutableList().apply { add(SequenceStep(anim)) })
                        }
                    },
                    onRemoveClick = {
                        val lastIndex = sequence.findLast { it.assetName == anim }?.let { sequence.lastIndexOf(it) } ?: -1
                        if (lastIndex != -1) onUpdateSequence(sequence.toMutableList().apply { removeAt(lastIndex) })
                    }
                )
            }
        }

        // --- Professional Media Control Bar ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DukeDark.copy(alpha = 0.9f))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { isPreviewPlaying = !isPreviewPlaying },
                colors = ButtonDefaults.buttonColors(containerColor = DukeYellow),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(42.dp).weight(1f)
            ) {
                Icon(if (isPreviewPlaying) Icons.Default.Close else Icons.Default.PlayArrow, contentDescription = null, tint = Color.Black)
                Spacer(Modifier.width(8.dp))
                Text(if (isPreviewPlaying) "PAUSE" else "PLAY PREVIEW", color = Color.Black, fontWeight = FontWeight.Black, fontSize = 12.sp)
            }

            Button(
                onClick = { isPreviewPlaying = false },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.size(42.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                MediaStopIcon(Color.White)
            }

            IconButton(
                onClick = {
                    loopMode = when(loopMode) {
                        SequenceLoopMode.NONE -> SequenceLoopMode.ONE
                        SequenceLoopMode.ONE -> SequenceLoopMode.ALL
                        SequenceLoopMode.ALL -> SequenceLoopMode.NONE
                    }
                },
                modifier = Modifier.size(42.dp).background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
            ) {
                MediaRepeatIcon(
                    color = if (loopMode != SequenceLoopMode.NONE) DukeYellow else Color.White,
                    isOne = loopMode == SequenceLoopMode.ONE
                )
            }
        }
    }
    
    // Preview Logic
    if (isPreviewPlaying && sequence.isNotEmpty()) {
        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.8f)), contentAlignment = Alignment.Center) {
            SequenceSprite(
                sequence = sequence,
                isPlaying = true,
                loopMode = loopMode,
                onFinished = { if (loopMode == SequenceLoopMode.NONE) isPreviewPlaying = false },
                modifier = Modifier.size(300.dp)
            )
        }
    }
}

@Composable
fun MetadataEditorDialog(assetBase: String, onDismiss: () -> Unit) {
    val context = LocalContext.current
    var frameCount by remember { mutableStateOf("0") }
    var duration by remember { mutableStateOf("0") }
    var frameWidth by remember { mutableStateOf("0") }
    var frameHeight by remember { mutableStateOf("0") }
    var isLoaded by remember { mutableStateOf(false) }
    var showExport by remember { mutableStateOf(false) }
    var isMirroredPreview by remember { mutableStateOf(false) }
    var isReversedPreview by remember { mutableStateOf(false) }
    var startFrame by remember { mutableStateOf("0") }

    // Load initial data
    LaunchedEffect(assetBase) {
        try {
            // Check overrides first
            val override = SettingsManager.getAssetMetadata(context, assetBase)
            if (override != null) {
                frameCount = override.get("frame_count")?.asString ?: "1"
                duration = override.get("duration")?.asString ?: "600"
                frameWidth = override.get("frame_width")?.asString ?: "128"
                frameHeight = override.get("frame_height")?.asString ?: "128"
                startFrame = override.get("start_frame")?.asString ?: "0"
                isReversedPreview = override.get("is_reversed")?.asBoolean ?: false
            } else {
                val jsonString = context.assets.open("animations/$assetBase.json").bufferedReader().use { it.readText() }
                val json = Gson().fromJson(jsonString, JsonObject::class.java)
                if (frameCount == "0" || frameCount == "") frameCount = json.get("frame_count")?.asString ?: "1"
                if (duration == "0" || duration == "") duration = json.get("duration")?.asString ?: "600"
                if (frameWidth == "0" || frameWidth == "") frameWidth = json.get("frame_width")?.asString ?: "128"
                if (frameHeight == "0" || frameHeight == "") frameHeight = json.get("frame_height")?.asString ?: "128"
                startFrame = "0"
                isReversedPreview = false
            }
            isLoaded = true
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    if (showExport) {
        val resultJson = JsonObject().apply {
            addProperty("frame_count", frameCount.toIntOrNull() ?: 0)
            addProperty("frame_width", frameWidth.toIntOrNull() ?: 0)
            addProperty("frame_height", frameHeight.toIntOrNull() ?: 0)
            addProperty("duration", duration.toIntOrNull() ?: 0)
            addProperty("start_frame", startFrame.toIntOrNull() ?: 0)
            addProperty("is_reversed", isReversedPreview)
        }
        AlertDialog(
            onDismissRequest = { showExport = false },
            title = { Text("Export JSON", color = DukeYellow) },
            containerColor = DukeDark,
            text = {
                SelectionContainer {
                    Text(Gson().toJson(resultJson), color = Color.White, modifier = Modifier.background(Color.Black).padding(8.dp))
                }
            },
            confirmButton = { 
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val clipboardManager = androidx.compose.ui.platform.LocalClipboardManager.current
                    val annotatedString = androidx.compose.ui.text.AnnotatedString(Gson().toJson(resultJson))
                    
                    TextButton(onClick = { 
                        clipboardManager.setText(annotatedString)
                    }) {
                        Text("COPY JSON", color = DukeYellow)
                    }

                    Button(
                        onClick = { 
                            SettingsManager.saveAssetMetadata(context, assetBase, resultJson)
                            showExport = false 
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DukeYellow)
                    ) {
                        Text("APPLY & SAVE", color = Color.Black)
                    }
                }
            }
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text("METADATA EDITOR", color = DukeYellow, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                Text(assetBase.uppercase(), color = Color.Gray, fontSize = 10.sp)
            }
        },
        containerColor = DukeDark,
        text = {
            if (!isLoaded) {
                Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = DukeYellow)
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Preview Card (cloned from Sequencer)
                    Card(
                        modifier = Modifier.fillMaxWidth().height(150.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.6f)),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DukeGray)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            AnimatedSprite(
                                assetBase = assetBase,
                                isPlaying = true,
                                startFrameOverride = startFrame.toIntOrNull() ?: 0,
                                frameCountOverride = frameCount.toIntOrNull(),
                                durationOverride = duration.toIntOrNull(),
                                isMirrored = isMirroredPreview,
                                isReversed = isReversedPreview,
                                modifier = Modifier.fillMaxSize()
                            )
                            
                            // Toggles Overlay
                            Row(modifier = Modifier.align(Alignment.TopEnd).padding(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                IconButton(
                                    onClick = { isReversedPreview = !isReversedPreview }
                                ) {
                                    Icon(
                                        Icons.Default.PlayArrow, 
                                        contentDescription = "Reverse Preview", 
                                        tint = if (isReversedPreview) DukeYellow else Color.White.copy(alpha = 0.5f),
                                        modifier = Modifier.graphicsLayer { rotationY = 180f }
                                    )
                                }
                                IconButton(
                                    onClick = { isMirroredPreview = !isMirroredPreview }
                                ) {
                                    Icon(
                                        Icons.Default.Refresh, 
                                        contentDescription = "Mirror Preview", 
                                        tint = if (isMirroredPreview) DukeYellow else Color.White.copy(alpha = 0.5f)
                                    )
                                }
                            }
                        }
                    }

                    Text("ANIMATION METADATA", color = DukeYellow, fontSize = 10.sp, fontWeight = FontWeight.Bold)

                    // Card-based controls (cloned from Sequencer)
                    MetadataCardItem(
                        label = "FRAME COUNT", 
                        value = frameCount, 
                        onDecrement = { frameCount = (frameCount.toIntOrNull()?.minus(1)?.coerceAtLeast(1) ?: 1).toString() },
                        onIncrement = { frameCount = (frameCount.toIntOrNull()?.plus(1) ?: 1).toString() }
                    )
                    
                    MetadataCardItem(
                        label = "DURATION (ms)", 
                        value = duration, 
                        onDecrement = { duration = (duration.toIntOrNull()?.minus(50)?.coerceAtLeast(50) ?: 50).toString() },
                        onIncrement = { duration = (duration.toIntOrNull()?.plus(50) ?: 50).toString() }
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetadataCardItem(
                            label = "START FRAME", 
                            value = startFrame, 
                            onDecrement = { startFrame = (startFrame.toIntOrNull()?.minus(1)?.coerceAtLeast(0) ?: 0).toString() },
                            onIncrement = { startFrame = (startFrame.toIntOrNull()?.plus(1) ?: 1).toString() },
                            modifier = Modifier.weight(1f)
                        )
                        MetadataCardItem(
                            label = "SLICE COUNT", 
                            value = frameCount, 
                            onDecrement = { frameCount = (frameCount.toIntOrNull()?.minus(1)?.coerceAtLeast(1) ?: 1).toString() },
                            onIncrement = { frameCount = (frameCount.toIntOrNull()?.plus(1) ?: 1).toString() },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetadataCardItem(
                            label = "WIDTH", 
                            value = frameWidth, 
                            onDecrement = { frameWidth = (frameWidth.toIntOrNull()?.minus(4)?.coerceAtLeast(4) ?: 4).toString() },
                            onIncrement = { frameWidth = (frameWidth.toIntOrNull()?.plus(4) ?: 4).toString() },
                            modifier = Modifier.weight(1f)
                        )
                        MetadataCardItem(
                            label = "HEIGHT", 
                            value = frameHeight, 
                            onDecrement = { frameHeight = (frameHeight.toIntOrNull()?.minus(4)?.coerceAtLeast(4) ?: 4).toString() },
                            onIncrement = { frameHeight = (frameHeight.toIntOrNull()?.plus(4) ?: 4).toString() },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = DukeGray),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("CANCEL", color = Color.White)
                }
                Button(
                    onClick = { showExport = true },
                    colors = ButtonDefaults.buttonColors(containerColor = DukeYellow),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("EXPORT JSON", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }
        }
    )
}

@Composable
fun MetadataCardItem(
    label: String, 
    value: String, 
    onDecrement: () -> Unit, 
    onIncrement: () -> Unit, 
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DukeGray.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label, 
                color = DukeYellow, 
                fontWeight = FontWeight.ExtraBold, 
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = onDecrement, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null, tint = Color.White)
                }
                Text(
                    text = value,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
                IconButton(onClick = onIncrement, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.White)
                }
            }
        }
    }
}

data class TestSpec(val text: String, val anim: String, val isLoop: Boolean, val image: String, val resName: String)


@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun AnimationCard(
    assetBase: String, 
    title: String, 
    iterationCount: Int = 0,
    onClick: () -> Unit = {},
    onLongClick: () -> Unit = {},
    onAddClick: (() -> Unit)? = null,
    onRemoveClick: (() -> Unit)? = null
) {
    var isPlaying by remember { mutableStateOf(false) }
    var isLoopingOverride by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .combinedClickable(
                onClick = {
                    onClick()
                    if (isPlaying) {
                        isPlaying = false
                    } else {
                        isPlaying = true
                        isLoopingOverride = true
                    }
                },
                onLongClick = onLongClick
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DukeGray.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, DukeGray)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Sprite Preview
            Column(
                modifier = Modifier.fillMaxSize().padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    AnimatedSprite(
                        assetBase = assetBase,
                        isPlaying = isPlaying,
                        isLooping = isLoopingOverride,
                        onAnimationEnd = { isPlaying = false },
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (isPlaying) "PAUSE" else "PLAY",
                    color = DukeYellow.copy(alpha = 0.5f),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(title, color = DukeYellow, fontWeight = FontWeight.Bold, fontSize = 12.sp, maxLines = 1)
            }

            // Interaction Overlay
            if (onAddClick != null) {
                Row(
                    modifier = Modifier.align(Alignment.TopEnd).padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (iterationCount > 0 && onRemoveClick != null) {
                        IconButton(onClick = onRemoveClick, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Default.Close, contentDescription = "Remove", tint = Color.Red, modifier = Modifier.size(16.dp))
                        }
                        Text(
                            text = iterationCount.toString(),
                            color = DukeYellow,
                            fontWeight = FontWeight.Black,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                    }
                    IconButton(onClick = onAddClick, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.Green, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedSprite(
    assetBase: String, 
    isPlaying: Boolean, 
    isLooping: Boolean = true,
    onAnimationEnd: () -> Unit = {},
    modifier: Modifier = Modifier,
    frameCountOverride: Int? = null,
    startFrameOverride: Int = 0,
    durationOverride: Int? = null,
    isMirrored: Boolean = false,
    isReversed: Boolean = false
) {
    val context = LocalContext.current
    var currentFrame by remember { mutableStateOf(0) }
    var totalFrames by remember { mutableStateOf(1) }
    var frameWidth by remember { mutableStateOf(0) }
    var frameHeight by remember { mutableStateOf(0) }
    var duration by remember { mutableStateOf(1000) }
    var spriteSheet by remember { mutableStateOf<ImageBitmap?>(null) }

    // Load assets
    LaunchedEffect(assetBase, frameCountOverride, durationOverride) {
        try {
            val inputStream = context.assets.open("animations/$assetBase.png")
            val bitmap = BitmapFactory.decodeStream(inputStream)
            spriteSheet = bitmap.asImageBitmap()

            // Check overrides first
            val override = SettingsManager.getAssetMetadata(context, assetBase)
            if (override != null) {
                totalFrames = frameCountOverride ?: override.get("frame_count").asInt
                frameWidth = override.get("frame_width").asInt
                frameHeight = override.get("frame_height").asInt
                duration = durationOverride ?: override.get("duration").asInt
            } else {
                val jsonStream = context.assets.open("animations/$assetBase.json")
                val jsonReader = InputStreamReader(jsonStream)
                val json = Gson().fromJson(jsonReader, JsonObject::class.java)
                
                totalFrames = frameCountOverride ?: json.get("frame_count").asInt
                frameWidth = json.get("frame_width").asInt
                frameHeight = json.get("frame_height").asInt
                duration = durationOverride ?: json.get("duration").asInt
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Animation Loop
    LaunchedEffect(isPlaying, totalFrames, isLooping, duration, startFrameOverride, frameCountOverride, isReversed) {
        if (isPlaying && totalFrames > 0) {
            val actualFrameCount = frameCountOverride ?: totalFrames
            val frameDelay = (duration / actualFrameCount).toLong().coerceAtLeast(16L)
            
            // Initialize frame
            currentFrame = if (isReversed) startFrameOverride + actualFrameCount - 1 else startFrameOverride
            
            while (true) {
                delay(frameDelay)
                if (isReversed) {
                    currentFrame = if (currentFrame > startFrameOverride) currentFrame - 1 else startFrameOverride + actualFrameCount - 1
                } else {
                    currentFrame = ((currentFrame - startFrameOverride + 1) % actualFrameCount) + startFrameOverride
                }
                
                if (!isLooping && ((!isReversed && currentFrame == startFrameOverride) || (isReversed && currentFrame == startFrameOverride + actualFrameCount - 1))) {
                    onAnimationEnd()
                    break
                }
            }
        } else {
            currentFrame = if (isReversed) startFrameOverride + (frameCountOverride ?: 1) - 1 else startFrameOverride
        }
    }

    Box(modifier = modifier.graphicsLayer { 
        scaleX = if (isMirrored) -1f else 1f
    }, contentAlignment = Alignment.Center) {
        spriteSheet?.let { sheet ->
            if (frameWidth > 0 && frameHeight > 0) {
                androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                    val canvasWidth = size.width
                    val canvasHeight = size.height
                    
                    // Calculate scale to fit while preserving aspect ratio
                    val scaleX_fit = canvasWidth / frameWidth
                    val scaleY_fit = canvasHeight / frameHeight
                    val scale = minOf(scaleX_fit, scaleY_fit)
                    
                    val dstWidth = frameWidth * scale
                    val dstHeight = frameHeight * scale
                    
                    // Center the sprite
                    val offsetX = (canvasWidth - dstWidth) / 2
                    val offsetY = (canvasHeight - dstHeight) / 2

                    val srcOffset = IntOffset(currentFrame * frameWidth, 0)
                    val srcSize = IntSize(frameWidth, frameHeight)
                    val dstOffset = IntOffset(offsetX.toInt(), offsetY.toInt())
                    val dstSize = IntSize(dstWidth.toInt(), dstHeight.toInt())
                    
                    drawImage(
                        image = sheet,
                        srcOffset = srcOffset,
                        srcSize = srcSize,
                        dstOffset = dstOffset,
                        dstSize = dstSize,
                        filterQuality = androidx.compose.ui.graphics.FilterQuality.None
                    )
                }
            }
        }
    }
}
