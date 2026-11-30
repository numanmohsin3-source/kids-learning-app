package com.smartkids.funlearn.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.AlphabetData
import com.smartkids.funlearn.data.AlphabetLetter
import kotlin.random.Random

@Composable
fun QuizGameScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var score by remember { mutableIntStateOf(0) }
    var currentTarget by remember { mutableStateOf<AlphabetLetter?>(null) }
    var options by remember { mutableStateOf<List<AlphabetLetter>>(emptyList()) }
    var showSuccessAnimation by remember { mutableStateOf(false) }

    fun generateNewQuestion() {
        showSuccessAnimation = false
        val allLetters = AlphabetData.letters
        val target = allLetters[Random.nextInt(allLetters.size)]
        currentTarget = target

        val wrongs = allLetters.filter { it.letter != target.letter }.shuffled().take(3)
        options = (wrongs + target).shuffled()

        voiceEngine.speakCute("Find the letter ${target.letter}! ${target.letter} for ${target.word}!")
    }

    LaunchedEffect(Unit) {
        generateNewQuestion()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFE0F7FA), Color(0xFFFFF9C4), Color(0xFFFFEBEE))
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = {
                            voiceEngine.playPopSound()
                            onBack()
                        },
                        modifier = Modifier
                            .size(42.dp)
                            .background(Color(0xFF6C5CE7), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "⭐ Score: ", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        Text(text = "$score", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color(0xFF6C5CE7))
                    }

                    IconButton(
                        onClick = {
                            voiceEngine.playPopSound()
                            generateNewQuestion()
                        },
                        modifier = Modifier
                            .size(42.dp)
                            .background(Color(0xFFFFD32A), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "New Question",
                            tint = Color(0xFF2D3436)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Question Banner
            currentTarget?.let { target ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .shadow(8.dp, RoundedCornerShape(26.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(26.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Can you find this? 🎈",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF6C5CE7)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(text = target.emoji, fontSize = 42.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = target.word,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF2D3436)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        IconButton(
                            onClick = {
                                voiceEngine.speakCute("Where is letter ${target.letter}?")
                            },
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color(0xFF6C5CE7), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.VolumeUp,
                                contentDescription = "Hear Again",
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            // 4 Big Choice Balloons
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.9f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val row1 = options.take(2)
                val row2 = options.drop(2)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    row1.forEach { letter ->
                        Box(modifier = Modifier.weight(1f)) {
                            QuizBalloonCard(
                                letter = letter,
                                onSelect = {
                                    if (letter.letter == currentTarget?.letter) {
                                        voiceEngine.playCheerSound()
                                        score += 10
                                        showSuccessAnimation = true
                                        voiceEngine.speakCute("Yay! Super job! You found ${letter.letter}!") {
                                            generateNewQuestion()
                                        }
                                    } else {
                                        voiceEngine.playWobbleSound()
                                        voiceEngine.speakCute("Try again! Look for ${currentTarget?.letter}!")
                                    }
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    row2.forEach { letter ->
                        Box(modifier = Modifier.weight(1f)) {
                            QuizBalloonCard(
                                letter = letter,
                                onSelect = {
                                    if (letter.letter == currentTarget?.letter) {
                                        voiceEngine.playCheerSound()
                                        score += 10
                                        showSuccessAnimation = true
                                        voiceEngine.speakCute("Yay! Super job! You found ${letter.letter}!") {
                                            generateNewQuestion()
                                        }
                                    } else {
                                        voiceEngine.playWobbleSound()
                                        voiceEngine.speakCute("Try again! Look for ${currentTarget?.letter}!")
                                    }
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            AnimatedVisibility(
                visible = showSuccessAnimation,
                enter = fadeIn() + scaleIn(animationSpec = spring())
            ) {
                Text(
                    text = "🎉 BRILLIANT! ⭐ +10 Points! 🎈",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF00B894),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun QuizBalloonCard(
    letter: AlphabetLetter,
    onSelect: () -> Unit
) {
    val baseColor = Color(letter.colorHex)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .shadow(6.dp, RoundedCornerShape(24.dp))
            .clickable { onSelect() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = baseColor)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = letter.letter,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
                Text(
                    text = letter.word,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.95f)
                )
            }
        }
    }
}
