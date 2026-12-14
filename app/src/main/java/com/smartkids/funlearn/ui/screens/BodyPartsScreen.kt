package com.smartkids.funlearn.ui.screens

import androidx.compose.foundation.layout.navigationBarsPadding
import com.smartkids.funlearn.ui.components.SpeedChip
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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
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
import androidx.compose.runtime.mutableStateOf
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
import com.smartkids.funlearn.ui.components.KidsHeader
import com.smartkids.funlearn.data.BodyAnimType
import com.smartkids.funlearn.data.BodyPartItem
import com.smartkids.funlearn.data.BodyPartsData

@Composable
fun BodyPartsScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var selectedIndex by remember { mutableStateOf<Int?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFFDF2FA), Color(0xFFFFF5EE), Color(0xFFEAF6FF))
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Premium gradient header with speed control
            KidsHeader(
                title = "Body Parts 👀 💪",
                subtitle = "جسم کے حصے • Tap Word or Spell button to listen!",
                accent = Color(0xFFE84393),
                voiceEngine = voiceEngine,
                titleSize = 22.sp
            )

            // 2-Column Animated Body Parts Grid
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    itemsIndexed(BodyPartsData.parts) { index, item ->
                        BodyPartAnimatedCard(
                            item = item,
                            onCardTap = {
                                voiceEngine.playPopSound()
                                selectedIndex = index
                            },
                            onWordTap = {
                                voiceEngine.playPopSound()
                                voiceEngine.speakWordOnly(item.englishName, item.funFact)
                            },
                            onSpellTap = {
                                voiceEngine.playPopSound()
                                voiceEngine.speakSpellingOnly(item.englishName)
                            }
                        )
                    }
                }
            }

            // Bottom Control Bar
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
                            .background(Color(0xFFE84393), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Surface(
                        color = Color(0xFFFDF2FA),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "⭐ Baby Tution Body Parts 🧒",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFE84393),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SpeedChip(voiceEngine = voiceEngine, compact = true)
                        IconButton(
                            onClick = {
                                voiceEngine.playCheerSound()
                                voiceEngine.speakCute("Head, Eyes, Ears, Nose, Hands, and Feet! Let's learn Body Parts!")
                            },
                            modifier = Modifier
                                .size(50.dp)
                                .background(Color(0xFF00CEC9), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.VolumeUp,
                                contentDescription = "Sound",
                                tint = Color.White,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                }
            }
        }

        // Animated Body Part Stage Theater
        selectedIndex?.let { startIdx ->
            BodyPartStageDialog(
                initialIndex = startIdx,
                voiceEngine = voiceEngine,
                onDismiss = {
                    voiceEngine.stopSpeaking()
                    selectedIndex = null
                }
            )
        }
    }
}

@Composable
fun AnimatedBodyIcon(
    emoji: String,
    animType: BodyAnimType,
    fontSizeSp: Int = 46,
    animate: Boolean = false
) {
    if (!animate) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = emoji, fontSize = fontSizeSp.sp)
        }
        return
    }
    val transition = rememberInfiniteTransition(label = "body_part_anim")

    val scaleBeat by transition.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.22f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(550), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scaleBeat"
    )
    val rotateWave by transition.animateFloat(
        initialValue = -16f,
        targetValue = 16f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(420), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotateWave"
    )
    val walkOffset by transition.animateFloat(
        initialValue = -14f,
        targetValue = 14f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(900), easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "walkOffset"
    )
    val bounceY by transition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(700), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bounceY"
    )
    val blinkScaleY by transition.animateFloat(
        initialValue = 1f,
        targetValue = 0.72f,
        animationSpec = infiniteRepeatable(
            animation = tween(KidSpeed.anim(850), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "blinkScaleY"
    )

    val modifier = when (animType) {
        BodyAnimType.HEARTBEAT -> Modifier.scale(scaleBeat)
        BodyAnimType.WAVE -> Modifier.rotate(rotateWave)
        BodyAnimType.WALK_STEP -> Modifier.offset(x = walkOffset.dp, y = bounceY.dp)
        BodyAnimType.BLINK_LOOK -> Modifier.scale(scaleX = 1.05f, scaleY = blinkScaleY)
        BodyAnimType.WIGGLE -> Modifier.rotate(rotateWave * 0.6f)
        BodyAnimType.BOUNCE_GLOW -> Modifier.offset(y = bounceY.dp).scale(1.06f)
    }

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Text(text = emoji, fontSize = fontSizeSp.sp)
    }
}

@Composable
fun BodyPartAnimatedCard(
    item: BodyPartItem,
    onCardTap: () -> Unit,
    onWordTap: () -> Unit,
    onSpellTap: () -> Unit
) {
    val cardColor = Color(item.colorHex)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(22.dp))
            .clickable { onCardTap() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(cardColor.copy(alpha = 0.16f), Color.White)
                    )
                )
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Animated Icon Container
            Box(
                modifier = Modifier
                    .size(66.dp)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                AnimatedBodyIcon(
                    emoji = item.emoji,
                    animType = item.animType,
                    fontSizeSp = 38
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.englishName,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF2C3E50)
            )
            Text(
                text = "${item.urduName} (${item.romanUrdu})",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = cardColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Two Separate Buttons: Haroof / Word AND Spell (press whichever you want!)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(34.dp)
                        .clickable { onWordTap() },
                    shape = RoundedCornerShape(10.dp),
                    color = cardColor
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "🔊 Word",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(34.dp)
                        .clickable { onSpellTap() },
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF2C3E50)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "🔤 Spell",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BodyPartStageDialog(
    initialIndex: Int,
    voiceEngine: KidsVoiceEngine,
    onDismiss: () -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(initialIndex) }
    val item = BodyPartsData.parts[currentIndex]
    val baseColor = Color(item.colorHex)

    LaunchedEffect(currentIndex) {
        voiceEngine.speakWordOnly(item.englishName, item.funFact)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .padding(8.dp)
                .shadow(20.dp, RoundedCornerShape(30.dp)),
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(baseColor.copy(alpha = 0.14f), Color.White)
                        )
                    )
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🧒 Body Part (${currentIndex + 1}/${BodyPartsData.parts.size})",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = baseColor
                    )

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFFECEFF1), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.DarkGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Big Animated Stage Pod
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(165.dp)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(Color.White, baseColor.copy(alpha = 0.25f))
                            ),
                            RoundedCornerShape(24.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    AnimatedBodyIcon(
                        emoji = item.emoji,
                        animType = item.animType,
                        fontSizeSp = 84,
                        animate = true
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "${item.englishName}  •  ${item.urduName}",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF2C3E50),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = item.funFact,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF636E72),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Letter Tiles for Spelling Visual
                val letters = item.englishName.uppercase().filter { it.isLetter() }.map { it.toString() }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    letters.forEach { char ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = baseColor.copy(alpha = 0.16f)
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

                Spacer(modifier = Modifier.height(14.dp))

                // 3 Interactive Choice Buttons: Hear Word/Haroof, Hear Spell, or Hear Urdu
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            voiceEngine.speakWordOnly(item.englishName, item.funFact)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = baseColor),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🔊 Word", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }

                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            voiceEngine.speakSpellingOnly(item.englishName)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9F43)),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🔤 Spell", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }

                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            voiceEngine.speakUrduHaroof(
                                letterNameUrdu = "",
                                wordUrdu = item.urduName,
                                fallbackRomanPhrase = item.romanUrdu
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00B894)),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🌙 اردو", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Prev / Next Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            voiceEngine.playPopSound()
                            currentIndex = if (currentIndex > 0) currentIndex - 1 else BodyPartsData.parts.lastIndex
                        },
                        modifier = Modifier
                            .size(46.dp)
                            .background(Color(0xFF6C5CE7), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Previous",
                            tint = Color.White
                        )
                    }

                    Text(
                        text = "Tap Word, Spell or اردو!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )

                    IconButton(
                        onClick = {
                            voiceEngine.playPopSound()
                            currentIndex = if (currentIndex < BodyPartsData.parts.lastIndex) currentIndex + 1 else 0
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
