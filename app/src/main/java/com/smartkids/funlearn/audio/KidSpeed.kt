package com.smartkids.funlearn.audio

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * One app-wide speed setting. It controls the voice speaking rate, the pauses between spelled
 * letters, the "Play All" auto-reading pace and the animations, in every section of the app.
 */
enum class KidSpeedLevel(
    val multiplier: Float,
    val emoji: String,
    val label: String,
    val urduLabel: String
) {
    VERY_SLOW(0.6f, "🐢", "Very Slow", "بہت آہستہ"),
    SLOW(0.8f, "🐼", "Slow", "آہستہ"),
    NORMAL(1.0f, "🐰", "Normal", "نارمل"),
    FAST(1.25f, "🐆", "Fast", "تیز"),
    VERY_FAST(1.5f, "🚀", "Very Fast", "بہت تیز");

    val badge: String
        get() = if (multiplier == multiplier.toInt().toFloat()) "${multiplier.toInt()}x" else "${multiplier}x"
}

object KidSpeed {
    private const val PREFS = "kids_speed_prefs"
    private const val KEY = "speed_level"

    private var appContext: Context? = null

    /** Compose-observable current level. */
    var level by mutableStateOf(KidSpeedLevel.NORMAL)
        private set

    val multiplier: Float get() = level.multiplier

    fun init(context: Context) {
        appContext = context.applicationContext
        val saved = appContext!!.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
        level = KidSpeedLevel.entries.firstOrNull { it.name == saved } ?: KidSpeedLevel.NORMAL
    }

    fun set(newLevel: KidSpeedLevel) {
        level = newLevel
        appContext?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            ?.edit()?.putString(KEY, newLevel.name)?.apply()
    }

    /** Speech rate for Android TTS, kept inside a safe range. */
    fun rate(base: Float): Float = (base * multiplier).coerceIn(0.3f, 2.0f)

    /** A pause / gap in milliseconds: slower speed = longer pause. */
    fun gap(ms: Long): Long = (ms / multiplier).toLong().coerceAtLeast(40L)

    /** Animation duration in milliseconds: slower speed = slower animation. */
    fun anim(ms: Int): Int = (ms / multiplier).toInt().coerceAtLeast(60)
}
