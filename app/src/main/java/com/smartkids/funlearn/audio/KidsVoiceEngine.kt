package com.smartkids.funlearn.audio

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

class KidsVoiceEngine(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var isTtsReady = false
    private var urduLocale: Locale? = null
    private var arabicLocale: Locale? = null
    private var toneGenerator: ToneGenerator? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var activeToken: Long = 0L

    companion object {
        const val RATE_NORMAL_KID = 0.64f
        const val RATE_STORY_KID = 0.68f
        const val RATE_SPELL_LETTER = 0.56f
    }

    init {
        try {
            toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 85)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsReady = true
            tts?.apply {
                // Warm child-friendly pitch + calm slow speaking rate so small children understand clearly
                setPitch(1.30f)
                setSpeechRate(KidSpeed.rate(RATE_NORMAL_KID))
                language = Locale.US

                val pkLocale = Locale("ur", "PK")
                val genericUrdu = Locale("ur")
                urduLocale = when {
                    isLanguageAvailable(pkLocale) >= TextToSpeech.LANG_AVAILABLE -> pkLocale
                    isLanguageAvailable(genericUrdu) >= TextToSpeech.LANG_AVAILABLE -> genericUrdu
                    else -> null
                }
                val saArabic = Locale("ar", "SA")
                val genericArabic = Locale("ar")
                arabicLocale = when {
                    isLanguageAvailable(saArabic) >= TextToSpeech.LANG_AVAILABLE -> saArabic
                    isLanguageAvailable(genericArabic) >= TextToSpeech.LANG_AVAILABLE -> genericArabic
                    else -> null
                }
            }
        }
    }

    /**
     * Cleans emojis and mathematical symbols into child-friendly spoken words so Android TTS
     * never speaks out robot labels.
     */
    fun cleanTextForSpeech(input: String): String {
        val text = input
            .replace("🍎🍎🍎", "3 apples")
            .replace("🍎🍎", "2 apples")
            .replace("🍎", "apple")
            .replace("⭐⭐⭐⭐", "4 stars")
            .replace("⭐⭐", "2 stars")
            .replace("⭐", "star")
            .replace("🎈🎈🎈🎈🎈", "5 balloons")
            .replace("🎈🎈", "2 balloons")
            .replace("🎈", "balloon")
            .replace("🍬🍬🍬🍬🍬🍬🍬", "7 candies")
            .replace("🍬🍬🍬", "3 candies")
            .replace("🍬", "candy")
            .replace("➕", " plus ")
            .replace("➖", " minus ")
            .replace("✖️", " times ")
            .replace("➗", " divided by ")

        val sb = StringBuilder()
        var i = 0
        while (i < text.length) {
            val cp = text.codePointAt(i)
            val charCount = Character.charCount(cp)
            val isEmoji = (cp in 0x1F300..0x1FAFF) ||
                    (cp in 0x2600..0x27BF) ||
                    (cp in 0xFE00..0xFE0F) ||
                    (cp in 0x1F900..0x1F9FF) ||
                    (cp in 0x1F600..0x1F64F) ||
                    (cp in 0x200D..0x200D)
            if (!isEmoji) {
                sb.appendCodePoint(cp)
            }
            i += charCount
        }

        return sb.toString().replace(Regex("\\s+"), " ").trim()
    }

    private fun nextToken(): Long {
        mainHandler.removeCallbacksAndMessages(null)
        activeToken += 1L
        return activeToken
    }

    private fun speakInternal(
        rawText: String,
        targetLocale: Locale,
        speechRate: Float = RATE_NORMAL_KID,
        onComplete: (() -> Unit)? = null
    ) {
        val token = nextToken()
        if (!isTtsReady || tts == null) {
            if (onComplete != null) {
                mainHandler.postDelayed({
                    if (activeToken == token) onComplete()
                }, KidSpeed.gap(900L))
            }
            return
        }

        val speechText = cleanTextForSpeech(rawText)
        if (speechText.isBlank()) {
            if (onComplete != null && activeToken == token) onComplete()
            return
        }

        tts?.apply {
            stop()
            try {
                language = targetLocale
                setSpeechRate(KidSpeed.rate(speechRate))
            } catch (_: Exception) {
                language = Locale.US
            }

            if (onComplete != null) {
                val utteranceId = "kid_speak_${token}"
                setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(id: String?) {}
                    override fun onDone(id: String?) {
                        if (id == utteranceId) {
                            mainHandler.post {
                                if (activeToken == token) onComplete()
                            }
                        }
                    }

                    override fun onError(id: String?) {
                        if (id == utteranceId) {
                            mainHandler.post {
                                if (activeToken == token) onComplete()
                            }
                        }
                    }
                })
                speak(speechText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            } else {
                setOnUtteranceProgressListener(null)
                speak(speechText, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }

    /**
     * Speaks a slow, clearly-paced sequence of segments with genuine pauses between each segment
     * so small children can hear and repeat every letter during spelling.
     */
    private fun speakPausedSpelling(
        introText: String?,
        word: String,
        onComplete: (() -> Unit)? = null
    ) {
        val token = nextToken()
        val cleanWord = cleanTextForSpeech(word).trim()
        val letters = cleanWord.uppercase().filter { it.isLetter() }.map { it.toString() }

        if (!isTtsReady || tts == null || letters.isEmpty()) {
            if (onComplete != null) {
                mainHandler.postDelayed({
                    if (activeToken == token) onComplete()
                }, KidSpeed.gap(1100L))
            }
            return
        }

        val finalId = "kid_spell_done_$token"
        tts?.apply {
            stop()
            try {
                language = Locale.US
            } catch (_: Exception) {
            }

            setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(id: String?) {}
                override fun onDone(id: String?) {
                    if (id == finalId) {
                        mainHandler.post {
                            if (activeToken == token) onComplete?.invoke()
                        }
                    }
                }

                override fun onError(id: String?) {
                    if (id == finalId) {
                        mainHandler.post {
                            if (activeToken == token) onComplete?.invoke()
                        }
                    }
                }
            })

            if (!introText.isNullOrBlank()) {
                setSpeechRate(KidSpeed.rate(RATE_NORMAL_KID))
                speak(cleanTextForSpeech(introText), TextToSpeech.QUEUE_FLUSH, null, "kid_intro_$token")
                playSilentUtterance(KidSpeed.gap(480L), TextToSpeech.QUEUE_ADD, "kid_gap_intro_$token")
            } else {
                playSilentUtterance(60L, TextToSpeech.QUEUE_FLUSH, "kid_gap_start_$token")
            }

            // Enqueue each letter at calm RATE_SPELL_LETTER with 380ms silence gap in between
            setSpeechRate(KidSpeed.rate(RATE_SPELL_LETTER))
            letters.forEachIndexed { idx, ch ->
                speak(ch, TextToSpeech.QUEUE_ADD, null, "kid_ch_${token}_$idx")
                playSilentUtterance(KidSpeed.gap(380L), TextToSpeech.QUEUE_ADD, "kid_gap_${token}_$idx")
            }

            setSpeechRate(KidSpeed.rate(RATE_NORMAL_KID))
            speak(cleanWord, TextToSpeech.QUEUE_ADD, null, finalId)
        }
    }

    fun speakCute(text: String, onComplete: (() -> Unit)? = null) {
        speakInternal(text, Locale.US, RATE_NORMAL_KID, onComplete)
    }

    fun speakSlowToken(text: String, onComplete: (() -> Unit)? = null) {
        speakInternal(text, Locale.US, RATE_SPELL_LETTER, onComplete)
    }

    fun speakWordOnly(word: String, extraText: String = "", onComplete: (() -> Unit)? = null) {
        val clean = word.trim()
        val phrase = if (extraText.isNotBlank()) "$clean! $extraText" else clean
        speakInternal(phrase, Locale.US, RATE_NORMAL_KID, onComplete)
    }

    /**
     * Speaks out slow letter-by-letter spelling with clear pauses (e.g. "E ... Y ... E ... S ... Eyes!").
     */
    fun speakSpellingOnly(word: String, onComplete: (() -> Unit)? = null) {
        speakPausedSpelling(introText = null, word = word, onComplete = onComplete)
    }

    /**
     * Speaks out letter + word + slow paused spelling for English ABC cards.
     */
    fun spellEnglishWord(letter: String, word: String, onComplete: (() -> Unit)? = null) {
        speakPausedSpelling(introText = "$letter for ${word.trim()}", word = word, onComplete = onComplete)
    }

    fun spellItemWord(letter: String, word: String, onComplete: (() -> Unit)? = null) {
        spellEnglishWord(letter, word, onComplete)
    }

    /**
     * Speaks ONLY Urdu Haroof & Word — slow and clear, NEVER spells English letters!
     */
    fun speakUrduHaroof(
        letterNameUrdu: String,
        wordUrdu: String,
        fallbackRomanPhrase: String,
        onComplete: (() -> Unit)? = null
    ) {
        val urLoc = urduLocale
        if (urLoc != null && wordUrdu.isNotBlank()) {
            val urduPhrase = if (letterNameUrdu.isNotBlank()) {
                "$letterNameUrdu سے $wordUrdu"
            } else {
                wordUrdu
            }
            speakInternal(urduPhrase, urLoc, RATE_NORMAL_KID, onComplete)
        } else {
            speakInternal(fallbackRomanPhrase, Locale.US, RATE_NORMAL_KID, onComplete)
        }
    }

    fun speakUrduStory(
        urduText: String,
        romanFallback: String,
        onComplete: (() -> Unit)? = null
    ) {
        val urLoc = urduLocale
        if (urLoc != null && urduText.isNotBlank()) {
            speakInternal(urduText, urLoc, RATE_STORY_KID, onComplete)
        } else {
            speakInternal(romanFallback, Locale.US, RATE_STORY_KID, onComplete)
        }
    }

    /** True when the phone has an Urdu text-to-speech voice installed. */
    val hasUrduVoice: Boolean get() = urduLocale != null

    /** True when the phone has an Arabic text-to-speech voice installed. */
    val hasArabicVoice: Boolean get() = arabicLocale != null

    /**
     * Speaks a sentence in Urdu, English or both (Urdu first), following the saved quiz
     * voice setting. If no Urdu voice is installed, English is used instead.
     */
    fun speakBilingual(
        urdu: String,
        english: String,
        mode: VoiceLangMode = VoiceLang.mode,
        onComplete: (() -> Unit)? = null
    ) {
        val urLoc = urduLocale
        when {
            mode == VoiceLangMode.ENGLISH || urLoc == null || urdu.isBlank() ->
                speakInternal(english, Locale.US, RATE_NORMAL_KID, onComplete)
            mode == VoiceLangMode.URDU ->
                speakInternal(urdu, urLoc, RATE_NORMAL_KID, onComplete)
            else -> speakInternal(urdu, urLoc, RATE_NORMAL_KID) {
                mainHandler.postDelayed({
                    speakInternal(english, Locale.US, RATE_NORMAL_KID, onComplete)
                }, KidSpeed.gap(350L))
            }
        }
    }

    /** Speaks plain Urdu text (Urdu voice), falling back to the given Roman/English text. */
    fun speakUrdu(urdu: String, fallback: String, onComplete: (() -> Unit)? = null) {
        val urLoc = urduLocale
        if (urLoc != null && urdu.isNotBlank()) speakInternal(urdu, urLoc, RATE_STORY_KID, onComplete)
        else speakInternal(fallback, Locale.US, RATE_STORY_KID, onComplete)
    }

    /**
     * Speaks Arabic (duas, Azan, Qaida) with the Arabic voice at a slow, clear pace.
     * Quranic pause/annotation marks are removed first so the voice does not stumble.
     */
    fun speakArabic(arabic: String, fallback: String, onComplete: (() -> Unit)? = null) {
        val arLoc = arabicLocale
        if (arLoc != null && arabic.isNotBlank()) {
            val clean = arabic
                .replace("ٱ", "ا")
                .replace(Regex("[\u06D6-\u06ED\u08F0-\u08FF]"), "")
            speakInternal(clean, arLoc, RATE_SPELL_LETTER, onComplete)
        } else {
            speakInternal(fallback, Locale.US, RATE_SPELL_LETTER, onComplete)
        }
    }

    fun playPopSound() {
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_BEEP, 70)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playDingSound() {
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_ACK, 120)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playCheerSound() {
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 250)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playWobbleSound() {
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_NACK, 150)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun stopSpeaking() {
        nextToken()
        tts?.stop()
    }

    fun destroy() {
        try {
            nextToken()
            tts?.stop()
            tts?.shutdown()
            toneGenerator?.release()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
