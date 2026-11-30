package com.smartkids.funlearn.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.KidObject

enum class MotionType {
    FLY_ACROSS,
    CRAWL_WALK,
    DRIVE_ZOOM,
    BOUNCE_SQUISH
}

fun detectMotionType(emoji: String, name: String): MotionType {
    val flyEmojis = listOf("✈️", "🚀", "🦋", "🪁", "🐦", "🦉", "🦅", "🛸", "🎈", "🪂", "🐝")
    if (flyEmojis.any { emoji.contains(it) } || name.contains("Airplane", ignoreCase = true) || name.contains("Rocket", ignoreCase = true) || name.contains("Jahaaz", ignoreCase = true)) {
        return MotionType.FLY_ACROSS
    }

    val driveEmojis = listOf("🚗", "🚂", "🚐", "🚙", "⛵", "🐎", "🪀")
    if (driveEmojis.any { emoji.contains(it) } || name.contains("Car", ignoreCase = true) || name.contains("Train", ignoreCase = true) || name.contains("Gaari", ignoreCase = true)) {
        return MotionType.DRIVE_ZOOM
    }

    val walkEmojis = listOf("🐜", "🐱", "🐶", "🐻", "🦊", "🦆", "🐸", "🦁", "🐯", "🐰", "🦓", "🦒", "🐭", "🐮", "🐐", "🐴", "🐪", "🐘")
    if (walkEmojis.any { emoji.contains(it) } || name.contains("Ant", ignoreCase = true) || name.contains("Dog", ignoreCase = true) || name.contains("Cat", ignoreCase = true) || name.contains("Billi", ignoreCase = true)) {
        return MotionType.CRAWL_WALK
    }

    return MotionType.BOUNCE_SQUISH
}

@Composable
fun AnimatedObjectTheater(
    letter: String,
    objects: List<KidObject>,
    colorHex: Long,
    voiceEngine: KidsVoiceEngine,
    onDismiss: () -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    val currentObject = objects.getOrNull(currentIndex) ?: objects.firstOrNull()
    val baseColor = Color(colorHex)

    // Automatically speak the current object, and when speech ends, advance to next object!
    LaunchedEffect(currentIndex) {
        currentObject?.let { obj ->
            voiceEngine.spellItemWord(letter, obj.name) {
                // When spelling completes, advance automatically to next object!
                if (currentIndex < objects.size - 1) {
                    currentIndex++
                } else {
                    voiceEngine.playCheerSound()
                }
            }
        }
    }

    Dialog(
        onDismissRequest = {
            voiceEngine.stopSpeaking()
            onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(8.dp)
                .shadow(20.dp, RoundedCornerShape(32.dp)),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFFFF9E6),
                                Color(0xFFFFFFFF),
                                Color(colorHex).copy(alpha = 0.12f)
                            )
                        )
                    )
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Header: Title & Close Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = baseColor,
                        shadowElevation = 4.dp
                    ) {
                        Text(
                            text = letter,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "🎬 Animated Theater! 🎈",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF2C3E50)
                        )
                        Text(
                            text = "Object ${(currentIndex + 1)} of ${objects.size}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = baseColor
                        )
                    }

                    IconButton(
                        onClick = {
                            voiceEngine.stopSpeaking()
                            voiceEngine.playPopSound()
                            onDismiss()
                        },
                        modifier = Modifier
                            .size(38.dp)
                            .background(Color(0xFFECEFF1), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.DarkGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // ==========================================
                // ANIMATED CARTOON STAGE (THE ACTION ZONE)
                // ==========================================
                currentObject?.let { obj ->
                    AnimatedStageArea(
                        kidObject = obj,
                        baseColor = baseColor
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Object Name & Large Spelled Badges
                currentObject?.let { obj ->
                    Text(
                        text = "${letter} for ${obj.name}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF2D3436),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Letter by letter chips: [ A ] [ P ] [ P ] [ L ] [ E ]
                    val letters = obj.name.uppercase().filter { it.isLetter() }.map { it.toString() }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        letters.forEach { char ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = baseColor.copy(alpha = 0.16f),
                                border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(baseColor, Color(0xFFE17055)))),
                                shadowElevation = 2.dp
                            ) {
                                Text(
                                    text = char,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFD63031),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Horizontal Carousel of All Objects in this letter (Tap to Switch)
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    itemsIndexed(objects) { idx, item ->
                        val isSelected = idx == currentIndex
                        Surface(
                            modifier = Modifier
                                .padding(horizontal = 5.dp)
                                .size(64.dp, 68.dp)
                                .clickable {
                                    voiceEngine.stopSpeaking()
                                    voiceEngine.playPopSound()
                                    currentIndex = idx
                                },
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) baseColor else Color.White,
                            shadowElevation = if (isSelected) 8.dp else 2.dp
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = item.emoji, fontSize = 24.sp)
                                Text(
                                    text = item.name,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color.White else Color.DarkGray,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Bottom Control Bar in Theater: Prev, Replay, Next
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            if (currentIndex > 0) {
                                voiceEngine.stopSpeaking()
                                voiceEngine.playPopSound()
                                currentIndex--
                            }
                        },
                        enabled = currentIndex > 0,
                        modifier = Modifier
                            .size(46.dp)
                            .background(if (currentIndex > 0) Color(0xFF6C5CE7) else Color.LightGray, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Previous",
                            tint = Color.White
                        )
                    }

                    IconButton(
                        onClick = {
                            currentObject?.let { obj ->
                                voiceEngine.playPopSound()
                                voiceEngine.spellItemWord(letter, obj.name)
                            }
                        },
                        modifier = Modifier
                            .size(54.dp)
                            .background(baseColor, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Replay",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            if (currentIndex < objects.size - 1) {
                                voiceEngine.stopSpeaking()
                                voiceEngine.playPopSound()
                                currentIndex++
                            } else {
                                // Loop back to start
                                voiceEngine.stopSpeaking()
                                voiceEngine.playPopSound()
                                currentIndex = 0
                            }
                        },
                        modifier = Modifier
                            .size(46.dp)
                            .background(Color(0xFF00B894), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Next",
                            tint = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedStageArea(
    kidObject: KidObject,
    baseColor: Color
) {
    val motionType = remember(kidObject.name) {
        detectMotionType(kidObject.emoji, kidObject.name)
    }

    val infiniteTransition = rememberInfiniteTransition(label = "object_theater_motion")

    // Dynamic animations based on motionType:
    // 1. FLY_ACROSS: Zooms diagonally from left to right (like an airplane or rocket)
    val flyX by infiniteTransition.animateFloat(
        initialValue = -140f,
        targetValue = 140f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "flyX"
    )
    val flyY by infiniteTransition.animateFloat(
        initialValue = 40f,
        targetValue = -40f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "flyY"
    )

    // 2. CRAWL_WALK: Crawls horizontally from left to right with footsteps wiggle
    val walkX by infiniteTransition.animateFloat(
        initialValue = -130f,
        targetValue = 130f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "walkX"
    )
    val walkWiggle by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(220, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "walkWiggle"
    )

    // 3. DRIVE_ZOOM: Drives across horizontally with vroom bounce
    val driveX by infiniteTransition.animateFloat(
        initialValue = -150f,
        targetValue = 150f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "driveX"
    )

    // 4. BOUNCE_SQUISH: Bounces in the center with joyful spring physics
    val bounceY by infiniteTransition.animateFloat(
        initialValue = -25f,
        targetValue = 25f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bounceY"
    )
    val squishScale by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "squishScale"
    )

    // Big Circular Stage Pod
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .background(
                Brush.radialGradient(
                    colors = listOf(Color.White, baseColor.copy(alpha = 0.25f))
                ),
                shape = RoundedCornerShape(26.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        when (motionType) {
            MotionType.FLY_ACROSS -> {
                Box(
                    modifier = Modifier
                        .offset(x = flyX.dp, y = flyY.dp)
                        .rotate(-15f)
                ) {
                    Text(text = kidObject.emoji, fontSize = 68.sp)
                }
            }
            MotionType.CRAWL_WALK -> {
                Box(
                    modifier = Modifier
                        .offset(x = walkX.dp)
                        .rotate(walkWiggle)
                ) {
                    Text(text = kidObject.emoji, fontSize = 68.sp)
                }
            }
            MotionType.DRIVE_ZOOM -> {
                Box(
                    modifier = Modifier
                        .offset(x = driveX.dp)
                ) {
                    Text(text = kidObject.emoji, fontSize = 68.sp)
                }
            }
            MotionType.BOUNCE_SQUISH -> {
                Box(
                    modifier = Modifier
                        .offset(y = bounceY.dp)
                        .scale(squishScale)
                ) {
                    Text(text = kidObject.emoji, fontSize = 72.sp)
                }
            }
        }
    }
}
