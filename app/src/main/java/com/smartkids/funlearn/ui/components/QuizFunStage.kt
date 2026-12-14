package com.smartkids.funlearn.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidSpeed
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

enum class StageMood { THINKING, HAPPY, OOPS }

private val balloonColors = listOf(
    Color(0xFFFF6B6B), Color(0xFF48DBFB), Color(0xFF1DD1A1),
    Color(0xFFFECA57), Color(0xFFA29BFE), Color(0xFFFF9FF3)
)

/**
 * A cheerful animated play-ground that fills the empty space under the quiz answers:
 * balloons carrying the topic's emojis float up, a little lion mascot reacts to answers,
 * and stars burst out on every correct answer. It sits behind the quiz content and
 * only animates while the quiz screen is open.
 */
@Composable
fun QuizFunStage(
    emojis: List<String>,
    mood: StageMood,
    burstKey: Int,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val loop = rememberInfiniteTransition(label = "stage")
    val rise by loop.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(KidSpeed.anim(14000), easing = LinearEasing)),
        label = "rise"
    )
    val bob by loop.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(KidSpeed.anim(900), easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "bob"
    )
    val sway by loop.animateFloat(
        initialValue = 0f, targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(KidSpeed.anim(4200), easing = LinearEasing)),
        label = "sway"
    )

    val burst = remember { Animatable(1f) }
    LaunchedEffect(burstKey) {
        if (burstKey > 0) {
            burst.snapTo(0f)
            burst.animateTo(1f, tween(KidSpeed.anim(1300), easing = FastOutSlowInEasing))
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val wPx = with(density) { maxWidth.toPx() }
        val hPx = with(density) { maxHeight.toPx() }
        // The stage lives in the lower part of the screen (the empty area under the answers)
        val stageTop = hPx * 0.52f
        val stageH = hPx - stageTop
        val count = 6
        val balloonW = with(density) { 46.dp.toPx() }
        val balloonH = balloonW * 1.22f

        fun balloonPos(i: Int): Offset {
            val phase = (rise + i / count.toFloat()) % 1f
            val laneX = wPx * (0.08f + 0.84f * ((i * 0.37f + 0.11f) % 1f))
            val x = laneX + sin(sway + i * 1.3f) * with(density) { 14.dp.toPx() }
            val y = hPx - phase * (stageH + balloonH * 1.6f)
            return Offset(x, y)
        }

        // Hills, balloons, strings and star burst
        Canvas(modifier = Modifier.fillMaxSize()) {
            // soft rolling hills at the very bottom
            val hill = Path().apply {
                moveTo(0f, size.height)
                lineTo(0f, size.height - stageH * 0.18f)
                cubicTo(
                    size.width * 0.25f, size.height - stageH * 0.34f,
                    size.width * 0.5f, size.height - stageH * 0.06f,
                    size.width, size.height - stageH * 0.26f
                )
                lineTo(size.width, size.height)
                close()
            }
            drawPath(hill, Color(0xFFB8F2C9).copy(alpha = 0.55f))

            for (i in 0 until count) {
                val p = balloonPos(i)
                if (p.y > stageTop - balloonH && p.y < size.height + balloonH) {
                    val fade = ((p.y - (stageTop - balloonH)) / (balloonH * 1.5f)).coerceIn(0f, 1f)
                    val c = balloonColors[i % balloonColors.size]
                    // string
                    val s = Path().apply {
                        moveTo(p.x, p.y + balloonH / 2)
                        quadraticBezierTo(p.x + 10f, p.y + balloonH * 0.95f, p.x - 4f, p.y + balloonH * 1.35f)
                    }
                    drawPath(s, Color(0xFF636E72).copy(alpha = 0.45f * fade), style = Stroke(width = 2.5f))
                    drawOval(
                        c.copy(alpha = 0.85f * fade),
                        topLeft = Offset(p.x - balloonW / 2, p.y - balloonH / 2),
                        size = Size(balloonW, balloonH)
                    )
                    drawOval(
                        Color.White.copy(alpha = 0.45f * fade),
                        topLeft = Offset(p.x - balloonW * 0.28f, p.y - balloonH * 0.36f),
                        size = Size(balloonW * 0.2f, balloonH * 0.26f)
                    )
                }
            }

            // star / confetti burst on a correct answer
            val b = burst.value
            if (b < 1f) {
                val cx = size.width / 2
                val cy = size.height - stageH * 0.45f
                for (k in 0 until 26) {
                    val ang = (k / 26f) * 2 * PI.toFloat()
                    val r = b * stageH * (0.55f + (k % 3) * 0.12f)
                    val col = balloonColors[k % balloonColors.size].copy(alpha = 1f - b)
                    drawCircle(col, radius = 9f * (1f - b * 0.5f), center = Offset(cx + cos(ang) * r, cy + sin(ang) * r))
                }
            }
        }

        // Emojis riding on the balloons
        for (i in 0 until count) {
            val emoji = emojis.getOrElse(i % emojis.size.coerceAtLeast(1)) { "⭐" }
            Text(
                text = emoji,
                fontSize = 20.sp,
                modifier = Modifier.offset {
                    val p = balloonPos(i)
                    IntOffset((p.x - balloonW * 0.27f).roundToInt(), (p.y - balloonH * 0.27f).roundToInt())
                }.graphicsLayer {
                    val p = balloonPos(i)
                    alpha = ((p.y - (stageTop - balloonH)) / (balloonH * 1.5f)).coerceIn(0f, 1f)
                }
            )
        }

        // Mascot with a speech bubble
        val (face, line) = when (mood) {
            StageMood.THINKING -> "🦁" to "سوچ کر بتاؤ! Think! 🤔"
            StageMood.HAPPY -> "🦁" to "شاباش! Super! 🎉"
            StageMood.OOPS -> "🦁" to "پھر کوشش کرو! Try again 💪"
        }
        val jump = when (mood) {
            StageMood.HAPPY -> 18f
            StageMood.OOPS -> 4f
            StageMood.THINKING -> 8f
        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 18.dp)
                .graphicsLayer {
                    translationY = -bob * jump.dp.toPx()
                    rotationZ = if (mood == StageMood.OOPS) sin(sway * 3) * 8f else 0f
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(face, fontSize = 46.sp)
            Spacer(Modifier.width(6.dp))
            Box(
                modifier = Modifier
                    .background(Color.White.copy(alpha = 0.92f), RoundedCornerShape(18.dp))
                    .border(2.dp, Color(0xFFFFE08A), RoundedCornerShape(18.dp))
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            ) {
                Text(line, fontSize = 13.sp, fontWeight = FontWeight.Black, color = Color(0xFF5B3FD6))
            }
        }
    }
}
