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
            }
        }
    }

    /**
     * Cleans emojis and mathematical symbols into child-friendly spoken words so Android TTS
     * never speaks out robot labels like "red apple 1, red apple 1 plus red apple 1".
     * E.g. "🍎🍎 plus 🍎🍎🍎" becomes "2 apples plus 3 apples".
     */
    fun cleanTextForSpeech(input: String): String {
        var text = input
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

        // Remove any remaining raw emoji / pictorial code points that confuse TTS
        val sb = StringBuilder()
        var i = 0
        while (i < text.length) {
            val cp = text.codePointAt(i)
            val charCount = Character.charCount(cp)
            val isEmoji = (cp in 0x1F300..0x1FAFF) ||
                    (cp in 0x2600..0x27BF) ||
                    (cp in 0xFE00..0xFE0F) ||
                    (cp in 0x1F900..0x1F9FF) ||
                    (cp in 0x1F600..0x1F64F)
            if (!isEmoji) {
                sb.appendCodePoint(cp)
            }
            i += charCount
        }

        return sb.toString().replace(Regex("\\s+"), " ").trim()
    }

    fun speakCute(text: String, onComplete: (() -> Unit)? = null) {
        if (!isTtsReady || tts == null) {
            if (onComplete != null) {
                mainHandler.postDelayed({ onComplete() }, 1000)
            }
            return
        }

        val speechText = cleanTextForSpeech(text)
        if (speechText.isBlank()) {
            onComplete?.invoke()
            return
        }
        
        tts?.stop()
        
        if (onComplete != null) {
            val utteranceId = "kid_speak_${System.currentTimeMillis()}"
            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {}
                override fun onDone(utteranceId: String?) {
                    mainHandler.post { onComplete() }
                }
                override fun onError(utteranceId: String?) {
                    mainHandler.post { onComplete() }
                }
            })
            tts?.speak(speechText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        } else {
            tts?.speak(speechText, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

    /**
     * Speaks out letter-by-letter spelling out loud for child phonics memorization!
     * E.g. "A for Apple! Let's spell: A. P. P. L. E. Apple!"
     */
    fun spellEnglishWord(letter: String, word: String, onComplete: (() -> Unit)? = null) {
        val cleanWord = word.trim()
        val spelled = cleanWord.uppercase().filter { it.isLetter() }.map { it.toString() }.joinToString(". ")
        val phrase = "$letter for $cleanWord! $spelled. $cleanWord!"
        speakCute(phrase, onComplete)
    }

    fun spellItemWord(letter: String, word: String, onComplete: (() -> Unit)? = null) {
        val cleanWord = word.trim()
        val spelled = cleanWord.uppercase().filter { it.isLetter() }.map { it.toString() }.joinToString(". ")
        val phrase = "$letter for $cleanWord! $spelled. $cleanWord!"
        speakCute(phrase, onComplete)
    }

    fun spellUrduItemWord(letter: String, word: String, onComplete: (() -> Unit)? = null) {
        val cleanWord = word.trim()
        val phrase = "$letter say $cleanWord!"
        speakCute(phrase, onComplete)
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
