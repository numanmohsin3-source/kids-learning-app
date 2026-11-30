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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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

@Composable
fun AbcScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var selectedLetter by remember { mutableStateOf<AlphabetLetter?>(null) }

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
            // Clean Top Header (Buttons moved to bottom per user request!)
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
                        text = "Tap any letter to see magical moving objects!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFE17055)
                    )
                }
            }

            // Grid of 26 Bouncing Letters (Left-to-Right LTR)
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                LazyVerticalGrid(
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
                            onClick = {
                                voiceEngine.playPopSound()
                                selectedLetter = item
                            }
                        )
                    }
                }
            }

            // Bottom Navigation & Sound Control Bar (Shifted to bottom!)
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
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Back Button (Bottom Left)
                    IconButton(
                        onClick = {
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

                    Surface(
                        color = Color(0xFFFFECEC),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "⭐ Baby Tution ABC 🎈",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFD63031),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }

                    // Sound / Sing Along Button (Bottom Right)
                    IconButton(
                        onClick = {
                            voiceEngine.playCheerSound()
                            voiceEngine.speakCute("A B C D E F G! Sing along with me!")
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
