package com.smartkids.funlearn.data

import android.content.Context
import org.json.JSONArray

/**
 * Loads the large question banks (1000+ per topic) from assets/quiz/<CATEGORY>.json and
 * remembers which questions a child has already seen, so nothing repeats until a whole
 * topic has been finished.
 */
object QuizRepository {
    private val cache = mutableMapOf<QuestionCategory, List<QuizQuestion>>()
    private const val PREFS = "quiz_progress"

    @Synchronized
    fun questions(context: Context, category: QuestionCategory): List<QuizQuestion> {
        cache[category]?.let { return it }
        val fromAssets = try {
            val text = context.assets.open("quiz/${category.name}.json").bufferedReader(Charsets.UTF_8).use { it.readText() }
            val arr = JSONArray(text)
            List(arr.length()) { i ->
                val o = arr.getJSONObject(i)
                val opts = o.getJSONArray("o")
                QuizQuestion(
                    id = o.getInt("id"),
                    category = category,
                    questionText = o.getString("q"),
                    questionUrdu = o.optString("qu"),
                    promptVoice = o.optString("s").ifBlank { o.getString("q") },
                    visualEmoji = o.optString("e"),
                    visualHint = o.optString("h"),
                    options = List(opts.length()) { k -> opts.getString(k) },
                    correctAnswer = o.getString("a"),
                    explanationVoice = o.optString("x"),
                    promptVoiceUrdu = o.optString("su").ifBlank { o.optString("qu") },
                    explanationUrdu = o.optString("xu")
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
        // Old hand-written questions are kept too (except the old fill-in-the-blanks, which
        // allowed more than one right answer, e.g. B_LL = BALL / BELL / BULL).
        val legacy = LegacyQuizBank.questions.filter {
            it.category == category && category != QuestionCategory.FILL_IN_BLANKS
        }
        val seenText = fromAssets.map { it.questionText.lowercase() }.toHashSet()
        val merged = fromAssets + legacy.filter { it.questionText.lowercase() !in seenText }
        cache[category] = merged
        return merged
    }

    fun count(context: Context, category: QuestionCategory): Int = questions(context, category).size

    private fun key(category: QuestionCategory) = "seen_${category.name}"

    fun seenCount(context: Context, category: QuestionCategory): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getStringSet(key(category), emptySet())!!.size

    /**
     * Picks a question the child has NOT seen yet in this topic. When every question in the
     * topic has been seen, the topic starts again from the beginning (returns restarted = true).
     */
    fun nextQuestion(context: Context, category: QuestionCategory, avoidId: Int? = null): Pair<QuizQuestion?, Boolean> {
        val all = questions(context, category)
        if (all.isEmpty()) return null to false
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        var seen = prefs.getStringSet(key(category), emptySet())!!.toMutableSet()
        var restarted = false
        var pool = all.filter { it.id.toString() !in seen && it.id != avoidId }
        if (pool.isEmpty()) {
            seen = mutableSetOf()
            restarted = true
            pool = all.filter { it.id != avoidId }.ifEmpty { all }
        }
        val q = pool.random()
        seen.add(q.id.toString())
        prefs.edit().putStringSet(key(category), seen).apply()
        return q to restarted
    }

    fun resetProgress(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
    }

    fun totalScore(context: Context): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt("total_score", 0)

    fun addScore(context: Context, points: Int) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        prefs.edit().putInt("total_score", prefs.getInt("total_score", 0) + points).apply()
    }
}
