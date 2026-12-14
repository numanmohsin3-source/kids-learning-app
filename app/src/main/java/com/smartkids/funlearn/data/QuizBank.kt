package com.smartkids.funlearn.data

enum class QuestionCategory(val title: String, val badge: String, val colorHex: Long) {
    ISLAMIC_QURAN("Islamic & Quran", "🕌", 0xFF10AC84),
    PAKISTAN("Pakistan", "🇵🇰", 0xFF009432),
    GENERAL_KNOWLEDGE("General Knowledge", "🌍", 0xFF0984E3),
    TECHNICAL_TECH("Technical & Science", "💻", 0xFF8E44AD),
    ARMY_IQ("Army IQ (ISSB)", "🎖️", 0xFF2D6A4F),
    FILL_IN_BLANKS("Fill in the Blanks", "✍️", 0xFFFF6B6B),
    MATH_OPERATIONS("Math (+, -, ×, ÷)", "🧮", 0xFF2E86DE),
    SPELLING_PHONICS("Spelling & Phonics", "🔤", 0xFFFF9F43),
    URDU_PEHCHAN("Urdu Huroof", "🌙", 0xFF00CEC9),
    LOGIC_BRAIN("Brain & Logic IQ", "🧠", 0xFFEE5A24)
}

data class QuizQuestion(
    val id: Int,
    val category: QuestionCategory,
    val questionText: String,
    val questionUrdu: String,
    val promptVoice: String,
    val visualEmoji: String,
    val visualHint: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanationVoice: String,
    /** Urdu sentence spoken for the question (falls back to questionUrdu). */
    val promptVoiceUrdu: String = "",
    /** Urdu explanation spoken after a correct answer. */
    val explanationUrdu: String = ""
)

/** The original hand-written questions (v1.0 – v1.8). The big banks live in the assets "quiz" folder (one JSON file per topic). */
object LegacyQuizBank {
    val questions = listOf(
        // ==========================================
        // 1. ISLAMIC & QURAN PAK (اسلامیات اور قرآن پاک)
        // ==========================================
        QuizQuestion(
            id = 301,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "How many Paras (Juz) are in the Holy Quran?",
            questionUrdu = "قرآن پاک میں کل کتنے پارے ہیں؟",
            promptVoice = "How many Paras are in the Holy Quran?",
            visualEmoji = "📖",
            visualHint = "Quran Pak",
            options = listOf("20", "30", "40", "10"),
            correctAnswer = "30",
            explanationVoice = "MashaAllah! There are 30 Paras in the Holy Quran!"
        ),
        QuizQuestion(
            id = 302,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "How many Surahs are there in Quran Pak?",
            questionUrdu = "قرآن پاک میں کل کتنی سورتیں ہیں؟",
            promptVoice = "How many Surahs are there in Quran Pak?",
            visualEmoji = "🕌 📖",
            visualHint = "Surahs in Quran",
            options = listOf("99", "100", "114", "120"),
            correctAnswer = "114",
            explanationVoice = "SubhanAllah! There are 114 Surahs in the Holy Quran!"
        ),
        QuizQuestion(
            id = 303,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "Which is the FIRST Surah of the Holy Quran?",
            questionUrdu = "قرآن پاک کی سب سے پہلی سورت کون سی ہے؟",
            promptVoice = "Which is the first Surah of the Holy Quran?",
            visualEmoji = "📖 ✨",
            visualHint = "First Surah",
            options = listOf("Surah Ikhlas", "Surah Nas", "Surah Al-Fatiha", "Surah Yasin"),
            correctAnswer = "Surah Al-Fatiha",
            explanationVoice = "Brilliant! Surah Al-Fatiha is the very first Surah of the Holy Quran!"
        ),
        QuizQuestion(
            id = 304,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "Which is the SHORTEST Surah in Quran Pak?",
            questionUrdu = "قرآن پاک کی سب سے چھوٹی سورت کون سی ہے؟",
            promptVoice = "Which is the shortest Surah in Quran Pak?",
            visualEmoji = "🤲 📖",
            visualHint = "Shortest Surah",
            options = listOf("Surah Baqarah", "Surah Kawthar", "Surah Mulk", "Surah Rahman"),
            correctAnswer = "Surah Kawthar",
            explanationVoice = "Excellent! Surah Al-Kawthar is the shortest Surah in the Holy Quran!"
        ),
        QuizQuestion(
            id = 305,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "Which is the LONGEST Surah in Quran Pak?",
            questionUrdu = "قرآن پاک کی سب سے بڑی سورت کون سی ہے؟",
            promptVoice = "Which is the longest Surah in Quran Pak?",
            visualEmoji = "📜 📖",
            visualHint = "Longest Surah",
            options = listOf("Surah Al-Fatiha", "Surah Falaq", "Surah Ikhlas", "Surah Al-Baqarah"),
            correctAnswer = "Surah Al-Baqarah",
            explanationVoice = "MashaAllah! Surah Al-Baqarah is the longest Surah in Quran Pak!"
        ),
        QuizQuestion(
            id = 306,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "How many daily prayers (Namaz) are Farz in Islam?",
            questionUrdu = "دن رات میں کتنی نمازیں فرض ہیں؟",
            promptVoice = "How many daily prayers are Farz in Islam?",
            visualEmoji = "🕌 🤲",
            visualHint = "Daily Namaz",
            options = listOf("3", "5", "7", "4"),
            correctAnswer = "5",
            explanationVoice = "Great! There are 5 daily prayers: Fajr, Zuhr, Asr, Maghrib, and Isha!"
        ),
        QuizQuestion(
            id = 307,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "Who is the LAST Prophet of Allah?",
            questionUrdu = "اللہ کے آخری نبی اور رسول کون ہیں؟",
            promptVoice = "Who is the last Prophet of Allah?",
            visualEmoji = "🌙 🕌",
            visualHint = "Khatam-un-Nabiyyin",
            options = listOf("Hazrat Musa (A.S)", "Hazrat Isa (A.S)", "Hazrat Muhammad (SAW)", "Hazrat Adam (A.S)"),
            correctAnswer = "Hazrat Muhammad (SAW)",
            explanationVoice = "SubhanAllah! Hazrat Muhammad Sallallahu Alaihi Wasallam is the last Prophet of Allah!"
        ),
        QuizQuestion(
            id = 308,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "In which holy month do Muslims fast (Roza)?",
            questionUrdu = "مسلمان کس مقدس مہینے میں روزے رکھتے ہیں؟",
            promptVoice = "In which holy month do Muslims keep fasts?",
            visualEmoji = "🌙 ⭐",
            visualHint = "Month of Fasting",
            options = listOf("Muharram", "Ramadan", "Shawwal", "Safar"),
            correctAnswer = "Ramadan",
            explanationVoice = "Awesome! Muslims fast during the blessed month of Ramadan!"
        ),
        QuizQuestion(
            id = 309,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "Where is Khana Kaaba (The House of Allah) located?",
            questionUrdu = "خانہ کعبہ کس مقدس شہر میں واقع ہے؟",
            promptVoice = "Where is Khana Kaaba located?",
            visualEmoji = "🕋",
            visualHint = "Qibla",
            options = listOf("Madina", "Lahore", "Makkah", "Jerusalem"),
            correctAnswer = "Makkah",
            explanationVoice = "MashaAllah! Khana Kaaba is located in Makkah Mukarramah!"
        ),
        QuizQuestion(
            id = 310,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "Which Angel brought Wahi (Quran) to Prophet Muhammad (SAW)?",
            questionUrdu = "حضور پاک ﷺ پر وحی کون سے فرشتے لے کر آتے تھے؟",
            promptVoice = "Which angel brought revelation to Prophet Muhammad?",
            visualEmoji = "✨ 📖",
            visualHint = "Angel of Wahi",
            options = listOf("Hazrat Mikaeel (A.S)", "Hazrat Israfeel (A.S)", "Hazrat Jibraeel (A.S)", "Hazrat Izraeel (A.S)"),
            correctAnswer = "Hazrat Jibraeel (A.S)",
            explanationVoice = "Very good! Hazrat Jibraeel Alaihis Salam brought Wahi to Prophet Muhammad!"
        ),
        QuizQuestion(
            id = 311,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "What should we say before starting any good work?",
            questionUrdu = "کوئی بھی اچھا کام شروع کرنے سے پہلے کیا پڑھنا چاہیے؟",
            promptVoice = "What should we say before starting any good work?",
            visualEmoji = "🤲",
            visualHint = "Good Islamic Habit",
            options = listOf("Alhamdulillah", "Bismillah", "SubhanAllah", "Allah Hu Akbar"),
            correctAnswer = "Bismillah",
            explanationVoice = "MashaAllah! Always say Bismillahir Rahmanir Rahim before starting any good work!"
        ),
        QuizQuestion(
            id = 312,
            category = QuestionCategory.ISLAMIC_QURAN,
            questionText = "How many Kalmas are there in Islam?",
            questionUrdu = "اسلام میں کل کتنے کلمے ہیں؟",
            promptVoice = "How many Kalmas are there in Islam?",
            visualEmoji = "☝️ 🕌",
            visualHint = "Kalmas",
            options = listOf("4", "5", "6", "7"),
            correctAnswer = "6",
            explanationVoice = "Great! There are 6 Kalmas in Islam, starting with Kalma Tayyiba!"
        ),

        // ==========================================
        // 2. PAKISTAN RELATED (پاکستان کے متعلق)
        // ==========================================
        QuizQuestion(
            id = 401,
            category = QuestionCategory.PAKISTAN,
            questionText = "Who is the Founder (Bani) of Pakistan?",
            questionUrdu = "پاکستان کے بانی کون ہیں؟",
            promptVoice = "Who is the founder of Pakistan?",
            visualEmoji = "🇵🇰 ⭐",
            visualHint = "Baba-e-Qaum",
            options = listOf("Allama Iqbal", "Quaid-e-Azam", "Liaquat Ali Khan", "Sir Syed Ahmad"),
            correctAnswer = "Quaid-e-Azam",
            explanationVoice = "Zindabad! Quaid-e-Azam Muhammad Ali Jinnah is the founder of Pakistan!"
        ),
        QuizQuestion(
            id = 402,
            category = QuestionCategory.PAKISTAN,
            questionText = "What is the Capital city of Pakistan?",
            questionUrdu = "پاکستان کا دارالحکومت (Capital) کون سا شہر ہے؟",
            promptVoice = "What is the capital city of Pakistan?",
            visualEmoji = "🏛️ 🇵🇰",
            visualHint = "Capital of Pakistan",
            options = listOf("Karachi", "Lahore", "Islamabad", "Peshawar"),
            correctAnswer = "Islamabad",
            explanationVoice = "Super! Islamabad is the beautiful capital city of Pakistan!"
        ),
        QuizQuestion(
            id = 403,
            category = QuestionCategory.PAKISTAN,
            questionText = "When do we celebrate Pakistan's Independence Day?",
            questionUrdu = "پاکستان کا یومِ آزادی کس تاریخ کو منایا جاتا ہے؟",
            promptVoice = "When do we celebrate Pakistan Independence Day?",
            visualEmoji = "🎆 🇵🇰",
            visualHint = "Youm-e-Azadi",
            options = listOf("23 March", "14 August", "6 September", "25 December"),
            correctAnswer = "14 August",
            explanationVoice = "Pakistan Zindabad! Pakistan became independent on 14 August 1947!"
        ),
        QuizQuestion(
            id = 404,
            category = QuestionCategory.PAKISTAN,
            questionText = "Who is the National Poet (Qaumi Shair) of Pakistan?",
            questionUrdu = "پاکستان کے قومی شاعر کون ہیں؟",
            promptVoice = "Who is the national poet of Pakistan?",
            visualEmoji = "✍️ 🇵🇰",
            visualHint = "Shair-e-Mashriq",
            options = listOf("Quaid-e-Azam", "Mirza Ghalib", "Faiz Ahmad Faiz", "Allama Iqbal"),
            correctAnswer = "Allama Iqbal",
            explanationVoice = "Brilliant! Allama Muhammad Iqbal is the National Poet of Pakistan!"
        ),
        QuizQuestion(
            id = 405,
            category = QuestionCategory.PAKISTAN,
            questionText = "What are the two colors of Pakistan's flag?",
            questionUrdu = "پاکستان کے پرچم کے دو رنگ کون سے ہیں؟",
            promptVoice = "What are the two colors of Pakistan flag?",
            visualEmoji = "🇵🇰",
            visualHint = "Flag Colors",
            options = listOf("Red & White", "Green & White", "Blue & Yellow", "Green & Black"),
            correctAnswer = "Green & White",
            explanationVoice = "Awesome! Our lovely flag is Green and White with a Crescent and Star!"
        ),
        QuizQuestion(
            id = 406,
            category = QuestionCategory.PAKISTAN,
            questionText = "What is the National Flower of Pakistan?",
            questionUrdu = "پاکستان کا قومی پھول کون سا ہے؟",
            promptVoice = "What is the national flower of Pakistan?",
            visualEmoji = "🤍 🌸",
            visualHint = "چنبیلی",
            options = listOf("Rose (گلاب)", "Sunflower (سورج مکھی)", "Jasmine (چنبیلی)", "Tulip (لالہ)"),
            correctAnswer = "Jasmine (چنبیلی)",
            explanationVoice = "Lovely! White Jasmine or Chambeli is the National Flower of Pakistan!"
        ),
        QuizQuestion(
            id = 407,
            category = QuestionCategory.PAKISTAN,
            questionText = "What is the National Animal of Pakistan?",
            questionUrdu = "پاکستان کا قومی جانور کون سا ہے؟",
            promptVoice = "What is the national animal of Pakistan?",
            visualEmoji = "🐐 ⛰️",
            visualHint = "Mountain Animal",
            options = listOf("Lion", "Elephant", "Markhor", "Panda"),
            correctAnswer = "Markhor",
            explanationVoice = "Smart! Markhor is the National Animal of Pakistan!"
        ),
        QuizQuestion(
            id = 408,
            category = QuestionCategory.PAKISTAN,
            questionText = "Which is the National Sport of Pakistan?",
            questionUrdu = "پاکستان کا قومی کھیل کون سا ہے؟",
            promptVoice = "What is the national sport of Pakistan?",
            visualEmoji = "🏑 🇵🇰",
            visualHint = "Qaumi Khel",
            options = listOf("Cricket", "Football", "Hockey", "Tennis"),
            correctAnswer = "Hockey",
            explanationVoice = "Spot on! Field Hockey is the official National Sport of Pakistan!"
        ),
        QuizQuestion(
            id = 409,
            category = QuestionCategory.PAKISTAN,
            questionText = "In which city is Minar-e-Pakistan located?",
            questionUrdu = "مینارِ پاکستان کس شہر میں واقع ہے؟",
            promptVoice = "In which city is Minar-e-Pakistan located?",
            visualEmoji = "🗼 🇵🇰",
            visualHint = "Historic Monument",
            options = listOf("Karachi", "Lahore", "Multan", "Quetta"),
            correctAnswer = "Lahore",
            explanationVoice = "Wonderful! Minar-e-Pakistan is in Iqbal Park, Lahore!"
        ),
        QuizQuestion(
            id = 410,
            category = QuestionCategory.PAKISTAN,
            questionText = "Which is the National Language of Pakistan?",
            questionUrdu = "پاکستان کی قومی زبان کون سی ہے؟",
            promptVoice = "What is the national language of Pakistan?",
            visualEmoji = "🗣️ 🇵🇰",
            visualHint = "Qaumi Zuban",
            options = listOf("Arabic", "Urdu", "Persian", "French"),
            correctAnswer = "Urdu",
            explanationVoice = "Bilkul sahi! Urdu is the National Language of Pakistan!"
        ),

        // ==========================================
        // 3. GENERAL KNOWLEDGE (جنرل نالج)
        // ==========================================
        QuizQuestion(
            id = 501,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "How many days are there in ONE week?",
            questionUrdu = "ایک ہفتے میں کتنے دن ہوتے ہیں؟",
            promptVoice = "How many days are there in one week?",
            visualEmoji = "📅",
            visualHint = "Mon to Sun",
            options = listOf("5", "6", "7", "10"),
            correctAnswer = "7",
            explanationVoice = "Correct! There are 7 days in one week!"
        ),
        QuizQuestion(
            id = 502,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "How many colors are in a Rainbow?",
            questionUrdu = "قوسِ قزح (Rainbow) میں کتنے رنگ ہوتے ہیں؟",
            promptVoice = "How many colors are in a rainbow?",
            visualEmoji = "🌈",
            visualHint = "Rainbow Colors",
            options = listOf("3", "5", "7", "9"),
            correctAnswer = "7",
            explanationVoice = "Colorful genius! A rainbow has 7 lovely colors!"
        ),
        QuizQuestion(
            id = 503,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "In which direction does the Sun RISE?",
            questionUrdu = "سورج کس سمت سے نکلتا ہے؟",
            promptVoice = "In which direction does the sun rise?",
            visualEmoji = "🌅 ☀️",
            visualHint = "Morning Sunrise",
            options = listOf("West", "North", "South", "East"),
            correctAnswer = "East",
            explanationVoice = "Bright kid! The sun rises in the East every morning!"
        ),
        QuizQuestion(
            id = 504,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "Which planet do WE live on?",
            questionUrdu = "ہم کس سیارے پر رہتے ہیں؟",
            promptVoice = "Which planet do we live on?",
            visualEmoji = "🌍",
            visualHint = "Our Home Planet",
            options = listOf("Mars", "Earth", "Jupiter", "Moon"),
            correctAnswer = "Earth",
            explanationVoice = "Wonderful! We live on planet Earth!"
        ),
        QuizQuestion(
            id = 505,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "Which insect makes sweet Honey?",
            questionUrdu = "میٹھا شہد کون بناتی ہے؟",
            promptVoice = "Which insect makes sweet honey?",
            visualEmoji = "🍯",
            visualHint = "Buzz buzz",
            options = listOf("Ant", "Butterfly", "Honey Bee", "Mosquito"),
            correctAnswer = "Honey Bee",
            explanationVoice = "Yummy! Honey bees work hard to make sweet honey!"
        ),
        QuizQuestion(
            id = 506,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "Which is the TALLEST animal in the world?",
            questionUrdu = "دنیا کا سب سے لمبا جانور کون سا ہے؟",
            promptVoice = "Which is the tallest animal in the world?",
            visualEmoji = "🌿",
            visualHint = "Very long neck",
            options = listOf("Elephant", "Giraffe", "Camel", "Horse"),
            correctAnswer = "Giraffe",
            explanationVoice = "Spot on! The Giraffe has the longest neck and is the tallest land animal!"
        ),
        QuizQuestion(
            id = 507,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "How many months are there in ONE year?",
            questionUrdu = "ایک سال میں کتنے مہینے ہوتے ہیں؟",
            promptVoice = "How many months are there in one year?",
            visualEmoji = "🗓️",
            visualHint = "Jan to Dec",
            options = listOf("10", "11", "12", "14"),
            correctAnswer = "12",
            explanationVoice = "Smart! There are 12 months in one year!"
        ),
        QuizQuestion(
            id = 508,
            category = QuestionCategory.GENERAL_KNOWLEDGE,
            questionText = "Which is the LARGEST animal in the ocean?",
            questionUrdu = "سمندر کا سب سے بڑا جانور کون سا ہے؟",
            promptVoice = "Which is the largest animal in the ocean?",
            visualEmoji = "🌊",
            visualHint = "Ocean Giant",
            options = listOf("Shark", "Dolphin", "Blue Whale", "Octopus"),
            correctAnswer = "Blue Whale",
            explanationVoice = "Amazing! The Blue Whale is the largest animal in the whole ocean!"
        ),

        // ==========================================
        // 4. TECHNICAL & SCIENCE IQ (ٹیکنیکل اور سائنس)
        // ==========================================
        QuizQuestion(
            id = 601,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "Which part is the BRAIN of a Computer?",
            questionUrdu = "کمپیوٹر کا دماغ کس حصے کو کہا جاتا ہے؟",
            promptVoice = "Which part is called the brain of a computer?",
            visualEmoji = "💻 🧠",
            visualHint = "Computer Brain",
            options = listOf("Mouse", "Monitor", "CPU", "Printer"),
            correctAnswer = "CPU",
            explanationVoice = "Tech genius! CPU, the Central Processing Unit, is the brain of a computer!"
        ),
        QuizQuestion(
            id = 602,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "Which device is used to TYPE letters on a computer?",
            questionUrdu = "کمپیوٹر پر حروف ٹائپ کرنے کے لیے کیا استعمال ہوتا ہے؟",
            promptVoice = "Which device is used to type letters on a computer?",
            visualEmoji = "⌨️",
            visualHint = "Has keys A to Z",
            options = listOf("Speaker", "Keyboard", "Scanner", "Camera"),
            correctAnswer = "Keyboard",
            explanationVoice = "Brilliant! We use a Keyboard to type letters and numbers!"
        ),
        QuizQuestion(
            id = 603,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "Which part shows pictures & videos like a TV screen?",
            questionUrdu = "کمپیوٹر کی اسکرین کو کیا کہتے ہیں؟",
            promptVoice = "Which computer part shows pictures and videos?",
            visualEmoji = "🖥️",
            visualHint = "Display Screen",
            options = listOf("Monitor", "Mouse", "CPU", "Cable"),
            correctAnswer = "Monitor",
            explanationVoice = "Super! A Monitor shows pictures, games, and videos!"
        ),
        QuizQuestion(
            id = 604,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "What gives electric power to a mobile phone or remote toy?",
            questionUrdu = "موبائل فون یا کھلونے کو چلانے کے لیے بجلی کہاں سے آتی ہے؟",
            promptVoice = "What gives electric power to a phone or remote toy?",
            visualEmoji = "🔋",
            visualHint = "Stores energy",
            options = listOf("Paper", "Battery", "Plastic", "Water"),
            correctAnswer = "Battery",
            explanationVoice = "Correct! A Battery stores electrical energy to run phones and toys!"
        ),
        QuizQuestion(
            id = 605,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "Solar Panels make electricity from what?",
            questionUrdu = "سولر پینل کس چیز سے بجلی بناتے ہیں؟",
            promptVoice = "Solar panels make electricity from what?",
            visualEmoji = "☀️ ⚡",
            visualHint = "Clean Energy",
            options = listOf("Wind", "Moonlight", "Sunlight", "Snow"),
            correctAnswer = "Sunlight",
            explanationVoice = "Awesome science star! Solar panels turn Sunlight into electricity!"
        ),
        QuizQuestion(
            id = 606,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "Which gas do humans BREATHE IN to stay alive?",
            questionUrdu = "انسان زندہ رہنے کے لیے سانس کے ذریعے کون سی گیس اندر لیتے ہیں؟",
            promptVoice = "Which gas do humans breathe in to stay alive?",
            visualEmoji = "🫁 🌱",
            visualHint = "Trees give us this",
            options = listOf("Smoke", "Oxygen", "Steam", "Helium"),
            correctAnswer = "Oxygen",
            explanationVoice = "Smart scientist! Humans breathe in fresh Oxygen given by trees!"
        ),
        QuizQuestion(
            id = 607,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "A Magnet pulls and sticks to which material?",
            questionUrdu = "مقناطیس (Magnet) کس چیز کو اپنی طرف کھینچتا ہے؟",
            promptVoice = "A magnet attracts and pulls which material?",
            visualEmoji = "🧲",
            visualHint = "Metal attraction",
            options = listOf("Wood", "Rubber", "Iron", "Cloth"),
            correctAnswer = "Iron",
            explanationVoice = "Spot on! A magnet pulls Iron and steel objects!"
        ),
        QuizQuestion(
            id = 608,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "What pulls an apple down to the ground from a tree?",
            questionUrdu = "سیب درخت سے نیچے زمین پر کس طاقت کی وجہ سے گرتا ہے؟",
            promptVoice = "What pulls an apple down to the ground?",
            visualEmoji = "🍎 ⬇️ 🌍",
            visualHint = "Earth's Pull",
            options = listOf("Wind", "Gravity", "Magnet", "Sound"),
            correctAnswer = "Gravity",
            explanationVoice = "Genius! Gravity is Earth's force that pulls everything down!"
        ),
        QuizQuestion(
            id = 609,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "Which Traffic Light color means STOP?",
            questionUrdu = "ٹریفک سگنل کا کون سا رنگ رکنے (STOP) کا اشارہ دیتا ہے؟",
            promptVoice = "Which traffic light color means stop?",
            visualEmoji = "🚦",
            visualHint = "Road Safety",
            options = listOf("Green", "Yellow", "Red", "Blue"),
            correctAnswer = "Red",
            explanationVoice = "Safe kid! Red light means STOP, Yellow means wait, Green means GO!"
        ),
        QuizQuestion(
            id = 610,
            category = QuestionCategory.TECHNICAL_TECH,
            questionText = "How many sides does a TRIANGLE have?",
            questionUrdu = "مثلث (Triangle) کی کتنی سائیڈز ہوتی ہیں؟",
            promptVoice = "How many sides does a triangle have?",
            visualEmoji = "🔺",
            visualHint = "Shape Math",
            options = listOf("2", "3", "4", "5"),
            correctAnswer = "3",
            explanationVoice = "Exact! A Triangle has 3 sides and 3 corners!"
        ),

        // ==========================================
        // 5. FILL IN THE BLANKS (خالی جگہ پر کریں)
        // ==========================================
        QuizQuestion(
            id = 101,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Fill in the blank: A - P - [ _ ] - L - E 🍎",
            questionUrdu = "سیب کے سپیلنگ میں خالی جگہ پر کریں",
            promptVoice = "Fill in the blank! A. P. blank. L. E! For Apple!",
            visualEmoji = "🍎",
            visualHint = "A - P - [ ? ] - L - E",
            options = listOf("B", "P", "T", "D"),
            correctAnswer = "P",
            explanationVoice = "Super! Letter P! A. P. P. L. E. Apple!"
        ),
        QuizQuestion(
            id = 102,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Fill in the blank: M - A - N - [ _ ] - O 🥭",
            questionUrdu = "آم کے سپیلنگ میں خالی جگہ پر کریں",
            promptVoice = "Fill in the blank! M. A. N. blank. O! For Mango!",
            visualEmoji = "🥭",
            visualHint = "M - A - N - [ ? ] - O",
            options = listOf("K", "C", "G", "P"),
            correctAnswer = "G",
            explanationVoice = "Yummy! Letter G! M. A. N. G. O. Mango!"
        ),
        QuizQuestion(
            id = 103,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Fill in the blank: B - [ _ ] - L - L ⚽",
            questionUrdu = "گیند کے سپیلنگ میں خالی جگہ پر کریں",
            promptVoice = "Fill in the blank! B. blank. L. L! For Ball!",
            visualEmoji = "⚽",
            visualHint = "B - [ ? ] - L - L",
            options = listOf("O", "A", "E", "U"),
            correctAnswer = "A",
            explanationVoice = "Awesome! Letter A! B. A. L. L. Ball!"
        ),
        QuizQuestion(
            id = 104,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "خالی جگہ پر کریں: ا ، ب ، [ _ ] ، ت",
            questionUrdu = "الف، بے، ...، تے",
            promptVoice = "Khali jagah pur karein: Alif, Bay, blank, Tay!",
            visualEmoji = "ا ، ب ، [ ? ] ، ت",
            visualHint = "اردو حروفِ تہجی",
            options = listOf("ٹ (ٹے)", "ج (جیم)", "پ (پے)", "د (دال)"),
            correctAnswer = "پ (پے)",
            explanationVoice = "Shabash! Pay aata hai! Alif, Bay, Pay, Tay!"
        ),
        QuizQuestion(
            id = 107,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Number series: 1, 2, 3, [ _ ], 5",
            questionUrdu = "خالی جگہ پر کون سا نمبر آئے گا؟",
            promptVoice = "Number series: 1, 2, 3, blank, 5! What number is missing?",
            visualEmoji = "1, 2, 3, [ ? ], 5",
            visualHint = "Counting sequence",
            options = listOf("6", "7", "0", "4"),
            correctAnswer = "4",
            explanationVoice = "Brilliant! Number 4 is between 3 and 5!"
        ),
        QuizQuestion(
            id = 108,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Number series: 6, 7, [ _ ], 9, 10",
            questionUrdu = "خالی جگہ پر کون سا نمبر آئے گا؟",
            promptVoice = "6, 7, blank, 9, 10! What number comes here?",
            visualEmoji = "6, 7, [ ? ], 9, 10",
            visualHint = "Missing number",
            options = listOf("5", "8", "4", "11"),
            correctAnswer = "8",
            explanationVoice = "Great! Number 8 is missing! 6, 7, 8, 9, 10!"
        ),

        // ==========================================
        // 6. MATH OPERATIONS (+, -, ×, ÷)
        // ==========================================
        QuizQuestion(
            id = 201,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Addition: 2 + 3 = [ ? ] ➕",
            questionUrdu = "دو جمع تین کتنا ہوتا ہے؟",
            promptVoice = "2 apples plus 3 apples! Two plus three equals what?",
            visualEmoji = "🍎🍎  ➕  🍎🍎🍎",
            visualHint = "2 apples + 3 apples",
            options = listOf("4", "5", "6", "7"),
            correctAnswer = "5",
            explanationVoice = "Spot on! 2 apples plus 3 apples equals 5 apples! High five!"
        ),
        QuizQuestion(
            id = 202,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Addition: 4 + 2 = [ ? ] ➕",
            questionUrdu = "چار جمع دو کتنا ہوتا ہے؟",
            promptVoice = "4 stars plus 2 stars! Four plus two equals what?",
            visualEmoji = "⭐⭐⭐⭐  ➕  ⭐⭐",
            visualHint = "4 stars + 2 stars",
            options = listOf("5", "7", "6", "8"),
            correctAnswer = "6",
            explanationVoice = "Excellent! 4 stars plus 2 stars equals 6 stars!"
        ),
        QuizQuestion(
            id = 204,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Subtraction: 5 - 2 = [ ? ] ➖",
            questionUrdu = "پانچ میں سے دو نکالیں تو کتنے بچیں گے؟",
            promptVoice = "5 balloons minus 2 balloons! Five minus two equals what?",
            visualEmoji = "🎈🎈🎈🎈🎈  ➖  🎈🎈",
            visualHint = "5 - 2 = ?",
            options = listOf("2", "4", "1", "3"),
            correctAnswer = "3",
            explanationVoice = "Correct! 5 balloons minus 2 balloons leaves 3 balloons!"
        ),
        QuizQuestion(
            id = 207,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Multiply: 2 × 3 = [ ? ] ✖️",
            questionUrdu = "دو ضرب تین کتنا ہوتا ہے؟",
            promptVoice = "2 times 3 apples! Two times three equals what?",
            visualEmoji = "(🍎🍎🍎)  ✖️  2",
            visualHint = "2 × 3 = ?",
            options = listOf("5", "6", "8", "9"),
            correctAnswer = "6",
            explanationVoice = "Wonderful! Two times three equals 6 apples!"
        ),
        QuizQuestion(
            id = 210,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Division: 6 ÷ 2 = [ ? ] ➗",
            questionUrdu = "چھ کو دو پر تقسیم کریں (6 ÷ 2)",
            promptVoice = "6 candies divided by 2 friends! Six divided by two equals what?",
            visualEmoji = "(🍬🍬🍬🍬🍬🍬)  ➗  2",
            visualHint = "6 ÷ 2 = ?",
            options = listOf("2", "4", "3", "1"),
            correctAnswer = "3",
            explanationVoice = "Genius! Six divided by two equals 3 candies each!"
        ),

        // ==========================================
        // 7. SPELLING & PHONICS IQ
        // ==========================================
        QuizQuestion(
            id = 1,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Apple? 🍎",
            questionUrdu = "سیب کس لیٹر سے شروع ہوتا ہے؟",
            promptVoice = "Which letter starts Apple?",
            visualEmoji = "🍎",
            visualHint = "_ P P L E",
            options = listOf("B", "A", "C", "D"),
            correctAnswer = "A",
            explanationVoice = "Brilliant! A for Apple! A. P. P. L. E. Apple!"
        ),
        QuizQuestion(
            id = 2,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Cat? 🐱",
            questionUrdu = "بلی کس لیٹر سے شروع ہوتی ہے؟",
            promptVoice = "Which letter starts Cat?",
            visualEmoji = "🐱",
            visualHint = "_ A T",
            options = listOf("K", "S", "C", "T"),
            correctAnswer = "C",
            explanationVoice = "Great job! C for Cat! C. A. T. Cat! Meow!"
        ),
        QuizQuestion(
            id = 3,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Sun? ☀️",
            questionUrdu = "سورج کس لیٹر سے شروع ہوتا ہے؟",
            promptVoice = "Which letter starts Sun?",
            visualEmoji = "☀️",
            visualHint = "_ U N",
            options = listOf("C", "Z", "T", "S"),
            correctAnswer = "S",
            explanationVoice = "Bright sunshine! S for Sun! S. U. N. Sun!"
        ),

        // ==========================================
        // 8. URDU HUROOF PEHCHAN IQ
        // ==========================================
        QuizQuestion(
            id = 15,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "انار کس حرف سے بنتا ہے؟ 🍎",
            questionUrdu = "Alif, Bay, ya Tay?",
            promptVoice = "Anaar kis harf se banta hai? Alif, Bay ya Tay?",
            visualEmoji = "🍎",
            visualHint = "انار",
            options = listOf("ب (بے)", "ا (الف)", "ت (تے)", "ج (جیم)"),
            correctAnswer = "ا (الف)",
            explanationVoice = "Shabash! Alif say Anaar! Meetha laal anaar!"
        ),
        QuizQuestion(
            id = 17,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "چاند کس حرف سے بنتا ہے؟ 🌙",
            questionUrdu = "Chay, Jeem, ya Hay?",
            promptVoice = "Chaand kis harf se banta hai?",
            visualEmoji = "🌙",
            visualHint = "چاند",
            options = listOf("ج (جیم)", "ح (حے)", "چ (چے)", "خ (خے)"),
            correctAnswer = "چ (چے)",
            explanationVoice = "Aala! Chay say Chaand! Raat ka pyara chaand!"
        ),
        QuizQuestion(
            id = 18,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "طوطا کس حرف سے بنتا ہے؟ 🦜",
            questionUrdu = "Toyen, Zoyen, ya Tay?",
            promptVoice = "Tota kis harf se banta hai?",
            visualEmoji = "🦜",
            visualHint = "طوطا",
            options = listOf("ت (تے)", "ٹ (ٹے)", "ظ (ظوئے)", "ط (طوئے)"),
            correctAnswer = "ط (طوئے)",
            explanationVoice = "Kamyab! Toyen say Tota! Meethu tota!"
        ),

        // ==========================================
        // 9. BRAIN & LOGIC IQ
        // ==========================================
        QuizQuestion(
            id = 21,
            category = QuestionCategory.LOGIC_BRAIN,
            questionText = "Which one FLIES in the sky? ☁️",
            questionUrdu = "کون سی چیز آسمان میں اڑتی ہے؟",
            promptVoice = "Which one flies high in the sky?",
            visualEmoji = "☁️ ✈️",
            visualHint = "In the clouds",
            options = listOf("🚗 Car", "✈️ Airplane", "🚂 Train", "🚢 Ship"),
            correctAnswer = "✈️ Airplane",
            explanationVoice = "Smart genius! Airplanes zoom high across the sky!"
        ),
        QuizQuestion(
            id = 22,
            category = QuestionCategory.LOGIC_BRAIN,
            questionText = "Which one SWIMS in water? 🌊",
            questionUrdu = "کون سی چیز پانی میں تیرتی ہے؟",
            promptVoice = "Which animal swims under water?",
            visualEmoji = "🌊 🐟",
            visualHint = "In the sea",
            options = listOf("🐱 Cat", "🐶 Dog", "🐟 Fish", "🐴 Horse"),
            correctAnswer = "🐟 Fish",
            explanationVoice = "Spot on! Fish breathe and swim in the deep blue ocean!"
        )
    )
}
