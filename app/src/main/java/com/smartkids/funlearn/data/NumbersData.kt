package com.smartkids.funlearn.data

data class NumberItem(
    val number: Int,
    val englishName: String,
    val urduName: String,
    val urduNumber: String,
    val countingEmoji: String,
    val countingObject: String,
    val speechPhrase: String,
    val colorHex: Long
)

object NumbersData {
    private val brightColors = listOf(
        0xFFFF6B6B, 0xFF48DBFB, 0xFF1DD1A1, 0xFFFECA57, 0xFFFF9FF3,
        0xFF54A0FF, 0xFFFF9F43, 0xFF10AC84, 0xFF5F27CD, 0xFFFFD32A
    )

    private val urduDigits = listOf("۰", "۱", "۲", "۳", "۴", "۵", "۶", "۷", "۸", "۹")

    private fun toUrduNumber(n: Int): String {
        return n.toString().map { char ->
            if (char.isDigit()) urduDigits[char.digitToInt()] else char.toString()
        }.joinToString("")
    }

    private val specialCountingObjects = mapOf(
        1 to Pair("☀️", "Sun - Suraj"),
        2 to Pair("🐱", "Cats - Billiyan"),
        3 to Pair("🍎", "Apples - Seb"),
        4 to Pair("⭐", "Stars - Taaray"),
        5 to Pair("🎈", "Balloons - Ghubare"),
        6 to Pair("🍬", "Candies - Tofiyan"),
        7 to Pair("🌸", "Flowers - Phool"),
        8 to Pair("🍓", "Strawberries - Strawberry"),
        9 to Pair("🦋", "Butterflies - Titliyan"),
        10 to Pair("🐦", "Little Birds - Chiriyan"),
        11 to Pair("⚽", "Footballs - Gend"),
        12 to Pair("🍌", "Bananas - Kelay"),
        13 to Pair("🚗", "Cars - Gariyan"),
        14 to Pair("🧁", "Cupcakes - Cupcakes"),
        15 to Pair("🐠", "Little Fish - Machliyan"),
        16 to Pair("🪁", "Kites - Patangain"),
        17 to Pair("🍇", "Grapes - Angoor"),
        18 to Pair("🥕", "Carrots - Gajrain"),
        19 to Pair("🍦", "Ice Creams - Ice Cream"),
        20 to Pair("🎁", "Gift Boxes - Tohfay")
    )

    private val urduWords = mapOf(
        1 to "Aik", 2 to "Do", 3 to "Teen", 4 to "Chaar", 5 to "Paanch",
        6 to "Chhay", 7 to "Saat", 8 to "Aath", 9 to "Nau", 10 to "Dus",
        11 to "Gyarah", 12 to "Barah", 13 to "Tehrah", 14 to "Chaudah", 15 to "Pandrah",
        16 to "Solah", 17 to "Satrah", 18 to "Atharah", 19 to "Unnees", 20 to "Bees",
        21 to "Ikkees", 22 to "Baees", 23 to "Te-ees", 24 to "Chaubees", 25 to "Pachhees",
        26 to "Chhabbees", 27 to "Satta-ees", 28 to "Attha-ees", 29 to "Untees", 30 to "Tees",
        31 to "Iktees", 32 to "Battees", 33 to "Taintees", 34 to "Chauntees", 35 to "Paintrees",
        36 to "Chhattees", 37 to "Saintees", 38 to "Adhtees", 39 to "Untalees", 40 to "Chalees",
        41 to "Iktalees", 42 to "Byalees", 43 to "Taintalees", 44 to "Chawalees", 45 to "Paintalees",
        46 to "Chhyalees", 47 to "Saintalees", 48 to "Adhtalees", 49 to "Unchaas", 50 to "Pachaas",
        51 to "Ikyawan", 52 to "Bawan", 53 to "Tirpan", 54 to "Chauwan", 55 to "Pachpan",
        56 to "Chhappan", 57 to "Sattawan", 58 to "Atthawan", 59 to "Unsaath", 60 to "Saath",
        61 to "Iksath", 62 to "Baasath", 63 to "Tirsath", 64 to "Chausath", 65 to "Painsath",
        66 to "Chhyasath", 67 to "Sarsath", 68 to "Arsath", 69 to "Unhattar", 70 to "Sattar",
        71 to "Ikhattar", 72 to "Bahattar", 73 to "Tihattar", 74 to "Chauhattar", 75 to "Pachhattar",
        76 to "Chhihattar", 77 to "Sat-hattar", 78 to "Ath-hattar", 79 to "Un-asi", 80 to "Assi",
        81 to "Ikyasi", 82 to "Byasi", 83 to "Tirasi", 84 to "Chaurasi", 85 to "Pachyasi",
        86 to "Chhyasi", 87 to "Sattasi", 88 to "Atthasi", 89 to "Nau-asi", 90 to "Navve",
        91 to "Ikyaanve", 92 to "Baanve", 93 to "Tiraanve", 94 to "Chauraanve", 95 to "Pachaanve",
        96 to "Chhiyaanve", 97 to "Sattaanve", 98 to "Atthaanve", 99 to "Ninyaanve", 100 to "Sau / One Hundred"
    )

    private val englishWords = listOf(
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
        "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen", "Twenty"
    )

    private fun getEnglishWord(n: Int): String {
        if (n <= 20) return englishWords[n]
        val tens = listOf("", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety")
        val ones = listOf("", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine")
        return if (n == 100) {
            "One Hundred"
        } else {
            val t = tens[n / 10]
            val o = ones[n % 10]
            if (o.isEmpty()) t else "$t-$o"
        }
    }

    val numbers: List<NumberItem> = (1..100).map { num ->
        val eng = getEnglishWord(num)
        val urdu = urduWords[num] ?: num.toString()
        val urduNum = toUrduNumber(num)
        val obj = specialCountingObjects[num] ?: Pair("⭐", "Stars")
        val speech = if (num <= 20) {
            "$num! $eng! Urdu mein $urdu! Counting ${obj.second}!"
        } else {
            "$num! $eng! Urdu mein $urdu!"
        }
        val col = brightColors[(num - 1) % brightColors.size]
        NumberItem(
            number = num,
            englishName = eng,
            urduName = urdu,
            urduNumber = urduNum,
            countingEmoji = obj.first,
            countingObject = obj.second,
            speechPhrase = speech,
            colorHex = col
        )
    }
}
