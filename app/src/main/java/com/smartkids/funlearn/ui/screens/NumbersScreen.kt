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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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

@Composable
fun NumbersScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var selectedRangeIndex by remember { mutableIntStateOf(0) } // 0: 1-20, 1: 21-50, 2: 51-100
    var selectedNumber by remember { mutableStateOf<NumberItem?>(null) }

    val displayedNumbers = remember(selectedRangeIndex) {
        when (selectedRangeIndex) {
            0 -> NumbersData.numbers.take(20)
            1 -> NumbersData.numbers.drop(20).take(30)
            else -> NumbersData.numbers.drop(50)
        }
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
                        text = "Numbers 1 to 100 🔢",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF2C3E50)
                    )
                    Text(
                        text = "۱ سے ۱۰۰ تک گنتی اور کھلونے",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE17055)
                    )
                }
            }

            // Range Switcher Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                val ranges = listOf("1 - 20 (🧸 Toys)", "21 - 50", "51 - 100")
                ranges.forEachIndexed { idx, label ->
                    FilterChip(
                        selected = selectedRangeIndex == idx,
                        onClick = {
                            voiceEngine.playPopSound()
                            selectedRangeIndex = idx
                        },
                        label = {
                            Text(
                                text = label,
                                fontWeight = if (selectedRangeIndex == idx) FontWeight.Black else FontWeight.Medium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFFE17055),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // Grid of Numbers (Left-to-Right LTR)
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
                    itemsIndexed(displayedNumbers) { index, item ->
                        BouncingLetterTile(
                            primaryText = item.number.toString(),
                            secondaryText = "${item.englishName} (${item.urduName})",
                            emoji = if (item.number <= 20) item.countingEmoji else item.urduNumber,
                            colorHex = item.colorHex,
                            index = index,
                            onClick = {
                                voiceEngine.playPopSound()
                                voiceEngine.spellEnglishWord(item.number.toString(), item.englishName)
                                selectedNumber = item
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
                            .background(Color(0xFFFDCB6E), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Surface(
                        color = Color(0xFFFFF9E6),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "⭐ Baby Tution 123 🔢",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFE17055),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }

                    // Count along sound button (Bottom Right)
                    IconButton(
                        onClick = {
                            voiceEngine.playCheerSound()
                            voiceEngine.speakCute("1, 2, 3, 4, 5! Let's count all numbers together!")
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
                            voiceEngine.spellEnglishWord(item.number.toString(), item.englishName)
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

                Spacer(modifier = Modifier.height(12.dp))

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
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFFD63031),
                        letterSpacing = 1.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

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
                            .height(150.dp),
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

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = baseColor),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(48.dp)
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
