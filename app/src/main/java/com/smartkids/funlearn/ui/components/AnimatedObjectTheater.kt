package com.smartkids.funlearn.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.smartkids.funlearn.audio.KidSpeed
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.KidObject

enum class MotionType {
    FLY_ACROSS,
    CRAWL_WALK,
    DRIVE_ZOOM,
    BOUNCE_SQUISH
}

fun detectMotionType(emoji: String, name: String): MotionType {
    val flyEmojis = listOf("✈️", "🚀", "🦋", "🪁", "🐦", "🦉", "🦅", "🛸", "🎈", "🪂", "🐝", "🦜")
    if (flyEmojis.any { emoji.contains(it) } ||
        name.contains("Airplane", ignoreCase = true) ||
        name.contains("Rocket", ignoreCase = true) ||
        name.contains("Jahaaz", ignoreCase = true) ||
        name.contains("جہاز") ||
        name.contains("تتلی") ||
        name.contains("پتنگ") ||
        name.contains("طوطا")
    ) {
        return MotionType.FLY_ACROSS
    }

    val driveEmojis = listOf("🚗", "🚂", "🚐", "🚙", "⛵", "🐎", "🪀", "🚲", "🏍️")
    if (driveEmojis.any { emoji.contains(it) } ||
        name.contains("Car", ignoreCase = true) ||
        name.contains("Train", ignoreCase = true) ||
        name.contains("Gaari", ignoreCase = true) ||
        name.contains("ریل") ||
        name.contains("گاڑی")
    ) {
        return MotionType.DRIVE_ZOOM
    }

    val walkEmojis = listOf("🐜", "🐱", "🐶", "🐻", "🦊", "🦆", "🐸", "🦁", "🐯", "🐰", "🦓", "🦒", "🐭", "🐮", "🐐", "🐴", "🐪", "🐘", "🐊", "🐢", "🐑")
    if (walkEmojis.any { emoji.contains(it) } ||
        name.contains("Ant", ignoreCase = true) ||
        name.contains("Dog", ignoreCase = true) ||
        name.contains("Cat", ignoreCase = true) ||
        name.contains("بلی") ||
        name.contains("خرگوش") ||
        name.contains("اونٹ") ||
        name.contains("بکری")
    ) {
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
    isUrdu: Boolean = false,
    urduLetterName: String = "",
    onDismiss: () -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    val currentObject = objects.getOrNull(currentIndex) ?: objects.firstOrNull()
    val baseColor = Color(colorHex)

    fun speakCurrent(onDone: (() -> Unit)? = null) {
        currentObject?.let { obj ->
            if (isUrdu) {
                // Urdu mode: ONLY speak Urdu haroof & word, NO spelling!
                voiceEngine.speakUrduHaroof(
                    letterNameUrdu = urduLetterName,
                    wordUrdu = obj.urduWord.ifBlank { obj.name },
                    fallbackRomanPhrase = obj.soundPhrase,
                    onComplete = onDone
                )
            } else {
                voiceEngine.spellItemWord(letter, obj.name, onDone)
            }
        }
    }

    // Automatically speak the current object, and when speech ends, advance to next object!
    LaunchedEffect(currentIndex) {
        speakCurrent {
            if (currentIndex < objects.size - 1) {
                currentIndex++
            } else {
                voiceEngine.playCheerSound()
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
                // Top Header: Haroof/Letter Badge, Title & Close Button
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
                            text = if (isUrdu) "🌙 اردو حروفِ تہجی 🎈" else "🎬 Animated Theater! 🎈",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF2C3E50)
                        )
                        Text(
                            text = if (isUrdu) "${urduLetterName.ifBlank { letter }} • تصویر ${(currentIndex + 1)} / ${objects.size}" else "Object ${(currentIndex + 1)} of ${objects.size}",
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

                // Object Display Section:
                // - In Urdu mode: ONLY Haroof & Urdu word (NO spell shown!)
                // - In English mode: Word + Spelling Badges + Spell/Word buttons
                currentObject?.let { obj ->
                    if (isUrdu) {
                        val displayUrduWord = obj.urduWord.ifBlank { obj.name }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = baseColor.copy(alpha = 0.14f),
                            shadowElevation = 2.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 22.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "$letter  سے  $displayUrduWord",
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFF2D3436),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        if (urduLetterName.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "حرف: $letter ($urduLetterName)",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = baseColor
                            )
                        }
                    } else {
                        Text(
                            text = "$letter for ${obj.name}",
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
                                    border = CardDefaults.outlinedCardBorder().copy(
                                        brush = Brush.linearGradient(listOf(baseColor, Color(0xFFE17055)))
                                    ),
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

                        Spacer(modifier = Modifier.height(10.dp))

                        // Separate buttons: Hear Haroof/Word OR Hear Spelling
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = {
                                    voiceEngine.playPopSound()
                                    voiceEngine.speakWordOnly(obj.name)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0984E3)),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("🔊 Word", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                            Button(
                                onClick = {
                                    voiceEngine.playPopSound()
                                    voiceEngine.speakSpellingOnly(obj.name)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9F43)),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("🔤 Spell", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Horizontal Carousel of All Objects in this letter (Tap to Switch)
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (isUrdu) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        itemsIndexed(objects) { idx, item ->
                            val isSelected = idx == currentIndex
                            val chipLabel = if (isUrdu) item.urduWord.ifBlank { item.name } else item.name
                            Surface(
                                modifier = Modifier
                                    .padding(horizontal = 5.dp)
                                    .size(72.dp, 70.dp)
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
                                        text = chipLabel,
                                        fontSize = if (isUrdu) 12.sp else 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else Color.DarkGray,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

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
                            voiceEngine.playPopSound()
                            speakCurrent()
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
                            voiceEngine.stopSpeaking()
                            voiceEngine.playPopSound()
                            currentIndex = if (currentIndex < objects.size - 1) currentIndex + 1 else 0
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

    // 1. FLY_ACROSS: Zooms diagonally from left to right (like an airplane or rocket)
    val flyX by infiniteTransition.animateFloat(
        initialValue = -140f,
        targetValue = 140f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(2800), easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "flyX"
    )
    val flyY by infiniteTransition.animateFloat(
        initialValue = 40f,
        targetValue = -40f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(2800), easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "flyY"
    )

    // 2. CRAWL_WALK: Crawls horizontally from left to right with footsteps wiggle
    val walkX by infiniteTransition.animateFloat(
        initialValue = -130f,
        targetValue = 130f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(3200), easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "walkX"
    )
    val walkWiggle by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(220), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "walkWiggle"
    )

    // 3. DRIVE_ZOOM: Drives across horizontally with vroom bounce
    val driveX by infiniteTransition.animateFloat(
        initialValue = -150f,
        targetValue = 150f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(2400), easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "driveX"
    )

    // 4. BOUNCE_SQUISH: Bounces in the center with joyful spring physics
    val bounceY by infiniteTransition.animateFloat(
        initialValue = -25f,
        targetValue = 25f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(650), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bounceY"
    )
    val squishScale by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(650), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "squishScale"
    )

    // Big Stage Pod
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(175.dp)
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
