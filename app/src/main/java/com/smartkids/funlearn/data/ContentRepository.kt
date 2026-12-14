package com.smartkids.funlearn.data

import android.content.Context
import org.json.JSONArray

data class DuaItem(
    val section: String,
    val emoji: String,
    val title: String,
    val titleUrdu: String,
    val arabic: String,
    val roman: String,
    val urdu: String,
    val english: String,
    val reference: String
)

data class PoemItem(
    val lang: String,          // "EN" or "UR"
    val emoji: String,
    val title: String,
    val titleOther: String,
    val author: String,
    val lines: List<String>,
    val moral: String,
    val colorHex: Long
)

enum class DuaSection(val key: String, val label: String, val emoji: String) {
    DAILY("DAILY", "روزانہ دعائیں", "🤲"),
    QURANI("QURANI", "قرآنی دعائیں", "📖"),
    KALIMA("KALIMA", "چھ کلمے", "☝️"),
    AZAN("AZAN", "اذان", "📢"),
    SURAH("SURAH", "سورتیں", "🕋"),
    QAIDA("QAIDA", "نورانی قاعدہ", "🔤")
}

/** Loads the Duas / Azan / Noorani Qaida and the Poems from the bundled JSON assets. */
object ContentRepository {
    private var duas: List<DuaItem>? = null
    private var poems: List<PoemItem>? = null

    @Synchronized
    fun duas(context: Context): List<DuaItem> {
        duas?.let { return it }
        val list = try {
            val arr = JSONArray(context.assets.open("duas.json").bufferedReader(Charsets.UTF_8).use { it.readText() })
            List(arr.length()) { i ->
                val o = arr.getJSONObject(i)
                DuaItem(
                    section = o.getString("section"),
                    emoji = o.optString("emoji"),
                    title = o.optString("title"),
                    titleUrdu = o.optString("titleUr"),
                    arabic = o.optString("arabic"),
                    roman = o.optString("roman"),
                    urdu = o.optString("urdu"),
                    english = o.optString("english"),
                    reference = o.optString("ref")
                )
            }
        } catch (e: Exception) {
            e.printStackTrace(); emptyList()
        }
        duas = list
        return list
    }

    @Synchronized
    fun poems(context: Context): List<PoemItem> {
        poems?.let { return it }
        val list = try {
            val arr = JSONArray(context.assets.open("poems.json").bufferedReader(Charsets.UTF_8).use { it.readText() })
            List(arr.length()) { i ->
                val o = arr.getJSONObject(i)
                val ls = o.getJSONArray("lines")
                PoemItem(
                    lang = o.getString("lang"),
                    emoji = o.optString("emoji"),
                    title = o.optString("title"),
                    titleOther = o.optString("titleOther"),
                    author = o.optString("author"),
                    lines = List(ls.length()) { k -> ls.getString(k) },
                    moral = o.optString("moral"),
                    colorHex = o.optLong("color", 0xFF6C5CE7)
                )
            }
        } catch (e: Exception) {
            e.printStackTrace(); emptyList()
        }
        poems = list
        return list
    }
}
