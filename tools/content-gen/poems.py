import json
P=[]
def add(lang,emoji,title,other,author,lines,moral,color):
    P.append(dict(lang=lang,emoji=emoji,title=title,titleOther=other,author=author,lines=[l for l in lines.strip().split("\n")],moral=moral,color=color))
E="EN"; U="UR"
add(E,"⭐","Twinkle, Twinkle, Little Star","ٹمٹماتا ستارہ","Jane Taylor (1806)","""Twinkle, twinkle, little star,
How I wonder what you are!
Up above the world so high,
Like a diamond in the sky.
When the blazing sun is gone,
When he nothing shines upon,
Then you show your little light,
Twinkle, twinkle, all the night.
Then the traveller in the dark
Thanks you for your tiny spark;
He could not see which way to go,
If you did not twinkle so.
Twinkle, twinkle, little star,
How I wonder what you are!""","Allah made the stars to light up the night. • اللہ نے ستارے رات کو روشن کرنے کے لیے بنائے۔",0xFF6C5CE7)
add(E,"🐑","Baa, Baa, Black Sheep","کالی بھیڑ","Traditional","""Baa, baa, black sheep,
Have you any wool?
Yes sir, yes sir,
Three bags full;
One for the master,
And one for the dame,
And one for the little boy
Who lives down the lane.""","Sharing makes everyone happy. • بانٹنے سے سب خوش ہوتے ہیں۔",0xFF2D3436)
add(E,"🥚","Humpty Dumpty","ہمپٹی ڈمپٹی","Traditional","""Humpty Dumpty sat on a wall,
Humpty Dumpty had a great fall;
All the king's horses and all the king's men
Couldn't put Humpty together again.""","Be careful where you sit and play. • کھیلتے وقت احتیاط کریں۔",0xFFE17055)
add(E,"🪣","Jack and Jill","جیک اور جل","Traditional","""Jack and Jill went up the hill
To fetch a pail of water;
Jack fell down and broke his crown,
And Jill came tumbling after.""","Walk carefully on hills and stairs. • پہاڑی اور سیڑھیوں پر احتیاط سے چلیں۔",0xFF0984E3)
add(E,"🐭","Hickory Dickory Dock","ہکری ڈکری ڈاک","Traditional","""Hickory, dickory, dock,
The mouse ran up the clock;
The clock struck one,
The mouse ran down,
Hickory, dickory, dock.""","Learning to tell time is fun! • وقت دیکھنا سیکھنا مزے کا ہے!",0xFFFDCB6E)
add(E,"🐑","Mary Had a Little Lamb","مریم کا میمنا","Sarah Josepha Hale (1830)","""Mary had a little lamb,
Its fleece was white as snow;
And everywhere that Mary went,
The lamb was sure to go.
It followed her to school one day,
Which was against the rule;
It made the children laugh and play
To see a lamb at school.""","Be kind to animals. • جانوروں سے پیار کریں۔",0xFF00B894)
add(E,"🌧️","Rain, Rain, Go Away","بارش بارش جاؤ","Traditional","""Rain, rain, go away,
Come again another day;
Little children want to play,
Rain, rain, go away.""","Rain is a blessing; play when it stops. • بارش رحمت ہے، رکنے پر کھیلیں۔",0xFF74B9FF)
add(E,"👞","One, Two, Buckle My Shoe","ایک دو، جوتا پہنو","Traditional","""One, two, buckle my shoe;
Three, four, knock at the door;
Five, six, pick up sticks;
Seven, eight, lay them straight;
Nine, ten, a big fat hen.""","Counting 1 to 10. • ایک سے دس تک گنتی۔",0xFFE84393)
add(E,"🚣","Row, Row, Row Your Boat","کشتی چلاؤ","Traditional (1852)","""Row, row, row your boat,
Gently down the stream.
Merrily, merrily, merrily, merrily,
Life is but a dream.""","Be gentle and cheerful. • نرمی اور خوشی سے رہیں۔",0xFF00CEC9)
add(E,"🍞","Hot Cross Buns","گرم بن","Traditional","""Hot cross buns! Hot cross buns!
One a penny, two a penny,
Hot cross buns!
If you have no daughters,
Give them to your sons;
One a penny, two a penny,
Hot cross buns!""","Counting and sharing food. • گنتی اور کھانا بانٹنا۔",0xFFE17055)
add(E,"🎂","Pat-a-Cake","کیک بناؤ","Traditional","""Pat-a-cake, pat-a-cake, baker's man,
Bake me a cake as fast as you can;
Pat it, and prick it, and mark it with B,
And put it in the oven for baby and me.""","Helping in the kitchen is fun. • باورچی خانے میں مدد کرنا مزے کا ہے۔",0xFFFF9F43)
add(E,"🕷️","The Itsy Bitsy Spider","ننھی مکڑی","Traditional","""The itsy bitsy spider climbed up the water spout.
Down came the rain and washed the spider out.
Out came the sun and dried up all the rain,
And the itsy bitsy spider climbed up the spout again.""","Never give up — try again! • ہمت نہ ہارو، پھر کوشش کرو!",0xFF636E72)
add(E,"🕸️","Little Miss Muffet","ننھی مس مفٹ","Traditional","""Little Miss Muffet
Sat on a tuffet,
Eating her curds and whey;
Along came a spider,
Who sat down beside her
And frightened Miss Muffet away.""","Don't be scared of small creatures. • چھوٹے کیڑوں سے نہ ڈریں۔",0xFFA29BFE)
add(E,"🐄","Hey Diddle Diddle","ہے ڈڈل ڈڈل","Traditional","""Hey diddle diddle,
The cat and the fiddle,
The cow jumped over the moon;
The little dog laughed
To see such sport,
And the dish ran away with the spoon.""","A funny make-believe rhyme! • ایک مزاحیہ خیالی نظم!",0xFFFD79A8)
add(E,"☔","Rain","بارش","Robert Louis Stevenson (1885)","""The rain is raining all around,
It falls on field and tree,
It rains on the umbrellas here,
And on the ships at sea.""","Rain falls everywhere for everyone. • بارش سب کے لیے برستی ہے۔",0xFF0984E3)
add(E,"👤","My Shadow","میرا سایہ","Robert Louis Stevenson (1885)","""I have a little shadow that goes in and out with me,
And what can be the use of him is more than I can see.
He is very, very like me from the heels up to the head;
And I see him jump before me, when I jump into my bed.
The funniest thing about him is the way he likes to grow—
Not at all like proper children, which is always very slow;
For he sometimes shoots up taller like an india-rubber ball,
And he sometimes gets so little that there's none of him at all.""","Light makes shadows! • روشنی سے سایہ بنتا ہے!",0xFF2D3436)
add(E,"🐦","Time to Rise","اٹھنے کا وقت","Robert Louis Stevenson (1885)","""A birdie with a yellow bill
Hopped upon the window sill,
Cocked his shining eye and said:
"Ain't you 'shamed, you sleepy-head?\"""","Wake up early! • صبح جلدی اٹھیں!",0xFFFDCB6E)
add(E,"😊","Happy Thought","خوش خیال","Robert Louis Stevenson (1885)","""The world is so full of a number of things,
I'm sure we should all be as happy as kings.""","Be thankful and happy. • شکر گزار اور خوش رہیں۔",0xFF00B894)
add(E,"🍃","Who Has Seen the Wind?","ہوا کو کس نے دیکھا؟","Christina Rossetti (1872)","""Who has seen the wind?
Neither I nor you:
But when the leaves hang trembling,
The wind is passing through.
Who has seen the wind?
Neither you nor I:
But when the trees bow down their heads,
The wind is passing by.""","We can't see the wind, but we see what it does. • ہوا نظر نہیں آتی مگر اس کا اثر نظر آتا ہے۔",0xFF55EFC4)
add(E,"🌈","What Is Pink?","گلابی کیا ہے؟","Christina Rossetti (1872)","""What is pink? a rose is pink
By the fountain's brink.
What is red? a poppy's red
In its barley bed.
What is blue? the sky is blue
Where the clouds float thro'.
What is white? a swan is white
Sailing in the light.
What is yellow? pears are yellow,
Rich and ripe and mellow.
What is green? the grass is green,
With small flowers between.
What is violet? clouds are violet
In the summer twilight.
What is orange? Why, an orange,
Just an orange!""","Learning colours from nature. • قدرت سے رنگ سیکھیں۔",0xFFFD79A8)
add(E,"📅","Thirty Days Hath September","مہینوں کے دن","Traditional","""Thirty days hath September,
April, June, and November;
All the rest have thirty-one,
Excepting February alone,
Which has twenty-eight days clear,
And twenty-nine in each leap year.""","Remember the days in each month. • ہر مہینے کے دن یاد رکھیں۔",0xFF6C5CE7)
add(E,"🏅","Good, Better, Best","اچھا، بہتر، بہترین","Traditional","""Good, better, best,
Never let it rest,
Till your good is better,
And your better best.""","Always try to improve. • ہمیشہ بہتر سے بہتر بنیں۔",0xFFE17055)
add(E,"💧","Little Drops of Water","پانی کے ننھے قطرے","Julia Carney (1845)","""Little drops of water,
Little grains of sand,
Make the mighty ocean
And the pleasant land.
So the little minutes,
Humble though they be,
Make the mighty ages
Of eternity.""","Small good deeds add up to big things. • چھوٹی نیکیاں مل کر بڑی بن جاتی ہیں۔",0xFF0984E3)
add(E,"🌦️","Whether the Weather","موسم کیسا بھی ہو","Traditional","""Whether the weather be fine,
Or whether the weather be not,
Whether the weather be cold,
Or whether the weather be hot,
We'll weather the weather
Whatever the weather,
Whether we like it or not.""","Be happy in every weather. • ہر موسم میں خوش رہیں۔",0xFF74B9FF)
add(E,"🐮","Old MacDonald Had a Farm","پرانے میکڈونلڈ کا کھیت","Traditional","""Old MacDonald had a farm, E-I-E-I-O,
And on that farm he had a cow, E-I-E-I-O,
With a moo-moo here, and a moo-moo there,
Here a moo, there a moo, everywhere a moo-moo,
Old MacDonald had a farm, E-I-E-I-O.
And on that farm he had a duck, E-I-E-I-O,
With a quack-quack here, and a quack-quack there,
Here a quack, there a quack, everywhere a quack-quack,
Old MacDonald had a farm, E-I-E-I-O.""","Animals and their sounds. • جانور اور ان کی آوازیں۔",0xFF00B894)
add(E,"🕌","My Five Prayers","میری پانچ نمازیں","Baby Tution (original)","""Fajr comes first at break of day,
Zuhr at noon, I stop to pray,
Asr when the sun is sinking low,
Maghrib when the red skies glow,
Isha when the stars shine bright —
Five prayers keep my day just right!""","Pray five times a day. • دن میں پانچ نمازیں پڑھیں۔",0xFF10AC84)
add(E,"🤲","Thank You, Allah","شکریہ اللہ","Baby Tution (original)","""Thank You, Allah, for the sun so bright,
Thank You for the moon at night,
Thank You for the birds that sing,
Thank You, Allah, for everything!""","Always say Alhamdulillah. • ہمیشہ الحمدللہ کہیں۔",0xFF00B894)
add(E,"🪥","Brush Your Teeth","دانت صاف کرو","Baby Tution (original)","""Brush your teeth at morning time,
Brush them well and make them shine,
Up and down and round and round,
Clean and happy, safe and sound!""","Cleanliness is half of faith. • صفائی نصف ایمان ہے۔",0xFF48DBFB)
add(E,"📆","Days of the Week","ہفتے کے دن","Baby Tution (original)","""Monday, Tuesday, off we go,
Wednesday, Thursday, learn and grow,
Friday is Jummah, we go to pray,
Saturday, Sunday, time to play!""","Seven days make a week. • سات دنوں کا ایک ہفتہ۔",0xFFFF9F43)
add(E,"💝","Kind Words","میٹھے بول","Baby Tution (original)","""Say please and thank you every day,
Share your toys when friends come to play,
Speak the truth and never lie,
Be kind to all who pass you by.""","Good manners make good friends. • اچھے اخلاق سے اچھے دوست بنتے ہیں۔",0xFFE84393)
add(E,"🇵🇰","Pakistan, My Home","پاکستان میرا گھر","Baby Tution (original)","""Green and white, my flag flies high,
With a crescent and star against the sky,
From mountains tall to the deep blue sea,
Pakistan, you're home to me!""","Love your country. • اپنے وطن سے محبت کریں۔",0xFF009432)

add(U,"🕯️","لب پہ آتی ہے دعا (بچے کی دعا)","Bachche ki Dua","علامہ محمد اقبال","""لب پہ آتی ہے دعا بن کے تمنا میری
زندگی شمع کی صورت ہو خدایا میری
دور دنیا کا مرے دم سے اندھیرا ہو جائے
ہر جگہ میرے چمکنے سے اجالا ہو جائے
ہو مرے دم سے یونہی میرے وطن کی زینت
جس طرح پھول سے ہوتی ہے چمن کی زینت
زندگی ہو مری پروانے کی صورت یا رب
علم کی شمع سے ہو مجھ کو محبت یا رب
ہو مرا کام غریبوں کی حمایت کرنا
درد مندوں سے ضعیفوں سے محبت کرنا
مرے اللہ! برائی سے بچانا مجھ کو
نیک جو راہ ہو اس رہ پہ چلانا مجھ کو""","علم سے محبت کریں اور غریبوں کی مدد کریں۔ • Love knowledge and help the poor.",0xFF6C5CE7)
add(U,"🐞","ہمدردی (بلبل اور جگنو)","Hamdardi","علامہ محمد اقبال","""ٹہنی پہ کسی شجر کی تنہا
بلبل تھا کوئی اداس بیٹھا
کہتا تھا کہ رات سر پہ آئی
اڑنے چگنے میں دن گزارا
پہنچوں کس طرح آشیاں تک
ہر چیز پہ چھا گیا اندھیرا
سن کر بلبل کی آہ و زاری
جگنو کوئی پاس ہی سے بولا
حاضر ہوں مدد کو جان و دل سے
کیڑا ہوں اگرچہ میں ذرا سا
کیا غم ہے جو رات ہے اندھیری
میں راہ میں روشنی کروں گا
اللہ نے دی ہے مجھ کو مشعل
چمکا کے مجھے دیا بنایا
ہیں لوگ وہی جہاں میں اچھے
آتے ہیں جو کام دوسروں کے""","اچھے لوگ وہ ہیں جو دوسروں کے کام آتے ہیں۔ • Good people help others.",0xFF00B894)
add(U,"🐄","ہماری گائے","Hamari Gaye","اسماعیل میرٹھی","""رب کا شکر ادا کر بھائی
جس نے ہماری گائے بنائی
اس مالک کو کیوں نہ پکاریں
جس نے پلائیں دودھ کی دھاریں
خاک کو اس نے سبزہ بنایا
سبزے کو پھر گائے نے کھایا
کل جو گھاس چری تھی بن میں
دودھ بنی اب گائے کے تھن میں
سبحان اللہ دودھ ہے کیسا
تازہ، گرم، سفید اور میٹھا
دودھ میں بھیگی روٹی میری
اس کے کرم نے بخشی سیری
دانہ دنکا بھوسی چوکر
کھا لیتی ہے سب خوش ہو کر
کیا ہی غریب اور کیسی پیاری
صبح ہوئی جنگل کو سدھاری""","اللہ کی نعمتوں کا شکر ادا کریں۔ • Thank Allah for His blessings.",0xFF8D6E63)
add(U,"📜","اچھی باتیں","Achhi Baatein","اسماعیل میرٹھی (منتخب اشعار)","""تعریف اس خدا کی جس نے جہاں بنایا
کیسی زمیں بنائی کیا آسماں بنایا
بد کی صحبت میں مت بیٹھو اس کا ہے انجام برا
بد نہ بنے تو بد کہلائے بد اچھا بد نام برا
کبھی بھول کر کسی سے نہ کرو سلوک ایسا
کہ جو تم سے کوئی کرتا تمہیں ناگوار ہوتا
چھری کا تیر کا تلوار کا تو گھاؤ بھرا
لگا جو زخم زباں کا رہا ہمیشہ ہرا""","زبان کا زخم سب سے گہرا ہوتا ہے، میٹھا بولیں۔ • Hurtful words hurt the most; speak kindly.",0xFFE17055)
add(U,"🐟","مچھلی جل کی رانی ہے","Machhli Jal ki Rani","لوک نظم (روایتی)","""مچھلی جل کی رانی ہے
جیون اس کا پانی ہے
ہاتھ لگاؤ ڈر جائے گی
باہر نکالو مر جائے گی""","مچھلی پانی کے بغیر نہیں رہ سکتی۔ • Fish cannot live without water.",0xFF0984E3)
add(U,"🌙","چندا ماموں دور کے","Chanda Mamoon","لوک نظم (روایتی)","""چندا ماموں دور کے
پوے پکائیں بور کے
آپ کھائیں تھالی میں
منے کو دیں پیالی میں
پیالی گئی ٹوٹ
منا گیا روٹھ""","چاند کو دیکھ کر اللہ کی قدرت یاد کریں۔ • The moon reminds us of Allah's power.",0xFF6C5CE7)
add(U,"🥔","آلو کچالو","Aloo Kachaloo","لوک نظم (روایتی)","""آلو کچالو بیٹا کہاں گئے تھے
بیگن کی ٹوکری میں سو رہے تھے
بیگن نے لات ماری رو رہے تھے
امی نے پیار کیا ہنس رہے تھے""","امی کا پیار سب دکھ دور کر دیتا ہے۔ • A mother's love makes everything better.",0xFF8D6E63)
add(U,"🔢","اکڑ بکڑ","Akkad Bakkad","لوک نظم (روایتی)","""اکڑ بکڑ بمبے بو
اسی نوے پورے سو
سو میں لگا دھاگا
چور نکل کے بھاگا""","گنتی کھیل کھیل میں سیکھیں۔ • Learn counting through play.",0xFFFF9F43)
add(U,"👞","ایک دو، جوتا پہنو","Aik Do, Joota Pehno","بے بی ٹیوشن (اصل نظم)","""ایک، دو — جوتا پہنو
تین، چار — دروازہ کھٹکھٹاؤ یار
پانچ، چھ — لکڑیاں اٹھاؤ
سات، آٹھ — سیدھی سجاؤ
نو، دس — بس بھئی بس!""","ایک سے دس تک گنتی۔ • Counting from one to ten.",0xFFE84393)
add(U,"🇵🇰","میرا پیارا پاکستان","Mera Pyara Pakistan","بے بی ٹیوشن (اصل نظم)","""میرا پیارا پاکستان، سب سے نیارا پاکستان
سبز ہلالی جھنڈا اس کا، اونچا رکھیں ہر دم اس کا
قائد نے یہ دیس بنایا، اقبال نے خواب دکھایا
محنت سے ہم اسے سجائیں، علم کی شمع خوب جلائیں
میرا پیارا پاکستان، سب سے نیارا پاکستان""","اپنے وطن سے محبت کریں اور محنت سے اسے سنواریں۔ • Love and build your country.",0xFF009432)
add(U,"🧼","صفائی","Safai","بے بی ٹیوشن (اصل نظم)","""صبح سویرے جلدی اٹھنا، منہ ہاتھ اچھی طرح سے دھونا
دانت برش سے صاف کریں ہم، بالوں میں کنگھی بھی کریں ہم
صاف ہو کپڑا، صاف ہو بستہ، صاف ہو کمرہ، صاف ہو رستہ
صفائی ہے ایمان کا حصہ، یاد رکھو یہ پیارا قصہ""","صفائی نصف ایمان ہے۔ • Cleanliness is half of faith.",0xFF48DBFB)
add(U,"🕌","نماز","Namaz","بے بی ٹیوشن (اصل نظم)","""مسجد سے آئی اذان کی صدا
چلو نماز کو، یاد کرو خدا
پہلے وضو ہم کر کے آئیں
صف میں سیدھے کھڑے ہو جائیں
پانچ نمازیں روز پڑھیں گے
اللہ کا ہم شکر کریں گے""","نماز دین کا ستون ہے۔ • Namaz is the pillar of Islam.",0xFF10AC84)
add(U,"👨‍👩‍👧","امی ابو","Ammi Abbu","بے بی ٹیوشن (اصل نظم)","""امی ابو کا کہنا مانو
ان کی خدمت فرض ہی جانو
جب وہ بلائیں دوڑ کے جاؤ
پیار سے ان کو پاس بٹھاؤ
ان کے لیے ہم دعا کریں گے
رب ارحمہما ہم کہیں گے""","والدین کی خدمت جنت کا راستہ ہے۔ • Serving parents leads to Jannah.",0xFFE84393)
add(U,"🌈","رنگوں کی نظم","Rangon ki Nazm","بے بی ٹیوشن (اصل نظم)","""لال ٹماٹر، پیلا کیلا
ہرا طوطا سب سے البیلا
نیلا آسمان، سفید بادل
کالی رات میں جگنو جھلمل
نارنجی مالٹا، گلابی پھول
رنگوں کو کبھی نہ جانا بھول""","رنگ پہچاننا سیکھیں۔ • Learn your colours.",0xFFFD79A8)
add(U,"🥭","پھلوں کی نظم","Phalon ki Nazm","بے بی ٹیوشن (اصل نظم)","""آم ہے پھلوں کا بادشاہ
کھا کر سب کہتے ہیں واہ
سیب ہے لال، کیلا پیلا
انگور کا گچھا رسیلا
مالٹا کھٹا میٹھا پیارا
تربوز ہے ٹھنڈا سارا
پھل کھاؤ اور طاقت پاؤ
صحت مند بن کر دکھاؤ""","پھل کھانے سے صحت اچھی رہتی ہے۔ • Fruits keep us healthy.",0xFFFF9F43)
add(U,"📆","ہفتے کے دن","Hafte ke Din","بے بی ٹیوشن (اصل نظم)","""پیر کو اسکول ہم جاتے ہیں
منگل کو سبق دہراتے ہیں
بدھ کو کھیلیں کھیل نرالے
جمعرات کو پڑھیں رسالے
جمعہ مبارک، مسجد جائیں
ہفتے کو گھر خوب سجائیں
اتوار کو ہو چھٹی پیاری
سات دنوں کی بات ہے ساری""","ہفتے میں سات دن ہوتے ہیں۔ • A week has seven days.",0xFF6C5CE7)
add(U,"🌅","صبح سویرے","Subah Savere","بے بی ٹیوشن (اصل نظم)","""صبح سویرے مرغا بولا
سورج نے آنکھوں کو کھولا
چڑیاں چہکیں، پھول کھلے
ہم بھی اٹھ کر سب سے ملے
السلام علیکم کہہ کر
دن شروع کریں ہم ہنس کر""","صبح جلدی اٹھنا صحت کے لیے اچھا ہے۔ • Waking early is healthy.",0xFFFDCB6E)
json.dump(P,open('/home/claude/kids-learning-app/app/src/main/assets/poems.json','w',encoding='utf-8'),ensure_ascii=False,indent=0)
print(len(P), sum(1 for p in P if p['lang']=='EN'), sum(1 for p in P if p['lang']=='UR'))
