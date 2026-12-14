package com.smartkids.funlearn.ui.screens

import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidSpeed
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.ui.components.SpeedChip
import java.util.Calendar

private data class HomeTile(
    val emoji: String,
    val title: String,
    val urdu: String,
    val tag: String,
    val colors: List<Color>,
    val onClick: () -> Unit
)

@Composable
fun HomeScreen(
    voiceEngine: KidsVoiceEngine,
    onNavigateAbc: () -> Unit,
    onNavigateUrdu: () -> Unit,
    onNavigateNumbers: () -> Unit,
    onNavigateBodyParts: () -> Unit,
    onNavigateStory: () -> Unit,
    onNavigateQuiz: () -> Unit,
    onNavigateDuas: () -> Unit,
    onNavigatePoems: () -> Unit
) {
    var mascotPop by remember { mutableStateOf(false) }
    val mascotScale by animateFloatAsState(
        targetValue = if (mascotPop) 1.18f else 1.0f,
        animationSpec = spring(dampingRatio = 0.4f, stiffness = 380f),
        label = "mascot"
    )

    val hour = remember { Calendar.getInstance().get(Calendar.HOUR_OF_DAY) }
    val greeting = when (hour) {
        in 5..11 -> "Good Morning! ☀️"
        in 12..16 -> "Good Afternoon! 🌈"
        in 17..20 -> "Good Evening! 🌇"
        else -> "Sweet Dreams! 🌙"
    }

    val tiles = listOf(
        HomeTile("🍎", "English ABC", "اے بی سی", "A–Z",
            listOf(Color(0xFFFF8A8A), Color(0xFFFF4D6D))) {
            voiceEngine.playPopSound()
            voiceEngine.speakCute("English ABC! Let's learn A to Z!")
            onNavigateAbc()
        },
        HomeTile("🌙", "اردو قاعدہ", "حروفِ تہجی", "ا–ے",
            listOf(Color(0xFF4FD1E8), Color(0xFF1E7BE0))) {
            voiceEngine.playPopSound()
            voiceEngine.speakUrduHaroof("", "اردو حروفِ تہجی! الف سے ے تک سیکھیں!", "Urdu Huroof-e-Tahajji! Alif se Bari Yay!")
            onNavigateUrdu()
        },
        HomeTile("🎈", "Counting", "گنتی ۱ سے ۱۰۰", "1–100",
            listOf(Color(0xFFFFD166), Color(0xFFFF8C42))) {
            voiceEngine.playPopSound()
            voiceEngine.speakCute("Counting one to one hundred! Let's count!")
            onNavigateNumbers()
        },
        HomeTile("🧒", "Body Parts", "جسم کے حصے", "Spell",
            listOf(Color(0xFFFF9ACB), Color(0xFFE84393))) {
            voiceEngine.playPopSound()
            voiceEngine.speakCute("Body parts! Eyes, ears, hands and heart!")
            onNavigateBodyParts()
        },
        HomeTile("📚", "Stories", "اخلاقی کہانیاں", "EN • اردو",
            listOf(Color(0xFF5EE6A8), Color(0xFF00A86B))) {
            voiceEngine.playPopSound()
            voiceEngine.speakCute("Story time! Moral stories in English and Urdu!")
            onNavigateStory()
        },
        HomeTile("🏆", "IQ Quiz", "سوال جواب کھیل", "Play!",
            listOf(Color(0xFFB39DFF), Color(0xFF6C5CE7))) {
            voiceEngine.playCheerSound()
            voiceEngine.speakCute("Quiz game! Let's learn and score points!")
            onNavigateQuiz()
        },
        HomeTile("🤲", "Duas", "دعائیں و قاعدہ", "عربی • اردو",
            listOf(Color(0xFF55EFC4), Color(0xFF10AC84))) {
            voiceEngine.playPopSound()
            voiceEngine.speakCute("Daily duas, Azan and Noorani Qaida!")
            onNavigateDuas()
        },
        HomeTile("🎵", "Poems", "بچوں کی نظمیں", "EN • اردو",
            listOf(Color(0xFFFF9FF3), Color(0xFFE84393))) {
            voiceEngine.playPopSound()
            voiceEngine.speakCute("Poem time! English and Urdu poems!")
            onNavigatePoems()
        }
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFE8F4FF), Color(0xFFF3EDFF), Color(0xFFFFF1E6))
                )
            )
    ) {
        // Static sky decorations (clouds & sparkles) — drawn once, zero battery cost
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            fun cloud(cx: Float, cy: Float, r: Float, a: Float) {
                val c = Color.White.copy(alpha = a)
                drawCircle(c, r, Offset(cx, cy))
                drawCircle(c, r * 0.8f, Offset(cx - r * 0.9f, cy + r * 0.25f))
                drawCircle(c, r * 0.75f, Offset(cx + r * 0.95f, cy + r * 0.3f))
            }
            cloud(w * 0.18f, h * 0.06f, w * 0.07f, 0.9f)
            cloud(w * 0.86f, h * 0.17f, w * 0.055f, 0.8f)
            cloud(w * 0.12f, h * 0.62f, w * 0.06f, 0.6f)
            drawCircle(Color(0xFFFFD54F).copy(alpha = 0.35f), w * 0.22f, Offset(w * 1.02f, -w * 0.02f))
            drawCircle(Color(0xFFB39DFF).copy(alpha = 0.18f), w * 0.3f, Offset(-w * 0.1f, h * 1.02f))
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            // Top bar: mascot + greeting + speed
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .scale(mascotScale)
                        .shadow(10.dp, CircleShape)
                        .background(
                            Brush.radialGradient(listOf(Color(0xFFFFF59D), Color(0xFFFFC107))),
                            CircleShape
                        )
                        .border(3.dp, Color.White, CircleShape)
                        .clickable {
                            mascotPop = !mascotPop
                            voiceEngine.playCheerSound()
                            voiceEngine.speakCute("Welcome to Baby Tution! Let's play and learn!")
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text("🦁", fontSize = 32.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(greeting, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8E7CC3))
                    Text(
                        "Baby Tution",
                        style = TextStyle(
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF5B3FD6),
                            shadow = Shadow(Color(0x33000000), Offset(0f, 2f), 4f)
                        )
                    )
                }
                SpeedChip(voiceEngine = voiceEngine)
            }

            Spacer(Modifier.height(16.dp))

            // Hero banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(14.dp, RoundedCornerShape(30.dp))
                    .clip(RoundedCornerShape(30.dp))
                    .background(
                        Brush.linearGradient(listOf(Color(0xFF7F5AF0), Color(0xFFB06AB3), Color(0xFFFF8FA3)))
                    )
            ) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    drawCircle(Color.White.copy(alpha = 0.14f), size.height * 0.8f, Offset(size.width * 0.95f, size.height * 0.1f))
                    drawCircle(Color.White.copy(alpha = 0.10f), size.height * 0.45f, Offset(size.width * 0.05f, size.height * 1.0f))
                }
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("آج کیا سیکھیں؟", fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color.White)
                        Text(
                            "What shall we learn today?",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.22f), RoundedCornerShape(50))
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(KidSpeed.level.emoji, fontSize = 14.sp)
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "Speed: ${KidSpeed.level.label} • ${KidSpeed.level.urduLabel}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                    Text("🎒", fontSize = 64.sp)
                }
            }

            Spacer(Modifier.height(18.dp))
            Text(
                "Choose a game  •  کھیل چنیں",
                fontSize = 15.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF3D3B6E)
            )
            Spacer(Modifier.height(10.dp))

            tiles.chunked(2).forEachIndexed { row, pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    pair.forEachIndexed { col, tile ->
                        PremiumTile(
                            tile = tile,
                            index = row * 2 + col,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
            }

            Text(
                "Made with ❤️ for little learners • 0 Ads",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF9A93C9),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
private fun PremiumTile(
    tile: HomeTile,
    index: Int,
    modifier: Modifier = Modifier
) {
    // One-shot staggered pop-in when Home opens (no endless animation).
    val appear = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        appear.animateTo(1f, tween(durationMillis = KidSpeed.anim(420), delayMillis = KidSpeed.anim(70 * index)))
    }
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (pressed) 0.92f else 1f,
        animationSpec = spring(dampingRatio = 0.4f, stiffness = 500f),
        label = "press"
    )
    val shape = RoundedCornerShape(28.dp)

    Box(
        modifier = modifier
            .height(168.dp)
            .alpha(appear.value)
            .scale((0.7f + 0.3f * appear.value) * pressScale)
            .shadow(12.dp, shape, ambientColor = tile.colors.last(), spotColor = tile.colors.last())
            .clip(shape)
            .background(Brush.linearGradient(tile.colors))
            .border(2.dp, Color.White.copy(alpha = 0.55f), shape)
            .clickable(interactionSource = interaction, indication = null) { tile.onClick() }
    ) {
        // Glossy highlight + bubble
        Canvas(modifier = Modifier.matchParentSize()) {
            drawCircle(Color.White.copy(alpha = 0.18f), size.width * 0.55f, Offset(size.width * 1.0f, 0f))
            drawRoundRect(
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.28f), Color.Transparent),
                    endY = size.height * 0.45f
                ),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(28.dp.toPx())
            )
        }

        Text(
            tile.tag,
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            color = tile.colors.last(),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp)
                .background(Color.White, RoundedCornerShape(50))
                .padding(horizontal = 8.dp, vertical = 3.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(62.dp)
                    .shadow(6.dp, CircleShape)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(tile.emoji, fontSize = 34.sp)
            }
            Column {
                Text(
                    tile.title,
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        shadow = Shadow(Color(0x40000000), Offset(0f, 2f), 4f)
                    ),
                    maxLines = 1
                )
                Text(
                    tile.urdu,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.95f),
                    maxLines = 1
                )
            }
        }
    }
}
