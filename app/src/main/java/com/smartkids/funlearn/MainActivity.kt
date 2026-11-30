package com.smartkids.funlearn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.ui.components.KidsBottomNavBar
import com.smartkids.funlearn.ui.screens.AbcScreen
import com.smartkids.funlearn.ui.screens.NumbersScreen
import com.smartkids.funlearn.ui.screens.QuizGameScreen
import com.smartkids.funlearn.ui.screens.UrduScreen
import com.smartkids.funlearn.ui.theme.KidsFunLearnTheme

enum class Screen {
    ABC,
    URDU,
    NUMBERS,
    QUIZ
}

class MainActivity : ComponentActivity() {
    private lateinit var voiceEngine: KidsVoiceEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        voiceEngine = KidsVoiceEngine(this)

        setContent {
            KidsFunLearnTheme {
                KidsAppNavigation(voiceEngine = voiceEngine)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::voiceEngine.isInitialized) {
            voiceEngine.destroy()
        }
    }
}

@Composable
fun KidsAppNavigation(voiceEngine: KidsVoiceEngine) {
    var currentScreen by remember { mutableStateOf(Screen.ABC) }

    DisposableEffect(Unit) {
        onDispose {
            voiceEngine.stopSpeaking()
        }
    }

    Scaffold(
        bottomBar = {
            KidsBottomNavBar(
                currentScreen = currentScreen,
                onTabSelected = { selected ->
                    voiceEngine.stopSpeaking()
                    voiceEngine.playPopSound()
                    currentScreen = selected
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                Screen.ABC -> AbcScreen(
                    voiceEngine = voiceEngine,
                    onBack = { currentScreen = Screen.ABC }
                )
                Screen.URDU -> UrduScreen(
                    voiceEngine = voiceEngine,
                    onBack = { currentScreen = Screen.ABC }
                )
                Screen.NUMBERS -> NumbersScreen(
                    voiceEngine = voiceEngine,
                    onBack = { currentScreen = Screen.ABC }
                )
                Screen.QUIZ -> QuizGameScreen(
                    voiceEngine = voiceEngine,
                    onBack = { currentScreen = Screen.ABC }
                )
            }
        }
    }
}
