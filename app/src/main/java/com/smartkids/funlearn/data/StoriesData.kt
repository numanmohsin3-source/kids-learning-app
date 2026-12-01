package com.smartkids.funlearn.data

enum class StoryGrade(val labelEn: String, val labelUr: String, val badgeColor: Long) {
    PLAY_KG("Play - KG", "پلے تا کے جی", 0xFFFF6B6B),
    CLASS_1_2("Class 1 - 2", "کلاس ۱ تا ۲", 0xFF0984E3),
    CLASS_3_5("Class 3 - 5", "کلاس ۳ تا ۵", 0xFF009432)
}

data class KidStory(
    val id: Int,
    val grade: StoryGrade,
    val emoji: String,
    val colorHex: Long,
    val titleEn: String,
    val titleUr: String,
    val bodyEn: String,
    val bodyUr: String,
    val bodyRomanUr: String,
    val moralEn: String,
    val moralUr: String,
    val moralRomanUr: String
)

object StoriesData {
    val stories = listOf(
        // ==========================================
        // PLAYGROUP - KG (Tiny Tots Moral Stories)
        // ==========================================
        KidStory(
            id = 1,
            grade = StoryGrade.PLAY_KG,
            emoji = "🦁 🐭",
            colorHex = 0xFFFF7675,
            titleEn = "The Lion and the Mouse",
            titleUr = "شیر اور چوہے کی دوستی",
            bodyEn = "One sunny afternoon, a big lion was sleeping under a shady tree. A tiny little mouse accidentally ran over the lion's nose! The lion woke up and caught the mouse in his huge paw.\n\n'Please spare me, King Lion!' squeaked the tiny mouse. 'One day I will help you too!' The lion laughed kindly and let the little mouse go.\n\nA few days later, the lion was trapped in a hunter's strong net! He roared loudly for help. The tiny mouse heard him, ran quickly, and bit through the thick ropes with his sharp little teeth. Soon the lion was free, and they became best friends forever!",
            bodyUr = "ایک دن ایک بڑا شیر درخت کے نیچے سو رہا تھا۔ اچانک ایک ننھا سا چوہا کھیلتے ہوئے شیر کے اوپر چڑھ گیا۔ شیر جاگ گیا اور اس نے چوہے کو پکڑ لیا۔\n\nننھے چوہے نے منت کی: 'بادشاہ سلامت! مجھے معاف کر دیں، کسی دن میں بھی آپ کے کام آؤں گا۔' شیر کو رحم آ گیا اور اس نے چوہے کو چھوڑ دیا۔\n\nکچھ دن بعد شیر شکاری کے جال میں پھنس گیا اور زور زور سے دھاڑنے لگا۔ چوہے نے آواز سنی تو بھاگ کر آیا اور اپنے تیز دانتوں سے جال کاٹ کر شیر کو آزاد کر دیا۔ دونوں پکے دوست بن گئے!",
            bodyRomanUr = "Aik din aik bara sher darakht ke neeche so raha tha. Nanha chuha ghalti se sher par charh gaya. Sher ne chuhay ko pakar liya lekin reham kha kar chhor diya. Kuch din baad sher shikari ke jaal mein phans gaya. Chuhay ne apne tez daanton se jaal kaat kar sher ko azaad kar diya!",
            moralEn = "Kindness is never wasted. Even the smallest friend can be a big help!",
            moralUr = "نیکی کبھی ضائع نہیں جاتی؛ چھوٹا دوست بھی بڑے کام آ سکتا ہے۔",
            moralRomanUr = "Neki kabhi zaya nahi jaati; chhota dost bhi baray kaam aa sakta hai."
        ),
        KidStory(
            id = 2,
            grade = StoryGrade.PLAY_KG,
            emoji = "🐢 🐇",
            colorHex = 0xFF00CEC9,
            titleEn = "The Tortoise and the Hare",
            titleUr = "کچھوا اور خرگوش",
            bodyEn = "Once upon a time, a speedy white hare always bragged about how fast he could run. A gentle tortoise smiled and challenged him to a friendly race.\n\nWhen the race began, the hare zoomed far ahead like the wind. Feeling proud, he stopped under a cool tree and fell fast asleep! Meanwhile, the tortoise never stopped. Step by step, slow and steady, he kept walking forward.\n\nWhen the hare finally woke up, he saw the tortoise crossing the finish line! Everyone cheered loudly for the patient tortoise.",
            bodyUr = "ایک تیز رفتار خرگوش کو اپنی تیز دوڑنے پر بہت غرور تھا۔ ایک دن کچھوے نے اسے دوڑ کا چیلنج دیا۔\n\nدوڑ شروع ہوئی تو خرگوش ہوا کی طرح آگے نکل گیا۔ راستے میں غرور کرتے ہوئے وہ ایک درخت کے نیچے سو گیا۔ دوسری طرف کچھوا رکا نہیں، وہ آہستہ آہستہ لگاتار چلتا رہا۔\n\nجب خرگوش کی آنکھ کھلی تو کچھوا جیت کی لکیر پار کر چکا تھا۔ سب نے محنتی کچھوے کے لیے تالیاں بجائیں!",
            bodyRomanUr = "Aik tez khargosh ko apni raftaar par bohot gharoor tha. Usne kachhuay ke saath race lagayi. Khargosh aagay nikal kar darakht ke neeche so gaya, jabke kachhua aahista aahista chalta raha aur race jeet gaya!",
            moralEn = "Slow and steady wins the race! Never be proud or lazy.",
            moralUr = "مستقل مزاجی اور لگاتار محنت سے کامیابی ملتی ہے؛ غرور کا سر نیچا ہوتا ہے۔",
            moralRomanUr = "Mustaqil mizaji aur lagataar mehnat se kamyabi milti hai."
        ),
        KidStory(
            id = 3,
            grade = StoryGrade.PLAY_KG,
            emoji = "🐦 🏺",
            colorHex = 0xFF0984E3,
            titleEn = "The Thirsty Crow",
            titleUr = "پیاسا کوا",
            bodyEn = "On a hot summer day, a little black crow felt very thirsty. He flew over gardens and fields looking for water. At last, he spotted a clay pitcher with a little water at the very bottom! His beak could not reach it.\n\nDid the crow give up? No! He spotted small pebbles lying nearby. He picked them up one by one in his beak and dropped them into the pitcher. Splash, splash, splash!\n\nSlowly, the water rose right up to the top! The clever crow drank happily and flew away singing.",
            bodyUr = "گرمیوں کی ایک دوپہر کو ایک کوا بہت پیاسا تھا۔ وہ پانی کی تلاش میں اڑتا رہا۔ آخرکار اسے ایک مٹکا نظر آیا، مگر اس میں پانی بہت نیچے تھا اور اس کی چونچ پانی تک نہیں پہنچ رہی تھی۔\n\nکوے نے ہمت نہیں ہاری اور سوچا! اس نے پاس پڑے چھوٹے چھوٹے کنکر اٹھائے اور ایک ایک کر کے مٹکے میں ڈالے۔\n\nآہستہ آہستہ پانی اوپر آ گیا۔ عقلمند کوے نے خوب سیر ہو کر پانی پیا اور خوشی سے اڑ گیا!",
            bodyRomanUr = "Garmi ke din aik pyasa kauwa paani dhoondh raha tha. Matkay mein paani bohot neeche tha. Kauway ne apni aqal istemal ki aur chhotay kankar matkay mein daalay. Paani upar aa gaya aur kauway ne paani pee liya!",
            moralEn = "Where there is a will, there is a way! Use your brain to solve problems.",
            moralUr = "جہاں چاہ وہاں راہ؛ عقل اور ہمت سے ہر مشکل حل ہو جاتی ہے۔",
            moralRomanUr = "Jahan chaah wahan raah; aqal aur himmat se har mushkil hal ho jati hai."
        ),
        KidStory(
            id = 4,
            grade = StoryGrade.PLAY_KG,
            emoji = "🐜 🕊️",
            colorHex = 0xFF1DD1A1,
            titleEn = "The Ant and the Dove",
            titleUr = "چیونٹی اور فاختہ",
            bodyEn = "A tiny ant went to a river to drink water, slipped, and fell into the rushing stream! A kind white dove sitting on a branch saw the ant in trouble. She quickly plucked a green leaf and dropped it into the water.\n\nThe ant climbed safely onto the floating leaf and reached the dry bank. 'Thank you, dear Dove!' she said.\n\nSoon after, a hunter aimed his net at the dove. The tiny ant ran fast and bit the hunter's heel! 'Ouch!' shouted the hunter, and the dove flew safely into the sky.",
            bodyUr = "ایک ننھی چیونٹی ندی کنارے پانی پینے گئی اور پھسل کر پانی میں گر گئی۔ درخت پر بیٹھی ایک مہربان فاختہ نے فوراً ایک سبز پتہ توڑ کر پانی میں گرا دیا۔\n\nچیونٹی پتے پر چڑھ کر کنارے آ گئی اور فاختہ کا شکریہ ادا کیا۔\n\nکچھ دن بعد ایک شکاری نے فاختہ پر نشانہ باندھا۔ چیونٹی نے فوراً جا کر شکاری کے پاؤں میں کاٹا۔ شکاری چونک گیا اور فاختہ محفوظ ہو کر آسمان میں اڑ گئی!",
            bodyRomanUr = "Aik nanhi cheonti paani mein gir gayi to meharban fakhta ne patta daal kar uski jaan bachayi. Baad mein jab shikari ne fakhta ko pakarna chaha to cheonti ne shikari ko kaat liya aur fakhta ur kar bach gayi!",
            moralEn = "Do good to others, and goodness will always come back to you!",
            moralUr = "بھلائی کا بدلہ ہمیشہ بھلائی ہوتا ہے؛ دوسروں کی مدد کریں۔",
            moralRomanUr = "Bhalayi ka badla hamesha bhalayi hota hai."
        ),

        // ==========================================
        // CLASS 1 - 2 (Good Habits, Honesty & Gratitude)
        // ==========================================
        KidStory(
            id = 5,
            grade = StoryGrade.CLASS_1_2,
            emoji = "🪓 ✨",
            colorHex = 0xFFFDCB6E,
            titleEn = "The Honest Woodcutter",
            titleUr = "ایماندار لکڑہارا",
            bodyEn = "A poor woodcutter worked hard every day cutting dry wood near a river. One day, his iron axe slipped from his hand and fell deep into the river! He sat sadly because he had no money for a new axe.\n\nA kind angel appeared and first brought out a shining GOLDEN axe. 'Is this yours?' 'No, that is not mine,' said the honest man. Next came a SILVER axe. 'No, mine was simple iron!' Finally, the angel brought his old iron axe. 'Yes! That is mine! Thank you!' he smiled.\n\nHappy with his truthfulness, the angel gifted him all three axes!",
            bodyUr = "ایک غریب لکڑہارا دریا کے کنارے لکڑیاں کاٹ کر محنت کی کمائی کرتا تھا۔ ایک دن اچانک اس کی لوہے کی کلہاڑی دریا میں گر گئی۔ وہ بہت اداس ہو کر بیٹھ گیا۔\n\nاللہ کے حکم سے ایک فرشتہ آیا اور اس نے سونے کی کلہاڑی نکال کر پوچھا: 'کیا یہ تمہاری ہے؟' لکڑہارے نے سچ بولا: 'نہیں، میری لوہے کی تھی۔' پھر چاندی کی کلہاڑی دکھائی، اس نے پھر انکار کیا۔ آخرکار لوہے کی اپنی کلہاڑی دیکھ کر وہ خوشی سے بولا: 'جی ہاں، یہ میری ہے!'\n\nاس کی ایمانداری اور سچائی سے خوش ہو کر فرشتے نے تینوں کلہاڑیاں اسے انعام میں دے دیں!",
            bodyRomanUr = "Aik ghareeb lakarharay ki lohay ki kulhari darya mein gir gayi. Farishtay ne pehlay sonay aur phir chandi ki kulhari dikhayi, magar usne sach bola aur sirf apni lohay ki kulhari li. Imandari se khush ho kar farishtay ne teeno kulhariyan inaam mein de dein!",
            moralEn = "Honesty is the best policy! Always speak the truth, even when nobody is watching.",
            moralUr = "ایمانداری سب سے بہترین راستہ ہے؛ ہمیشہ سچ بولیں، اللہ سچے لوگوں کو پسند فرماتا ہے۔",
            moralRomanUr = "Imandari sab se behtareen policy hai; hamesha sach bolein."
        ),
        KidStory(
            id = 6,
            grade = StoryGrade.CLASS_1_2,
            emoji = "🐑 🐺",
            colorHex = 0xFF6C5CE7,
            titleEn = "The Boy Who Cried Wolf",
            titleUr = "جھوٹا چرواہا",
            bodyEn = "A shepherd boy took his sheep to graze near a green hillside. Just to play a silly prank, he shouted loudly: 'Wolf! Wolf! Help!' All the kind villagers ran up the hill to save him, only to find him laughing at them!\n\nHe played this same false trick a second time. The villagers grew upset at his lies.\n\nA few days later, a REAL hungry wolf appeared! The boy cried loudly: 'Wolf! Please help!' Nobody came, because they thought he was lying again. He learned a big lesson that day.",
            bodyUr = "ایک چرواہا لڑکا پہاڑی کے پاس بھیڑیں چراتا تھا۔ ایک دن اس نے مذاق میں جھوٹ موٹ شور مچایا: 'بھیڑیا آیا! بچاؤ!' گاؤں والے مدد کو دوڑے مگر وہاں کوئی بھیڑیا نہیں تھا۔ لڑکا ہنسنے لگا۔\n\nاس نے دوسری بار بھی یہی جھوٹ بولا۔ گاؤں والے اس کی جھوٹی عادت سے تنگ آ گئے۔\n\nکچھ دن بعد سچ مچ ایک بھیڑیا آ گیا! لڑکا چلاتا رہا مگر کسی نے یقین نہ کیا اور کوئی مدد کو نہ آیا۔ اس دن اسے سمجھ آ گئی کہ جھوٹ بولنے کا انجام کتنا برا ہوتا ہے۔",
            bodyRomanUr = "Aik charwaha larka jhoot bol kar kehta ke bheriya aaya. Gaon walay do baar madad ko aaye magar wo hansta raha. Jab sach much bheriya aaya to kisi ne uske jhoot par yaqeen na kiya!",
            moralEn = "Never tell a lie, even as a joke! Nobody trusts a liar even when he tells the truth.",
            moralUr = "جھوٹ کبھی نہ بولیں، مذاق میں بھی نہیں؛ جھوٹے شخص کے سچ پر بھی کوئی یقین نہیں کرتا۔",
            moralRomanUr = "Jhoot kabhi na bolein; jhootay ke sach par bhi koi yaqeen nahi karta."
        ),
        KidStory(
            id = 7,
            grade = StoryGrade.CLASS_1_2,
            emoji = "🪿 🥚",
            colorHex = 0xFFFF9F43,
            titleEn = "The Goose That Laid Golden Eggs",
            titleUr = "سونے کا انڈا اور لالچ کی سزا",
            bodyEn = "A farmer had a wonderful goose that laid ONE shining golden egg every single morning! The farmer sold the golden eggs and soon became comfortable and happy.\n\nWait—instead of thanking Allah, greed grew in his heart. He thought, 'Why should I wait for just one egg a day? If I cut the goose open, I will get ALL the gold at once!' \n\nFoolishly, he cut the goose, only to find it was just an ordinary goose inside. He lost both his goose and his daily golden egg forever!",
            bodyUr = "ایک کسان کے پاس ایک انوکھی بطخ تھی جو روزانہ صبح سونے کا ایک انڈا دیتی تھی۔ کسان انڈے بیچ کر خوب خوشحال ہو گیا۔\n\nمگر شکر ادا کرنے کے بجائے اس کے دل میں لالچ آ گیا۔ اس نے سوچا: 'میں روز ایک انڈے کا انتظار کیوں کروں؟ اگر میں اس کا پیٹ کاٹ دوں تو سارا سونا ایک ساتھ مل جائے گا!'\n\nاس نے لالچ میں بطخ کو ذبح کر دیا، مگر اندر سے کچھ نہ نکلا۔ یوں لالچ کی وجہ سے وہ روز ملنے والے سونے کے انڈے سے بھی محروم ہو گیا!",
            bodyRomanUr = "Aik kisan ki batakh roz sonay ka aik anda deti thi. Lalach mein aa kar usne batakh ko maar diya ke saara sona aik saath mil jaye, magar uske haath kuch na aaya aur roz ka anda bhi band ho gaya!",
            moralEn = "Greed is a curse! Be patient and thankful for Allah's blessings every day.",
            moralUr = "لالچ بری بلا ہے؛ صبر اور شکر ادا کرنے میں ہمیشہ برکت ہوتی ہے۔",
            moralRomanUr = "Lalach buri bala hai; sabr aur shukr mein barkat hoti hai."
        ),
        KidStory(
            id = 8,
            grade = StoryGrade.CLASS_1_2,
            emoji = "🦊 🍇",
            colorHex = 0xFF9B59B6,
            titleEn = "The Fox and the Grapes",
            titleUr = "لومڑی اور کھٹے انگور",
            bodyEn = "A hungry fox walked into a sunny vineyard and saw bunches of juicy purple grapes hanging high on a vine. 'Yum! Those look delicious!' he licked his lips.\n\nHe jumped high once, twice, three times — but the grapes were too high to reach! Tired out, he gave up without trying a smarter way and walked off grumbling, 'Hmph! Those grapes are probably sour anyway!'\n\nSmart kids know that instead of blaming or making excuses, we should keep learning and trying better ways!",
            bodyUr = "ایک بھوکی لومڑی باغ میں گئی تو اس نے اوپر بیل پر رسیلے انگور لٹکتے دیکھے۔ اس کے منہ میں پانی آ گیا۔\n\nاس نے ایک، دو، تین بار اونچی چھلانگ لگائی مگر انگوروں تک نہ پہنچ سکی۔ محنت کرنے یا کوئی بہتر طریقہ سوچنے کے بجائے وہ تھک کر چل دی اور منہ بنا کر بولی: 'یہ انگور تو کھٹے ہوں گے!'\n\nاچھے بچے بہانے نہیں بناتے بلکہ ہمت اور محنت سے اپنی منزل پاتے ہیں۔",
            bodyRomanUr = "Aik bhooki lomri oonchay angooron tak na pohanch saki to mehnat karne ke bajaye kehne lagi ke angoor khattay hain! Achay bachay bahanay nahi banate balkay mazeed mehnat karte hain.",
            moralEn = "Never give up or make excuses when something feels hard — keep trying!",
            moralUr = "ناکامی پر بہانے بنانے کے بجائے مزید محنت اور نئے طریقے سے کوشش کرنی چاہیے۔",
            moralRomanUr = "Nakami par bahanay bananay ke bajaye mazeed mehnat karni chahiye."
        ),
        KidStory(
            id = 9,
            grade = StoryGrade.CLASS_1_2,
            emoji = "🌳 🧹",
            colorHex = 0xFF10AC84,
            titleEn = "Clean Earth, Happy Kids!",
            titleUr = "صفائی نصف ایمان ہے اور پیارے درخت",
            bodyEn = "Little Sara noticed candy wrappers thrown on her school playground, while a small green plant looked thirsty near the fence. Sara grabbed a trash bag and called her classmates: 'Come on friends, let's make our school sparkle!'\n\nTogether they threw all wrappers into the dustbin, watered the thirsty trees, and planted five bright sunflowers! Soon colorful butterflies danced around the clean garden.\n\nRemember our Prophet Muhammad's (SAW) golden teaching: Cleanliness is half of faith (Iman)!",
            bodyUr = "ننھی سارہ نے دیکھا کہ اسکول کے میدان میں کچھ کچرا بکھرا ہوا ہے اور ایک ننھا پودا مرجھا رہا ہے۔ اس نے اپنے دوستوں کو بلایا اور سب نے مل کر سارے کاغذ ڈسٹ بن میں ڈالے اور پودوں کو پانی دیا۔\n\nانہوں نے مل کر نئے پھول اور درخت بھی لگائے۔ تھوڑی ہی دیر میں پورا باغ صاف ستھرا اور خوبصورت ہو گیا اور وہاں رنگ برنگی تتلیاں اڑنے لگیں۔\n\nہمارے پیارے نبی ﷺ کا فرمان ہے کہ 'صفائی نصف ایمان ہے'۔",
            bodyRomanUr = "Sara aur uske doston ne mil kar school ka kachra dustbin mein daala aur pyasay podon ko paani diya. Dekhte hi dekhte poora bagh chamak utha! Safai nisf Iman hai.",
            moralEn = "Cleanliness is half of faith! Always use the dustbin and plant more trees.",
            moralUr = "صفائی نصف ایمان ہے؛ کچرا ہمیشہ کوڑے دان میں ڈالیں اور پودے لگائیں۔",
            moralRomanUr = "Safai nisf Iman hai; kachra hamesha dustbin mein daalein aur poday lagayein."
        ),

        // ==========================================
        // CLASS 3 - 5 (Wisdom, Character, Islam, Pakistan & Tech)
        // ==========================================
        KidStory(
            id = 10,
            grade = StoryGrade.CLASS_3_5,
            emoji = "🪵 🤝",
            colorHex = 0xFFE17055,
            titleEn = "Union is Strength (The Farmer's Sons)",
            titleUr = "اتفاق میں برکت ہے",
            bodyEn = "An old wise farmer had four sons who always argued and fought with each other. One day, the father brought a bundle of four sticks tied tightly together. He handed the bundle to each son: 'Try to break this bundle!'\n\nEach strong son tried with all his might, but nobody could break the tied bundle! Then the father untied the bundle and gave one single stick to each son. Snap! Snap! Every single stick broke easily.\n\nThe father smiled: 'My sons, if you stay united like the bundle, nobody in the world can harm you. If you fight and split apart, you become weak!'",
            bodyUr = "ایک عقلمند کسان کے چار بیٹے تھے جو آپس میں ہر وقت لڑتے رہتے تھے۔ ایک دن کسان نے لکڑیوں کا ایک مضبوط گٹھا منگوایا اور چاروں بیٹوں کو باری باری توڑنے کا کہا۔\n\nسب نے پورا زور لگایا مگر گٹھا کوئی نہ توڑ سکا۔ پھر باپ نے گٹھا کھولا اور ایک ایک لکڑی سب کو دی۔ سب نے فوراً اپنی لکڑی آسانی سے توڑ دی!\n\nباپ نے سمجھایا: 'پیارے بیٹو! اگر تم سب آپس میں مل جل کر رہو گے تو کوئی تمہیں نقصان نہیں پہنچا سکے گا، اور اگر لڑو گے تو کمزور ہو جاؤ گے۔'",
            bodyRomanUr = "Aik aqalmand baap ke charon betay larai karte thay. Baap ne bandha hua lakriyon ka gatha diya jo koi na tor saka, magar alag karne par har lakri toot gayi. Baap ne sikhaya ke ittifaq mein barakat aur taqat hai!",
            moralEn = "United we stand, divided we fall! Peace, love, and teamwork make us strong.",
            moralUr = "اتفاق میں بہت بڑی طاقت اور برکت ہے؛ مل جل کر رہنے سے کوئی شکست نہیں دے سکتا۔",
            moralRomanUr = "Ittifaq mein barkat hai; mil jul kar rehne se taqat barhti hai."
        ),
        KidStory(
            id = 11,
            grade = StoryGrade.CLASS_3_5,
            emoji = "🤲 ❤️",
            colorHex = 0xFF009432,
            titleEn = "Respect for Parents & Sharing",
            titleUr = "والدین کا احترام اور سخی بچہ",
            bodyEn = "Hamza was a bright Class 4 student who always listened politely to his parents. Every morning he kissed his mother's hands and helped carry groceries for his father.\n\nAt school, Hamza saw a classmate who had forgotten his lunchbox and looked hungry. Even though Hamza loved his biryani lunch, he happily divided it into two equal halves and shared it with his friend!\n\nHis teacher praised him in assembly: 'Allah blesses children who respect their parents and share their blessings with others.'",
            bodyUr = "حمزہ چوتھی جماعت کا ایک ہونہار طالب علم تھا۔ وہ ہمیشہ اپنے امی ابو کی بات ادب سے سنتا، ان کے کاموں میں ہاتھ بٹاتا اور روز ان کا شکریہ ادا کرتا۔\n\nایک دن اسکول میں اس کا دوست اپنا لنچ باکس گھر بھول آیا۔ حمزہ نے اپنا پسندیدہ کھانا آدھا کر کے خوشی سے اپنے دوست کو کھلایا۔\n\nاستاد نے سب کے سامنے حمزہ کی تعریف کی کہ اللہ ان بچوں سے بہت خوش ہوتا ہے جو والدین کی خدمت اور دوستوں سے سخاوت کرتے ہیں۔",
            bodyRomanUr = "Hamza apne waalidain ka adab karta aur unki madad karta tha. School mein jab uska dost lunch bhool aaya to Hamza ne apna khana uske saath share kiya. Allah sakhawat aur waalidain ki khidmat se khush hota hai.",
            moralEn = "Respecting parents brings Allah's mercy, and sharing multiplies happiness!",
            moralUr = "ماں باپ کی عزت و خدمت جنت کا راستہ ہے اور بانٹ کر کھانے سے محبت بڑھتی ہے۔",
            moralRomanUr = "Waalidain ki izzat aur bhalayi karne se Allah ki rehmat milti hai."
        ),
        KidStory(
            id = 12,
            grade = StoryGrade.CLASS_3_5,
            emoji = "🇵🇰 ⭐",
            colorHex = 0xFF006266,
            titleEn = "Quaid-e-Azam's Truthfulness & Punctuality",
            titleUr = "قائداعظمؒ کی سچائی اور وقت کی پابندی",
            bodyEn = "When Muhammad Ali Jinnah was a young schoolboy, he loved studying late into the night while other children wasted time. Once, a teacher noticed he never cheated on any test and always arrived at school strictly on time.\n\nEven when he became the great leader Quaid-e-Azam, he stayed famous across the world for three golden words: 'Unity, Faith, and Discipline.'\n\nThrough hard work, honesty, and firm determination, he gifted us our beloved homeland, Pakistan! Boys and girls can become heroes too by studying well and staying truthful.",
            bodyUr = "جب قائداعظم محمد علی جناحؒ کم عمر طالب علم تھے، تو وہ رات گئے تک محنت سے پڑھتے اور وقت کی سختی سے پابندی کرتے۔ وہ کبھی نقل نہ کرتے اور ہمیشہ سچ بولتے۔\n\nاسی سچائی، ایمان، اتحاد اور تنظیم (Unity, Faith, Discipline) کے اصولوں پر چل کر انہوں نے ہمیں ہمارا پیارا وطن پاکستان لے کر دیا۔\n\nاگر ہم بھی دل لگا کر پڑھیں اور وقت کی قدر کریں تو اپنے وطن کا نام روشن کر سکتے ہیں!",
            bodyRomanUr = "Quaid-e-Azam bachpan se hi waqt ke paband, mehnati aur sachay thay. Unke teen sunehri usool Thay: Unity, Faith, aur Discipline. Mehnat aur sachayi se hum Pakistan ka naam roshan kar sakte hain!",
            moralEn = "Unity, Faith, and Discipline! Time management and honesty build great nations.",
            moralUr = "ایمان، اتحاد اور تنظیم کے ساتھ محنت کر کے ہم عظیم انسان اور اچھے پاکستانی بن سکتے ہیں۔",
            moralRomanUr = "Iman, Ittihad aur Tanzeem se hum azeem kamyabi hasil kar sakte hain."
        ),
        KidStory(
            id = 13,
            grade = StoryGrade.CLASS_3_5,
            emoji = "💡 🔬",
            colorHex = 0xFF2E86DE,
            titleEn = "Never Give Up! (The Young Scientist)",
            titleUr = "ننھا سائنسدان اور ہمت نہ ہارنا",
            bodyEn = "Young Bilal wanted to build a small working windmill model for his Class 5 science exhibition. The first time he connected the tiny motor and fan blades, nothing spun. The second time, the cardboard stand fell over!\n\nBilal did not cry or quit. Remembering how great inventors failed hundreds of times before inventing the light bulb and airplane, Bilal checked the battery wires carefully and fixed the balance.\n\nClick! Whoosh! The windmill spun rapidly and lit up a tiny bright LED bulb! Everyone clapped for Bilal's curiosity and patience.",
            bodyUr = "پانچویں کلاس کے بلال نے سائنس نمائش کے لیے ایک چھوٹی ہوائی چکی (Windmill) بنانے کا سوچا۔ پہلی بار پنکھا چلا ہی نہیں اور دوسری بار اس کا ماڈل گر گیا!\n\nبلال نے ہار نہیں مانی۔ اس نے سوچا کہ بڑے سائنسدان بھی سینکڑوں تجربات کے بعد کامیاب ہوئے تھے۔ اس نے بیٹری کی تاریں دوبارہ چیک کیں اور ماڈل مضبوط کیا۔\n\nدیکھتے ہی دیکھتے پنکھا تیز گھومنے لگا اور چھوٹا سا بلب روشن ہو گیا! سب نے بلال کی محنت پر خوب داد دی۔",
            bodyRomanUr = "Class 5 ke Bilal ka science model do baar fail hua, magar usne himmat na haari. Usne battery wires dobara check keen aur uski windmill chal pari aur LED bulb roshan ho gaya!",
            moralEn = "Failure is just practice for success! Ask questions, experiment, and never quit.",
            moralUr = "ناکامی کامیابی کی پہلی سیڑھی ہے؛ سائنس سیکھیں، سوال پوچھیں اور کبھی ہار نہ مانیں۔",
            moralRomanUr = "Nakami kamyabi ki pehli seerhi hai; kabhi haar na maanein."
        ),
        KidStory(
            id = 14,
            grade = StoryGrade.CLASS_3_5,
            emoji = "💻 🛡️",
            colorHex = 0xFF8E44AD,
            titleEn = "Smart & Safe with Screens",
            titleUr = "موبائل اور کمپیوٹر کا سمجھداری سے استعمال",
            bodyEn = "Amina loved playing puzzles and reading stories on her family tablet, while her cousin spent five hours staring at useless cartoons and stopped playing outdoors.\n\nSoon, Amina learned spelling, counting, and general knowledge quizzes! Meanwhile, she always kept a 30-minute limit, asked her parents before opening anything new, and never shared her name or address online.\n\nTechnology is a superpower when we use it to learn good things and keep a healthy balance with outdoor games!",
            bodyUr = "آمنہ کو ٹیبلٹ پر کہانیاں پڑھنا اور تعلیمی کوئز کھیلنا پسند تھا، مگر وہ ہمیشہ صرف مقررہ وقت کے لیے اسکرین استعمال کرتی اور پھر باہر پارک میں کھیلتی، امی ابو کی بات سنتی اور ہوم ورک کرتی۔\n\nوہ جانتی تھی کہ انٹرنیٹ پر اجنبی لوگوں سے بات نہیں کرنی چاہیے اور ہمیشہ بڑوں سے پوچھ کر اچھی چیزیں سیکھنی چاہئیں۔\n\nکمپیوٹر اور موبائل علم حاصل کرنے کی بہترین طاقت ہیں اگر ان کا صحیح اور محفوظ استعمال کیا جائے!",
            bodyRomanUr = "Amina mobile aur tablet sirf achay taleemi apps aur stories ke liye muqarrar waqt tak istemal karti thi, aur phir bahar khelti aur homework karti. Technology ka sahi aur mehfooz istemal hi asal samajhdari hai!",
            moralEn = "Use phones and computers wisely to learn, protect your privacy, and play outdoors too!",
            moralUr = "ٹیکنالوجی کا استعمال صرف اچھے علم اور حفاظت کے ساتھ کریں، اور وقت کا صحیح خیال رکھیں۔",
            moralRomanUr = "Technology ka istemal sirf achay ilm aur hifazat ke saath karein."
        )
    )
}
