package com.smartkids.funlearn.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidsVoiceEngine

@Composable
fun HomeScreen(
    voiceEngine: KidsVoiceEngine,
    onNavigateAbc: () -> Unit,
    onNavigateUrdu: () -> Unit,
    onNavigateNumbers: () -> Unit,
    onNavigateQuiz: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mascot_pulse")
    val mascotScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF7D6), Color(0xFFFFEAA7), Color(0xFFFEEAA2))
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        // Cute Welcoming Header with Mascot
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(65.dp)
                    .scale(mascotScale)
                    .background(Color(0xFFFFD32A), CircleShape)
                    .clickable {
                        voiceEngine.playCheerSound()
                        voiceEngine.speakCute("Welcome to Kids Fun Learn! Let's play and learn!")
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(text = "⭐", fontSize = 34.sp)
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column {
                Text(
                    text = "Kids Fun Learn! 🎈",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF2C3E50)
                )
                Text(
                    text = "ABC • اردو • 123 گنتی",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE17055)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Category 1: English ABC
        HomeMenuCard(
            title = "🅰️ English ABC",
            subtitle = "A to Z with bouncing letters & cute voice!",
            urduSubtitle = "اے بی سی سیکھیں اور کھیلیں",
            primaryEmoji = "🍎",
            gradientColors = listOf(Color(0xFFFF7675), Color(0xFFD63031)),
            onClick = {
                voiceEngine.playPopSound()
                voiceEngine.speakCute("English ABC! Let's learn A to Z!")
                onNavigateAbc()
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Category 2: Urdu Huroof-e-Tahajji
        HomeMenuCard(
            title = "🌙 اردو حروفِ تہجی",
            subtitle = "Alif se Bari Yay with illustrated words!",
            urduSubtitle = "الف سے ے - پیاری آواز اور تصاویر",
            primaryEmoji = "🍇",
            gradientColors = listOf(Color(0xFF00CEC9), Color(0xFF0984E3)),
            onClick = {
                voiceEngine.playPopSound()
                voiceEngine.speakCute("Urdu Huroof-e-Tahajji! Alif se Bari Yay!")
                onNavigateUrdu()
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Category 3: Numbers 1 to 100
        HomeMenuCard(
            title = "🔢 Numbers 1 to 100",
            subtitle = "Counting with stars, balloons & toys!",
            urduSubtitle = "۱ سے ۱۰۰ تک گنتی اور کھلونے",
            primaryEmoji = "🎈",
            gradientColors = listOf(Color(0xFFFDCB6E), Color(0xFFE17055)),
            onClick = {
                voiceEngine.playPopSound()
                voiceEngine.speakCute("Numbers one to one hundred! Let's count!")
                onNavigateNumbers()
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Category 4: Mini Fun Quiz Game
        HomeMenuCard(
            title = "🎮 Balloon Pop Quiz!",
            subtitle = "Find the letter & burst the balloons!",
            urduSubtitle = "مزے دار سوالات اور انعامات",
            primaryEmoji = "🏆",
            gradientColors = listOf(Color(0xFF6C5CE7), Color(0xFFA29BFE)),
            onClick = {
                voiceEngine.playCheerSound()
                voiceEngine.speakCute("Quiz game! Let's pop balloons!")
                onNavigateQuiz()
            }
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun HomeMenuCard(
    title: String,
    subtitle: String,
    urduSubtitle: String,
    primaryEmoji: String,
    gradientColors: List<Color>,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(115.dp)
            .shadow(8.dp, RoundedCornerShape(26.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.horizontalGradient(gradientColors))
                .padding(16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .background(Color.White.copy(alpha = 0.25f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = primaryEmoji, fontSize = 34.sp)
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    Text(
                        text = urduSubtitle,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.95f)
                    )
                }

                Text(
                    text = "▶",
                    fontSize = 22.sp,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}
