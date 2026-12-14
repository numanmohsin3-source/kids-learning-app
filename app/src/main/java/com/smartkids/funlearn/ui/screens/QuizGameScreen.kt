package com.smartkids.funlearn.ui.screens

import android.content.Intent
import android.speech.tts.TextToSpeech
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.audio.VoiceLang
import com.smartkids.funlearn.audio.VoiceLangMode
import com.smartkids.funlearn.data.QuestionCategory
import com.smartkids.funlearn.data.QuizQuestion
import com.smartkids.funlearn.data.QuizRepository
import com.smartkids.funlearn.ui.components.KidsHeader
import com.smartkids.funlearn.ui.components.QuizFunStage
import com.smartkids.funlearn.ui.components.SpeedChip
import com.smartkids.funlearn.ui.components.StageMood
import kotlinx.coroutines.delay

private val stageEmojis = mapOf(
    QuestionCategory.ISLAMIC_QURAN to listOf("🕌", "📖", "🌙", "🤲", "⭐", "🕋"),
    QuestionCategory.PAKISTAN to listOf("🇵🇰", "🏔️", "🌙", "⭐", "🏏", "🥭"),
    QuestionCategory.GENERAL_KNOWLEDGE to listOf("🌍", "🦒", "🗼", "🐘", "🌈", "🚀"),
    QuestionCategory.TECHNICAL_TECH to listOf("💻", "🔬", "🪐", "⚛️", "💡", "🤖"),
    QuestionCategory.ARMY_IQ to listOf("🎖️", "🇵🇰", "🧭", "🛡️", "✈️", "⭐"),
    QuestionCategory.FILL_IN_BLANKS to listOf("A", "B", "C", "✍️", "⭐", "🔤"),
    QuestionCategory.MATH_OPERATIONS to listOf("➕", "➖", "✖️", "➗", "🔢", "⭐"),
    QuestionCategory.SPELLING_PHONICS to listOf("🔤", "📚", "✏️", "🎵", "⭐", "🅰️"),
    QuestionCategory.URDU_PEHCHAN to listOf("ا", "ب", "پ", "🌙", "⭐", "ت"),
    QuestionCategory.LOGIC_BRAIN to listOf("🧠", "🧩", "🔍", "💡", "⭐", "🎯")
)

@Composable
fun QuizGameScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var score by remember { mutableIntStateOf(0) }
    var selectedCategory by remember { mutableStateOf<QuestionCategory?>(null) } // null = All Mixed
    var currentQuestion by remember { mutableStateOf<QuizQuestion?>(null) }
    var shuffledOptions by remember { mutableStateOf<List<String>>(emptyList()) }
    var answeredCorrectly by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var mood by remember { mutableStateOf(StageMood.THINKING) }
    var burstKey by remember { mutableIntStateOf(0) }
    var restartedNote by remember { mutableStateOf<String?>(null) }
    var showUrduInstall by remember { mutableStateOf(false) }

    fun speakQuestion(q: QuizQuestion) {
        voiceEngine.speakBilingual(urdu = q.promptVoiceUrdu.ifBlank { q.questionUrdu }, english = q.promptVoice)
    }

    fun pickNewQuestion() {
        answeredCorrectly = false
        selectedOption = null
        mood = StageMood.THINKING
        val cat = selectedCategory ?: QuestionCategory.entries.random()
        val (nextQ, restarted) = QuizRepository.nextQuestion(context, cat, currentQuestion?.id)
        restartedNote = if (restarted) {
            "🏆 ${cat.title}: سارے ${QuizRepository.count(context, cat)} سوال مکمل! دوبارہ شروع"
        } else null
        currentQuestion = nextQ
        shuffledOptions = nextQ?.options?.shuffled() ?: emptyList()
        nextQ?.let { speakQuestion(it) }
    }

    LaunchedEffect(selectedCategory) {
        pickNewQuestion()
    }
    LaunchedEffect(Unit) {
        delay(1800)
        showUrduInstall = !voiceEngine.hasUrduVoice
    }

    val optionColors = listOf(0xFFFF6B6B, 0xFF48DBFB, 0xFF1DD1A1, 0xFFFECA57)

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
            KidsHeader(
                title = "🎮 Balloon Pop IQ Quiz! 🎈",
                subtitle = "Islamic, Quran, Pakistan, GK, Tech, Army & Math!",
                accent = Color(0xFF6C5CE7),
                voiceEngine = voiceEngine,
                titleSize = 22.sp
            )

            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                // Animated play-ground in the empty space (behind the questions)
                QuizFunStage(
                    emojis = stageEmojis[currentQuestion?.category ?: selectedCategory] ?: listOf("🎈", "⭐", "🧠", "🎉", "🏆", "💡"),
                    mood = mood,
                    burstKey = burstKey
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(10.dp))

                    // Topic chips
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
                        items(QuestionCategory.entries) { cat ->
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

                    // Voice language: Urdu / English / Both
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("🔊", fontSize = 16.sp)
                        VoiceLangMode.entries.forEach { m ->
                            val sel = VoiceLang.mode == m
                            Box(
                                modifier = Modifier
                                    .background(if (sel) Color(0xFF6C5CE7) else Color.White, RoundedCornerShape(50))
                                    .border(1.5.dp, Color(0xFF6C5CE7).copy(alpha = 0.5f), RoundedCornerShape(50))
                                    .clickable {
                                        voiceEngine.playPopSound()
                                        VoiceLang.set(m)
                                        currentQuestion?.let { speakQuestion(it) }
                                    }
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    "${m.emoji} ${m.label}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (sel) Color.White else Color(0xFF6C5CE7)
                                )
                            }
                        }
                    }

                    if (showUrduInstall && VoiceLang.mode != VoiceLangMode.ENGLISH) {
                        Text(
                            text = "⚠️ اردو آواز فون میں نہیں ہے — یہاں ٹیپ کر کے Google Speech میں Urdu انسٹال کریں",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFD63031),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth(0.92f)
                                .background(Color(0xFFFFEAEA), RoundedCornerShape(12.dp))
                                .clickable {
                                    try {
                                        context.startActivity(
                                            Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA)
                                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        )
                                    } catch (_: Exception) {
                                    }
                                }
                                .padding(8.dp)
                        )
                    }

                    restartedNote?.let {
                        Text(it, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF00B894))
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    currentQuestion?.let { q ->
                        val seen = remember(q.id) { QuizRepository.seenCount(context, q.category) }
                        val total = remember(q.category) { QuizRepository.count(context, q.category) }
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
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = Color(q.category.colorHex).copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = "${q.category.badge} ${q.category.title}",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(q.category.colorHex),
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    Spacer(Modifier.size(6.dp))
                                    Text("$seen / $total", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                if (q.visualEmoji.isNotBlank()) {
                                    Text(text = q.visualEmoji, fontSize = 36.sp, textAlign = TextAlign.Center)
                                }
                                if (q.visualHint.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = q.visualHint,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Color(0xFFE17055),
                                        textAlign = TextAlign.Center
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = q.questionText,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFF2C3E50),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = q.questionUrdu,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0984E3),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        val optionLabels = listOf("A", "B", "C", "D")
                        Column(
                            modifier = Modifier.fillMaxWidth(0.92f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            shuffledOptions.chunked(2).forEachIndexed { rowIndex, rowOptions ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    rowOptions.forEachIndexed { colIndex, optionText ->
                                        val optIndex = rowIndex * 2 + colIndex
                                        val cardColor = Color(optionColors[optIndex % optionColors.size])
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
                                                .heightIn(min = 78.dp)
                                                .scale(scale)
                                                .shadow(4.dp, RoundedCornerShape(20.dp))
                                                .clickable {
                                                    if (answeredCorrectly) return@clickable
                                                    selectedOption = optionText
                                                    if (isCorrect) {
                                                        voiceEngine.playCheerSound()
                                                        score += 10
                                                        QuizRepository.addScore(context, 10)
                                                        answeredCorrectly = true
                                                        mood = StageMood.HAPPY
                                                        burstKey += 1
                                                        voiceEngine.speakBilingual(
                                                            urdu = "شاباش! " + q.explanationUrdu.ifBlank { "صحیح جواب ہے: ${q.correctAnswer}" },
                                                            english = "Excellent! " + q.explanationVoice
                                                        ) {
                                                            pickNewQuestion()
                                                        }
                                                    } else {
                                                        voiceEngine.playWobbleSound()
                                                        mood = StageMood.OOPS
                                                        voiceEngine.speakBilingual(
                                                            urdu = "اچھی کوشش! دوبارہ سوچیں۔",
                                                            english = "Good try! Think again, little genius!"
                                                        )
                                                    }
                                                },
                                            shape = RoundedCornerShape(20.dp),
                                            color = when {
                                                answeredCorrectly && isCorrect -> Color(0xFF00B894)
                                                isSelected && !isCorrect -> Color(0xFFB2BEC3)
                                                else -> cardColor
                                            }
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .heightIn(min = 78.dp)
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
                                                            text = optionLabels.getOrElse(optIndex) { "?" },
                                                            fontSize = 11.sp,
                                                            fontWeight = FontWeight.Black,
                                                            color = Color.White
                                                        )
                                                    }
                                                }
                                                Text(
                                                    text = optionText,
                                                    fontSize = when {
                                                        optionText.length > 22 -> 12.sp
                                                        optionText.length > 12 -> 14.sp
                                                        optionText.length > 5 -> 17.sp
                                                        else -> 24.sp
                                                    },
                                                    fontWeight = FontWeight.Black,
                                                    color = Color.White,
                                                    textAlign = TextAlign.Center,
                                                    modifier = Modifier
                                                        .align(Alignment.Center)
                                                        .padding(start = 14.dp, end = 6.dp, top = 6.dp, bottom = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        AnimatedVisibility(visible = answeredCorrectly, enter = fadeIn() + scaleIn()) {
                            Text(
                                text = "🎉 SUPER GENIUS! ⭐ +10 • شاباش! 🏆",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF00B894),
                                textAlign = TextAlign.Center
                            )
                        }
                        // Leave room so the mascot stays visible under short questions
                        Spacer(modifier = Modifier.height(120.dp))
                    }
                }
            }

            // Bottom bar: back • score • speed + repeat voice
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
                        .navigationBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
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

                    Surface(color = Color(0xFFE8F0FE), shape = RoundedCornerShape(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(text = "⭐ ", fontSize = 14.sp)
                            Text(text = "$score", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color(0xFF6C5CE7))
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SpeedChip(voiceEngine = voiceEngine, compact = true)
                        IconButton(
                            onClick = {
                                voiceEngine.playPopSound()
                                currentQuestion?.let { speakQuestion(it) }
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
}
