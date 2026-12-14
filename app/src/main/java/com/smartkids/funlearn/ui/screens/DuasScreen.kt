package com.smartkids.funlearn.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.ContentRepository
import com.smartkids.funlearn.data.DuaItem
import com.smartkids.funlearn.data.DuaSection
import com.smartkids.funlearn.ui.components.KidsHeader
import com.smartkids.funlearn.ui.components.SpeedChip

private val tileColors = listOf(
    0xFF10AC84, 0xFF0984E3, 0xFF6C5CE7, 0xFFE17055, 0xFF00B894, 0xFFFF9F43, 0xFFE84393, 0xFF00CEC9
)

@Composable
fun DuasScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val all = remember { ContentRepository.duas(context) }
    var section by remember { mutableStateOf(DuaSection.DAILY) }
    val items = remember(section) { all.filter { it.section == section.key } }
    var selected by remember { mutableStateOf<DuaItem?>(null) }
    var autoPlaying by remember { mutableStateOf(false) }
    var playIndex by remember { mutableIntStateOf(-1) }

    // Play All: Arabic, then Urdu meaning, one after another
    LaunchedEffect(autoPlaying, section) {
        if (!autoPlaying) { playIndex = -1; return@LaunchedEffect }
        fun playAt(i: Int) {
            if (!autoPlaying || i >= items.size) { autoPlaying = false; playIndex = -1; return }
            playIndex = i
            val d = items[i]
            voiceEngine.speakArabic(d.arabic, d.roman) {
                voiceEngine.speakUrdu(d.urdu, d.english) { playAt(i + 1) }
            }
        }
        playAt(0)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFE8FFF4), Color(0xFFFFFBEA), Color(0xFFEAF6FF))))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            KidsHeader(
                title = "🤲 دعائیں • Duas",
                subtitle = "روزانہ دعائیں، اذان، کلمے، سورتیں اور نورانی قاعدہ",
                accent = Color(0xFF10AC84),
                voiceEngine = voiceEngine,
                titleSize = 22.sp
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                contentPadding = PaddingValues(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(DuaSection.entries) { s ->
                    val sel = s == section
                    Box(
                        modifier = Modifier
                            .shadow(if (sel) 6.dp else 1.dp, RoundedCornerShape(50))
                            .background(if (sel) Color(0xFF10AC84) else Color.White, RoundedCornerShape(50))
                            .border(1.5.dp, Color(0xFF10AC84).copy(alpha = 0.5f), RoundedCornerShape(50))
                            .clickable {
                                voiceEngine.playPopSound()
                                autoPlaying = false
                                voiceEngine.stopSpeaking()
                                section = s
                            }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            "${s.emoji} ${s.label}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = if (sel) Color.White else Color(0xFF10AC84)
                        )
                    }
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(items) { idx, d ->
                    val c = Color(tileColors[idx % tileColors.size])
                    val playing = idx == playIndex
                    Column(
                        modifier = Modifier
                            .heightIn(min = 150.dp)
                            .shadow(if (playing) 14.dp else 6.dp, RoundedCornerShape(26.dp))
                            .background(
                                Brush.verticalGradient(listOf(lerp(c, Color.White, 0.3f), c)),
                                RoundedCornerShape(26.dp)
                            )
                            .border(if (playing) 4.dp else 0.dp, Color(0xFFFFD32A), RoundedCornerShape(26.dp))
                            .clickable {
                                voiceEngine.playPopSound()
                                autoPlaying = false
                                selected = d
                                voiceEngine.speakArabic(d.arabic, d.roman)
                            }
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(d.emoji, fontSize = 34.sp, color = Color.White, textAlign = TextAlign.Center)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            d.titleUrdu,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                        Text(
                            d.title,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.92f),
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                    }
                }
            }

            // Bottom bar: back • play all • speed + sound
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
                            autoPlaying = false
                            onBack()
                        },
                        modifier = Modifier.size(50.dp).background(Color(0xFF10AC84), CircleShape)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.size(26.dp))
                    }
                    Button(
                        onClick = {
                            voiceEngine.playPopSound()
                            if (autoPlaying) { autoPlaying = false; voiceEngine.stopSpeaking() } else autoPlaying = true
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = if (autoPlaying) Color(0xFFD63031) else Color(0xFF00B894)),
                        shape = RoundedCornerShape(24.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
                    ) {
                        Icon(if (autoPlaying) Icons.Default.Stop else Icons.Default.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (autoPlaying) "Stop" else "سب سنیں", fontSize = 15.sp, fontWeight = FontWeight.Black, color = Color.White)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        SpeedChip(voiceEngine = voiceEngine, compact = true)
                        IconButton(
                            onClick = {
                                autoPlaying = false
                                voiceEngine.playCheerSound()
                                voiceEngine.speakUrdu(
                                    "آئیں روزانہ کی پیاری دعائیں سیکھیں۔ ہر کام بسم اللہ سے شروع کریں۔",
                                    "Let's learn our daily duas. Start every work with Bismillah."
                                )
                            },
                            modifier = Modifier.size(50.dp).background(Color(0xFFFECA57), CircleShape)
                        ) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Sound", tint = Color.White, modifier = Modifier.size(26.dp))
                        }
                    }
                }
            }
        }

        selected?.let { d ->
            DuaDetailDialog(item = d, voiceEngine = voiceEngine, onDismiss = {
                voiceEngine.stopSpeaking()
                selected = null
            })
        }
    }
}

@Composable
private fun DuaDetailDialog(item: DuaItem, voiceEngine: KidsVoiceEngine, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier.fillMaxWidth(0.94f).heightIn(max = 640.dp),
            shape = RoundedCornerShape(30.dp),
            color = Color.White,
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()).padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(item.emoji, fontSize = 40.sp)
                Text(item.titleUrdu, fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color(0xFF10AC84), textAlign = TextAlign.Center)
                Text(item.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Gray, textAlign = TextAlign.Center)
                Spacer(Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF1FFF8), RoundedCornerShape(20.dp))
                        .border(2.dp, Color(0xFFB8F2C9), RoundedCornerShape(20.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        item.arabic,
                        style = TextStyle(
                            fontSize = 26.sp,
                            lineHeight = 46.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B4332),
                            textAlign = TextAlign.Center,
                            textDirection = TextDirection.Rtl
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                if (item.roman.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text(item.roman, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF6C5CE7), textAlign = TextAlign.Center)
                }
                if (item.urdu.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text("اردو ترجمہ", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color(0xFFE17055))
                    Text(
                        item.urdu,
                        style = TextStyle(fontSize = 17.sp, lineHeight = 30.sp, color = Color(0xFF2D3436), textAlign = TextAlign.Center, textDirection = TextDirection.Rtl),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                if (item.english.isNotBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Text(item.english, fontSize = 13.sp, color = Color(0xFF636E72), textAlign = TextAlign.Center)
                }
                if (item.reference.isNotBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Text("📚 ${item.reference}", fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
                }
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SoundPill("🔊 عربی", Color(0xFF10AC84)) { voiceEngine.speakArabic(item.arabic, item.roman) }
                    SoundPill("🔊 اردو", Color(0xFF0984E3)) { voiceEngine.speakUrdu(item.urdu, item.english) }
                    if (item.english.isNotBlank()) SoundPill("🔊 EN", Color(0xFFE17055)) { voiceEngine.speakCute(item.english) }
                }
                if (!voiceEngine.hasArabicVoice) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "ℹ️ عربی آواز کے لیے فون کی Settings میں Google Speech کی Arabic voice انسٹال کریں۔ صحیح تلفظ کے لیے قاری صاحب سے بھی سنیں۔",
                        fontSize = 11.sp, color = Color(0xFFD63031), textAlign = TextAlign.Center
                    )
                }
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .background(Color(0xFF6C5CE7), RoundedCornerShape(50))
                        .clickable { onDismiss() }
                        .padding(horizontal = 36.dp, vertical = 10.dp)
                ) {
                    Text("ٹھیک ہے ✓ Done", color = Color.White, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
private fun SoundPill(label: String, color: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .shadow(4.dp, RoundedCornerShape(50))
            .background(color, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Text(label, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Black)
    }
}
