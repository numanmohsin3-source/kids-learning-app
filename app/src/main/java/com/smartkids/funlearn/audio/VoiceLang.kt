package com.smartkids.funlearn.audio

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** Which language the quiz reads questions in. Saved across app restarts. */
enum class VoiceLangMode(val label: String, val emoji: String) {
    URDU("اردو", "🇵🇰"),
    ENGLISH("English", "🇬🇧"),
    BOTH("دونوں / Both", "🔁")
}

object VoiceLang {
    private const val PREFS = "kids_voice_lang"
    private const val KEY = "mode"
    private var appContext: Context? = null

    var mode by mutableStateOf(VoiceLangMode.URDU)
        private set

    fun init(context: Context) {
        appContext = context.applicationContext
        val saved = appContext!!.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
        mode = VoiceLangMode.entries.firstOrNull { it.name == saved } ?: VoiceLangMode.URDU
    }

    fun set(newMode: VoiceLangMode) {
        mode = newMode
        appContext?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)?.edit()?.putString(KEY, newMode.name)?.apply()
    }
}
