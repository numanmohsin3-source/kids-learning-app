package com.smartkids.funlearn.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.audio.KidsVoiceEngine

/**
 * Premium candy-gradient header used by every section, with soft bubbles. The gradient runs under the status bar; text stays below it.
 * The speed control now lives in each screen's bottom bar, next to the sound button.
 * Static drawing only (no infinite animation), so it costs no battery.
 */
@Composable
fun KidsHeader(
    title: String,
    subtitle: String,
    accent: Color,
    voiceEngine: KidsVoiceEngine,
    titleSize: TextUnit = 22.sp
) {
    val light = lerp(accent, Color.White, 0.35f)
    val deep = lerp(accent, Color.Black, 0.12f)
    val shape = RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(10.dp, shape)
            .clip(shape)
            .background(Brush.linearGradient(listOf(light, accent, deep)))
    ) {
        // Decorative bubbles
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            drawCircle(Color.White.copy(alpha = 0.16f), radius = h * 0.9f, center = Offset(w * 0.06f, -h * 0.15f))
            drawCircle(Color.White.copy(alpha = 0.12f), radius = h * 0.55f, center = Offset(w * 0.92f, h * 1.05f))
            drawCircle(Color.White.copy(alpha = 0.22f), radius = h * 0.12f, center = Offset(w * 0.78f, h * 0.22f))
            drawCircle(Color.White.copy(alpha = 0.18f), radius = h * 0.08f, center = Offset(w * 0.2f, h * 0.8f))
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = TextStyle(
                    fontSize = titleSize,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    shadow = Shadow(Color.Black.copy(alpha = 0.25f), Offset(0f, 3f), 6f)
                ),
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.95f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}
