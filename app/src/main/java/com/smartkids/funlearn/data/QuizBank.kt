package com.smartkids.funlearn.data

enum class QuestionCategory(val title: String, val badge: String, val colorHex: Long) {
    FILL_IN_BLANKS("Fill in the Blanks", "✍️", 0xFFFF6B6B),
    MATH_OPERATIONS("Math (+, -, ×, ÷)", "🧮", 0xFF0984E3),
    SPELLING_PHONICS("Spelling & Phonics", "🔤", 0xFFFF9F43),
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
        // ==========================================
        // 1. FILL IN THE BLANKS (خالی جگہ پر کریں)
        // ==========================================
        QuizQuestion(
            id = 101,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Fill in the blank: A - P - [ _ ] - L - E 🍎",
            questionUrdu = "سیب کے سپیلنگ میں خالی جگہ پر کریں",
            promptVoice = "Fill in the blank! A. P. blank. L. E! For Apple!",
            visualEmoji = "🍎",
            visualHint = "A - P - [ ? ] - L - E",
            options = listOf("P", "B", "T", "D"),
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
            options = listOf("G", "K", "C", "P"),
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
            options = listOf("A", "O", "E", "U"),
            correctAnswer = "A",
            explanationVoice = "Awesome! Letter A! B. A. L. L. Ball!"
        ),
        QuizQuestion(
            id = 104,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Fill in the blank: O - R - A - [ _ ] - G - E 🍊",
            questionUrdu = "مالٹے کے سپیلنگ میں خالی جگہ پر کریں",
            promptVoice = "Fill in the blank! O. R. A. blank. G. E! For Orange!",
            visualEmoji = "🍊",
            visualHint = "O - R - A - [ ? ] - G - E",
            options = listOf("N", "M", "L", "R"),
            correctAnswer = "N",
            explanationVoice = "Juicy! Letter N! O. R. A. N. G. E. Orange!"
        ),
        QuizQuestion(
            id = 105,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "خالی جگہ پر کریں: ا ، ب ، [ _ ] ، ت",
            questionUrdu = "الف، بے، ...، تے",
            promptVoice = "Khali jagah pur karein: Alif, Bay, blank, Tay!",
            visualEmoji = "ا ، ب ، [ ? ] ، ت",
            visualHint = "اردو حروفِ تہجی",
            options = listOf("پ (پے)", "ٹ (ٹے)", "ج (جیم)", "د (دال)"),
            correctAnswer = "پ (پے)",
            explanationVoice = "Shabash! Pay aata hai! Alif, Bay, Pay, Tay!"
        ),
        QuizQuestion(
            id = 106,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "خالی جگہ پر کریں: ج ، چ ، [ _ ] ، خ",
            questionUrdu = "جیم، چے، ...، خے",
            promptVoice = "Khali jagah pur karein: Jeem, Chay, blank, Khay!",
            visualEmoji = "ج ، چ ، [ ? ] ، خ",
            visualHint = "اردو حروفِ تہجی",
            options = listOf("ح (حے)", "د (دال)", "ر (رے)", "س (سین)"),
            correctAnswer = "ح (حے)",
            explanationVoice = "Zabardast! Jeem, Chay, Hay, Khay!"
        ),
        QuizQuestion(
            id = 107,
            category = QuestionCategory.FILL_IN_BLANKS,
            questionText = "Number series: 1, 2, 3, [ _ ], 5",
            questionUrdu = "خالی جگہ پر کون سا نمبر آئے گا؟",
            promptVoice = "Number series: 1, 2, 3, blank, 5! What number is missing?",
            visualEmoji = "1, 2, 3, [ ? ], 5",
            visualHint = "Counting sequence",
            options = listOf("4", "6", "7", "0"),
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
            options = listOf("8", "5", "4", "11"),
            correctAnswer = "8",
            explanationVoice = "Great! Number 8 is missing! 6, 7, 8, 9, 10!"
        ),

        // ==========================================
        // 2. MATH OPERATIONS (+, -, ×, ÷)
        // ==========================================
        // Addition (+)
        QuizQuestion(
            id = 201,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Addition: 2 + 3 = [ ? ] ➕",
            questionUrdu = "دو جمع تین کتنا ہوتا ہے؟",
            promptVoice = "2 apples plus 3 apples! Two plus three equals what?",
            visualEmoji = "🍎🍎  ➕  🍎🍎🍎",
            visualHint = "2 apples + 3 apples",
            options = listOf("5", "4", "6", "7"),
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
            options = listOf("6", "5", "7", "8"),
            correctAnswer = "6",
            explanationVoice = "Excellent! 4 stars plus 2 stars equals 6 stars!"
        ),
        QuizQuestion(
            id = 203,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Addition: 5 + 5 = [ ? ] ➕",
            questionUrdu = "پانچ جمع پانچ کتنا ہوتا ہے؟",
            promptVoice = "5 plus 5 equals what? Five plus five!",
            visualEmoji = "✋  ➕  ✋",
            visualHint = "5 + 5 = ?",
            options = listOf("10", "9", "11", "12"),
            correctAnswer = "10",
            explanationVoice = "Super genius! 5 plus 5 equals 10!"
        ),
        // Subtraction (-)
        QuizQuestion(
            id = 204,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Subtraction: 5 - 2 = [ ? ] ➖",
            questionUrdu = "پانچ میں سے دو نکالیں تو کتنے بچیں گے؟",
            promptVoice = "5 balloons minus 2 balloons! Five minus two equals what?",
            visualEmoji = "🎈🎈🎈🎈🎈  ➖  🎈🎈",
            visualHint = "5 - 2 = ?",
            options = listOf("3", "2", "4", "1"),
            correctAnswer = "3",
            explanationVoice = "Correct! 5 balloons minus 2 balloons leaves 3 balloons!"
        ),
        QuizQuestion(
            id = 205,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Subtraction: 7 - 3 = [ ? ] ➖",
            questionUrdu = "سات میں سے تین نکالیں تو کتنے بچیں گے؟",
            promptVoice = "7 candies minus 3 candies! Seven minus three equals what?",
            visualEmoji = "🍬🍬🍬🍬🍬🍬🍬  ➖  🍬🍬🍬",
            visualHint = "7 - 3 = ?",
            options = listOf("4", "3", "5", "2"),
            correctAnswer = "4",
            explanationVoice = "Awesome! 7 candies minus 3 candies leaves 4 candies!"
        ),
        QuizQuestion(
            id = 206,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Subtraction: 10 - 4 = [ ? ] ➖",
            questionUrdu = "دس میں سے چار مائنس کریں",
            promptVoice = "10 minus 4 equals what? Ten minus four!",
            visualEmoji = "10  ➖  4",
            visualHint = "10 - 4 = ?",
            options = listOf("6", "5", "7", "8"),
            correctAnswer = "6",
            explanationVoice = "Bravo! 10 minus 4 equals 6!"
        ),
        // Multiplication (×)
        QuizQuestion(
            id = 207,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Multiply: 2 × 3 = [ ? ] ✖️",
            questionUrdu = "دو ضرب تین کتنا ہوتا ہے؟",
            promptVoice = "2 times 3 apples! Two times three equals what?",
            visualEmoji = "(🍎🍎🍎)  ✖️  2",
            visualHint = "2 × 3 = ?",
            options = listOf("6", "5", "8", "9"),
            correctAnswer = "6",
            explanationVoice = "Wonderful! Two times three equals 6 apples!"
        ),
        QuizQuestion(
            id = 208,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Multiply: 3 × 3 = [ ? ] ✖️",
            questionUrdu = "تین ضرب تین کتنا ہوتا ہے؟",
            promptVoice = "Three times three equals what? 3 times 3!",
            visualEmoji = "3  ✖️  3",
            visualHint = "3 × 3 = ?",
            options = listOf("9", "6", "12", "8"),
            correctAnswer = "9",
            explanationVoice = "Super brain! Three times three equals 9!"
        ),
        QuizQuestion(
            id = 209,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Multiply: 4 × 2 = [ ? ] ✖️",
            questionUrdu = "چار ضرب دو کتنا ہوتا ہے؟",
            promptVoice = "Four times two equals what? 4 times 2!",
            visualEmoji = "4  ✖️  2",
            visualHint = "4 × 2 = ?",
            options = listOf("8", "6", "10", "7"),
            correctAnswer = "8",
            explanationVoice = "Fantastic! Four times two equals 8!"
        ),
        // Division (÷)
        QuizQuestion(
            id = 210,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Division: 6 ÷ 2 = [ ? ] ➗",
            questionUrdu = "چھ کو دو پر تقسیم کریں (6 ÷ 2)",
            promptVoice = "6 candies divided by 2 friends! Six divided by two equals what?",
            visualEmoji = "(🍬🍬🍬🍬🍬🍬)  ➗  2",
            visualHint = "6 ÷ 2 = ?",
            options = listOf("3", "2", "4", "1"),
            correctAnswer = "3",
            explanationVoice = "Genius! Six divided by two equals 3 candies each!"
        ),
        QuizQuestion(
            id = 211,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Division: 8 ÷ 2 = [ ? ] ➗",
            questionUrdu = "آٹھ کو دو پر تقسیم کریں (8 ÷ 2)",
            promptVoice = "8 divided by 2 equals what? Eight divided by two!",
            visualEmoji = "8  ➗  2",
            visualHint = "8 ÷ 2 = ?",
            options = listOf("4", "3", "5", "2"),
            correctAnswer = "4",
            explanationVoice = "Spot on! Eight divided by two equals 4!"
        ),
        QuizQuestion(
            id = 212,
            category = QuestionCategory.MATH_OPERATIONS,
            questionText = "Division: 10 ÷ 2 = [ ? ] ➗",
            questionUrdu = "دس کو دو پر تقسیم کریں (10 ÷ 2)",
            promptVoice = "10 divided by 2 equals what? Ten divided by two!",
            visualEmoji = "10  ➗  2",
            visualHint = "10 ÷ 2 = ?",
            options = listOf("5", "4", "6", "2"),
            correctAnswer = "5",
            explanationVoice = "Brilliant math whiz! Ten divided by two equals 5!"
        ),

        // ==========================================
        // 3. SPELLING & PHONICS IQ
        // ==========================================
        QuizQuestion(
            id = 1,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Apple? 🍎",
            questionUrdu = "سیب کس لیٹر سے شروع ہوتا ہے؟",
            promptVoice = "Which letter starts Apple?",
            visualEmoji = "🍎",
            visualHint = "_ P P L E",
            options = listOf("A", "B", "C", "D"),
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
            options = listOf("C", "K", "S", "T"),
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
            options = listOf("S", "C", "Z", "T"),
            correctAnswer = "S",
            explanationVoice = "Bright sunshine! S for Sun! S. U. N. Sun!"
        ),
        QuizQuestion(
            id = 4,
            category = QuestionCategory.SPELLING_PHONICS,
            questionText = "Which letter starts Lion? 🦁",
            questionUrdu = "شیر کس لیٹر سے شروع ہوتا ہے؟",
            promptVoice = "Which letter starts Lion?",
            visualEmoji = "🦁",
            visualHint = "_ I O N",
            options = listOf("L", "M", "N", "T"),
            correctAnswer = "L",
            explanationVoice = "Roar! L for Lion! L. I. O. N. Lion!"
        ),

        // ==========================================
        // 4. URDU HUROOF PEHCHAN IQ
        // ==========================================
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
            id = 18,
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

        // ==========================================
        // 5. BRAIN & LOGIC IQ
        // ==========================================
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
        )
    )
}
