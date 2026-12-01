package com.smartkids.funlearn.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.KidStory
import com.smartkids.funlearn.data.StoriesData
import com.smartkids.funlearn.data.StoryGrade

@Composable
fun StoryScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    var isUrduMode by remember { mutableStateOf(false) }
    var selectedGrade by remember { mutableStateOf<StoryGrade?>(null) }
    var activeStory by remember { mutableStateOf<KidStory?>(null) }

    val filteredStories = remember(selectedGrade) {
        if (selectedGrade == null) StoriesData.stories
        else StoriesData.stories.filter { it.grade == selectedGrade }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF8E7), Color(0xFFE8F8F5), Color(0xFFF4ECF7))
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Header
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (isUrduMode) "📖 بچوں کی اخلاقی کہانیاں 🌟" else "📖 Story Time! (Moral Stories) 🌟",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF2C3E50)
                    )
                    Text(
                        text = if (isUrduMode) "پلے کلاس سے پانچویں کلاس تک • سبق آموز کہانیاں" else "Playgroup to Class 5 • Read, Listen & Learn Good Morals!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF009432)
                    )
                }
            }

            // Prominent English / Urdu Language Switcher Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        voiceEngine.playPopSound()
                        isUrduMode = false
                        voiceEngine.speakCute("English Stories! Let's read and learn good morals!")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!isUrduMode) Color(0xFF0984E3) else Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                ) {
                    Text(
                        text = "🇬🇧 English",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = if (!isUrduMode) Color.White else Color(0xFF2C3E50)
                    )
                }

                Button(
                    onClick = {
                        voiceEngine.playPopSound()
                        isUrduMode = true
                        voiceEngine.speakUrduHaroof(
                            letterNameUrdu = "",
                            wordUrdu = "اردو کہانیاں! آئیں سبق آموز کہانی سنیں!",
                            fallbackRomanPhrase = "Urdu Stories! Aayein sabaq aamoz kahani sunein!"
                        )
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isUrduMode) Color(0xFF009432) else Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                ) {
                    Text(
                        text = "🌙 اردو (Urdu)",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isUrduMode) Color.White else Color(0xFF2C3E50)
                    )
                }
            }

            // Class Grade Filter Chips (All, Play-KG, Class 1-2, Class 3-5)
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedGrade == null,
                        onClick = {
                            voiceEngine.playPopSound()
                            selectedGrade = null
                        },
                        label = {
                            Text(if (isUrduMode) "🌟 تمام کلاسیں (${StoriesData.stories.size})" else "🌟 All Classes (${StoriesData.stories.size})")
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF6C5CE7),
                            selectedLabelColor = Color.White
                        )
                    )
                }
                items(StoryGrade.values()) { grade ->
                    FilterChip(
                        selected = selectedGrade == grade,
                        onClick = {
                            voiceEngine.playPopSound()
                            selectedGrade = grade
                        },
                        label = {
                            Text(if (isUrduMode) grade.labelUr else grade.labelEn)
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(grade.badgeColor),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Stories List
            CompositionLocalProvider(
                LocalLayoutDirection provides if (isUrduMode) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredStories) { story ->
                        StoryListCard(
                            story = story,
                            isUrduMode = isUrduMode,
                            onClick = {
                                voiceEngine.playPopSound()
                                activeStory = story
                            }
                        )
                    }
                }
            }

            // Bottom Navigation & Control Bar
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
                        .padding(horizontal = 20.dp, vertical = 10.dp),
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
                            .background(Color(0xFF009432), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Surface(
                        color = Color(0xFFE8F8F5),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = if (isUrduMode) "📖 اخلاقی کہانیاں 🌟" else "📖 Baby Tution Story 🌟",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF009432),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            voiceEngine.playCheerSound()
                            if (isUrduMode) {
                                voiceEngine.speakUrduHaroof(
                                    "",
                                    "آئیں پیاری اور سبق آموز کہانیاں پڑھیں اور سنیں!",
                                    "Aayein pyari aur sabaq aamoz kahaniyan parhein aur sunein!"
                                )
                            } else {
                                voiceEngine.speakCute("Story time! Tap any story to read and listen with a wonderful moral!")
                            }
                        },
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFFF9F43), CircleShape)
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

        // Story Reader Dialog
        activeStory?.let { story ->
            StoryReaderDialog(
                story = story,
                initialUrduMode = isUrduMode,
                voiceEngine = voiceEngine,
                onDismiss = {
                    voiceEngine.stopSpeaking()
                    activeStory = null
                }
            )
        }
    }
}

@Composable
fun StoryListCard(
    story: KidStory,
    isUrduMode: Boolean,
    onClick: () -> Unit
) {
    val cardColor = Color(story.colorHex)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(22.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(cardColor.copy(alpha = 0.14f), Color.White)
                    )
                )
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(62.dp)
                    .background(cardColor.copy(alpha = 0.2f), RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = story.emoji, fontSize = 26.sp, textAlign = TextAlign.Center)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(story.grade.badgeColor).copy(alpha = 0.16f)
                ) {
                    Text(
                        text = if (isUrduMode) story.grade.labelUr else story.grade.labelEn,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(story.grade.badgeColor),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (isUrduMode) story.titleUr else story.titleEn,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF2C3E50),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = if (isUrduMode) "🌟 سبق: ${story.moralUr}" else "🌟 Moral: ${story.moralEn}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF009432),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Surface(
                shape = CircleShape,
                color = cardColor,
                modifier = Modifier.size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("📖", fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun StoryReaderDialog(
    story: KidStory,
    initialUrduMode: Boolean,
    voiceEngine: KidsVoiceEngine,
    onDismiss: () -> Unit
) {
    var urduReader by remember { mutableStateOf(initialUrduMode) }
    val themeColor = Color(story.colorHex)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(8.dp)
                .shadow(20.dp, RoundedCornerShape(28.dp)),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFFDF8))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header: Grade Badge + Language Switcher + Close
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(story.grade.badgeColor)
                    ) {
                        Text(
                            text = if (urduReader) story.grade.labelUr else story.grade.labelEn,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }

                    // Toggle English / Urdu right inside the Story!
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            modifier = Modifier.clickable {
                                voiceEngine.stopSpeaking()
                                voiceEngine.playPopSound()
                                urduReader = false
                            },
                            shape = RoundedCornerShape(10.dp),
                            color = if (!urduReader) Color(0xFF0984E3) else Color(0xFFECEFF1)
                        ) {
                            Text(
                                text = "English",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (!urduReader) Color.White else Color.DarkGray,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                        Surface(
                            modifier = Modifier.clickable {
                                voiceEngine.stopSpeaking()
                                voiceEngine.playPopSound()
                                urduReader = true
                            },
                            shape = RoundedCornerShape(10.dp),
                            color = if (urduReader) Color(0xFF009432) else Color(0xFFECEFF1)
                        ) {
                            Text(
                                text = "اردو",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (urduReader) Color.White else Color.DarkGray,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(34.dp)
                            .background(Color(0xFFECEFF1), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.DarkGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Emoji Illustration Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(82.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(themeColor.copy(alpha = 0.18f), Color(0xFFFFF9E6))
                            ),
                            RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = story.emoji, fontSize = 44.sp)
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Title
                Text(
                    text = if (urduReader) story.titleUr else story.titleEn,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF2C3E50),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Scrollable Story Text + Highlighted Moral Card
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (urduReader) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(255.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 4.dp)
                    ) {
                        Text(
                            text = if (urduReader) story.bodyUr else story.bodyEn,
                            fontSize = if (urduReader) 16.sp else 15.sp,
                            lineHeight = if (urduReader) 26.sp else 23.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF2D3436)
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Moral Highlight Card
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = Color(0xFFE8F8F5),
                            shadowElevation = 2.dp
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = if (urduReader) "🌟 اخلاقی سبق:" else "🌟 Moral of the Story:",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFF009432)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = if (urduReader) story.moralUr else story.moralEn,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E8449)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Audio Controls: Listen Story | Listen Moral | Stop
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            if (urduReader) {
                                voiceEngine.speakUrduStory(
                                    urduText = "${story.titleUr}۔ ${story.bodyUr}",
                                    romanFallback = "${story.titleEn}. ${story.bodyRomanUr}"
                                )
                            } else {
                                voiceEngine.speakCute("${story.titleEn}. ${story.bodyEn}")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = themeColor),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = if (urduReader) "🔊 کہانی سنیں" else "🔊 Listen Story",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }

                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            if (urduReader) {
                                voiceEngine.speakUrduStory(
                                    urduText = "اخلاقی سبق: ${story.moralUr}",
                                    romanFallback = "Moral: ${story.moralRomanUr}"
                                )
                            } else {
                                voiceEngine.speakCute("Moral of the story: ${story.moralEn}")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009432)),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = if (urduReader) "⭐ سبق سنیں" else "⭐ Moral",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }

                    IconButton(
                        onClick = {
                            voiceEngine.stopSpeaking()
                            voiceEngine.playPopSound()
                        },
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color(0xFFD63031), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Stop,
                            contentDescription = "Stop",
                            tint = Color.White
                        )
                    }
                }
            }
        }
    }
}
