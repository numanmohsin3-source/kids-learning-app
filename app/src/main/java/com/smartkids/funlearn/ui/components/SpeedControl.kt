package com.smartkids.funlearn.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.window.Dialog
import com.smartkids.funlearn.audio.KidSpeed
import com.smartkids.funlearn.audio.KidSpeedLevel
import com.smartkids.funlearn.audio.KidsVoiceEngine

private val speedColors = mapOf(
    KidSpeedLevel.VERY_SLOW to listOf(Color(0xFF55EFC4), Color(0xFF00B894)),
    KidSpeedLevel.SLOW to listOf(Color(0xFF81ECEC), Color(0xFF00CEC9)),
    KidSpeedLevel.NORMAL to listOf(Color(0xFF74B9FF), Color(0xFF0984E3)),
    KidSpeedLevel.FAST to listOf(Color(0xFFFFB86B), Color(0xFFE17055)),
    KidSpeedLevel.VERY_FAST to listOf(Color(0xFFFF7EB3), Color(0xFFD63031))
)

/**
 * Small speed pill shown in every screen's bottom bar, next to the sound button. Tapping it opens the big, kid-friendly picker.
 */
@Composable
fun SpeedChip(
    voiceEngine: KidsVoiceEngine,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    var open by remember { mutableStateOf(false) }
    val level = KidSpeed.level
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.9f else 1f, spring(dampingRatio = 0.45f), label = "chip")

    Row(
        modifier = modifier
            .scale(scale)
            .shadow(6.dp, RoundedCornerShape(50))
            .background(Brush.horizontalGradient(speedColors.getValue(level)), RoundedCornerShape(50))
            .border(2.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(50))
            .clickable(interactionSource = interaction, indication = null) {
                voiceEngine.playPopSound()
                open = true
            }
            .padding(horizontal = if (compact) 8.dp else 10.dp, vertical = if (compact) 9.dp else 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(level.emoji, fontSize = if (compact) 18.sp else 16.sp)
        Spacer(Modifier.width(if (compact) 3.dp else 4.dp))
        Text(level.badge, color = Color.White, fontSize = if (compact) 14.sp else 13.sp, fontWeight = FontWeight.Black)
    }

    if (open) {
        SpeedPickerDialog(voiceEngine = voiceEngine, onDismiss = { open = false })
    }
}

@Composable
fun SpeedPickerDialog(
    voiceEngine: KidsVoiceEngine,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(32.dp),
            color = Color.White,
            border = BorderStroke(3.dp, Color(0xFFFFE08A)),
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("⚡ Speed / رفتار", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFF2D3436))
                Text(
                    "Voice, Play All & animations • آواز، پلے اور اینیمیشن",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF636E72),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(14.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    KidSpeedLevel.entries.forEach { option ->
                        SpeedOptionRow(
                            option = option,
                            selected = KidSpeed.level == option,
                            onClick = {
                                KidSpeed.set(option)
                                voiceEngine.playDingSound()
                                voiceEngine.speakCute("${option.label}! This is my speed.")
                            }
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .shadow(6.dp, RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(listOf(Color(0xFF6C5CE7), Color(0xFFA29BFE))),
                            RoundedCornerShape(50)
                        )
                        .clickable {
                            voiceEngine.playPopSound()
                            onDismiss()
                        }
                        .padding(horizontal = 36.dp, vertical = 12.dp)
                ) {
                    Text("Done ✓  ٹھیک ہے", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
private fun SpeedOptionRow(
    option: KidSpeedLevel,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = speedColors.getValue(option)
    val scale by animateFloatAsState(if (selected) 1.04f else 1f, spring(dampingRatio = 0.5f), label = "opt")
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .shadow(if (selected) 8.dp else 2.dp, RoundedCornerShape(22.dp))
            .background(
                if (selected) Brush.horizontalGradient(colors)
                else Brush.horizontalGradient(listOf(Color(0xFFF8F9FA), Color(0xFFF1F2F6))),
                RoundedCornerShape(22.dp)
            )
            .border(2.dp, if (selected) Color.White else colors.last().copy(alpha = 0.35f), RoundedCornerShape(22.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(Color.White.copy(alpha = if (selected) 0.35f else 1f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(option.emoji, fontSize = 26.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                option.label,
                fontSize = 17.sp,
                fontWeight = FontWeight.Black,
                color = if (selected) Color.White else Color(0xFF2D3436)
            )
            Text(
                option.urduLabel,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = if (selected) Color.White.copy(alpha = 0.95f) else Color(0xFF636E72)
            )
        }
        Text(
            option.badge,
            fontSize = 18.sp,
            fontWeight = FontWeight.Black,
            color = if (selected) Color.White else colors.last()
        )
    }
}
