package com.smartkids.funlearn.data

data class KidObject(
    val name: String,
    val emoji: String,
    val soundPhrase: String,
    val spelling: String = name.uppercase().filter { it.isLetter() }.map { it.toString() }.joinToString(" - "),
    val urduWord: String = "",
    val romanWord: String = ""
)

data class AlphabetLetter(
    val letter: String,
    val lowerLetter: String,
    val word: String,
    val emoji: String,
    val items: List<KidObject>,
    val colorHex: Long
)

object AlphabetData {
    val letters = listOf(
        AlphabetLetter(
            "A", "a", "Apple", "🍎",
            listOf(
                KidObject("Apple", "🍎", "A for Apple! Red and sweet apple!"),
                KidObject("Ant", "🐜", "A for Ant! Tiny working ant!"),
                KidObject("Airplane", "✈️", "A for Airplane! Flying high in the sky!"),
                KidObject("Alligator", "🐊", "A for Alligator! Big green alligator!")
            ),
            0xFFFF6B6B
        ),
        AlphabetLetter(
            "B", "b", "Ball", "⚽",
            listOf(
                KidObject("Ball", "⚽", "B for Ball! Let's bounce the ball!"),
                KidObject("Butterfly", "🦋", "B for Butterfly! Colorful butterfly!"),
                KidObject("Banana", "🍌", "B for Banana! Yummy yellow banana!"),
                KidObject("Bear", "🐻", "B for Bear! Cuddly brown bear!")
            ),
            0xFF48DBFB
        ),
        AlphabetLetter(
            "C", "c", "Cat", "🐱",
            listOf(
                KidObject("Cat", "🐱", "C for Cat! Meow meow cute cat!"),
                KidObject("Car", "🚗", "C for Car! Vroom vroom speedy car!"),
                KidObject("Cake", "🎂", "C for Cake! Delicious birthday cake!"),
                KidObject("Cow", "🐮", "C for Cow! Moo moo friendly cow!")
            ),
            0xFFFECA57
        ),
        AlphabetLetter(
            "D", "d", "Dog", "🐶",
            listOf(
                KidObject("Dog", "🐶", "D for Dog! Woof woof playful doggy!"),
                KidObject("Duck", "🦆", "D for Duck! Quack quack swimming duck!"),
                KidObject("Drum", "🥁", "D for Drum! Beat the loud drum!"),
                KidObject("Dolphin", "🐬", "D for Dolphin! Friendly jumping dolphin!")
            ),
            0xFF1DD1A1
        ),
        AlphabetLetter(
            "E", "e", "Elephant", "🐘",
            listOf(
                KidObject("Elephant", "🐘", "E for Elephant! Big giant elephant!"),
                KidObject("Egg", "🥚", "E for Egg! White healthy egg!"),
                KidObject("Eagle", "🦅", "E for Eagle! King of the birds!"),
                KidObject("Earth", "🌍", "E for Earth! Our beautiful planet!")
            ),
            0xFFFF9FF3
        ),
        AlphabetLetter(
            "F", "f", "Fish", "🐟",
            listOf(
                KidObject("Fish", "🐟", "F for Fish! Splish splash swimming fish!"),
                KidObject("Frog", "🐸", "F for Frog! Hop hop green frog!"),
                KidObject("Flower", "🌸", "F for Flower! Pretty blooming flower!"),
                KidObject("Fox", "🦊", "F for Fox! Clever orange fox!")
            ),
            0xFF54A0FF
        ),
        AlphabetLetter(
            "G", "g", "Giraffe", "🦒",
            listOf(
                KidObject("Giraffe", "🦒", "G for Giraffe! Tall neck giraffe!"),
                KidObject("Grapes", "🍇", "G for Grapes! Juicy sweet grapes!"),
                KidObject("Guitar", "🎸", "G for Guitar! Strum the happy guitar!"),
                KidObject("Goat", "🐐", "G for Goat! Baa baa energetic goat!")
            ),
            0xFFFF9F43
        ),
        AlphabetLetter(
            "H", "h", "Horse", "🐴",
            listOf(
                KidObject("Horse", "🐴", "H for Horse! Neigh neigh fast horse!"),
                KidObject("House", "🏠", "H for House! Cozy sweet home!"),
                KidObject("Hat", "🎩", "H for Hat! Cool magic hat!"),
                KidObject("Heart", "❤️", "H for Heart! Love and kindness!")
            ),
            0xFFEE5253
        ),
        AlphabetLetter(
            "I", "i", "Ice cream", "🍦",
            listOf(
                KidObject("Ice Cream", "🍦", "I for Ice cream! Yummy cold treat!"),
                KidObject("Iguana", "🦎", "I for Iguana! Sunny green reptile!"),
                KidObject("Igloo", "🧊", "I for Igloo! Snowy icy home!"),
                KidObject("Island", "🏝️", "I for Island! Tropical paradise!")
            ),
            0xFF00D2D3
        ),
        AlphabetLetter(
            "J", "j", "Juice", "🧃",
            listOf(
                KidObject("Juice", "🧃", "J for Juice! Refreshing orange juice!"),
                KidObject("Jellyfish", "🪼", "J for Jellyfish! Glowing in the ocean!"),
                KidObject("Jam", "🍯", "J for Jam! Sweet fruit jam!"),
                KidObject("Jeep", "🚙", "J for Jeep! Off road adventure vehicle!")
            ),
            0xFF5F27CD
        ),
        AlphabetLetter(
            "K", "k", "Kite", "🪁",
            listOf(
                KidObject("Kite", "🪁", "K for Kite! Flying high with the wind!"),
                KidObject("Kangaroo", "🦘", "K for Kangaroo! Boing boing hopping mom!"),
                KidObject("King", "👑", "K for King! Golden shining crown!"),
                KidObject("Kiwi", "🥝", "K for Kiwi! Green tangy fruit!")
            ),
            0xFF10AC84
        ),
        AlphabetLetter(
            "L", "l", "Lion", "🦁",
            listOf(
                KidObject("Lion", "🦁", "L for Lion! Roar! King of the jungle!"),
                KidObject("Lemon", "🍋", "L for Lemon! Sour zesty lemon!"),
                KidObject("Leaf", "🍃", "L for Leaf! Green falling leaf!"),
                KidObject("Lamp", "💡", "L for Lamp! Bright glowing light!")
            ),
            0xFFFF793F
        ),
        AlphabetLetter(
            "M", "m", "Monkey", "🐵",
            listOf(
                KidObject("Monkey", "🐵", "M for Monkey! Ooh ooh aah aah monkey!"),
                KidObject("Mango", "🥭", "M for Mango! King of delicious fruits!"),
                KidObject("Moon", "🌙", "M for Moon! Shining bright at night!"),
                KidObject("Mouse", "🐭", "M for Mouse! Squeak squeak little mouse!")
            ),
            0xFFFFB142
        ),
        AlphabetLetter(
            "N", "n", "Nest", "🪺",
            listOf(
                KidObject("Nest", "🪺", "N for Nest! Safe cozy bird nest!"),
                KidObject("Nut", "🥜", "N for Nut! Crunchy healthy nut!"),
                KidObject("Needle", "🪡", "N for Needle! Sewing bright threads!"),
                KidObject("Note", "🎵", "N for Music Note! Sing a joyful tune!")
            ),
            0xFF2E86DE
        ),
        AlphabetLetter(
            "O", "o", "Owl", "🦉",
            listOf(
                KidObject("Owl", "🦉", "O for Owl! Hoot hoot wise night bird!"),
                KidObject("Orange", "🍊", "O for Orange! Fresh juicy fruit!"),
                KidObject("Octopus", "🐙", "O for Octopus! Eight playful tentacles!"),
                KidObject("Onion", "🧅", "O for Onion! Layered cooking vegetable!")
            ),
            0xFFFF9F1A
        ),
        AlphabetLetter(
            "P", "p", "Panda", "🐼",
            listOf(
                KidObject("Panda", "🐼", "P for Panda! Cute black and white panda!"),
                KidObject("Parrot", "🦜", "P for Parrot! Colorful talking bird!"),
                KidObject("Pizza", "🍕", "P for Pizza! Cheesy delicious slice!"),
                KidObject("Penguin", "🐧", "P for Penguin! Waddle waddle polar bird!")
            ),
            0xFF0ABDE3
        ),
        AlphabetLetter(
            "Q", "q", "Queen", "👑",
            listOf(
                KidObject("Queen", "👑", "Q for Queen! Royal majestic queen!"),
                KidObject("Quill", "🪶", "Q for Quill! Feather writing pen!"),
                KidObject("Question", "❓", "Q for Question! Always ask and learn!"),
                KidObject("Quilt", "🧵", "Q for Quilt! Warm patchwork blanket!")
            ),
            0xFF9B59B6
        ),
        AlphabetLetter(
            "R", "r", "Rainbow", "🌈",
            listOf(
                KidObject("Rainbow", "🌈", "R for Rainbow! Seven beautiful colors!"),
                KidObject("Rabbit", "🐰", "R for Rabbit! Cute hopping bunny!"),
                KidObject("Rocket", "🚀", "R for Rocket! Zooming to outer space!"),
                KidObject("Rose", "🌹", "R for Rose! Fragrant red flower!")
            ),
            0xFFFF5252
        ),
        AlphabetLetter(
            "S", "s", "Star", "⭐",
            listOf(
                KidObject("Star", "⭐", "S for Star! Twinkle twinkle little star!"),
                KidObject("Sun", "☀️", "S for Sun! Warm bright sunshine!"),
                KidObject("Strawberry", "🍓", "S for Strawberry! Sweet red berry!"),
                KidObject("Sheep", "🐑", "S for Sheep! Baa baa woolly sheep!")
            ),
            0xFFFFD32A
        ),
        AlphabetLetter(
            "T", "t", "Tiger", "🐯",
            listOf(
                KidObject("Tiger", "🐯", "T for Tiger! Strong striped wild cat!"),
                KidObject("Tree", "🌳", "T for Tree! Shady green tall tree!"),
                KidObject("Train", "🚂", "T for Train! Choo choo riding train!"),
                KidObject("Tomato", "🍅", "T for Tomato! Juicy salad vegetable!")
            ),
            0xFFFF5E57
        ),
        AlphabetLetter(
            "U", "u", "Umbrella", "☂️",
            listOf(
                KidObject("Umbrella", "☂️", "U for Umbrella! Keeping us dry in the rain!"),
                KidObject("Unicorn", "🦄", "U for Unicorn! Magical horned friend!"),
                KidObject("UFO", "🛸", "U for UFO! Mysterious flying spaceship!"),
                KidObject("Urchin", "🦔", "U for Urchin! Little prickly buddy!")
            ),
            0xFF3DC1D3
        ),
        AlphabetLetter(
            "V", "v", "Van", "🚐",
            listOf(
                KidObject("Van", "🚐", "V for Van! Road trip family car!"),
                KidObject("Violin", "🎻", "V for Violin! Playing sweet melodies!"),
                KidObject("Volcano", "🌋", "V for Volcano! Fiery lava mountain!"),
                KidObject("Vase", "🏺", "V for Vase! Holding fresh flowers!")
            ),
            0xFF5758BB
        ),
        AlphabetLetter(
            "W", "w", "Watermelon", "🍉",
            listOf(
                KidObject("Watermelon", "🍉", "W for Watermelon! Crunchy sweet summer slice!"),
                KidObject("Whale", "🐳", "W for Whale! Giant gentle sea creature!"),
                KidObject("Watch", "⌚", "W for Watch! Tick tock telling time!"),
                KidObject("Wolf", "🐺", "W for Wolf! Howling wild canine!")
            ),
            0xFF2ED573
        ),
        AlphabetLetter(
            "X", "x", "Xylophone", "🎼",
            listOf(
                KidObject("Xylophone", "🎼", "X for Xylophone! Ding dong musical keys!"),
                KidObject("X-ray", "🩻", "X for X-ray! Seeing inside our bones!"),
                KidObject("Xmas Tree", "🎄", "X for Xmas tree! Glowing holiday pine!"),
                KidObject("Fox", "🦊", "Fox ends with letter X!")
            ),
            0xFF1E90FF
        ),
        AlphabetLetter(
            "Y", "y", "Yo-yo", "🪀",
            listOf(
                KidObject("Yo-yo", "🪀", "Y for Yo-yo! Spinning up and down!"),
                KidObject("Yak", "🐂", "Y for Yak! Big shaggy mountain bull!"),
                KidObject("Yacht", "⛵", "Y for Yacht! Sailing on clear blue water!"),
                KidObject("Yellow", "💛", "Y for Yellow! Happy sunny color!")
            ),
            0xFFFFA502
        ),
        AlphabetLetter(
            "Z", "z", "Zebra", "🦓",
            listOf(
                KidObject("Zebra", "🦓", "Z for Zebra! Black and white stripes!"),
                KidObject("Zoo", "🦁", "Z for Zoo! Visiting all animal friends!"),
                KidObject("Zip", "🤐", "Z for Zip! Zipping jackets up!"),
                KidObject("Zero", "0️⃣", "Z for Zero! Starting number count!")
            ),
            0xFF70A1FF
        )
    )
}
