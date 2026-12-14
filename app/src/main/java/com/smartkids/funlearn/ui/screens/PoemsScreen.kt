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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.data.ContentRepository
import com.smartkids.funlearn.data.PoemItem
import com.smartkids.funlearn.ui.components.KidsHeader
import com.smartkids.funlearn.ui.components.SpeedChip

@Composable
fun PoemsScreen(
    voiceEngine: KidsVoiceEngine,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val all = remember { ContentRepository.poems(context) }
    var urduMode by remember { mutableStateOf(false) }
    val poems = remember(urduMode) { all.filter { it.lang == if (urduMode) "UR" else "EN" } }
    var open by remember { mutableStateOf<PoemItem?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFFFF0F6), Color(0xFFF3EDFF), Color(0xFFE8F4FF))))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            KidsHeader(
                title = "🎵 Poems • نظمیں",
                subtitle = "English & Urdu poems for bright little minds",
                accent = Color(0xFFE84393),
                voiceEngine = voiceEngine,
                titleSize = 22.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
            ) {
                LangPill("🇬🇧 English Poems", !urduMode) {
                    voiceEngine.playPopSound(); voiceEngine.stopSpeaking(); urduMode = false
                }
                LangPill("🇵🇰 اردو نظمیں", urduMode) {
                    voiceEngine.playPopSound(); voiceEngine.stopSpeaking(); urduMode = true
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(poems) { p ->
                    val c = Color(p.colorHex)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(6.dp, RoundedCornerShape(24.dp))
                            .background(Brush.horizontalGradient(listOf(lerp(c, Color.White, 0.25f), c)), RoundedCornerShape(24.dp))
                            .clickable {
                                voiceEngine.playPopSound()
                                open = p
                            }
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(56.dp).background(Color.White.copy(alpha = 0.3f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Text(p.emoji, fontSize = 30.sp) }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(p.title, fontSize = 17.sp, fontWeight = FontWeight.Black, color = Color.White)
                            Text("${p.titleOther} • ${p.author}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.92f))
                        }
                        Text("▶", fontSize = 22.sp, color = Color.White)
                    }
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth().shadow(12.dp, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                color = Color.White,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { voiceEngine.playPopSound(); onBack() },
                        modifier = Modifier.size(50.dp).background(Color(0xFFE84393), CircleShape)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.size(26.dp))
                    }
                    Text(if (urduMode) "${poems.size} نظمیں" else "${poems.size} poems", fontSize = 15.sp, fontWeight = FontWeight.Black, color = Color(0xFFE84393))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        SpeedChip(voiceEngine = voiceEngine, compact = true)
                        IconButton(
                            onClick = {
                                voiceEngine.playCheerSound()
                                if (urduMode) voiceEngine.speakUrdu("آئیں پیاری پیاری نظمیں پڑھیں اور سنیں!", "Let's read Urdu poems!")
                                else voiceEngine.speakCute("Poem time! Tap a poem to read and sing along!")
                            },
                            modifier = Modifier.size(50.dp).background(Color(0xFFFECA57), CircleShape)
                        ) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Sound", tint = Color.White, modifier = Modifier.size(26.dp))
                        }
                    }
                }
            }
        }

        open?.let { p ->
            PoemReaderDialog(poem = p, voiceEngine = voiceEngine, onDismiss = {
                voiceEngine.stopSpeaking()
                open = null
            })
        }
    }
}

@Composable
private fun LangPill(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .shadow(if (selected) 6.dp else 1.dp, RoundedCornerShape(50))
            .background(if (selected) Color(0xFFE84393) else Color.White, RoundedCornerShape(50))
            .border(1.5.dp, Color(0xFFE84393).copy(alpha = 0.5f), RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 9.dp)
    ) {
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Black, color = if (selected) Color.White else Color(0xFFE84393))
    }
}

/** Shows a poem and reads it aloud line by line, highlighting the line being read (karaoke style). */
@Composable
private fun PoemReaderDialog(poem: PoemItem, voiceEngine: KidsVoiceEngine, onDismiss: () -> Unit) {
    var current by remember { mutableIntStateOf(-1) }
    var reading by remember { mutableStateOf(false) }
    val isUrdu = poem.lang == "UR"

    fun readFrom(i: Int) {
        if (!reading || i >= poem.lines.size) { reading = false; current = -1; return }
        current = i
        val line = poem.lines[i]
        if (isUrdu) voiceEngine.speakUrdu(line, poem.titleOther) { readFrom(i + 1) }
        else voiceEngine.speakWordOnly(line) { readFrom(i + 1) }
    }

    DisposableEffect(Unit) { onDispose { voiceEngine.stopSpeaking() } }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier.fillMaxWidth(0.94f).heightIn(max = 660.dp),
            shape = RoundedCornerShape(30.dp),
            color = Color.White,
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()).padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(poem.emoji, fontSize = 42.sp)
                Text(poem.title, fontSize = 21.sp, fontWeight = FontWeight.Black, color = Color(poem.colorHex), textAlign = TextAlign.Center)
                Text("${poem.titleOther} • ${poem.author}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray, textAlign = TextAlign.Center)
                Spacer(Modifier.height(12.dp))
                poem.lines.forEachIndexed { i, line ->
                    val active = i == current
                    Text(
                        line,
                        style = TextStyle(
                            fontSize = if (isUrdu) 19.sp else 17.sp,
                            lineHeight = if (isUrdu) 34.sp else 26.sp,
                            fontWeight = if (active) FontWeight.Black else FontWeight.SemiBold,
                            color = if (active) Color.White else Color(0xFF2D3436),
                            textAlign = TextAlign.Center,
                            textDirection = if (isUrdu) TextDirection.Rtl else TextDirection.Ltr
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp)
                            .background(if (active) Color(poem.colorHex) else Color.Transparent, RoundedCornerShape(12.dp))
                            .clickable {
                                reading = false
                                current = i
                                if (isUrdu) voiceEngine.speakUrdu(line, poem.titleOther) else voiceEngine.speakWordOnly(line)
                            }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "💡 ${poem.moral}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF00B894),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().background(Color(0xFFE8FFF4), RoundedCornerShape(14.dp)).padding(10.dp)
                )
                if (isUrdu && !voiceEngine.hasUrduVoice) {
                    Spacer(Modifier.height(6.dp))
                    Text("ℹ️ اردو آواز کے لیے Google Speech میں Urdu voice انسٹال کریں۔", fontSize = 11.sp, color = Color(0xFFD63031), textAlign = TextAlign.Center)
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .shadow(4.dp, RoundedCornerShape(50))
                            .background(if (reading) Color(0xFFD63031) else Color(0xFF00B894), RoundedCornerShape(50))
                            .clickable {
                                if (reading) {
                                    reading = false; current = -1; voiceEngine.stopSpeaking()
                                } else {
                                    reading = true; readFrom(0)
                                }
                            }
                            .padding(horizontal = 22.dp, vertical = 11.dp)
                    ) {
                        Text(if (reading) "⏹ Stop" else "▶ پڑھ کر سنائیں", color = Color.White, fontWeight = FontWeight.Black)
                    }
                    Box(
                        modifier = Modifier
                            .background(Color(0xFF6C5CE7), RoundedCornerShape(50))
                            .clickable { onDismiss() }
                            .padding(horizontal = 22.dp, vertical = 11.dp)
                    ) {
                        Text("✓ Done", color = Color.White, fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}
