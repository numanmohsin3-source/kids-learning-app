package com.smartkids.funlearn.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.NumberItem
import com.smartkids.funlearn.data.NumbersData
import com.smartkids.funlearn.ui.components.BouncingLetterTile
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

@Composable
fun NumbersScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var selectedNumber by remember { mutableStateOf<NumberItem?>(null) }
    var isAutoPlaying by remember { mutableStateOf(false) }
    var activePlayingIndex by remember { mutableStateOf<Int?>(null) }
    val gridState = rememberLazyGridState()

    val allNumbers = NumbersData.numbers

    DisposableEffect(Unit) {
        onDispose {
            isAutoPlaying = false
            voiceEngine.stopSpeaking()
        }
    }

    LaunchedEffect(isAutoPlaying) {
        if (!isAutoPlaying) {
            activePlayingIndex = null
            return@LaunchedEffect
        }
        for (idx in allNumbers.indices) {
            if (!isAutoPlaying) break
            activePlayingIndex = idx
            gridState.animateScrollToItem(idx)
            val item = allNumbers[idx]
            suspendCancellableCoroutine { cont ->
                voiceEngine.speakSlowToken(item.number.toString()) {
                    if (cont.isActive) cont.resume(Unit)
                }
                cont.invokeOnCancellation { voiceEngine.stopSpeaking() }
            }
            if (!isAutoPlaying) break
            delay(400L)
        }
        if (isAutoPlaying) {
            voiceEngine.playCheerSound()
        }
        isAutoPlaying = false
        activePlayingIndex = null
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF9E6), Color(0xFFFFECE0), Color(0xFFFFF4EB))
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Clean Top Header
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Counting 1 to 100 🔢",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF2C3E50)
                    )
                    Text(
                        text = "Tap Play to count 1, 2, 3... or scroll 1 to 100 👇",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE17055)
                    )
                }
            }

            // Continuous Scrollable Grid of Counting 1 to 100 (Left-to-Right LTR)
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                LazyVerticalGrid(
                    state = gridState,
                    columns = GridCells.Fixed(3),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    itemsIndexed(allNumbers) { index, item ->
                        BouncingLetterTile(
                            primaryText = item.number.toString(),
                            secondaryText = "${item.englishName} (${item.urduName})",
                            emoji = if (item.number <= 20) item.countingEmoji else item.urduNumber,
                            colorHex = item.colorHex,
                            index = index,
                            isHighlighted = activePlayingIndex == index,
                            onClick = {
                                isAutoPlaying = false
                                voiceEngine.playPopSound()
                                voiceEngine.speakWordOnly(item.englishName, "Urdu mein ${item.urduName}")
                                selectedNumber = item
                            }
                        )
                    }
                }
            }

            // Bottom Navigation, Play & Sound Control Bar
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(12.dp, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                color = Color.White,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Back Button (Bottom Left)
                    IconButton(
                        onClick = {
                            isAutoPlaying = false
                            voiceEngine.stopSpeaking()
                            voiceEngine.playPopSound()
                            onBack()
                        },
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFFDCB6E), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    // Prominent Play / Stop Counting 1-100 Button
                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            if (isAutoPlaying) {
                                isAutoPlaying = false
                                voiceEngine.stopSpeaking()
                            } else {
                                selectedNumber = null
                                isAutoPlaying = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isAutoPlaying) Color(0xFFD63031) else Color(0xFFE17055)
                        ),
                        shape = RoundedCornerShape(24.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = if (isAutoPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                            contentDescription = if (isAutoPlaying) "Stop" else "Play",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isAutoPlaying) "Stop" else "Play 1-100",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }

                    // Count along sound button (Bottom Right)
                    IconButton(
                        onClick = {
                            isAutoPlaying = false
                            voiceEngine.playCheerSound()
                            voiceEngine.speakCute("1, 2, 3, 4, 5! Let's count from 1 to 100 together!")
                        },
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFFF7675), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Sound",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }

        // Counting Dialog when number is tapped
        selectedNumber?.let { numItem ->
            NumberDetailDialog(
                item = numItem,
                voiceEngine = voiceEngine,
                onDismiss = {
                    voiceEngine.playPopSound()
                    selectedNumber = null
                }
            )
        }
    }
}

@Composable
fun NumberDetailDialog(
    item: NumberItem,
    voiceEngine: KidsVoiceEngine,
    onDismiss: () -> Unit
) {
    val baseColor = Color(item.colorHex)

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFFDF8))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            voiceEngine.speakWordOnly(item.englishName, "Urdu mein ${item.urduName}")
                        },
                        modifier = Modifier
                            .size(42.dp)
                            .background(baseColor, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Speak",
                            tint = Color.White
                        )
                    }

                    Text(
                        text = "Let's Count! 🌟",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = baseColor
                    )

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFFECEFF1), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Big Number Display
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = item.number.toString(),
                        fontSize = 46.sp,
                        fontWeight = FontWeight.Black,
                        color = baseColor
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Text(
                        text = "(${item.urduNumber})",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF636E72)
                    )
                }

                Text(
                    text = "${item.englishName} • اردو میں: ${item.urduName}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2D3436),
                    textAlign = TextAlign.Center
                )

                val spellingLetters = item.englishName.uppercase().filter { it.isLetter() }.map { it.toString() }.joinToString(" - ")
                if (spellingLetters.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "🔤 $spellingLetters",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFFD63031),
                        letterSpacing = 1.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Buttons: Speak Word OR Slow Spell
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            voiceEngine.speakWordOnly(item.englishName)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0984E3)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("🔊 Word", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            voiceEngine.speakSpellingOnly(item.englishName)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9F43)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("🔤 Spell", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Visual interactive counting items (for 1 to 20)
                if (item.number <= 20) {
                    Text(
                        text = "Tap any object to count! 👇",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    val cols = if (item.number <= 6) 3 else 4
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(cols),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(145.dp),
                        contentPadding = PaddingValues(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(item.number) { countIdx ->
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .background(Color.White, RoundedCornerShape(14.dp))
                                    .clickable {
                                        val countNum = countIdx + 1
                                        voiceEngine.playPopSound()
                                        voiceEngine.speakCute("$countNum!")
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item.countingEmoji,
                                    fontSize = 24.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = baseColor),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(46.dp)
                ) {
                    Text(
                        text = "Great Job! ⭐",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}
