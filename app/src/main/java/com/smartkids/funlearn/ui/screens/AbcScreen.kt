package com.smartkids.funlearn.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.AlphabetData
import com.smartkids.funlearn.data.AlphabetLetter
import com.smartkids.funlearn.ui.components.AnimatedObjectTheater
import com.smartkids.funlearn.ui.components.BouncingLetterTile
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

@Composable
fun AbcScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var selectedLetter by remember { mutableStateOf<AlphabetLetter?>(null) }
    var isAutoPlaying by remember { mutableStateOf(false) }
    var activePlayingIndex by remember { mutableStateOf<Int?>(null) }
    val gridState = rememberLazyGridState()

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
        val list = AlphabetData.letters
        for (idx in list.indices) {
            if (!isAutoPlaying) break
            activePlayingIndex = idx
            gridState.animateScrollToItem(idx)
            val item = list[idx]
            suspendCancellableCoroutine { cont ->
                voiceEngine.speakSlowToken(item.letter) {
                    if (cont.isActive) cont.resume(Unit)
                }
                cont.invokeOnCancellation { voiceEngine.stopSpeaking() }
            }
            if (!isAutoPlaying) break
            delay(420L)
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
                    colors = listOf(Color(0xFFFFECEC), Color(0xFFFFF4EB), Color(0xFFFFECEC))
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
                        text = "English ABC 🍎",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF2C3E50)
                    )
                    Text(
                        text = "Tap Play to listen A, B, C... or tap any letter!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFE17055)
                    )
                }
            }

            // Grid of 26 Bouncing Letters (Left-to-Right LTR)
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
                    itemsIndexed(AlphabetData.letters) { index, item ->
                        BouncingLetterTile(
                            primaryText = item.letter,
                            secondaryText = item.word,
                            emoji = item.emoji,
                            colorHex = item.colorHex,
                            index = index,
                            isHighlighted = activePlayingIndex == index,
                            onClick = {
                                isAutoPlaying = false
                                voiceEngine.playPopSound()
                                selectedLetter = item
                            }
                        )
                    }
                }
            }

            // Bottom Control Bar with Play/Stop Auto-Read Button!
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
                            .background(Color(0xFFFF7675), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    // Prominent Play / Stop Auto-Read Button
                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            if (isAutoPlaying) {
                                isAutoPlaying = false
                                voiceEngine.stopSpeaking()
                            } else {
                                selectedLetter = null
                                isAutoPlaying = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isAutoPlaying) Color(0xFFD63031) else Color(0xFF00B894)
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
                            text = if (isAutoPlaying) "Stop" else "Play A-Z",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }

                    // Sound / Song Button (Bottom Right)
                    IconButton(
                        onClick = {
                            isAutoPlaying = false
                            voiceEngine.playCheerSound()
                            voiceEngine.speakCute("A, B, C, D, E, F, G! Let's learn ABC!")
                        },
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFFECA57), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Song",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }

        // Animated Object Theater Dialog on Letter Click!
        selectedLetter?.let { letterItem ->
            AnimatedObjectTheater(
                letter = letterItem.letter,
                objects = letterItem.items,
                colorHex = letterItem.colorHex,
                voiceEngine = voiceEngine,
                onDismiss = {
                    selectedLetter = null
                }
            )
        }
    }
}
