package com.smartkids.funlearn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.smartkids.funlearn.audio.KidSpeed
import com.smartkids.funlearn.audio.VoiceLang
import com.smartkids.funlearn.audio.KidsVoiceEngine
import com.smartkids.funlearn.ui.screens.AbcScreen
import com.smartkids.funlearn.ui.screens.BodyPartsScreen
import com.smartkids.funlearn.ui.screens.HomeScreen
import com.smartkids.funlearn.ui.screens.NumbersScreen
import com.smartkids.funlearn.ui.screens.QuizGameScreen
import com.smartkids.funlearn.ui.screens.StoryScreen
import com.smartkids.funlearn.ui.screens.UrduScreen
import com.smartkids.funlearn.ui.screens.DuasScreen
import com.smartkids.funlearn.ui.screens.PoemsScreen
import com.smartkids.funlearn.data.QuestionCategory
import com.smartkids.funlearn.data.QuizRepository
import com.smartkids.funlearn.ui.theme.KidsFunLearnTheme

enum class Screen {
    HOME,
    ABC,
    URDU,
    NUMBERS,
    BODY_PARTS,
    STORY,
    QUIZ,
    DUAS,
    POEMS
}

class MainActivity : ComponentActivity() {
    private lateinit var voiceEngine: KidsVoiceEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        KidSpeed.init(this)
        VoiceLang.init(this)
        voiceEngine = KidsVoiceEngine(this)

        // Warm up the big quiz banks in the background so the quiz opens instantly
        val appCtx = applicationContext
        Thread {
            QuestionCategory.entries.forEach { QuizRepository.questions(appCtx, it) }
        }.start()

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
    var currentScreen by remember { mutableStateOf(Screen.HOME) }

    DisposableEffect(Unit) {
        onDispose {
            voiceEngine.stopSpeaking()
        }
    }

    // Android system back button returns to HOME
    BackHandler(enabled = currentScreen != Screen.HOME) {
        voiceEngine.stopSpeaking()
        currentScreen = Screen.HOME
    }

    // Soft fade between sections for a smoother, premium feel
    Crossfade(targetState = currentScreen, animationSpec = tween(KidSpeed.anim(280)), label = "screen") { screen ->
    when (screen) {
        Screen.HOME -> HomeScreen(
            voiceEngine = voiceEngine,
            onNavigateAbc = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.ABC
            },
            onNavigateUrdu = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.URDU
            },
            onNavigateNumbers = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.NUMBERS
            },
            onNavigateBodyParts = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.BODY_PARTS
            },
            onNavigateStory = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.STORY
            },
            onNavigateQuiz = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.QUIZ
            },
            onNavigateDuas = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.DUAS
            },
            onNavigatePoems = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.POEMS
            }
        )
        Screen.ABC -> AbcScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
        Screen.URDU -> UrduScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
        Screen.NUMBERS -> NumbersScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
        Screen.BODY_PARTS -> BodyPartsScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
        Screen.STORY -> StoryScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
        Screen.QUIZ -> QuizGameScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
        Screen.DUAS -> DuasScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
        Screen.POEMS -> PoemsScreen(
            voiceEngine = voiceEngine,
            onBack = {
                voiceEngine.stopSpeaking()
                currentScreen = Screen.HOME
            }
        )
    }
    }
}
