import json
from common import *
Q = json.load(open('/home/claude/npmq/node_modules/quran-json/dist/quran.json'))
S = [(c['id'], c['transliteration'], c['name'], c['total_verses'], c['type']) for c in Q]
JUZ = [(1,1),(2,142),(2,253),(3,93),(4,24),(4,148),(5,82),(6,111),(7,88),(8,41),(9,93),(11,6),(12,53),(15,1),(17,1),(18,75),(21,1),(23,1),(25,21),(27,56),(29,46),(33,31),(36,28),(39,32),(41,47),(46,1),(51,31),(58,1),(67,1),(78,1)]
def juz_of(s, a):
    j = 0
    for i,(ss,aa) in enumerate(JUZ):
        if (s,a) >= (ss,aa): j = i+1
    return j
B = Bank("ISLAMIC_QURAN", 100000)
def en(i): return "Surah " + S[i-1][1]
def ur(i): return "سورۃ " + S[i-1][2]
U = lambda n: str(n).translate(URDU_DIGITS)

for i,t,ar,v,ty in S:
    # 1 number -> name
    near = [k for k in range(max(1,i-6), min(114,i+6)+1) if k != i]
    d = pick(near, None, 3) if len(near)>=3 else pick(list(range(1,115)), i, 3)
    B.add(f"Which Surah is number {i} in the Holy Quran?", f"قرآن پاک کی سورت نمبر {i} کون سی ہے؟", "📖", f"Surah #{i}",
          [en(i)]+[en(k) for k in d], en(i), f"Surah number {i} is {en(i)}.", f"سورت نمبر {i} {ur(i)} ہے۔")
    # 2 name -> number
    B.add(f"{en(i)} is which number Surah in the Quran?", f"{ur(i)} قرآن پاک کی کون سے نمبر کی سورت ہے؟", "🔢", ar,
          num_opts(i, 5, lo=1) if i>3 else [i]+pick(list(range(1,10)), i, 3), i, f"{en(i)} is Surah number {i}.", f"{ur(i)} سورت نمبر {i} ہے۔")
    # 3 verses
    pool = sorted(set(x[3] for x in S if x[3] != v), key=lambda c: abs(c-v))[:8]
    B.add(f"How many ayaat (verses) are in {en(i)}?", f"{ur(i)} میں کتنی آیات ہیں؟", "✨", ar,
          [v]+pick(pool, v, 3), v, f"{en(i)} has {v} ayaat.", f"{ur(i)} میں {v} آیات ہیں۔")
    # 4 makki/madani
    a = "Makki (مکی)" if ty=='meccan' else "Madani (مدنی)"
    B.add(f"Is {en(i)} a Makki or a Madani Surah?", f"{ur(i)} مکی سورت ہے یا مدنی؟", "🕋" if ty=='meccan' else "🕌", ar,
          ["Makki (مکی)","Madani (مدنی)"], a, f"{en(i)} is {a.split()[0]}.", f"{ur(i)} {a.split()[1].strip('()')} سورت ہے۔")
    # 5 after / 6 before
    if i < 114:
        B.add(f"Which Surah comes right AFTER {en(i)}?", f"{ur(i)} کے فوراً بعد کون سی سورت آتی ہے؟", "➡️", ar,
              [en(i+1)]+[en(k) for k in pick([k for k in range(max(1,i-4),min(114,i+6)+1) if k not in (i,)], i+1, 3)], en(i+1),
              f"After {en(i)} comes {en(i+1)}.", f"{ur(i)} کے بعد {ur(i+1)} آتی ہے۔")
    if i > 1:
        B.add(f"Which Surah comes right BEFORE {en(i)}?", f"{ur(i)} سے پہلے کون سی سورت آتی ہے؟", "⬅️", ar,
              [en(i-1)]+[en(k) for k in pick([k for k in range(max(1,i-6),min(114,i+4)+1) if k not in (i,)], i-1, 3)], en(i-1),
              f"Before {en(i)} comes {en(i-1)}.", f"{ur(i)} سے پہلے {ur(i-1)} آتی ہے۔")
    # 7 juz
    j = juz_of(i,1)
    B.add(f"In which Para (Juz) does {en(i)} begin?", f"{ur(i)} کون سے پارے میں شروع ہوتی ہے؟", "📗", ar,
          num_opts(j, 3, lo=1) if j>2 else [j]+pick(list(range(1,6)), j, 3), j, f"{en(i)} begins in Para {j}.", f"{ur(i)} پارہ نمبر {j} میں شروع ہوتی ہے۔")

# Islamic months
M = [("Muharram","محرم"),("Safar","صفر"),("Rabi-ul-Awwal","ربیع الاول"),("Rabi-us-Sani","ربیع الثانی"),("Jumada-al-Ula","جمادی الاول"),("Jumada-al-Akhirah","جمادی الثانی"),("Rajab","رجب"),("Shaban","شعبان"),("Ramadan","رمضان"),("Shawwal","شوال"),("Dhul-Qadah","ذوالقعدہ"),("Dhul-Hijjah","ذوالحجہ")]
names = [m[0] for m in M]
for k,(e,u) in enumerate(M):
    n=k+1
    B.add(f"Which is Islamic month number {n}?", f"اسلامی سال کا {n} واں مہینہ کون سا ہے؟", "🌙", f"Month #{n}", [e]+pick(names,e,3), e, f"Month {n} is {e}.", f"{n} واں مہینہ {u} ہے۔")
    B.add(f"{e} is which number month of the Islamic year?", f"{u} اسلامی سال کا کون سا مہینہ ہے؟", "🌙", u, num_opts(n,3,lo=1) if n>2 else [n]+pick(list(range(1,7)),n,3), n, f"{e} is month number {n}.", f"{u} {n} واں مہینہ ہے۔")
    nx = M[(k+1)%12]
    B.add(f"Which Islamic month comes after {e}?", f"{u} کے بعد کون سا اسلامی مہینہ آتا ہے؟", "📅", u, [nx[0]]+pick(names,nx[0],3), nx[0], f"After {e} comes {nx[0]}.", f"{u} کے بعد {nx[1]} آتا ہے۔")

# Asma-ul-Husna (meanings)
AH = [("Ar-Rahman","The Most Merciful","بہت مہربان"),("Ar-Raheem","The Most Kind","نہایت رحم والا"),("Al-Malik","The King","حقیقی بادشاہ"),("Al-Quddus","The Most Pure","پاک ذات"),("As-Salam","The Giver of Peace","سلامتی دینے والا"),("Al-Aziz","The Almighty","غالب"),("Al-Khaliq","The Creator","پیدا کرنے والا"),("Al-Ghaffar","The Great Forgiver","بہت بخشنے والا"),("Al-Wahhab","The Giver of Gifts","بہت عطا کرنے والا"),("Ar-Razzaq","The Provider","رزق دینے والا"),("Al-Fattah","The Opener","کھولنے والا"),("Al-Alim","The All-Knowing","سب کچھ جاننے والا"),("As-Sami","The All-Hearing","سب کچھ سننے والا"),("Al-Basir","The All-Seeing","سب کچھ دیکھنے والا"),("Al-Hakam","The Judge","فیصلہ کرنے والا"),("Al-Adl","The Just","انصاف کرنے والا"),("Al-Latif","The Subtle and Kind","باریک بین، مہربان"),("Al-Halim","The Forbearing","بردبار"),("Al-Azim","The Magnificent","عظمت والا"),("Ash-Shakur","The Appreciative","قدر دان"),("Al-Kabir","The Greatest","سب سے بڑا"),("Al-Hafiz","The Protector","حفاظت کرنے والا"),("Al-Karim","The Generous","کرم کرنے والا"),("Al-Mujib","The Answerer of Duas","دعائیں قبول کرنے والا"),("Al-Wadud","The Loving","محبت کرنے والا"),("Al-Hakim","The Wise","حکمت والا"),("Al-Haqq","The Truth","حق"),("Al-Wakil","The Trustee","کارساز"),("Al-Qawi","The Strong","طاقت والا"),("Al-Hamid","The Praiseworthy","تعریف کے لائق"),("Al-Muhyi","The Giver of Life","زندگی دینے والا"),("Al-Hayy","The Ever-Living","ہمیشہ زندہ رہنے والا"),("Al-Qayyum","The Self-Sustaining","سب کو قائم رکھنے والا"),("Al-Ahad","The One","ایک"),("As-Samad","The Self-Sufficient","بے نیاز"),("Al-Qadir","The All-Powerful","قدرت والا"),("Al-Awwal","The First","سب سے پہلا"),("Al-Akhir","The Last","سب سے آخری"),("At-Tawwab","The Accepter of Repentance","توبہ قبول کرنے والا"),("Al-Afuww","The Pardoner","معاف کرنے والا"),("Ar-Rauf","The Most Kind","بہت شفقت والا"),("Al-Ghani","The Rich","غنی، بے نیاز"),("An-Nur","The Light","نور"),("Al-Hadi","The Guide","ہدایت دینے والا"),("As-Sabur","The Patient","بہت صبر والا"),("Al-Ghafur","The Forgiving","بخشنے والا")]
for n,m,u in AH:
    B.add(f"What does Allah's name '{n}' mean?", f"اللہ کے نام '{n}' کا کیا مطلب ہے؟", "🤲", n, [m]+pick([x[1] for x in AH], m, 3), m, f"{n} means {m}.", f"{n} کا مطلب ہے: {u}", )
    B.add(f"Which name of Allah means '{m}'?", f"اللہ کا کون سا نام '{u}' کے معنی رکھتا ہے؟", "🌟", u, [n]+pick([x[0] for x in AH], n, 3), n, f"{n} means {m}.", f"{n} کا مطلب ہے: {u}")

# Curated facts: (q, qu, emoji, answer, [distractors], explanation_en, explanation_ur)
F = [
("How many Paras (Juz) are in the Holy Quran?","قرآن پاک میں کتنے پارے ہیں؟","📖","30",["20","40","114"],"The Quran has 30 Paras.","قرآن پاک میں 30 پارے ہیں۔"),
("How many Surahs are in the Holy Quran?","قرآن پاک میں کتنی سورتیں ہیں؟","📖","114",["30","99","120"],"There are 114 Surahs.","قرآن پاک میں 114 سورتیں ہیں۔"),
("How many ayaat are in the whole Quran (Hafs count)?","پورے قرآن پاک میں کتنی آیات ہیں؟","✨","6236",["6666","5000","7000"],"The Quran has 6236 ayaat.","قرآن پاک میں 6236 آیات ہیں۔"),
("Which Surah does not begin with Bismillah?","کون سی سورت بسم اللہ سے شروع نہیں ہوتی؟","📖","Surah At-Tawbah",["Surah Al-Fatihah","Surah Yasin","Surah Al-Mulk"],"Surah At-Tawbah does not begin with Bismillah.","سورۃ التوبہ بسم اللہ سے شروع نہیں ہوتی۔"),
("Which Surah has Bismillah twice?","کس سورت میں بسم اللہ دو بار آتی ہے؟","📖","Surah An-Naml",["Surah Al-Baqarah","Surah Yusuf","Surah Al-Kahf"],"Surah An-Naml has Bismillah at the start and inside ayah 30.","سورۃ النمل میں بسم اللہ دو بار آتی ہے۔"),
("Which Surah is called the 'Heart of the Quran'?","کس سورت کو قرآن کا دل کہا جاتا ہے؟","❤️","Surah Yasin",["Surah Al-Fatihah","Surah Al-Ikhlas","Surah Al-Mulk"],"Surah Yasin is called the heart of the Quran.","سورۃ یس کو قرآن کا دل کہا جاتا ہے۔"),
("Which Surah is named after a mother of a Prophet?","کون سی سورت ایک نبی کی والدہ کے نام پر ہے؟","🌸","Surah Maryam",["Surah Yusuf","Surah Hud","Surah Ibrahim"],"Surah Maryam is named after Hazrat Maryam, mother of Hazrat Isa (AS).","سورۃ مریم حضرت عیسیٰؑ کی والدہ کے نام پر ہے۔"),
("In which Surah is Ayat-ul-Kursi?","آیت الکرسی کس سورت میں ہے؟","🌟","Surah Al-Baqarah",["Surah Al-Imran","Surah Yasin","Surah Al-Mulk"],"Ayat-ul-Kursi is ayah 255 of Surah Al-Baqarah.","آیت الکرسی سورۃ البقرہ کی آیت 255 ہے۔"),
("Ayat-ul-Kursi is which ayah of Surah Al-Baqarah?","آیت الکرسی سورۃ البقرہ کی کون سی آیت ہے؟","🌟","255",["286","100","155"],"Ayat-ul-Kursi is ayah 255.","آیت الکرسی آیت نمبر 255 ہے۔"),
("Which was the first word revealed of the Quran?","قرآن پاک کا سب سے پہلا نازل ہونے والا لفظ کون سا تھا؟","📜","Iqra (Read)",["Bismillah","Alhamdulillah","Qul"],"The first revealed word was Iqra – Read!","سب سے پہلے 'اقرأ' یعنی 'پڑھ' نازل ہوا۔"),
("In which cave was the first revelation sent?","پہلی وحی کس غار میں نازل ہوئی؟","⛰️","Cave Hira",["Cave Thawr","Cave Uhud","Cave Safa"],"The first revelation came in Cave Hira.","پہلی وحی غارِ حرا میں نازل ہوئی۔"),
("Which angel brought the revelation (Wahi)?","وحی لانے والے فرشتے کون ہیں؟","🕊️","Hazrat Jibreel (AS)",["Hazrat Mikaeel (AS)","Hazrat Israfeel (AS)","Hazrat Izraeel (AS)"],"Hazrat Jibreel (AS) brought the revelation.","حضرت جبرائیلؑ وحی لاتے تھے۔"),
("Which angel will blow the Soor (trumpet)?","صور کون سا فرشتہ پھونکے گا؟","📯","Hazrat Israfeel (AS)",["Hazrat Jibreel (AS)","Hazrat Mikaeel (AS)","Hazrat Izraeel (AS)"],"Hazrat Israfeel (AS) will blow the trumpet.","حضرت اسرافیلؑ صور پھونکیں گے۔"),
("Which angel is in charge of rain and provision?","بارش اور رزق پر کون سا فرشتہ مقرر ہے؟","🌧️","Hazrat Mikaeel (AS)",["Hazrat Jibreel (AS)","Hazrat Israfeel (AS)","Hazrat Izraeel (AS)"],"Hazrat Mikaeel (AS) is in charge of rain.","حضرت میکائیلؑ بارش اور رزق پر مقرر ہیں۔"),
("Which angels write our good and bad deeds?","ہمارے اچھے برے اعمال کون سے فرشتے لکھتے ہیں؟","✍️","Kiraman Katibin",["Munkar Nakir","Harut Marut","Malik"],"Kiraman Katibin write our deeds.","کراماً کاتبین ہمارے اعمال لکھتے ہیں۔"),
("Which angels ask questions in the grave?","قبر میں سوال کون سے فرشتے کرتے ہیں؟","❓","Munkar and Nakir",["Kiraman Katibin","Jibreel and Mikaeel","Harut and Marut"],"Munkar and Nakir ask questions in the grave.","قبر میں منکر نکیر سوال کرتے ہیں۔"),
("How many pillars of Islam are there?","اسلام کے کتنے ارکان ہیں؟","🕌","5",["4","6","3"],"Islam has 5 pillars.","اسلام کے پانچ ارکان ہیں۔"),
("What is the first pillar of Islam?","اسلام کا پہلا رکن کیا ہے؟","☝️","Kalima (Shahadah)",["Namaz","Roza","Hajj"],"The first pillar is the Kalima.","اسلام کا پہلا رکن کلمہ ہے۔"),
("Which pillar of Islam is fasting?","روزہ اسلام کا کون سا رکن ہے؟","🌙","Sawm (Roza)",["Zakat","Hajj","Salah"],"Fasting is called Sawm.","روزے کو صوم کہتے ہیں۔"),
("Which pillar of Islam is giving charity to the poor every year?","ہر سال غریبوں کو مال دینا اسلام کا کون سا رکن ہے؟","💰","Zakat",["Hajj","Sawm","Salah"],"Zakat is the yearly charity.","زکوٰۃ مال کا سالانہ حصہ ہے۔"),
("How many daily prayers are Farz?","دن رات میں کتنی نمازیں فرض ہیں؟","🕌","5",["3","4","6"],"There are 5 daily prayers.","روزانہ پانچ نمازیں فرض ہیں۔"),
("How many Farz rakats are in Fajr?","فجر میں کتنی فرض رکعتیں ہیں؟","🌅","2",["3","4","1"],"Fajr has 2 Farz rakats.","فجر میں دو فرض رکعتیں ہیں۔"),
("How many Farz rakats are in Zuhr?","ظہر میں کتنی فرض رکعتیں ہیں؟","☀️","4",["2","3","5"],"Zuhr has 4 Farz rakats.","ظہر میں چار فرض رکعتیں ہیں۔"),
("How many Farz rakats are in Asr?","عصر میں کتنی فرض رکعتیں ہیں؟","🌤️","4",["2","3","5"],"Asr has 4 Farz rakats.","عصر میں چار فرض رکعتیں ہیں۔"),
("How many Farz rakats are in Maghrib?","مغرب میں کتنی فرض رکعتیں ہیں؟","🌇","3",["2","4","5"],"Maghrib has 3 Farz rakats.","مغرب میں تین فرض رکعتیں ہیں۔"),
("How many Farz rakats are in Isha?","عشاء میں کتنی فرض رکعتیں ہیں؟","🌃","4",["2","3","5"],"Isha has 4 Farz rakats.","عشاء میں چار فرض رکعتیں ہیں۔"),
("Which prayer is offered at sunset?","سورج غروب ہونے کے بعد کون سی نماز پڑھی جاتی ہے؟","🌇","Maghrib",["Fajr","Asr","Isha"],"Maghrib is offered after sunset.","مغرب کی نماز غروبِ آفتاب کے بعد پڑھی جاتی ہے۔"),
("Which prayer is offered before sunrise?","سورج نکلنے سے پہلے کون سی نماز پڑھی جاتی ہے؟","🌅","Fajr",["Zuhr","Maghrib","Isha"],"Fajr is offered before sunrise.","فجر سورج نکلنے سے پہلے پڑھی جاتی ہے۔"),
("Which special prayer replaces Zuhr on Friday?","جمعہ کے دن ظہر کی جگہ کون سی نماز ہوتی ہے؟","🕌","Jummah",["Taraweeh","Eid","Tahajjud"],"On Friday we pray Jummah.","جمعہ کے دن نمازِ جمعہ پڑھی جاتی ہے۔"),
("Which prayer is offered at night in Ramadan after Isha?","رمضان میں عشاء کے بعد کون سی نماز پڑھی جاتی ہے؟","🌙","Taraweeh",["Ishraq","Chasht","Awwabin"],"Taraweeh is prayed in Ramadan nights.","رمضان کی راتوں میں تراویح پڑھی جاتی ہے۔"),
("In which month do Muslims fast?","مسلمان کس مہینے میں روزے رکھتے ہیں؟","🌙","Ramadan",["Shawwal","Muharram","Rajab"],"Muslims fast in Ramadan.","مسلمان رمضان میں روزے رکھتے ہیں۔"),
("In which month is Hajj performed?","حج کس مہینے میں ادا کیا جاتا ہے؟","🕋","Dhul-Hijjah",["Ramadan","Muharram","Shaban"],"Hajj is in Dhul-Hijjah.","حج ذوالحجہ میں ہوتا ہے۔"),
("On which date is Eid-ul-Fitr?","عید الفطر کس تاریخ کو ہوتی ہے؟","🎉","1st Shawwal",["10th Dhul-Hijjah","1st Muharram","27th Ramadan"],"Eid-ul-Fitr is on 1st Shawwal.","عید الفطر یکم شوال کو ہوتی ہے۔"),
("On which date is Eid-ul-Adha?","عید الاضحیٰ کس تاریخ کو ہوتی ہے؟","🐑","10th Dhul-Hijjah",["1st Shawwal","10th Muharram","12th Rabi-ul-Awwal"],"Eid-ul-Adha is on 10th Dhul-Hijjah.","عید الاضحیٰ دس ذوالحجہ کو ہوتی ہے۔"),
("Which date of Muharram is called Ashura?","محرم کی کون سی تاریخ عاشورہ کہلاتی ہے؟","🌙","10th",["1st","9th","15th"],"Ashura is the 10th of Muharram.","دس محرم عاشورہ کہلاتا ہے۔"),
("Laylat-ul-Qadr is in which part of Ramadan?","لیلۃ القدر رمضان کے کس حصے میں ہے؟","✨","Last ten nights",["First ten nights","Middle ten nights","Before Ramadan"],"Laylat-ul-Qadr is in the last ten nights.","لیلۃ القدر آخری عشرے کی طاق راتوں میں ہے۔"),
("Laylat-ul-Qadr is better than how many months?","لیلۃ القدر کتنے مہینوں سے بہتر ہے؟","✨","1000",["100","70","500"],"It is better than a thousand months (Surah Al-Qadr).","یہ ہزار مہینوں سے بہتر ہے (سورۃ القدر)۔"),
("Where is the Holy Kaaba?","خانہ کعبہ کہاں ہے؟","🕋","Makkah",["Madinah","Jerusalem","Taif"],"The Kaaba is in Makkah.","خانہ کعبہ مکہ مکرمہ میں ہے۔"),
("Where is Masjid-e-Nabawi?","مسجد نبوی کہاں ہے؟","🕌","Madinah",["Makkah","Taif","Jeddah"],"Masjid-e-Nabawi is in Madinah.","مسجد نبوی مدینہ منورہ میں ہے۔"),
("Where is Masjid-ul-Aqsa?","مسجد اقصیٰ کہاں ہے؟","🕌","Jerusalem (Bait-ul-Muqaddas)",["Makkah","Madinah","Damascus"],"Masjid-ul-Aqsa is in Jerusalem.","مسجد اقصیٰ بیت المقدس میں ہے۔"),
("What was the first Qibla of Muslims?","مسلمانوں کا پہلا قبلہ کون سا تھا؟","🧭","Bait-ul-Muqaddas",["Kaaba","Masjid-e-Nabawi","Masjid Quba"],"The first Qibla was Bait-ul-Muqaddas.","مسلمانوں کا پہلا قبلہ بیت المقدس تھا۔"),
("Which was the first masjid built in Islam?","اسلام کی پہلی مسجد کون سی ہے؟","🕌","Masjid Quba",["Masjid-e-Nabawi","Masjid-ul-Aqsa","Faisal Masjid"],"Masjid Quba was the first masjid built.","مسجد قبا اسلام کی پہلی مسجد ہے۔"),
("In which city was the Holy Prophet ﷺ born?","حضور ﷺ کس شہر میں پیدا ہوئے؟","🌙","Makkah",["Madinah","Taif","Jerusalem"],"The Prophet ﷺ was born in Makkah.","آپ ﷺ مکہ مکرمہ میں پیدا ہوئے۔"),
("What was the name of the Holy Prophet's ﷺ father?","حضور ﷺ کے والد کا نام کیا تھا؟","👤","Hazrat Abdullah",["Hazrat Abu Talib","Hazrat Abdul Muttalib","Hazrat Hamza"],"His father was Hazrat Abdullah.","آپ ﷺ کے والد کا نام حضرت عبداللہ تھا۔"),
("What was the name of the Holy Prophet's ﷺ mother?","حضور ﷺ کی والدہ کا نام کیا تھا؟","🌸","Hazrat Aminah",["Hazrat Khadijah","Hazrat Halimah","Hazrat Fatimah"],"His mother was Hazrat Aminah.","آپ ﷺ کی والدہ کا نام حضرت آمنہ تھا۔"),
("Who was the grandfather of the Holy Prophet ﷺ?","حضور ﷺ کے دادا کون تھے؟","👴","Hazrat Abdul Muttalib",["Hazrat Abu Talib","Hazrat Abbas","Hazrat Hashim"],"His grandfather was Abdul Muttalib.","آپ ﷺ کے دادا حضرت عبدالمطلب تھے۔"),
("Who raised the Holy Prophet ﷺ after his grandfather?","دادا کے بعد حضور ﷺ کی پرورش کس نے کی؟","🤝","Hazrat Abu Talib",["Hazrat Hamza","Hazrat Abbas","Hazrat Abu Bakr"],"His uncle Abu Talib raised him.","آپ ﷺ کے چچا ابو طالب نے پرورش کی۔"),
("Who was the foster (wet) mother of the Holy Prophet ﷺ?","حضور ﷺ کی دائی ماں کون تھیں؟","🤱","Hazrat Halimah Sadia",["Hazrat Aminah","Hazrat Khadijah","Hazrat Aisha"],"Hazrat Halimah Sadia nursed him.","حضرت حلیمہ سعدیہ آپ ﷺ کی دائی ماں تھیں۔"),
("Who was the first wife of the Holy Prophet ﷺ?","حضور ﷺ کی پہلی زوجہ کون تھیں؟","🌷","Hazrat Khadijah (RA)",["Hazrat Aisha (RA)","Hazrat Hafsa (RA)","Hazrat Zainab (RA)"],"His first wife was Hazrat Khadijah (RA).","آپ ﷺ کی پہلی زوجہ حضرت خدیجہؓ تھیں۔"),
("Who was the beloved daughter of the Holy Prophet ﷺ, mother of Hasan and Husain?","حضرت حسنؓ و حسینؓ کی والدہ کون تھیں؟","🌹","Hazrat Fatimah (RA)",["Hazrat Ruqayyah (RA)","Hazrat Zainab (RA)","Hazrat Umm Kulthum (RA)"],"Hazrat Fatimah (RA) was their mother.","حضرت فاطمہؓ ان کی والدہ تھیں۔"),
("Who was the first Caliph of Islam?","اسلام کے پہلے خلیفہ کون تھے؟","👑","Hazrat Abu Bakr (RA)",["Hazrat Umar (RA)","Hazrat Usman (RA)","Hazrat Ali (RA)"],"Hazrat Abu Bakr (RA) was the first Caliph.","حضرت ابوبکرؓ پہلے خلیفہ تھے۔"),
("Who was the second Caliph of Islam?","اسلام کے دوسرے خلیفہ کون تھے؟","👑","Hazrat Umar (RA)",["Hazrat Abu Bakr (RA)","Hazrat Usman (RA)","Hazrat Ali (RA)"],"Hazrat Umar (RA) was the second Caliph.","حضرت عمرؓ دوسرے خلیفہ تھے۔"),
("Who was the third Caliph of Islam?","اسلام کے تیسرے خلیفہ کون تھے؟","👑","Hazrat Usman (RA)",["Hazrat Umar (RA)","Hazrat Abu Bakr (RA)","Hazrat Ali (RA)"],"Hazrat Usman (RA) was the third Caliph.","حضرت عثمانؓ تیسرے خلیفہ تھے۔"),
("Who was the fourth Caliph of Islam?","اسلام کے چوتھے خلیفہ کون تھے؟","👑","Hazrat Ali (RA)",["Hazrat Usman (RA)","Hazrat Umar (RA)","Hazrat Abu Bakr (RA)"],"Hazrat Ali (RA) was the fourth Caliph.","حضرت علیؓ چوتھے خلیفہ تھے۔"),
("Who is known as 'Ghani' for his generosity?","سخاوت کی وجہ سے کس صحابی کو غنی کہا جاتا ہے؟","💎","Hazrat Usman (RA)",["Hazrat Umar (RA)","Hazrat Bilal (RA)","Hazrat Ali (RA)"],"Hazrat Usman (RA) is called Ghani.","حضرت عثمانؓ کو غنی کہا جاتا ہے۔"),
("Who was given the title 'Siddiq'?","کس صحابی کو صدیق کا لقب ملا؟","⭐","Hazrat Abu Bakr (RA)",["Hazrat Umar (RA)","Hazrat Usman (RA)","Hazrat Ali (RA)"],"Hazrat Abu Bakr (RA) is As-Siddiq.","حضرت ابوبکرؓ کو صدیق کا لقب ملا۔"),
("Who was given the title 'Farooq'?","کس صحابی کو فاروق کا لقب ملا؟","⚖️","Hazrat Umar (RA)",["Hazrat Abu Bakr (RA)","Hazrat Usman (RA)","Hazrat Ali (RA)"],"Hazrat Umar (RA) is Al-Farooq.","حضرت عمرؓ کو فاروق کا لقب ملا۔"),
("Who was the first Muezzin of Islam?","اسلام کے پہلے مؤذن کون تھے؟","📢","Hazrat Bilal (RA)",["Hazrat Ali (RA)","Hazrat Hamza (RA)","Hazrat Zaid (RA)"],"Hazrat Bilal (RA) gave the first Azan.","حضرت بلالؓ اسلام کے پہلے مؤذن تھے۔"),
("Who is called 'Sayyid-ush-Shuhada' (leader of martyrs) of Uhud?","غزوۂ احد کے سید الشہداء کون ہیں؟","🛡️","Hazrat Hamza (RA)",["Hazrat Bilal (RA)","Hazrat Khalid (RA)","Hazrat Zaid (RA)"],"Hazrat Hamza (RA) is called Sayyid-ush-Shuhada.","حضرت حمزہؓ سید الشہداء ہیں۔"),
("Who is called 'Saifullah' (Sword of Allah)?","سیف اللہ (اللہ کی تلوار) کسے کہا جاتا ہے؟","⚔️","Hazrat Khalid bin Waleed (RA)",["Hazrat Hamza (RA)","Hazrat Ali (RA)","Hazrat Umar (RA)"],"Hazrat Khalid bin Waleed (RA) is Saifullah.","حضرت خالد بن ولیدؓ کو سیف اللہ کہا جاتا ہے۔"),
("In which year (CE) did the Hijrah to Madinah happen?","ہجرتِ مدینہ کس عیسوی سال میں ہوئی؟","🐪","622",["610","570","632"],"The Hijrah was in 622 CE.","ہجرت 622 عیسوی میں ہوئی۔"),
("In which year (CE) was the Holy Prophet ﷺ born?","حضور ﷺ کس عیسوی سال میں پیدا ہوئے؟","🌙","570",["610","622","632"],"He ﷺ was born in 570 CE, the Year of the Elephant.","آپ ﷺ 570 عیسوی، عام الفیل میں پیدا ہوئے۔"),
("Which cave did the Prophet ﷺ and Abu Bakr (RA) hide in during Hijrah?","ہجرت میں حضور ﷺ اور حضرت ابوبکرؓ کس غار میں ٹھہرے؟","⛰️","Cave Thawr",["Cave Hira","Cave Uhud","Cave Badr"],"They stayed in Cave Thawr.","وہ غارِ ثور میں ٹھہرے۔"),
("Which was the first battle (Ghazwa) of Islam?","اسلام کا پہلا غزوہ کون سا تھا؟","🛡️","Battle of Badr",["Battle of Uhud","Battle of Khandaq","Battle of Hunain"],"The first battle was Badr.","پہلا غزوہ غزوۂ بدر تھا۔"),
("How many Muslims fought in the Battle of Badr?","غزوۂ بدر میں کتنے مسلمان تھے؟","🛡️","313",["1000","700","3000"],"313 Muslims fought at Badr.","بدر میں 313 مسلمان تھے۔"),
("In which battle was a trench (khandaq) dug?","کس غزوے میں خندق کھودی گئی؟","⛏️","Battle of Khandaq (Ahzab)",["Battle of Badr","Battle of Uhud","Battle of Tabuk"],"The trench was dug in the Battle of Khandaq.","غزوۂ خندق میں خندق کھودی گئی۔"),
("Which Sahabi suggested digging the trench?","خندق کھودنے کا مشورہ کس صحابی نے دیا؟","💡","Hazrat Salman Farsi (RA)",["Hazrat Bilal (RA)","Hazrat Abu Bakr (RA)","Hazrat Zaid (RA)"],"Hazrat Salman Farsi (RA) suggested the trench.","حضرت سلمان فارسیؓ نے مشورہ دیا۔"),
("How many Kalimas are commonly taught to children?","بچوں کو عام طور پر کتنے کلمے سکھائے جاتے ہیں؟","📿","6",["4","5","7"],"Children learn 6 Kalimas.","بچوں کو چھ کلمے سکھائے جاتے ہیں۔"),
("What is the name of the first Kalima?","پہلے کلمے کا نام کیا ہے؟","☝️","Kalima Tayyibah",["Kalima Shahadat","Kalima Tamjeed","Kalima Tauheed"],"The first Kalima is Tayyibah.","پہلا کلمہ، کلمہ طیبہ ہے۔"),
("What is the name of the second Kalima?","دوسرے کلمے کا نام کیا ہے؟","☝️","Kalima Shahadat",["Kalima Tayyibah","Kalima Tamjeed","Kalima Istighfar"],"The second Kalima is Shahadat.","دوسرا کلمہ، کلمہ شہادت ہے۔"),
("What is the name of the third Kalima?","تیسرے کلمے کا نام کیا ہے؟","☝️","Kalima Tamjeed",["Kalima Tauheed","Kalima Shahadat","Kalima Radd-e-Kufr"],"The third Kalima is Tamjeed.","تیسرا کلمہ، کلمہ تمجید ہے۔"),
("What is the name of the fourth Kalima?","چوتھے کلمے کا نام کیا ہے؟","☝️","Kalima Tauheed",["Kalima Tamjeed","Kalima Istighfar","Kalima Tayyibah"],"The fourth Kalima is Tauheed.","چوتھا کلمہ، کلمہ توحید ہے۔"),
("What is the name of the fifth Kalima?","پانچویں کلمے کا نام کیا ہے؟","☝️","Kalima Istighfar",["Kalima Radd-e-Kufr","Kalima Tauheed","Kalima Shahadat"],"The fifth Kalima is Istighfar.","پانچواں کلمہ، کلمہ استغفار ہے۔"),
("What is the name of the sixth Kalima?","چھٹے کلمے کا نام کیا ہے؟","☝️","Kalima Radd-e-Kufr",["Kalima Istighfar","Kalima Tamjeed","Kalima Tayyibah"],"The sixth Kalima is Radd-e-Kufr.","چھٹا کلمہ، کلمہ ردِ کفر ہے۔"),
("How many major heavenly books are there?","بڑی آسمانی کتابیں کتنی ہیں؟","📚","4",["3","5","6"],"There are 4 major heavenly books.","چار بڑی آسمانی کتابیں ہیں۔"),
("Which book was revealed to Hazrat Musa (AS)?","حضرت موسیٰؑ پر کون سی کتاب نازل ہوئی؟","📜","Taurat",["Zabur","Injeel","Quran"],"Taurat was revealed to Hazrat Musa (AS).","حضرت موسیٰؑ پر تورات نازل ہوئی۔"),
("Which book was revealed to Hazrat Dawud (AS)?","حضرت داؤدؑ پر کون سی کتاب نازل ہوئی؟","📜","Zabur",["Taurat","Injeel","Quran"],"Zabur was revealed to Hazrat Dawud (AS).","حضرت داؤدؑ پر زبور نازل ہوئی۔"),
("Which book was revealed to Hazrat Isa (AS)?","حضرت عیسیٰؑ پر کون سی کتاب نازل ہوئی؟","📜","Injeel",["Taurat","Zabur","Quran"],"Injeel was revealed to Hazrat Isa (AS).","حضرت عیسیٰؑ پر انجیل نازل ہوئی۔"),
("Which book was revealed to Hazrat Muhammad ﷺ?","حضرت محمد ﷺ پر کون سی کتاب نازل ہوئی؟","📖","Quran",["Taurat","Zabur","Injeel"],"The Quran was revealed to Hazrat Muhammad ﷺ.","حضور ﷺ پر قرآن پاک نازل ہوا۔"),
("Who was the first Prophet and first human?","پہلے نبی اور پہلے انسان کون تھے؟","🌍","Hazrat Adam (AS)",["Hazrat Nuh (AS)","Hazrat Ibrahim (AS)","Hazrat Idris (AS)"],"Hazrat Adam (AS) was the first human and Prophet.","حضرت آدمؑ پہلے انسان اور نبی تھے۔"),
("Who is the last Prophet of Allah?","اللہ کے آخری نبی کون ہیں؟","🌙","Hazrat Muhammad ﷺ",["Hazrat Isa (AS)","Hazrat Musa (AS)","Hazrat Ibrahim (AS)"],"Hazrat Muhammad ﷺ is Khatam-un-Nabiyyin.","حضرت محمد ﷺ خاتم النبیین ہیں۔"),
("Which Prophet built the Ark (Kashti)?","کس نبی نے کشتی بنائی؟","🚢","Hazrat Nuh (AS)",["Hazrat Yunus (AS)","Hazrat Musa (AS)","Hazrat Hud (AS)"],"Hazrat Nuh (AS) built the Ark.","حضرت نوحؑ نے کشتی بنائی۔"),
("Which Prophet lived in the belly of a big fish?","کون سے نبی مچھلی کے پیٹ میں رہے؟","🐋","Hazrat Yunus (AS)",["Hazrat Nuh (AS)","Hazrat Musa (AS)","Hazrat Yusuf (AS)"],"Hazrat Yunus (AS) was in the fish.","حضرت یونسؑ مچھلی کے پیٹ میں رہے۔"),
("Which Prophet is called 'Khalilullah' (Friend of Allah)?","خلیل اللہ کس نبی کا لقب ہے؟","🔥","Hazrat Ibrahim (AS)",["Hazrat Musa (AS)","Hazrat Isa (AS)","Hazrat Adam (AS)"],"Hazrat Ibrahim (AS) is Khalilullah.","حضرت ابراہیمؑ خلیل اللہ ہیں۔"),
("Which Prophet is called 'Kalimullah' (spoke to Allah)?","کلیم اللہ کس نبی کا لقب ہے؟","⛰️","Hazrat Musa (AS)",["Hazrat Ibrahim (AS)","Hazrat Isa (AS)","Hazrat Nuh (AS)"],"Hazrat Musa (AS) is Kalimullah.","حضرت موسیٰؑ کلیم اللہ ہیں۔"),
("Which Prophet is called 'Ruhullah'?","روح اللہ کس نبی کا لقب ہے؟","🕊️","Hazrat Isa (AS)",["Hazrat Musa (AS)","Hazrat Yahya (AS)","Hazrat Ibrahim (AS)"],"Hazrat Isa (AS) is Ruhullah.","حضرت عیسیٰؑ روح اللہ ہیں۔"),
("Which Prophet could talk to birds and ants?","کون سے نبی پرندوں اور چیونٹیوں کی بات سمجھتے تھے؟","🐜","Hazrat Sulaiman (AS)",["Hazrat Dawud (AS)","Hazrat Yusuf (AS)","Hazrat Hud (AS)"],"Hazrat Sulaiman (AS) understood birds and ants.","حضرت سلیمانؑ پرندوں اور چیونٹیوں کی بات سمجھتے تھے۔"),
("Which Prophet was thrown into a well by his brothers?","کس نبی کو ان کے بھائیوں نے کنویں میں ڈالا؟","🌟","Hazrat Yusuf (AS)",["Hazrat Yaqub (AS)","Hazrat Yunus (AS)","Hazrat Ismail (AS)"],"Hazrat Yusuf (AS) was thrown into a well.","حضرت یوسفؑ کو کنویں میں ڈالا گیا۔"),
("Which Prophet is famous for great patience in illness?","کون سے نبی بیماری میں صبر کے لیے مشہور ہیں؟","💚","Hazrat Ayyub (AS)",["Hazrat Yunus (AS)","Hazrat Lut (AS)","Hazrat Saleh (AS)"],"Hazrat Ayyub (AS) is famous for patience.","حضرت ایوبؑ صبر کے لیے مشہور ہیں۔"),
("Which Prophet helped his father build the Kaaba?","کس نبی نے اپنے والد کے ساتھ کعبہ تعمیر کیا؟","🕋","Hazrat Ismail (AS)",["Hazrat Ishaq (AS)","Hazrat Yaqub (AS)","Hazrat Yusuf (AS)"],"Hazrat Ismail (AS) helped Hazrat Ibrahim (AS).","حضرت اسماعیلؑ نے حضرت ابراہیمؑ کے ساتھ کعبہ بنایا۔"),
("Which Prophet's miracle was a she-camel from a rock?","کس نبی کا معجزہ پتھر سے نکلنے والی اونٹنی تھی؟","🐪","Hazrat Saleh (AS)",["Hazrat Hud (AS)","Hazrat Shuaib (AS)","Hazrat Lut (AS)"],"The she-camel was the miracle of Hazrat Saleh (AS).","اونٹنی حضرت صالحؑ کا معجزہ تھی۔"),
("Which Prophet was the father of Hazrat Yusuf (AS)?","حضرت یوسفؑ کے والد کون تھے؟","👨‍👦","Hazrat Yaqub (AS)",["Hazrat Ishaq (AS)","Hazrat Ibrahim (AS)","Hazrat Ismail (AS)"],"Hazrat Yaqub (AS) was the father of Yusuf (AS).","حضرت یعقوبؑ حضرت یوسفؑ کے والد تھے۔"),
("Which Prophet's father was Hazrat Zakariya (AS)?","حضرت زکریاؑ کس نبی کے والد تھے؟","👶","Hazrat Yahya (AS)",["Hazrat Isa (AS)","Hazrat Musa (AS)","Hazrat Harun (AS)"],"Hazrat Zakariya (AS) was the father of Hazrat Yahya (AS).","حضرت زکریاؑ حضرت یحییٰؑ کے والد تھے۔"),
("Who was the brother and helper of Hazrat Musa (AS)?","حضرت موسیٰؑ کے بھائی اور مددگار کون تھے؟","🤝","Hazrat Harun (AS)",["Hazrat Yusha (AS)","Hazrat Shuaib (AS)","Hazrat Ilyas (AS)"],"Hazrat Harun (AS) was his brother.","حضرت ہارونؑ ان کے بھائی تھے۔"),
("How many Prophets are mentioned by name in the Quran?","قرآن پاک میں کتنے نبیوں کے نام آئے ہیں؟","📖","25",["40","12","99"],"25 Prophets are named in the Quran.","قرآن پاک میں 25 انبیاء کے نام آئے ہیں۔"),
("How many names of Allah are commonly counted (Asma-ul-Husna)?","اللہ کے کتنے نام مشہور ہیں (اسماء الحسنیٰ)؟","🌟","99",["100","114","50"],"There are 99 beautiful names commonly counted.","اللہ کے 99 نام مشہور ہیں۔"),
("What do we say before starting any work?","کوئی کام شروع کرنے سے پہلے کیا پڑھتے ہیں؟","🤲","Bismillah",["Alhamdulillah","SubhanAllah","Astaghfirullah"],"We say Bismillah before any work.","ہر کام سے پہلے بسم اللہ پڑھتے ہیں۔"),
("What do we say after sneezing?","چھینک کے بعد کیا کہتے ہیں؟","🤧","Alhamdulillah",["Bismillah","InshaAllah","MashaAllah"],"After sneezing we say Alhamdulillah.","چھینک کے بعد الحمدللہ کہتے ہیں۔"),
("What do we reply when someone says Alhamdulillah after sneezing?","جب کوئی چھینک کے بعد الحمدللہ کہے تو جواب میں کیا کہتے ہیں؟","🤧","Yarhamukallah",["Wa Alaikum Salam","JazakAllah","SubhanAllah"],"We reply Yarhamukallah.","جواب میں یرحمک اللہ کہتے ہیں۔"),
("What do we say when we plan to do something in the future?","آئندہ کوئی کام کرنے کا ارادہ ہو تو کیا کہتے ہیں؟","📅","InshaAllah",["MashaAllah","Alhamdulillah","Astaghfirullah"],"We say InshaAllah – if Allah wills.","ہم ان شاء اللہ کہتے ہیں۔"),
("What do we say when we see something beautiful?","کوئی خوبصورت چیز دیکھ کر کیا کہتے ہیں؟","🌺","MashaAllah",["InshaAllah","Astaghfirullah","Bismillah"],"We say MashaAllah.","ہم ماشاء اللہ کہتے ہیں۔"),
("What do we say to ask Allah for forgiveness?","اللہ سے معافی مانگنے کے لیے کیا کہتے ہیں؟","🤲","Astaghfirullah",["Alhamdulillah","SubhanAllah","Allahu Akbar"],"We say Astaghfirullah.","ہم استغفر اللہ کہتے ہیں۔"),
("What do we say to thank someone in Islam?","اسلام میں شکریہ کے لیے کیا کہتے ہیں؟","🙏","JazakAllah Khair",["Wa Alaikum Salam","InshaAllah","Bismillah"],"We say JazakAllah Khair.","ہم جزاک اللہ خیر کہتے ہیں۔"),
("What is the reply to 'Assalamu Alaikum'?","السلام علیکم کا جواب کیا ہے؟","👋","Wa Alaikum Assalam",["JazakAllah","Alhamdulillah","Bismillah"],"The reply is Wa Alaikum Assalam.","جواب ہے: وعلیکم السلام۔"),
("What is the call to prayer called?","نماز کے لیے بلانے کو کیا کہتے ہیں؟","📢","Azan",["Iqamah","Dua","Takbeer"],"The call to prayer is the Azan.","نماز کے بلاوے کو اذان کہتے ہیں۔"),
("What is washing before prayer called?","نماز سے پہلے ہاتھ منہ دھونے کو کیا کہتے ہیں؟","💧","Wudu",["Ghusl","Tayammum","Sajdah"],"Washing before prayer is Wudu.","اسے وضو کہتے ہیں۔"),
("What is dry ablution with clean dust called?","پاک مٹی سے وضو کو کیا کہتے ہیں؟","🏜️","Tayammum",["Wudu","Ghusl","Istinja"],"It is called Tayammum.","اسے تیمم کہتے ہیں۔"),
("How many Farz (obligatory acts) are in Wudu (Hanafi)?","وضو میں کتنے فرض ہیں؟","💧","4",["3","5","6"],"Wudu has 4 Farz.","وضو کے چار فرض ہیں۔"),
("Which night journey took the Prophet ﷺ to the heavens?","حضور ﷺ کا آسمانوں کا سفر کیا کہلاتا ہے؟","🌌","Miraj",["Hijrah","Badr","Hudaibiyah"],"The journey to the heavens is Miraj.","اس سفر کو معراج کہتے ہیں۔"),
("What was the name of the Prophet's ﷺ ride on the night of Miraj?","شبِ معراج حضور ﷺ کی سواری کا نام کیا تھا؟","✨","Buraq",["Qaswa","Duldul","Ababeel"],"The ride was Buraq.","سواری کا نام براق تھا۔"),
("In which Surah is the story of the elephants (Ashab-ul-Feel)?","اصحاب الفیل کا قصہ کس سورت میں ہے؟","🐘","Surah Al-Feel",["Surah Quraish","Surah Al-Kawthar","Surah An-Nas"],"It is in Surah Al-Feel.","یہ قصہ سورۃ الفیل میں ہے۔"),
("Which birds threw stones at Abraha's army?","کون سے پرندوں نے ابرہہ کی فوج پر کنکریاں پھینکیں؟","🐦","Ababeel",["Hudhud","Pigeons","Eagles"],"The Ababeel birds threw stones.","ابابیل پرندوں نے کنکریاں پھینکیں۔"),
("Which bird brought news to Hazrat Sulaiman (AS)?","کون سا پرندہ حضرت سلیمانؑ کے پاس خبر لایا؟","🐦","Hudhud (Hoopoe)",["Ababeel","Crow","Pigeon"],"The Hudhud brought news.","ہدہد خبر لایا۔"),
("Which Surah is equal to one third of the Quran in reward?","کون سی سورت ثواب میں تہائی قرآن کے برابر ہے؟","☝️","Surah Al-Ikhlas",["Surah Al-Fatihah","Surah Yasin","Surah Al-Kawthar"],"Surah Al-Ikhlas equals a third of the Quran.","سورۃ الاخلاص تہائی قرآن کے برابر ہے۔"),
("Which Surah is recited in every rakat of Namaz?","کون سی سورت ہر رکعت میں پڑھی جاتی ہے؟","🕌","Surah Al-Fatihah",["Surah Al-Ikhlas","Surah An-Nas","Surah Al-Asr"],"Al-Fatihah is recited in every rakat.","سورۃ الفاتحہ ہر رکعت میں پڑھی جاتی ہے۔"),
("What is the Arabic word for 'Allah is the Greatest'?","اللہ سب سے بڑا ہے کو عربی میں کیا کہتے ہیں؟","📿","Allahu Akbar",["SubhanAllah","Alhamdulillah","La ilaha illallah"],"Allahu Akbar means Allah is the Greatest.","اللہ اکبر کا مطلب ہے اللہ سب سے بڑا ہے۔"),
("What does 'SubhanAllah' mean?","سبحان اللہ کا کیا مطلب ہے؟","📿","Allah is Pure (Glory be to Allah)",["All praise is for Allah","Allah is the Greatest","I seek forgiveness"],"SubhanAllah means Glory be to Allah.","سبحان اللہ کا مطلب ہے اللہ پاک ہے۔"),
("What does 'Alhamdulillah' mean?","الحمدللہ کا کیا مطلب ہے؟","📿","All praise is for Allah",["Allah is Pure","Allah is the Greatest","If Allah wills"],"Alhamdulillah means all praise is for Allah.","الحمدللہ کا مطلب ہے سب تعریفیں اللہ کے لیے ہیں۔"),
("How many times is Tasbeeh-e-Fatimah 'SubhanAllah' said?","تسبیحِ فاطمہ میں سبحان اللہ کتنی بار پڑھتے ہیں؟","📿","33",["34","100","10"],"SubhanAllah 33, Alhamdulillah 33, Allahu Akbar 34.","سبحان اللہ 33، الحمدللہ 33، اللہ اکبر 34 بار۔"),
("How many times is 'Allahu Akbar' said in Tasbeeh-e-Fatimah?","تسبیحِ فاطمہ میں اللہ اکبر کتنی بار پڑھتے ہیں؟","📿","34",["33","100","11"],"Allahu Akbar is said 34 times.","اللہ اکبر 34 بار پڑھتے ہیں۔"),
("What is the night prayer after sleeping called?","سو کر اٹھنے کے بعد رات کی نماز کو کیا کہتے ہیں؟","🌌","Tahajjud",["Taraweeh","Ishraq","Witr"],"It is called Tahajjud.","اسے تہجد کہتے ہیں۔"),
("Which prayer has Witr after it?","وتر کس نماز کے ساتھ پڑھے جاتے ہیں؟","🌃","Isha",["Fajr","Asr","Maghrib"],"Witr is prayed with Isha.","وتر عشاء کے ساتھ پڑھے جاتے ہیں۔"),
("Which treaty was signed in 6 AH between Muslims and Quraish?","چھ ہجری میں مسلمانوں اور قریش کے درمیان کون سا معاہدہ ہوا؟","📜","Sulh Hudaibiyah",["Treaty of Madinah","Treaty of Taif","Treaty of Badr"],"It was the Treaty of Hudaibiyah.","یہ صلح حدیبیہ تھی۔"),
("In which Hijri year was Makkah conquered?","مکہ کس ہجری سال میں فتح ہوا؟","🏳️","8 AH",["2 AH","5 AH","10 AH"],"Makkah was conquered in 8 AH.","مکہ 8 ہجری میں فتح ہوا۔"),
("Where did the Prophet ﷺ give the Last Sermon (Khutbah Hajjatul Wida)?","حضور ﷺ نے خطبہ حجۃ الوداع کہاں دیا؟","⛰️","Mount Arafat",["Mount Uhud","Mount Hira","Mount Safa"],"The Last Sermon was given at Arafat.","خطبہ حجۃ الوداع میدانِ عرفات میں دیا۔"),
("Between which two hills do pilgrims walk (Sa'i)?","حاجی کن دو پہاڑیوں کے درمیان سعی کرتے ہیں؟","🚶","Safa and Marwah",["Uhud and Hira","Arafat and Mina","Thawr and Noor"],"Sa'i is between Safa and Marwah.","سعی صفا اور مروہ کے درمیان ہوتی ہے۔"),
("What is the blessed water of Makkah called?","مکہ کے مبارک پانی کو کیا کہتے ہیں؟","💧","Zamzam",["Kausar","Salsabeel","Tasneem"],"The blessed water is Zamzam.","مبارک پانی کو آبِ زمزم کہتے ہیں۔"),
("Walking around the Kaaba is called?","کعبہ کے گرد چکر لگانے کو کیا کہتے ہیں؟","🕋","Tawaf",["Sa'i","Ramy","Wuquf"],"It is called Tawaf.","اسے طواف کہتے ہیں۔"),
("How many rounds are made in Tawaf?","طواف میں کتنے چکر لگائے جاتے ہیں؟","🔄","7",["5","3","10"],"Tawaf has 7 rounds.","طواف کے سات چکر ہوتے ہیں۔"),
("Which month is the 'month of the Quran'?","کون سا مہینہ قرآن کا مہینہ کہلاتا ہے؟","📖","Ramadan",["Rajab","Shaban","Muharram"],"Ramadan is the month of the Quran.","رمضان قرآن کا مہینہ ہے۔"),
("What is the meal before dawn in Ramadan called?","روزے سے پہلے صبح کے کھانے کو کیا کہتے ہیں؟","🍽️","Sehri",["Iftar","Lunch","Dawat"],"It is called Sehri.","اسے سحری کہتے ہیں۔"),
("What is opening the fast at sunset called?","غروبِ آفتاب پر روزہ کھولنے کو کیا کہتے ہیں؟","🍉","Iftar",["Sehri","Fitrana","Zakat"],"It is called Iftar.","اسے افطار کہتے ہیں۔"),
("What charity is given before Eid-ul-Fitr prayer?","عید الفطر کی نماز سے پہلے کون سا صدقہ دیا جاتا ہے؟","🎁","Sadaqat-ul-Fitr (Fitrana)",["Zakat","Qurbani","Ushr"],"Fitrana is given before Eid prayer.","عید کی نماز سے پہلے فطرانہ دیا جاتا ہے۔"),
]
for q,qu,e,a,d,x,xu in F:
    B.add(q,qu,e,"",[a]+d,a,x,xu)
print("islamic", B.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/ISLAMIC_QURAN.json'))
