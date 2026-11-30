package com.smartkids.funlearn.data

data class UrduObject(
    val nameUrdu: String,
    val nameRoman: String,
    val emoji: String,
    val phrase: String
)

data class UrduLetter(
    val letter: String,
    val nameUrdu: String,
    val nameRoman: String,
    val primaryWord: String,
    val primaryEmoji: String,
    val items: List<UrduObject>,
    val colorHex: Long
)

object UrduAlphabetData {
    val letters = listOf(
        UrduLetter(
            "ا", "الف", "Alif", "انار", "🍎",
            listOf(
                UrduObject("انار", "Anaar", "🍎", "Alif say Anaar! Meetha laal anaar!"),
                UrduObject("انگور", "Angoor", "🍇", "Alif say Angoor! Ras-dar angoor!"),
                UrduObject("اونٹ", "Oont", "🐪", "Alif say Oont! Sahra ka jahaaz!")
            ),
            0xFFFF6B6B
        ),
        UrduLetter(
            "ب", "بے", "Bay", "بلی", "🐱",
            listOf(
                UrduObject("بلی", "Billi", "🐱", "Bay say Billi! Meow meow pyari billi!"),
                UrduObject("بطخ", "Batakh", "🦆", "Bay say Batakh! Quack quack batakh!"),
                UrduObject("بکری", "Bakri", "🐐", "Bay say Bakri! Meh meh bakri!")
            ),
            0xFF48DBFB
        ),
        UrduLetter(
            "پ", "پے", "Pay", "پتنگ", "🪁",
            listOf(
                UrduObject("پتنگ", "Patang", "🪁", "Pay say Patang! Oonchi urti patang!"),
                UrduObject("پنکھا", "Pankha", "🪭", "Pay say Pankha! Thandi hawa ka pankha!"),
                UrduObject("پودا", "Poda", "🌱", "Pay say Poda! Chhota sabz poda!")
            ),
            0xFF1DD1A1
        ),
        UrduLetter(
            "ت", "تے", "Tay", "تتلی", "🦋",
            listOf(
                UrduObject("تتلی", "Titli", "🦋", "Tay say Titli! Rang-barang titli!"),
                UrduObject("تربوز", "Tarbooz", "🍉", "Tay say Tarbooz! Meetha thanda tarbooz!"),
                UrduObject("تالا", "Taala", "🔒", "Tay say Taala! Mazboot chabi wala taala!")
            ),
            0xFFFECA57
        ),
        UrduLetter(
            "ٹ", "ٹے", "Ttay", "ٹماٹر", "🍅",
            listOf(
                UrduObject("ٹماٹر", "Tamatar", "🍅", "Ttay say Tamatar! Surkh rasila tamatar!"),
                UrduObject("ٹوپی", "Topi", "🧢", "Ttay say Topi! Sar ki sundar topi!"),
                UrduObject("ٹوکری", "Tokri", "🧺", "Ttay say Tokri! Phalon wali tokri!")
            ),
            0xFFFF9F43
        ),
        UrduLetter(
            "ث", "ثے", "Say", "ثمر", "🍇",
            listOf(
                UrduObject("ثمر", "Samar", "🍇", "Say say Samar! Taaza meethay phal!"),
                UrduObject("ثابت", "Saabit", "🌟", "Say say Saabit! Chamakdar sitara!")
            ),
            0xFF9B59B6
        ),
        UrduLetter(
            "ج", "جیم", "Jeem", "جہاز", "✈️",
            listOf(
                UrduObject("جہاز", "Jahaaz", "✈️", "Jeem say Jahaaz! Aasman mein urta jahaaz!"),
                UrduObject("جوتا", "Joota", "👟", "Jeem say Joota! Naya chamakta joota!"),
                UrduObject("جگ", "Jug", "🥛", "Jeem say Jug! Paani ka jug!")
            ),
            0xFF54A0FF
        ),
        UrduLetter(
            "چ", "چے", "Chay", "چاند", "🌙",
            listOf(
                UrduObject("چاند", "Chaand", "🌙", "Chay say Chaand! Raat ka pyara chaand!"),
                UrduObject("چڑیا", "Chirya", "🐦", "Chay say Chirya! Cheen cheen karti chirya!"),
                UrduObject("چمچ", "Chamach", "🥄", "Chay say Chamach! Khana khanay ka chamach!")
            ),
            0xFFFF9FF3
        ),
        UrduLetter(
            "ح", "حے", "Hay", "حلوہ", "🍲",
            listOf(
                UrduObject("حلوہ", "Halwa", "🍲", "Hay say Halwa! Lazeez meetha halwa!"),
                UrduObject("حوض", "Hauz", "🏊", "Hay say Hauz! Saaf paani ka hauz!"),
                UrduObject("حکیم", "Hakeem", "👨‍⚕️", "Hay say Hakeem! Sehatmand hakeem!")
            ),
            0xFF10AC84
        ),
        UrduLetter(
            "خ", "خے", "Khay", "خرگوش", "🐰",
            listOf(
                UrduObject("خرگوش", "Khargosh", "🐰", "Khay say Khargosh! Uchal-kood karta khargosh!"),
                UrduObject("خربوزہ", "Kharbooza", "🍈", "Khay say Kharbooza! Meetha kharbooza!"),
                UrduObject("خط", "Khat", "✉️", "Khay say Khat! Pyara sa khat!")
            ),
            0xFFFFA502
        ),
        UrduLetter(
            "د", "دال", "Daal", "درخت", "🌳",
            listOf(
                UrduObject("درخت", "Darakht", "🌳", "Daal say Darakht! Thandi chhaon ka darakht!"),
                UrduObject("دودھ", "Doodh", "🥛", "Daal say Doodh! Taqat bakhsh doodh!"),
                UrduObject("دوات", "Dawaat", "✒️", "Daal say Dawaat! Siyahi ki dawaat!")
            ),
            0xFF2ED573
        ),
        UrduLetter(
            "ڈ", "ڈال", "Ddaal", "ڈھول", "🥁",
            listOf(
                UrduObject("ڈھول", "Dhol", "🥁", "Ddaal say Dhol! Dham dham bajta dhol!"),
                UrduObject("ڈبہ", "Dabba", "📦", "Ddaal say Dabba! Khilono ka dabba!"),
                UrduObject("ڈبل روٹی", "Double Roti", "🍞", "Ddaal say Double Roti! Taaza bread!")
            ),
            0xFFFF4757
        ),
        UrduLetter(
            "ذ", "ذال", "Zaal", "ذخیرہ", "💎",
            listOf(
                UrduObject("ذخیرہ", "Zakheera", "💎", "Zaal say Zakheera! Qeemti heere moti!"),
                UrduObject("ذرات", "Zarraat", "✨", "Zaal say Zarraat! Chamaktay huay zarraat!")
            ),
            0xFF5F27CD
        ),
        UrduLetter(
            "ر", "رے", "Ray", "ریل گاڑی", "🚂",
            listOf(
                UrduObject("ریل گاڑی", "Rail Gaari", "🚂", "Ray say Rail gaari! Chhuk chhuk chalti gari!"),
                UrduObject("رسی", "Rassi", "🪢", "Ray say Rassi! Mazboot rassi!"),
                UrduObject("رومال", "Rumaal", "🧣", "Ray say Rumaal! Saaf suthra rumaal!")
            ),
            0xFF00D2D3
        ),
        UrduLetter(
            "ڑ", "ڑے", "Rray", "پہاڑ", "⛰️",
            listOf(
                UrduObject("پہاڑ", "Pahaar", "⛰️", "Rray aati hai Pahaar mein! Ooncha pahaar!"),
                UrduObject("گاڑی", "Gaari", "🚗", "Rray aati hai Gaari mein! Tez gaari!")
            ),
            0xFFFF6348
        ),
        UrduLetter(
            "ز", "زے", "Zay", "زرافہ", "🦒",
            listOf(
                UrduObject("زرافہ", "Zarafah", "🦒", "Zay say Zarafah! Lambi gardan wala zarafah!"),
                UrduObject("زیتون", "Zaitoon", "🫒", "Zay say Zaitoon! Barkat wala zaitoon!"),
                UrduObject("زنجیر", "Zanjeer", "⛓️", "Zay say Zanjeer! Lohe ki zanjeer!")
            ),
            0xFF2ED573
        ),
        UrduLetter(
            "ژ", "ژے", "Zhay", "ژالہ باری", "🌨️",
            listOf(
                UrduObject("ژالہ باری", "Zhaala Baari", "🌨️", "Zhay say Zhaala baari! Olay barasnay wali thandi barish!")
            ),
            0xFF70A1FF
        ),
        UrduLetter(
            "س", "سین", "Seen", "سیب", "🍎",
            listOf(
                UrduObject("سیب", "Seb", "🍎", "Seen say Seb! Surkh meetha seb!"),
                UrduObject("سورج", "Sooraj", "☀️", "Seen say Sooraj! Chamakdar roshan sooraj!"),
                UrduObject("سانپ", "Saanp", "🐍", "Seen say Saanp! Zameen par rengne wala saanp!")
            ),
            0xFFFFD32A
        ),
        UrduLetter(
            "ش", "شین", "Sheen", "شیر", "🦁",
            listOf(
                UrduObject("شیر", "Sher", "🦁", "Sheen say Sher! Jungle ka badshah sher!"),
                UrduObject("شہد", "Shehad", "🍯", "Sheen say Shehad! Meetha qudrati shehad!"),
                UrduObject("شمع", "Shama", "🕯️", "Sheen say Shama! Roshni deti shama!")
            ),
            0xFFFF9F1A
        ),
        UrduLetter(
            "ص", "صاد", "Suad", "صندوق", "📦",
            listOf(
                UrduObject("صندوق", "Sandooq", "📦", "Suad say Sandooq! Qadeem lakri ka sandooq!"),
                UrduObject("صابن", "Sabun", "🧼", "Suad say Sabun! Haath dhonay ka sabun!")
            ),
            0xFF0ABDE3
        ),
        UrduLetter(
            "ض", "ضاد", "Zuad", "ضعیف", "👴",
            listOf(
                UrduObject("ضعیف", "Zaeef", "👴", "Zuad say Zaeef! Buzurg aur moazzaz shakhs!"),
                UrduObject("ضیا", "Ziya", "💡", "Zuad say Ziya! Noor aur chamak!")
            ),
            0xFFEE5253
        ),
        UrduLetter(
            "ط", "طوئے", "Toyen", "طوطا", "🦜",
            listOf(
                UrduObject("طوطا", "Tota", "🦜", "Toyen say Tota! Sabz paron wala meethu tota!"),
                UrduObject("طیارہ", "Tayyara", "✈️", "Toyen say Tayyara! Ooncha urta hawayi jahaz!")
            ),
            0xFF1DD1A1
        ),
        UrduLetter(
            "ظ", "ظوئے", "Zoyen", "ظروف", "🏺",
            listOf(
                UrduObject("ظروف", "Zuroof", "🏺", "Zoyen say Zuroof! Khubsoorat bartan!")
            ),
            0xFF54A0FF
        ),
        UrduLetter(
            "ع", "عین", "Ayn", "عینک", "👓",
            listOf(
                UrduObject("عینک", "Ainak", "👓", "Ayn say Ainak! Saaf nazar ki ainak!"),
                UrduObject("عقاب", "Oqaab", "🦅", "Ayn say Oqaab! Bulandiyon ka shaheen!"),
                UrduObject("عورت", "Aurat", "👩", "Ayn say Aurat! Pyari shafqat bhari ammi!")
            ),
            0xFFFF6B6B
        ),
        UrduLetter(
            "غ", "غین", "Ghayn", "غبارہ", "🎈",
            listOf(
                UrduObject("غبارہ", "Ghubara", "🎈", "Ghayn say Ghubara! Rang biranga hawa ka ghubara!"),
                UrduObject("غار", "Ghaar", "🪨", "Ghayn say Ghaar! Pahaari ghaar!")
            ),
            0xFFFECA57
        ),
        UrduLetter(
            "ف", "فے", "Fay", "فوجی", "👮",
            listOf(
                UrduObject("فوجی", "Fauji", "👮", "Fay say Fauji! Watan ka bahadur muhafiz!"),
                UrduObject("فوارہ", "Fawaarah", "⛲", "Fay say Fawaarah! Thanday paani ka fawaarah!"),
                UrduObject("فون", "Phone", "📱", "Fay say Phone! Baat cheet ka mobile phone!")
            ),
            0xFF48DBFB
        ),
        UrduLetter(
            "ق", "قاف", "Qaaf", "قلم", "🖋️",
            listOf(
                UrduObject("قلم", "Qalam", "🖋️", "Qaaf say Qalam! Ilm likhnay wala qalam!"),
                UrduObject("قرآن", "Quran", "📖", "Qaaf say Quran! Muqaddas azeem kitaab!"),
                UrduObject("قلعہ", "Qila", "🏰", "Qaaf say Qila! Tareekhi shandar qila!")
            ),
            0xFF9B59B6
        ),
        UrduLetter(
            "ک", "کاف", "Kaaf", "کتاب", "📖",
            listOf(
                UrduObject("کتاب", "Kitaab", "📖", "Kaaf say Kitaab! Kahaniyon aur sabaq ki kitaab!"),
                UrduObject("کتا", "Kutta", "🐶", "Kaaf say Kutta! Wafadar kutta!"),
                UrduObject("کیلا", "Kela", "🍌", "Kaaf say Kela! Meetha zaiqedaar kela!")
            ),
            0xFFFF9F43
        ),
        UrduLetter(
            "گ", "گاف", "Gaaf", "گائے", "🐮",
            listOf(
                UrduObject("گائے", "Gaaye", "🐮", "Gaaf say Gaaye! Doodh dainay wali gaaye!"),
                UrduObject("گلاب", "Gulaab", "🌹", "Gaaf say Gulaab! Khushboodar surkh phool!"),
                UrduObject("گیند", "Gend", "⚽", "Gaaf say Gend! Khelne wali gol gend!")
            ),
            0xFF10AC84
        ),
        UrduLetter(
            "ل", "لام", "Laam", "لیمو", "🍋",
            listOf(
                UrduObject("لیمو", "Lemo", "🍋", "Laam say Lemo! Khatta rasila lemo!"),
                UrduObject("لڑکی", "Larki", "👧", "Laam say Larki! Pyari hansi wali larki!"),
                UrduObject("لٹو", "Lattu", "🪀", "Laam say Lattu! Gol ghoomnay wala lattu!")
            ),
            0xFFFFD32A
        ),
        UrduLetter(
            "م", "میم", "Meem", "مچھلی", "🐟",
            listOf(
                UrduObject("مچھلی", "Machli", "🐟", "Meem say Machli! Jal ki rani machli!"),
                UrduObject("مور", "Mor", "🦚", "Meem say Mor! Par phaila kar naachnay wala mor!"),
                UrduObject("مرغی", "Murghi", "🐔", "Meem say Murghi! Subah anday dainay wali murghi!")
            ),
            0xFF0ABDE3
        ),
        UrduLetter(
            "ن", "نون", "Noon", "نلکا", "🚰",
            listOf(
                UrduObject("نلکا", "Nalka", "🚰", "Noon say Nalka! Meetha thanda paani ka nalka!"),
                UrduObject("ناشتہ", "Naashta", "🍳", "Noon say Naashta! Subah ka taqat bakhsh nashta!"),
                UrduObject("نارنگی", "Narangi", "🍊", "Noon say Narangi! Ras bhara phal!")
            ),
            0xFF5F27CD
        ),
        UrduLetter(
            "و", "واؤ", "Wao", "ورق", "📄",
            listOf(
                UrduObject("ورق", "Warq", "📄", "Wao say Warq! Kitaab ka safaid safah!"),
                UrduObject("وقت", "Waqt", "⏰", "Wao say Waqt! Qeemti waqt ki pabandi!")
            ),
            0xFF54A0FF
        ),
        UrduLetter(
            "ہ", "چھوٹی ہے", "Chhoti Hay", "ہاتھی", "🐘",
            listOf(
                UrduObject("ہاتھی", "Haathi", "🐘", "Hay say Haathi! Lambi soond wala pyara haathi!"),
                UrduObject("ہاتھ", "Haath", "✋", "Hay say Haath! Madad karne wale haath!"),
                UrduObject("ہوا", "Hawa", "💨", "Hay say Hawa! Thandi taaza hawa!")
            ),
            0xFFFF6B6B
        ),
        UrduLetter(
            "ء", "ہمزہ", "Hamza", "چائے", "☕",
            listOf(
                UrduObject("چائے", "Chai", "☕", "Hamza aati hai Chai mein! Garam garam chai!"),
                UrduObject("گائے", "Gaaye", "🐮", "Hamza aati hai Gaaye mein!")
            ),
            0xFFFF9F1A
        ),
        UrduLetter(
            "ی", "چھوٹی یے", "Chhoti Yay", "یکہ", "🐎",
            listOf(
                UrduObject("یکہ", "Yakka", "🐎", "Yay say Yakka! Ghoda gari ki sawaari!"),
                UrduObject("یاٹ", "Yacht", "⛵", "Yay say Yacht! Samandar mein tehrne wali kashti!")
            ),
            0xFF1DD1A1
        ),
        UrduLetter(
            "ے", "بڑی یے", "Bari Yay", "ستارے", "⭐",
            listOf(
                UrduObject("ستارے", "Sitaaray", "⭐", "Bari Yay aati hai Sitaaray mein! Aasman ke chamaktay taaray!"),
                UrduObject("لڑکے", "Larkay", "👦", "Bari Yay aati hai Larkay mein!")
            ),
            0xFF2ED573
        )
    )
}
