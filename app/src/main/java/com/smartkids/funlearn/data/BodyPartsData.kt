package com.smartkids.funlearn.data

enum class BodyAnimType {
    HEARTBEAT,
    WAVE,
    WALK_STEP,
    BLINK_LOOK,
    WIGGLE,
    BOUNCE_GLOW
}

data class BodyPartItem(
    val id: Int,
    val englishName: String,
    val urduName: String,
    val romanUrdu: String,
    val emoji: String,
    val funFact: String,
    val animType: BodyAnimType,
    val colorHex: Long
)

object BodyPartsData {
    val parts = listOf(
        BodyPartItem(1, "Head", "سر", "Sar", "🧑", "Our head holds our eyes, ears, and smart brain!", BodyAnimType.WIGGLE, 0xFFFF6B6B),
        BodyPartItem(2, "Hair", "بال", "Baal", "💇", "Hair keeps our head warm and looks neat!", BodyAnimType.BOUNCE_GLOW, 0xFF48DBFB),
        BodyPartItem(3, "Eyes", "آنکھیں", "Aankhein", "👀", "Two bright eyes help us see the colorful world!", BodyAnimType.BLINK_LOOK, 0xFF1DD1A1),
        BodyPartItem(4, "Ears", "کان", "Kaan", "👂", "Two ears help us listen to sweet voices and stories!", BodyAnimType.WIGGLE, 0xFFFECA57),
        BodyPartItem(5, "Nose", "ناک", "Naak", "👃", "Our nose helps us breathe and smell lovely flowers!", BodyAnimType.BOUNCE_GLOW, 0xFFFF9FF3),
        BodyPartItem(6, "Mouth", "منہ", "Munh", "👄", "Our mouth helps us speak kind words and smile!", BodyAnimType.BLINK_LOOK, 0xFF54A0FF),
        BodyPartItem(7, "Teeth", "دانت", "Daant", "🦷", "Healthy white teeth help us chew yummy food!", BodyAnimType.BOUNCE_GLOW, 0xFF00CEC9),
        BodyPartItem(8, "Tongue", "زبان", "Zubaan", "👅", "Our tongue helps us taste sweet and sour treats!", BodyAnimType.WIGGLE, 0xFFFF9F43),
        BodyPartItem(9, "Hands", "ہاتھ", "Haath", "👋", "Two hands help us wave, write, and help others!", BodyAnimType.WAVE, 0xFF6C5CE7),
        BodyPartItem(10, "Fingers", "انگلیاں", "Ungliyan", "🖐️", "Ten little fingers help us count, draw, and hold!", BodyAnimType.WAVE, 0xFF00B894),
        BodyPartItem(11, "Arms", "بازو", "Baazu", "💪", "Strong arms help us lift things and give big hugs!", BodyAnimType.BOUNCE_GLOW, 0xFFE17055),
        BodyPartItem(12, "Heart", "دل", "Dil", "❤️", "Our heart beats lub-dub all day and night!", BodyAnimType.HEARTBEAT, 0xFFD63031),
        BodyPartItem(13, "Brain", "دماغ", "Dimaagh", "🧠", "Our super brain helps us think, learn, and remember!", BodyAnimType.HEARTBEAT, 0xFFA29BFE),
        BodyPartItem(14, "Legs", "ٹانگیں", "Taangain", "🦵", "Two strong legs help us walk, run, and jump!", BodyAnimType.WALK_STEP, 0xFF0984E3),
        BodyPartItem(15, "Feet", "پاؤں", "Paon", "🦶", "Two feet help us stand tall and kick a ball!", BodyAnimType.WALK_STEP, 0xFF10AC84),
        BodyPartItem(16, "Bone", "ہڈی", "Haddi", "🦴", "Strong bones keep our whole body standing tall!", BodyAnimType.WIGGLE, 0xFFFF7675)
    )
}
