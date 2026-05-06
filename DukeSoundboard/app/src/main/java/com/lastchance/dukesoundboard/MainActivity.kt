package com.lastchance.dukesoundboard

import android.content.Context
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.selection.SelectionContainer

// --- Fuzzy Search Extension ---
fun String.fuzzyMatch(query: String): Boolean {
    if (query.isEmpty()) return true
    var queryIdx = 0
    val target = this.lowercase()
    val q = query.lowercase()
    for (char in target) {
        if (char == q[queryIdx]) {
            queryIdx++
            if (queryIdx == q.length) return true
        }
    }
    return false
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
                        text = {
                            Text(
                                category.label,
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp,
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
                SoundCategory.SHOWROOM -> ShowroomGrid(searchQuery)
                SoundCategory.SCANNER -> ScannerGrid(searchQuery)
                SoundCategory.LAB -> LabGrid(searchQuery, onSoundClick = { playSound(it) }, onSoundStop = { stopSound() })
                SoundCategory.SEQUENCER -> SequencerGrid()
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
                            columns = GridCells.Fixed(2),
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
                        columns = GridCells.Fixed(2),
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
    val durationMs: Long = 600,
    val loopCount: Int = 1,
    val isMirrored: Boolean = false
)

enum class SoundCategory(val label: String) {
    FAVORITES("FAVORITES"),
    THE_KING("THE KING"),
    BABES("BABES"),
    ALIEN_SCUM("ALIEN SCUM"),
    KABOOM("KABOOM"),
    SHOWROOM("SHOWROOM"),
    SCANNER("SCANNER"),
    LAB("LAB"),
    SEQUENCER("SEQUENCER")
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
fun ShowroomGrid(searchQuery: String) {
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
            columns = GridCells.Fixed(2),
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
fun LabGrid(searchQuery: String, onSoundClick: (Int) -> Unit, onSoundStop: () -> Unit) {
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
        columns = GridCells.Fixed(2),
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
fun SequencerGrid() {
    val context = LocalContext.current
    var currentSequence by remember { mutableStateOf(listOf<SequenceStep>()) }
    var showAssetPicker by remember { mutableStateOf(false) }
    var showExportDialog by remember { mutableStateOf(false) }
    var isPreviewPlaying by remember { mutableStateOf(false) }

    if (showAssetPicker) {
        AssetPickerDialog(
            onDismiss = { showAssetPicker = false },
            onAssetSelected = { asset ->
                currentSequence = currentSequence + SequenceStep(asset)
                showAssetPicker = false
            }
        )
    }

    if (showExportDialog) {
        ExportDialog(
            sequence = currentSequence,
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
                if (currentSequence.isEmpty()) {
                    Text("Empty Sequence", color = Color.Gray)
                } else {
                    SequenceSprite(
                        sequence = currentSequence,
                        isPlaying = isPreviewPlaying,
                        onFinished = { isPreviewPlaying = false },
                        modifier = Modifier.fillMaxSize()
                    )
                }
                
                // Play/Pause Overlay
                IconButton(
                    onClick = { isPreviewPlaying = !isPreviewPlaying },
                    modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp)
                ) {
                    Icon(
                        if (isPreviewPlaying) Icons.Default.Close else Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = DukeYellow
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Controls
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(
                onClick = { showAssetPicker = true },
                colors = ButtonDefaults.buttonColors(containerColor = DukeYellow),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black)
                Spacer(modifier = Modifier.width(4.dp))
                Text("ADD STEP", color = Color.Black, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { showExportDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = DukeGray),
                shape = RoundedCornerShape(8.dp),
                enabled = currentSequence.isNotEmpty()
            ) {
                Text("EXPORT JSON", color = DukeYellow)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Steps List
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(currentSequence.size) { index ->
                val step = currentSequence[index]
                SequenceStepItem(
                    step = step,
                    onDelete = { currentSequence = currentSequence.toMutableList().apply { removeAt(index) } },
                    onUpdate = { newStep -> 
                        currentSequence = currentSequence.toMutableList().apply { set(index, newStep) }
                    },
                    onMoveUp = {
                        if (index > 0) {
                            val list = currentSequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(index - 1, item)
                            currentSequence = list
                        }
                    },
                    onMoveDown = {
                        if (index < currentSequence.size - 1) {
                            val list = currentSequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(index + 1, item)
                            currentSequence = list
                        }
                    },
                    onMoveToTop = {
                        if (index > 0) {
                            val list = currentSequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(0, item)
                            currentSequence = list
                        }
                    },
                    onMoveToBottom = {
                        if (index < currentSequence.size - 1) {
                            val list = currentSequence.toMutableList()
                            val item = list.removeAt(index)
                            list.add(item) // Adds to the end of the current mutable list
                            currentSequence = list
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
    onMoveToBottom: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DukeGray.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Reorder Controls (Left Side)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(onClick = onMoveToTop, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Top", tint = DukeYellow)
                }
                IconButton(onClick = onMoveUp, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Up", tint = Color.White)
                }
                IconButton(onClick = onMoveDown, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Down", tint = Color.White)
                }
                IconButton(onClick = onMoveToBottom, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Bottom", tint = DukeYellow)
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(step.assetName.uppercase(), color = DukeYellow, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                Text("Loops: ${step.loopCount} | Dur: ${step.durationMs}ms", color = Color.Gray, fontSize = 9.sp)
            }
            
            // Loop Count Control
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { onUpdate(step.copy(isMirrored = !step.isMirrored)) }, modifier = Modifier.size(32.dp)) {
                    Icon(
                        Icons.Default.Refresh, 
                        contentDescription = "Mirror", 
                        tint = if (step.isMirrored) DukeYellow else Color.White.copy(alpha = 0.5f)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(onClick = { onUpdate(step.copy(loopCount = (step.loopCount - 1).coerceAtLeast(1))) }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null, tint = Color.White)
                }
                Text("${step.loopCount}", color = Color.White, fontSize = 12.sp)
                IconButton(onClick = { onUpdate(step.copy(loopCount = step.loopCount + 1)) }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.White)
                }
            }

            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red.copy(alpha = 0.7f))
            }
        }
    }
}

@Composable
fun AssetPickerDialog(onDismiss: () -> Unit, onAssetSelected: (String) -> Unit) {
    val context = LocalContext.current
    val animations = remember {
        val root = context.assets.list("animations")?.filter { it.endsWith(".json") }?.map { it.removeSuffix(".json") } ?: emptyList()
        val monsters = context.assets.list("animations/monsters")?.filter { it.endsWith(".json") }?.map { "monsters/" + it.removeSuffix(".json") } ?: emptyList()
        (root + monsters).sorted()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Animation", color = DukeYellow) },
        containerColor = DukeDark,
        text = {
            LazyColumn(modifier = Modifier.height(400.dp)) {
                items(animations) { anim ->
                    Text(
                        text = anim,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onAssetSelected(anim) }
                            .padding(12.dp),
                        color = Color.White
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("CANCEL", color = DukeYellow) }
        }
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
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentStepIndex by remember { mutableStateOf(0) }
    var currentLoopCount by remember { mutableStateOf(0) }
    
    if (isPlaying && sequence.isNotEmpty()) {
        val currentStep = sequence[currentStepIndex]
        
        LaunchedEffect(currentStepIndex, currentLoopCount, isPlaying) {
            delay(currentStep.durationMs)
            
            val nextLoop = currentLoopCount + 1
            if (nextLoop < currentStep.loopCount) {
                currentLoopCount = nextLoop
            } else {
                currentLoopCount = 0
                val nextStep = currentStepIndex + 1
                if (nextStep < sequence.size) {
                    currentStepIndex = nextStep
                } else {
                    currentStepIndex = 0 // Loop the whole sequence
                }
            }
        }

        AnimatedSprite(
            assetBase = sequence[currentStepIndex].assetName,
            isPlaying = true,
            isLooping = true, // We handle the loops externally
            isMirrored = sequence[currentStepIndex].isMirrored,
            modifier = modifier
        )
    } else {
        // Show static first frame
        if (sequence.isNotEmpty()) {
            AnimatedSprite(
                assetBase = sequence[0].assetName,
                isPlaying = false,
                modifier = modifier
            )
        }
    }
}

@Composable
fun ScannerGrid(searchQuery: String) {
    val context = LocalContext.current
    var editingAsset by remember { mutableStateOf<String?>(null) }
    
    val animations = remember(searchQuery) { // Re-filter on search change
        try {
            val rootAnims = context.assets.list("animations")
                ?.filter { it.endsWith(".json") }
                ?.map { it.removeSuffix(".json") }
                ?: emptyList()

            val monsterAnims = context.assets.list("animations/monsters")
                ?.filter { it.endsWith(".json") }
                ?.map { "monsters/" + it.removeSuffix(".json") }
                ?: emptyList()

            (rootAnims + monsterAnims)
                .filter { it.fuzzyMatch(searchQuery) }
                .sorted()
        } catch (e: Exception) {
            emptyList<String>()
        }
    }

    if (editingAsset != null) {
        MetadataEditorDialog(
            assetBase = editingAsset!!,
            onDismiss = { editingAsset = null }
        )
    }

    if (animations.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No animations found in assets/animations", color = Color.Gray)
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(animations) { anim ->
                AnimationCard(
                    assetBase = anim, 
                    title = anim.replace("_", " ").uppercase(),
                    onLongClick = { editingAsset = anim }
                )
            }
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

    // Load initial data
    LaunchedEffect(assetBase) {
        try {
            val jsonString = context.assets.open("animations/$assetBase.json").bufferedReader().use { it.readText() }
            val json = Gson().fromJson(jsonString, JsonObject::class.java)
            if (frameCount == "0" || frameCount == "") frameCount = json.get("frame_count")?.asString ?: "1"
            if (duration == "0" || duration == "") duration = json.get("duration")?.asString ?: "600"
            if (frameWidth == "0" || frameWidth == "") frameWidth = json.get("frame_width")?.asString ?: "128"
            if (frameHeight == "0" || frameHeight == "") frameHeight = json.get("frame_height")?.asString ?: "128"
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
            confirmButton = { TextButton(onClick = { showExport = false }) { Text("OK", color = DukeYellow) } }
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
                                frameCountOverride = frameCount.toIntOrNull(),
                                durationOverride = duration.toIntOrNull(),
                                isMirrored = isMirroredPreview,
                                modifier = Modifier.fillMaxSize()
                            )
                            
                            // Mirror Toggle Button Overlay
                            IconButton(
                                onClick = { isMirroredPreview = !isMirroredPreview },
                                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                            ) {
                                Icon(
                                    Icons.Default.Refresh, 
                                    contentDescription = "Mirror Preview", 
                                    tint = if (isMirroredPreview) DukeYellow else Color.White.copy(alpha = 0.5f)
                                )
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
fun AnimationCard(assetBase: String, title: String, onLongClick: () -> Unit = {}) {
    var isPlaying by remember { mutableStateOf(false) }
    var isLoopingOverride by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .combinedClickable(
                onClick = {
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
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedSprite(
                assetBase = assetBase,
                isPlaying = isPlaying,
                isLooping = isLoopingOverride,
                onAnimationEnd = { isPlaying = false },
                modifier = Modifier.weight(1f).fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isPlaying) "PAUSE" else "PLAY",
                color = DukeYellow.copy(alpha = 0.5f),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Text(title, color = DukeYellow, fontWeight = FontWeight.Bold, fontSize = 12.sp)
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
    durationOverride: Int? = null,
    isMirrored: Boolean = false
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

            val jsonStream = context.assets.open("animations/$assetBase.json")
            val jsonReader = InputStreamReader(jsonStream)
            val json = Gson().fromJson(jsonReader, JsonObject::class.java)
            
            totalFrames = frameCountOverride ?: json.get("frame_count").asInt
            frameWidth = json.get("frame_width").asInt
            frameHeight = json.get("frame_height").asInt
            duration = durationOverride ?: json.get("duration").asInt
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Animation Loop
    LaunchedEffect(isPlaying, totalFrames, isLooping, duration) {
        if (isPlaying && totalFrames > 1) {
            val frameDelay = (duration / totalFrames).toLong().coerceAtLeast(16L)
            currentFrame = 0
            if (isLooping) {
                while (true) {
                    delay(frameDelay)
                    currentFrame = (currentFrame + 1) % totalFrames
                }
            } else {
                // One Shot logic
                for (i in 0 until totalFrames) {
                    currentFrame = i
                    delay(frameDelay)
                }
                onAnimationEnd()
            }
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
                        dstSize = dstSize
                    )
                }
            }
        }
    }
}
