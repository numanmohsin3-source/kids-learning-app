package com.smartkids.funlearn.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun BouncingLetterTile(
    primaryText: String,
    secondaryText: String = "",
    emoji: String = "",
    colorHex: Long,
    index: Int = 0,
    isHighlighted: Boolean = false,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    // 1. Playful "Hilty Julte" (Continuous gentle wobble and float)
    val infiniteTransition = rememberInfiniteTransition(label = "letter_wobble")
    
    // Stagger animation timing per tile based on index
    val durationOffset = (index % 4) * 200
    
    val wobbleRotation by infiniteTransition.animateFloat(
        initialValue = -3.5f,
        targetValue = 3.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200 + durationOffset, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )

    val floatY by infiniteTransition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500 + durationOffset, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    // 2. Spring pop on tap or when highlighted during Play-All auto-reading
    val pressScale by animateFloatAsState(
        targetValue = when {
            isPressed -> 1.18f
            isHighlighted -> 1.10f
            else -> 1.0f
        },
        animationSpec = spring(dampingRatio = 0.45f, stiffness = 400f),
        label = "press_scale"
    )

    val baseColor = Color(colorHex)
    val lighterColor = Color(
        red = (baseColor.red + 0.15f).coerceAtMost(1f),
        green = (baseColor.green + 0.15f).coerceAtMost(1f),
        blue = (baseColor.blue + 0.15f).coerceAtMost(1f),
        alpha = 1f
    )

    Card(
        modifier = Modifier
            .size(112.dp)
            .offset(y = floatY.dp)
            .rotate(wobbleRotation)
            .scale(pressScale)
            .shadow(
                elevation = if (isPressed) 14.dp else 6.dp,
                shape = RoundedCornerShape(26.dp),
                spotColor = baseColor
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                coroutineScope.launch {
                    isPressed = true
                    delay(160)
                    isPressed = false
                }
                onClick()
            },
        shape = RoundedCornerShape(26.dp),
        border = if (isHighlighted) BorderStroke(4.dp, Color(0xFFFFD32A)) else null,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(lighterColor, baseColor)
                    )
                )
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Top Emoji or Sub-label
                if (emoji.isNotEmpty()) {
                    Text(
                        text = emoji,
                        fontSize = 24.sp
                    )
                }

                // Main Letter
                Text(
                    text = primaryText,
                    fontSize = if (primaryText.length > 2) 26.sp else 38.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )

                // Bottom description (word or secondary letter)
                if (secondaryText.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = secondaryText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.95f),
                        maxLines = 1
                    )
                }
            }
        }
    }
}
