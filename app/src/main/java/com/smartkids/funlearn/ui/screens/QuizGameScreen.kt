package com.smartkids.funlearn.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.QuestionCategory
import com.smartkids.funlearn.data.QuizBank
import com.smartkids.funlearn.data.QuizQuestion

@Composable
fun QuizGameScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var score by remember { mutableIntStateOf(0) }
    var selectedCategory by remember { mutableStateOf<QuestionCategory?>(null) } // null = All Mixed
    var currentQuestion by remember { mutableStateOf<QuizQuestion?>(null) }
    var shuffledOptions by remember { mutableStateOf<List<String>>(emptyList()) }
    var answeredCorrectly by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf<String?>(null) }

    fun pickNewQuestion() {
        answeredCorrectly = false
        selectedOption = null
        val pool = if (selectedCategory == null) {
            QuizBank.allQuestions
        } else {
            QuizBank.allQuestions.filter { it.category == selectedCategory }
        }
        val nextQ = pool.shuffled().firstOrNull { it.id != currentQuestion?.id } ?: pool.firstOrNull()
        currentQuestion = nextQ
        shuffledOptions = nextQ?.options?.shuffled() ?: emptyList()
        nextQ?.let {
            voiceEngine.speakCute(it.promptVoice)
        }
    }

    LaunchedEffect(selectedCategory) {
        pickNewQuestion()
    }

    val optionColors = listOf(
        0xFFFF6B6B, 0xFF48DBFB, 0xFF1DD1A1, 0xFFFECA57
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFE8F0FE), Color(0xFFFFF9E6), Color(0xFFFFECEC))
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
                        text = "🎮 Balloon Pop IQ Quiz! 🎈",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF6C5CE7)
                    )
                    Text(
                        text = "Islamic, Quran, Pakistan, GK, Tech & Math!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE17055)
                    )
                }
            }

            // Scrollable Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                // Category Filter Bar
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = {
                                voiceEngine.playPopSound()
                                selectedCategory = null
                            },
                            label = { Text("🌟 All IQ Topics") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF6C5CE7),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                    items(QuestionCategory.values()) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = {
                                voiceEngine.playPopSound()
                                selectedCategory = cat
                            },
                            label = { Text("${cat.badge} ${cat.title}") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(cat.colorHex),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Main Question Card
                currentQuestion?.let { q ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(0.92f)
                            .shadow(8.dp, RoundedCornerShape(26.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(26.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Category Badge
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(q.category.colorHex).copy(alpha = 0.15f),
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Text(
                                    text = "${q.category.badge} ${q.category.title}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(q.category.colorHex),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            // Big Visual Emoji / Hint
                            Text(
                                text = q.visualEmoji,
                                fontSize = 38.sp,
                                textAlign = TextAlign.Center
                            )

                            if (q.visualHint.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = q.visualHint,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFE17055)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = q.questionText,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF2C3E50),
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = q.questionUrdu,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0984E3),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // 4 Interactive Shuffled Choice Cards (A, B, C, D)
                    val optionLabels = listOf("A", "B", "C", "D")
                    Column(
                        modifier = Modifier.fillMaxWidth(0.92f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val pairs = shuffledOptions.chunked(2)
                        pairs.forEachIndexed { rowIndex, rowOptions ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                rowOptions.forEachIndexed { colIndex, optionText ->
                                    val optIndex = rowIndex * 2 + colIndex
                                    val cardColor = Color(optionColors[optIndex % optionColors.size])
                                    val badgeLabel = optionLabels.getOrElse(optIndex) { "?" }
                                    val isSelected = selectedOption == optionText
                                    val isCorrect = optionText == q.correctAnswer

                                    val scale by animateFloatAsState(
                                        targetValue = if (isSelected) 1.08f else 1f,
                                        animationSpec = spring(),
                                        label = "option_scale"
                                    )

                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(86.dp)
                                            .scale(scale)
                                            .shadow(4.dp, RoundedCornerShape(20.dp))
                                            .clickable {
                                                if (answeredCorrectly) return@clickable
                                                selectedOption = optionText
                                                if (isCorrect) {
                                                    voiceEngine.playCheerSound()
                                                    score += 10
                                                    answeredCorrectly = true
                                                    voiceEngine.speakCute(q.explanationVoice) {
                                                        pickNewQuestion()
                                                    }
                                                } else {
                                                    voiceEngine.playWobbleSound()
                                                    voiceEngine.speakCute("Good try! Think again, little genius!")
                                                }
                                            },
                                        shape = RoundedCornerShape(20.dp),
                                        color = if (answeredCorrectly && isCorrect) Color(0xFF00B894) else cardColor
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(8.dp)
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = Color.White.copy(alpha = 0.3f),
                                                modifier = Modifier
                                                    .size(22.dp)
                                                    .align(Alignment.TopStart)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    Text(
                                                        text = badgeLabel,
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.Black,
                                                        color = Color.White
                                                    )
                                                }
                                            }
                                            Text(
                                                text = optionText,
                                                fontSize = when {
                                                    optionText.length > 14 -> 13.sp
                                                    optionText.length > 5 -> 16.sp
                                                    else -> 24.sp
                                                },
                                                fontWeight = FontWeight.Black,
                                                color = Color.White,
                                                textAlign = TextAlign.Center,
                                                modifier = Modifier
                                                    .align(Alignment.Center)
                                                    .padding(horizontal = 8.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    AnimatedVisibility(
                        visible = answeredCorrectly,
                        enter = fadeIn() + scaleIn()
                    ) {
                        Text(
                            text = "🎉 SUPER GENIUS! ⭐ +10 Points! 🏆",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF00B894),
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Bottom Navigation & Control Bar (Shifted to bottom!)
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
                            .background(Color(0xFF6C5CE7), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Surface(
                        color = Color(0xFFE8F0FE),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(text = "⭐ Score: ", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                            Text(text = "$score", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color(0xFF6C5CE7))
                        }
                    }

                    // Next / Repeat Sound Button (Bottom Right)
                    IconButton(
                        onClick = {
                            voiceEngine.playPopSound()
                            currentQuestion?.let { q ->
                                voiceEngine.speakCute(q.promptVoice)
                            }
                        },
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFFFD32A), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Repeat Question",
                            tint = Color(0xFF2D3436),
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }
    }
}
