package com.smartkids.funlearn.data

enum class QuestionCategory(val title: String, val badge: String, val colorHex: Long) {
    SPELLING_PHONICS("Spelling & Phonics", "🔤", 0xFFFF6B6B),
    MATH_COUNTING("Math & Counting", "🔢", 0xFF48DBFB),
    URDU_PEHCHAN("Urdu Huroof", "🌙", 0xFF1DD1A1),
    LOGIC_BRAIN("Brain & Logic IQ", "🧠", 0xFFFECA57)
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
    val explanationVoice: String
)

object QuizBank {
    val allQuestions = listOf(
        // --- 1. SPELLING & PHONICS IQ ---
        QuizQuestion(
            id = 1,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Apple? 🍎",
            questionUrdu = "سیب کس لیٹر سے شروع ہوتا ہے؟",
            promptVoice = "Which letter starts Apple? 🍎",
            visualEmoji = "🍎",
            visualHint = "_ P P L E",
            options = listOf("A", "B", "C", "D"),
            correctAnswer = "A",
            explanationVoice = "Brilliant! A for Apple! A. P. P. L. E. Apple!"
        ),
        QuizQuestion(
            id = 2,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Complete the spelling: D - O - _ 🐶",
            questionUrdu = "ڈاگ کے سپیلنگ مکمل کریں",
            promptVoice = "Complete the spelling: D. O. blank! For Dog!",
            visualEmoji = "🐶",
            visualHint = "D - O - [ ? ]",
            options = listOf("G", "T", "P", "M"),
            correctAnswer = "G",
            explanationVoice = "Super! D. O. G. Dog!"
        ),
        QuizQuestion(
            id = 3,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Ball? ⚽",
            questionUrdu = "گیند کس لیٹر سے شروع ہوتی ہے؟",
            promptVoice = "Which letter starts Ball? ⚽",
            visualEmoji = "⚽",
            visualHint = "_ A L L",
            options = listOf("B", "P", "D", "K"),
            correctAnswer = "B",
            explanationVoice = "Awesome! B for Ball! B. A. L. L. Ball!"
        ),
        QuizQuestion(
            id = 4,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Complete the spelling: C - A - _ 🐱",
            questionUrdu = "کیٹ کے سپیلنگ مکمل کریں",
            promptVoice = "Complete the spelling: C. A. blank! For Cat!",
            visualEmoji = "🐱",
            visualHint = "C - A - [ ? ]",
            options = listOf("T", "P", "G", "R"),
            correctAnswer = "T",
            explanationVoice = "Great job! C. A. T. Cat! Meow!"
        ),
        QuizQuestion(
            id = 5,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Complete the spelling: S - _ - N ☀️",
            questionUrdu = "سورج کے سپیلنگ مکمل کریں",
            promptVoice = "Complete the spelling: S. blank. N! For Sun!",
            visualEmoji = "☀️",
            visualHint = "S - [ ? ] - N",
            options = listOf("U", "A", "O", "E"),
            correctAnswer = "U",
            explanationVoice = "Excellent! S. U. N. Sun!"
        ),
        QuizQuestion(
            id = 6,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Lion? 🦁",
            questionUrdu = "شیر کس لیٹر سے شروع ہوتا ہے؟",
            promptVoice = "Which letter starts Lion? 🦁",
            visualEmoji = "🦁",
            visualHint = "_ I O N",
            options = listOf("L", "M", "N", "T"),
            correctAnswer = "L",
            explanationVoice = "Roar! L for Lion! L. I. O. N. Lion!"
        ),
        QuizQuestion(
            id = 7,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Complete the spelling: E - G - _ 🥚",
            questionUrdu = "انڈے کے سپیلنگ مکمل کریں",
            promptVoice = "Complete the spelling: E. G. blank! For Egg!",
            visualEmoji = "🥚",
            visualHint = "E - G - [ ? ]",
            options = listOf("G", "T", "D", "P"),
            correctAnswer = "G",
            explanationVoice = "Wonderful! E. G. G. Egg!"
        ),
        QuizQuestion(
            id = 8,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Fish? 🐟",
            questionUrdu = "مچھلی کس لیٹر سے شروع ہوتی ہے؟",
            promptVoice = "Which letter starts Fish? 🐟",
            visualEmoji = "🐟",
            visualHint = "_ I S H",
            options = listOf("F", "V", "E", "P"),
            correctAnswer = "F",
            explanationVoice = "Splish splash! F for Fish! F. I. S. H. Fish!"
        ),

        // --- 2. MATH & COUNTING IQ ---
        QuizQuestion(
            id = 9,
            category = QuestionCategory.MATH_COUNTING,
            questionText = "Count the shiny stars: ⭐ ⭐ ⭐",
            questionUrdu = "ستارے گنیں: کتنے ہیں؟",
            promptVoice = "Count the stars! How many stars are there?",
            visualEmoji = "⭐ ⭐ ⭐",
            visualHint = "1... 2... 3...",
            options = listOf("3", "2", "4", "5"),
            correctAnswer = "3",
            explanationVoice = "Correct! One, Two, Three! Three stars!"
        ),
        QuizQuestion(
            id = 10,
            category = QuestionCategory.MATH_COUNTING,
            questionText = "Count the balloons: 🎈 🎈 🎈 🎈 🎈",
            questionUrdu = "غبارے گنیں: کتنے ہیں؟",
            promptVoice = "Count the balloons! How many balloons?",
            visualEmoji = "🎈 🎈 🎈 🎈 🎈",
            visualHint = "1, 2, 3, 4, 5",
            options = listOf("5", "4", "6", "3"),
            correctAnswer = "5",
            explanationVoice = "Yay! Five colorful balloons! High five!"
        ),
        QuizQuestion(
            id = 11,
            category = QuestionCategory.MATH_COUNTING,
            questionText = "What comes AFTER 6? 🔢",
            questionUrdu = "چھ (6) کے بعد کیا آتا ہے؟",
            promptVoice = "What number comes after 6?",
            visualEmoji = "6 ➡️ [ ? ]",
            visualHint = "4, 5, 6, ...",
            options = listOf("7", "5", "8", "9"),
            correctAnswer = "7",
            explanationVoice = "Bravo! Number 7 comes after 6!"
        ),
        QuizQuestion(
            id = 12,
            category = QuestionCategory.MATH_COUNTING,
            questionText = "What comes AFTER 9? 🔢",
            questionUrdu = "نو (9) کے بعد کیا آتا ہے؟",
            promptVoice = "What number comes after 9?",
            visualEmoji = "9 ➡️ [ ? ]",
            visualHint = "7, 8, 9, ...",
            options = listOf("10", "8", "11", "12"),
            correctAnswer = "10",
            explanationVoice = "Fantastic! Ten comes after nine!"
        ),
        QuizQuestion(
            id = 13,
            category = QuestionCategory.MATH_COUNTING,
            questionText = "Which number is BIGGER? 👑",
            questionUrdu = "کون سا نمبر بڑا ہے؟",
            promptVoice = "Which number is bigger: 8 or 3?",
            visualEmoji = "8  vs  3",
            visualHint = "More vs Less",
            options = listOf("8", "3", "Both", "None"),
            correctAnswer = "8",
            explanationVoice = "Super clever! 8 is much bigger than 3!"
        ),
        QuizQuestion(
            id = 14,
            category = QuestionCategory.MATH_COUNTING,
            questionText = "Count the sweet apples: 🍎 🍎",
            questionUrdu = "سیب گنیں: کتنے ہیں؟",
            promptVoice = "How many apples do you see?",
            visualEmoji = "🍎 🍎",
            visualHint = "1... 2...",
            options = listOf("2", "1", "3", "4"),
            correctAnswer = "2",
            explanationVoice = "Spot on! Two red juicy apples!"
        ),

        // --- 3. URDU HUROOF PEHCHAN IQ ---
        QuizQuestion(
            id = 15,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "انار کس حرف سے بنتا ہے؟ 🍎",
            questionUrdu = "Alif, Bay, ya Tay?",
            promptVoice = "Anaar kis harf se banta hai? Alif, Bay ya Tay?",
            visualEmoji = "🍎",
            visualHint = "انار (Anaar)",
            options = listOf("ا (الف)", "ب (بے)", "ت (تے)", "ج (جیم)"),
            correctAnswer = "ا (الف)",
            explanationVoice = "Shabash! Alif say Anaar! Meetha laal anaar!"
        ),
        QuizQuestion(
            id = 16,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "بلی کس حرف سے بنتی ہے؟ 🐱",
            questionUrdu = "Bay, Pay, ya Jeem?",
            promptVoice = "Billi kis harf se banti hai?",
            visualEmoji = "🐱",
            visualHint = "بلی (Billi)",
            options = listOf("ب (بے)", "پ (پے)", "د (دال)", "س (سین)"),
            correctAnswer = "ب (بے)",
            explanationVoice = "Zabardast! Bay say Billi! Meow meow!"
        ),
        QuizQuestion(
            id = 17,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "پتنگ کس حرف سے بنتی ہے؟ 🪁",
            questionUrdu = "Pay, Tay, ya Dal?",
            promptVoice = "Patang kis harf se banti hai?",
            visualEmoji = "🪁",
            visualHint = "پتنگ (Patang)",
            options = listOf("پ (پے)", "ت (تے)", "ب (بے)", "ر (رے)"),
            correctAnswer = "پ (پے)",
            explanationVoice = "Bohat khoob! Pay say Patang! Oonchi urti patang!"
        ),
        QuizQuestion(
            id = 18,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "چاند کس حرف سے بنتا ہے؟ 🌙",
            questionUrdu = "Chay, Jeem, ya Hay?",
            promptVoice = "Chaand kis harf se banta hai?",
            visualEmoji = "🌙",
            visualHint = "چاند (Chaand)",
            options = listOf("چ (چے)", "ج (جیم)", "ح (حے)", "خ (خے)"),
            correctAnswer = "چ (چے)",
            explanationVoice = "Aala! Chay say Chaand! Raat ka pyara chaand!"
        ),
        QuizQuestion(
            id = 19,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "شیر کس حرف سے بنتا ہے؟ 🦁",
            questionUrdu = "Sheen, Seen, ya Suad?",
            promptVoice = "Sher kis harf se banta hai?",
            visualEmoji = "🦁",
            visualHint = "شیر (Sher)",
            options = listOf("ش (شین)", "س (سین)", "ص (صاد)", "ط (طوئے)"),
            correctAnswer = "ش (شین)",
            explanationVoice = "Bahadur bacha! Sheen say Sher! Jungle ka badshah!"
        ),
        QuizQuestion(
            id = 20,
            category = QuestionCategory.URDU_PEHCHAN,
            questionText = "طوطا کس حرف سے بنتا ہے؟ 🦜",
            questionUrdu = "Toyen, Zoyen, ya Tay?",
            promptVoice = "Tota kis harf se banta hai?",
            visualEmoji = "🦜",
            visualHint = "طوطا (Tota)",
            options = listOf("ط (طوئے)", "ت (تے)", "ٹ (ٹے)", "ظ (ظوئے)"),
            correctAnswer = "ط (طوئے)",
            explanationVoice = "Kamyab! Toyen say Tota! Meethu tota!"
        ),

        // --- 4. BRAIN & LOGIC IQ ---
        QuizQuestion(
            id = 21,
            category = QuestionCategory.LOGIC_BRAIN,
            questionText = "Which one FLIES in the sky? ☁️",
            questionUrdu = "کون سی چیز آسمان میں اڑتی ہے؟",
            promptVoice = "Which one flies high in the sky?",
            visualEmoji = "☁️ ✈️",
            visualHint = "In the clouds",
            options = listOf("✈️ Airplane", "🚗 Car", "🚂 Train", "🚢 Ship"),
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
            options = listOf("🐟 Fish", "🐱 Cat", "🐶 Dog", "🐴 Horse"),
            correctAnswer = "🐟 Fish",
            explanationVoice = "Spot on! Fish breathe and swim in the deep blue ocean!"
        ),
        QuizQuestion(
            id = 23,
            category = QuestionCategory.LOGIC_BRAIN,
            questionText = "Who says MEOW? 🐾",
            questionUrdu = "میاؤں میاؤں کون کرتا ہے؟",
            promptVoice = "Which cute pet says Meow Meow?",
            visualEmoji = "🐾 🐱",
            visualHint = "Cute pet",
            options = listOf("🐱 Cat", "🐶 Dog", "🐮 Cow", "🦆 Duck"),
            correctAnswer = "🐱 Cat",
            explanationVoice = "Meow meow! Yes, sweet kitty cat!"
        ),
        QuizQuestion(
            id = 24,
            category = QuestionCategory.LOGIC_BRAIN,
            questionText = "Which one gives us MILK? 🥛",
            questionUrdu = "ہمیں دودھ کون دیتا ہے؟",
            promptVoice = "Which animal gives us healthy milk?",
            visualEmoji = "🥛 🐮",
            visualHint = "Healthy Drink",
            options = listOf("🐮 Cow", "🦁 Lion", "🦊 Fox", "🐺 Wolf"),
            correctAnswer = "🐮 Cow",
            explanationVoice = "Correct! Friendly cows give healthy white milk!"
        )
    )
}
