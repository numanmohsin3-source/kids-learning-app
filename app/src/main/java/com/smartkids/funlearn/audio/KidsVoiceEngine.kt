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
    private var toneGenerator: ToneGenerator? = null
    private val mainHandler = Handler(Looper.getMainLooper())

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
                // Pitch 1.35f gives a cute, sweet cartoon voice kids love!
                setPitch(1.35f)
                // Speech rate 0.85f ensures letters and spellings are distinct and easy for children to repeat
                setSpeechRate(0.85f)
                language = Locale.US

                val pkLocale = Locale("ur", "PK")
                val genericUrdu = Locale("ur")
                urduLocale = when {
                    isLanguageAvailable(pkLocale) >= TextToSpeech.LANG_AVAILABLE -> pkLocale
                    isLanguageAvailable(genericUrdu) >= TextToSpeech.LANG_AVAILABLE -> genericUrdu
                    else -> null
                }
            }
        }
    }

    /**
     * Cleans emojis and mathematical symbols into child-friendly spoken words so Android TTS
     * never speaks out robot labels like "red apple 1, red apple 1 plus red apple 1".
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

    private fun speakInternal(
        rawText: String,
        targetLocale: Locale,
        speechRate: Float = 0.85f,
        onComplete: (() -> Unit)? = null
    ) {
        if (!isTtsReady || tts == null) {
            if (onComplete != null) {
                mainHandler.postDelayed({ onComplete() }, 1000)
            }
            return
        }

        val speechText = cleanTextForSpeech(rawText)
        if (speechText.isBlank()) {
            onComplete?.invoke()
            return
        }

        tts?.apply {
            stop()
            try {
                language = targetLocale
                setSpeechRate(speechRate)
            } catch (e: Exception) {
                language = Locale.US
            }

            if (onComplete != null) {
                val utteranceId = "kid_speak_${System.currentTimeMillis()}"
                setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        mainHandler.post { onComplete() }
                    }

                    override fun onError(utteranceId: String?) {
                        mainHandler.post { onComplete() }
                    }
                })
                speak(speechText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            } else {
                setOnUtteranceProgressListener(null)
                speak(speechText, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }

    fun speakCute(text: String, onComplete: (() -> Unit)? = null) {
        speakInternal(text, Locale.US, 0.85f, onComplete)
    }

    /**
     * Speaks out only the word/name without letter-by-letter spelling.
     */
    fun speakWordOnly(word: String, extraText: String = "", onComplete: (() -> Unit)? = null) {
        val clean = word.trim()
        val phrase = if (extraText.isNotBlank()) "$clean! $extraText" else clean
        speakInternal(phrase, Locale.US, 0.85f, onComplete)
    }

    /**
     * Speaks out ONLY letter-by-letter spelling for kids (e.g. "E. Y. E. S. Eyes!").
     */
    fun speakSpellingOnly(word: String, onComplete: (() -> Unit)? = null) {
        val cleanWord = word.trim()
        val spelled = cleanWord.uppercase().filter { it.isLetter() }.map { it.toString() }.joinToString(". ")
        val phrase = "$spelled. $cleanWord!"
        speakInternal(phrase, Locale.US, 0.82f, onComplete)
    }

    /**
     * Speaks out letter + word + spelling for English ABC cards.
     * E.g. "A for Apple! A. P. P. L. E. Apple!"
     */
    fun spellEnglishWord(letter: String, word: String, onComplete: (() -> Unit)? = null) {
        val cleanWord = word.trim()
        val spelled = cleanWord.uppercase().filter { it.isLetter() }.map { it.toString() }.joinToString(". ")
        val phrase = "$letter for $cleanWord! $spelled. $cleanWord!"
        speakInternal(phrase, Locale.US, 0.85f, onComplete)
    }

    fun spellItemWord(letter: String, word: String, onComplete: (() -> Unit)? = null) {
        spellEnglishWord(letter, word, onComplete)
    }

    /**
     * Speaks ONLY Urdu Haroof & Word — NEVER spells out English letters!
     * Uses native Urdu TTS voice if available on the device, otherwise crisp Roman Urdu haroof pronunciation.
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
            speakInternal(urduPhrase, urLoc, 0.85f, onComplete)
        } else {
            // Strip any English exclamations/extra fluff if needed, keeping pure phonetic Urdu haroof phrase
            speakInternal(fallbackRomanPhrase, Locale.US, 0.85f, onComplete)
        }
    }

    /**
     * Speaks a full Urdu story or sentence; falls back gracefully to Roman Urdu if device lacks Urdu TTS pack.
     */
    fun speakUrduStory(
        urduText: String,
        romanFallback: String,
        onComplete: (() -> Unit)? = null
    ) {
        val urLoc = urduLocale
        if (urLoc != null && urduText.isNotBlank()) {
            speakInternal(urduText, urLoc, 0.88f, onComplete)
        } else {
            speakInternal(romanFallback, Locale.US, 0.88f, onComplete)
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
        tts?.stop()
    }

    fun destroy() {
        try {
            tts?.stop()
            tts?.shutdown()
            toneGenerator?.release()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
