from common import *
B = Bank("GENERAL_KNOWLEDGE", 300000)
# country, capital, continent, currency(or "")
C = """Afghanistan|Kabul|Asia|Afghani
Albania|Tirana|Europe|Lek
Algeria|Algiers|Africa|Algerian Dinar
Andorra|Andorra la Vella|Europe|
Angola|Luanda|Africa|Kwanza
Argentina|Buenos Aires|South America|Argentine Peso
Armenia|Yerevan|Asia|Dram
Australia|Canberra|Oceania|Australian Dollar
Austria|Vienna|Europe|
Azerbaijan|Baku|Asia|Manat
Bahrain|Manama|Asia|Bahraini Dinar
Bangladesh|Dhaka|Asia|Taka
Belarus|Minsk|Europe|Belarusian Ruble
Belgium|Brussels|Europe|
Bhutan|Thimphu|Asia|Ngultrum
Bolivia|Sucre|South America|Boliviano
Bosnia and Herzegovina|Sarajevo|Europe|
Botswana|Gaborone|Africa|Pula
Brazil|Brasilia|South America|Real
Brunei|Bandar Seri Begawan|Asia|Brunei Dollar
Bulgaria|Sofia|Europe|Lev
Burkina Faso|Ouagadougou|Africa|
Cambodia|Phnom Penh|Asia|Riel
Cameroon|Yaounde|Africa|
Canada|Ottawa|North America|Canadian Dollar
Chad|N'Djamena|Africa|
Chile|Santiago|South America|Chilean Peso
China|Beijing|Asia|Yuan (Renminbi)
Colombia|Bogota|South America|Colombian Peso
Costa Rica|San Jose|North America|Colon
Croatia|Zagreb|Europe|
Cuba|Havana|North America|Cuban Peso
Cyprus|Nicosia|Europe|
Czech Republic|Prague|Europe|Koruna
Denmark|Copenhagen|Europe|Danish Krone
Djibouti|Djibouti|Africa|
Ecuador|Quito|South America|
Egypt|Cairo|Africa|Egyptian Pound
Estonia|Tallinn|Europe|
Ethiopia|Addis Ababa|Africa|Birr
Fiji|Suva|Oceania|Fijian Dollar
Finland|Helsinki|Europe|
France|Paris|Europe|Euro
Gabon|Libreville|Africa|
Georgia|Tbilisi|Asia|Lari
Germany|Berlin|Europe|Euro
Ghana|Accra|Africa|Cedi
Greece|Athens|Europe|
Guatemala|Guatemala City|North America|Quetzal
Guinea|Conakry|Africa|
Hungary|Budapest|Europe|Forint
Iceland|Reykjavik|Europe|Icelandic Krona
India|New Delhi|Asia|Indian Rupee
Indonesia|Jakarta|Asia|Rupiah
Iran|Tehran|Asia|Rial
Iraq|Baghdad|Asia|Iraqi Dinar
Ireland|Dublin|Europe|
Italy|Rome|Europe|
Jamaica|Kingston|North America|Jamaican Dollar
Japan|Tokyo|Asia|Yen
Jordan|Amman|Asia|Jordanian Dinar
Kazakhstan|Astana|Asia|Tenge
Kenya|Nairobi|Africa|Kenyan Shilling
Kuwait|Kuwait City|Asia|Kuwaiti Dinar
Kyrgyzstan|Bishkek|Asia|Som
Laos|Vientiane|Asia|Kip
Latvia|Riga|Europe|
Lebanon|Beirut|Asia|Lebanese Pound
Libya|Tripoli|Africa|Libyan Dinar
Lithuania|Vilnius|Europe|
Luxembourg|Luxembourg|Europe|
Madagascar|Antananarivo|Africa|Ariary
Malaysia|Kuala Lumpur|Asia|Ringgit
Maldives|Male|Asia|Rufiyaa
Mali|Bamako|Africa|
Malta|Valletta|Europe|
Mauritania|Nouakchott|Africa|Ouguiya
Mauritius|Port Louis|Africa|Mauritian Rupee
Mexico|Mexico City|North America|Mexican Peso
Moldova|Chisinau|Europe|
Monaco|Monaco|Europe|
Mongolia|Ulaanbaatar|Asia|Tugrik
Montenegro|Podgorica|Europe|
Morocco|Rabat|Africa|Moroccan Dirham
Mozambique|Maputo|Africa|Metical
Myanmar|Naypyidaw|Asia|Kyat
Namibia|Windhoek|Africa|
Nepal|Kathmandu|Asia|Nepalese Rupee
Netherlands|Amsterdam|Europe|
New Zealand|Wellington|Oceania|New Zealand Dollar
Nicaragua|Managua|North America|Cordoba
Niger|Niamey|Africa|
Nigeria|Abuja|Africa|Naira
North Korea|Pyongyang|Asia|
North Macedonia|Skopje|Europe|
Norway|Oslo|Europe|Norwegian Krone
Oman|Muscat|Asia|Omani Rial
Pakistan|Islamabad|Asia|Pakistani Rupee
Panama|Panama City|North America|Balboa
Papua New Guinea|Port Moresby|Oceania|Kina
Paraguay|Asuncion|South America|Guarani
Peru|Lima|South America|Sol
Philippines|Manila|Asia|Philippine Peso
Poland|Warsaw|Europe|Zloty
Portugal|Lisbon|Europe|
Qatar|Doha|Asia|Qatari Riyal
Romania|Bucharest|Europe|Leu
Russia|Moscow|Europe|Russian Ruble
Rwanda|Kigali|Africa|
Saudi Arabia|Riyadh|Asia|Saudi Riyal
Senegal|Dakar|Africa|
Serbia|Belgrade|Europe|Serbian Dinar
Singapore|Singapore|Asia|Singapore Dollar
Slovakia|Bratislava|Europe|
Slovenia|Ljubljana|Europe|
Somalia|Mogadishu|Africa|
South Africa|Pretoria|Africa|Rand
South Korea|Seoul|Asia|Won
Spain|Madrid|Europe|
Sri Lanka|Colombo|Asia|Sri Lankan Rupee
Sudan|Khartoum|Africa|
Sweden|Stockholm|Europe|Swedish Krona
Switzerland|Bern|Europe|Swiss Franc
Syria|Damascus|Asia|Syrian Pound
Tajikistan|Dushanbe|Asia|Somoni
Tanzania|Dodoma|Africa|Tanzanian Shilling
Thailand|Bangkok|Asia|Baht
Tunisia|Tunis|Africa|Tunisian Dinar
Turkey|Ankara|Asia|Turkish Lira
Turkmenistan|Ashgabat|Asia|Manat
Uganda|Kampala|Africa|Ugandan Shilling
Ukraine|Kyiv|Europe|Hryvnia
United Arab Emirates|Abu Dhabi|Asia|UAE Dirham
United Kingdom|London|Europe|Pound Sterling
United States|Washington, D.C.|North America|US Dollar
Uruguay|Montevideo|South America|
Uzbekistan|Tashkent|Asia|Som
Venezuela|Caracas|South America|Bolivar
Vietnam|Hanoi|Asia|Dong
Yemen|Sana'a|Asia|Yemeni Rial
Zambia|Lusaka|Africa|Kwacha
Zimbabwe|Harare|Africa|
Ivory Coast|Yamoussoukro|Africa|
Eritrea|Asmara|Africa|Nakfa
Burundi|Gitega|Africa|
Sierra Leone|Freetown|Africa|Leone
Liberia|Monrovia|Africa|Liberian Dollar
Malawi|Lilongwe|Africa|
Lesotho|Maseru|Africa|Loti
Eswatini|Mbabane|Africa|Lilangeni
Gambia|Banjul|Africa|Dalasi
Togo|Lome|Africa|
Benin|Porto-Novo|Africa|
Congo (Republic)|Brazzaville|Africa|
DR Congo|Kinshasa|Africa|Congolese Franc
Central African Republic|Bangui|Africa|
South Sudan|Juba|Africa|
Equatorial Guinea|Malabo|Africa|
Cape Verde|Praia|Africa|
Seychelles|Victoria|Africa|Seychellois Rupee
Comoros|Moroni|Africa|
Honduras|Tegucigalpa|North America|Lempira
El Salvador|San Salvador|North America|
Haiti|Port-au-Prince|North America|Gourde
Dominican Republic|Santo Domingo|North America|
Bahamas|Nassau|North America|
Barbados|Bridgetown|North America|
Trinidad and Tobago|Port of Spain|North America|
Belize|Belmopan|North America|
Guyana|Georgetown|South America|
Suriname|Paramaribo|South America|
Samoa|Apia|Oceania|Tala
Tonga|Nuku'alofa|Oceania|Pa'anga
Vanuatu|Port Vila|Oceania|Vatu
Solomon Islands|Honiara|Oceania|
Kiribati|Tarawa|Oceania|
Timor-Leste|Dili|Asia|
Israel|Jerusalem|Asia|
Palestine|East Jerusalem|Asia|
Vatican City|Vatican City|Europe|"""
rows = [r.split("|") for r in C.strip().split("\n")]
rows = [r for r in rows if r[0] not in ("Israel","Palestine")]  # avoid disputed capitals
caps = [r[1] for r in rows]; names = [r[0] for r in rows]
CONT = ["Asia","Africa","Europe","North America","South America","Oceania"]
CU = {"Asia":"ایشیا","Africa":"افریقہ","Europe":"یورپ","North America":"شمالی امریکہ","South America":"جنوبی امریکہ","Oceania":"اوشیانیا (آسٹریلیا)"}
for n,c,co,cur in rows:
    if n != c:
        B.add(f"What is the capital of {n}?", f"{n} کا دارالحکومت کون سا شہر ہے؟", "🏛️", n, [c]+pick(caps,c,3), c, f"The capital of {n} is {c}.", f"{n} کا دارالحکومت {c} ہے۔")
        B.add(f"{c} is the capital of which country?", f"{c} کس ملک کا دارالحکومت ہے؟", "🌍", c, [n]+pick(names,n,3), n, f"{c} is the capital of {n}.", f"{c} {n} کا دارالحکومت ہے۔")
    B.add(f"{n} is in which continent?", f"{n} کس براعظم میں ہے؟", "🗺️", n, [co]+pick(CONT,co,3), co, f"{n} is in {co}.", f"{n} {CU[co]} میں ہے۔")
    if cur:
        curs = sorted(set(r[3] for r in rows if r[3]))
        B.add(f"What is the currency of {n}?", f"{n} کی کرنسی کیا ہے؟", "💱", n, [cur]+pick(curs,cur,3), cur, f"The currency of {n} is the {cur}.", f"{n} کی کرنسی {cur} ہے۔")
# animals
BABY = [("Cat","Kitten","بلی","بلونگڑا"),("Dog","Puppy","کتا","پلا"),("Cow","Calf","گائے","بچھڑا"),("Horse","Foal","گھوڑا","بچھیرا"),("Sheep","Lamb","بھیڑ","میمنا"),("Goat","Kid","بکری","میمنا (بکری کا بچہ)"),("Lion","Cub","شیر","شیر کا بچہ"),("Bear","Cub","ریچھ","ریچھ کا بچہ"),("Duck","Duckling","بطخ","بطخ کا بچہ"),("Hen","Chick","مرغی","چوزہ"),("Frog","Tadpole","مینڈک","ٹیڈپول"),("Butterfly","Caterpillar","تتلی","سنڈی"),("Kangaroo","Joey","کینگرو","جوئی"),("Swan","Cygnet","ہنس","ہنس کا بچہ"),("Goose","Gosling","راج ہنس","گوزلنگ"),("Deer","Fawn","ہرن","ہرن کا بچہ"),("Eagle","Eaglet","عقاب","عقاب کا بچہ"),("Owl","Owlet","الو","الو کا بچہ"),("Pig","Piglet","سور","سور کا بچہ"),("Elephant","Calf","ہاتھی","ہاتھی کا بچہ"),("Whale","Calf","وہیل","وہیل کا بچہ"),("Fish","Fry","مچھلی","مچھلی کا بچہ"),("Rabbit","Kit (Bunny)","خرگوش","خرگوش کا بچہ"),("Tiger","Cub","چیتا (ٹائیگر)","ٹائیگر کا بچہ"),("Camel","Calf","اونٹ","اونٹ کا بچہ"),("Donkey","Foal","گدھا","گدھے کا بچہ"),("Mosquito","Larva","مچھر","لاروا"),("Spider","Spiderling","مکڑی","مکڑی کا بچہ"),("Turkey","Poult","ٹرکی","ٹرکی کا بچہ"),("Pigeon","Squab","کبوتر","کبوتر کا بچہ")]
babies = sorted(set(b[1] for b in BABY))
for a,b,au,bu in BABY:
    B.add(f"What is a baby {a.lower()} called?", f"{au} کے بچے کو انگریزی میں کیا کہتے ہیں؟", "🍼", a, [b]+pick(babies,b,3), b, f"A baby {a.lower()} is called a {b.lower()}.", f"{au} کے بچے کو {b} کہتے ہیں۔")
    if b not in ("Cub","Calf","Foal"):
        B.add(f"A {b.lower()} is the baby of which animal?", f"{b} کس جانور کا بچہ ہے؟", "🐾", b, [a]+pick([x[0] for x in BABY],a,3), a, f"A {b.lower()} is a baby {a.lower()}.", f"{b} {au} کا بچہ ہے۔")
SOUND = [("Dog","barks","بھونکتا ہے"),("Cat","meows","میاؤں کرتی ہے"),("Cow","moos","ڈکارتی ہے"),("Lion","roars","دھاڑتا ہے"),("Horse","neighs","ہنہناتا ہے"),("Donkey","brays","ڈھینچوں کرتا ہے"),("Sheep","bleats","ممیاتی ہے"),("Duck","quacks","کواں کواں کرتی ہے"),("Snake","hisses","پھنکارتا ہے"),("Owl","hoots","ہو ہو کرتا ہے"),("Crow","caws","کائیں کائیں کرتا ہے"),("Elephant","trumpets","چنگھاڑتا ہے"),("Frog","croaks","ٹرٹراتا ہے"),("Bee","buzzes","بھنبھناتی ہے"),("Pigeon","coos","غٹرغوں کرتا ہے"),("Wolf","howls","ہواں ہواں کرتا ہے"),("Rooster","crows","ککڑوں کوں کرتا ہے"),("Mouse","squeaks","چیں چیں کرتا ہے"),("Monkey","chatters","خوخیاتا ہے"),("Parrot","talks","باتیں کرتا ہے"),("Bird","chirps","چہچہاتا ہے"),("Pig","grunts","خرخراتا ہے")]
snds = [s[1] for s in SOUND]
for a,s,su in SOUND:
    B.add(f"What sound does a {a.lower()} make? A {a.lower()} ...", f"{a} کیسی آواز نکالتا ہے؟", "🔊", a, [s]+pick(snds,s,3), s, f"A {a.lower()} {s}.", f"{a} {su}۔")
    B.add(f"Which animal {s}?", f"کون سا جانور '{s}' کرتا ہے؟", "👂", s, [a]+pick([x[0] for x in SOUND],a,3), a, f"A {a.lower()} {s}.", f"{a} {su}۔")
HOME = [("Bird","Nest","گھونسلا"),("Bee","Hive","چھتا"),("Lion","Den","کچھار"),("Horse","Stable","اصطبل"),("Cow","Shed (Byre)","باڑہ"),("Dog","Kennel","کینل"),("Spider","Web","جالا"),("Rabbit","Burrow","بل"),("Fish","Water","پانی"),("Pig","Sty","باڑا"),("Ant","Anthill","بل (چیونٹیوں کا گھر)"),("Hen","Coop","ڈربہ"),("Monkey","Tree","درخت"),("Sheep","Pen (Fold)","باڑہ"),("Eagle","Eyrie","اونچا گھونسلا"),("Fox","Den (Earth)","بھٹ"),("Snail","Shell","خول"),("Beaver","Lodge","لاج"),("Mouse","Hole","بل"),("Tiger","Lair","کچھار")]
for a,h,hu in HOME:
    B.add(f"Where does a {a.lower()} live?", f"{a} کہاں رہتا ہے؟", "🏠", a, [h]+pick([x[1] for x in HOME],h,3), h, f"A {a.lower()} lives in a {h.lower()}.", f"{a} {hu} میں رہتا ہے۔")
GRP = [("Fish","School","مچھلیوں کا غول"),("Lions","Pride","شیروں کا گروہ"),("Wolves","Pack","بھیڑیوں کا غول"),("Bees","Swarm","مکھیوں کا جھنڈ"),("Cows","Herd","گایوں کا ریوڑ"),("Sheep","Flock","بھیڑوں کا گلہ"),("Birds","Flock","پرندوں کا جھنڈ"),("Ants","Colony","چیونٹیوں کی کالونی"),("Puppies","Litter","پلوں کا گچھا"),("Crows","Murder","کووں کا جھنڈ"),("Owls","Parliament","الوؤں کا گروہ"),("Monkeys","Troop","بندروں کا ٹولہ"),("Elephants","Herd","ہاتھیوں کا جھنڈ"),("Geese","Gaggle","ہنسوں کا جھنڈ"),("Camels","Caravan","اونٹوں کا قافلہ"),("Grapes","Bunch","انگوروں کا گچھا"),("Flowers","Bouquet","پھولوں کا گلدستہ"),("Stars","Galaxy (Constellation)","ستاروں کا جھرمٹ"),("Soldiers","Army","فوجیوں کا لشکر"),("Ships","Fleet","جہازوں کا بیڑا"),("Keys","Bunch","چابیوں کا گچھا")]
for a,g,gu in GRP:
    B.add(f"A group of {a.lower()} is called a ...", f"{a} کے گروہ کو انگریزی میں کیا کہتے ہیں؟", "👥", a, [g]+pick(sorted(set(x[1] for x in GRP)),g,3), g, f"A group of {a.lower()} is a {g.lower()}.", f"اسے {g} کہتے ہیں ({gu})۔")
REC = [
("Which is the largest ocean?","سب سے بڑا سمندر کون سا ہے؟","🌊","Pacific Ocean",["Atlantic Ocean","Indian Ocean","Arctic Ocean"]),
("Which is the smallest ocean?","سب سے چھوٹا سمندر کون سا ہے؟","🧊","Arctic Ocean",["Indian Ocean","Pacific Ocean","Atlantic Ocean"]),
("Which is the longest river in the world?","دنیا کا سب سے لمبا دریا کون سا ہے؟","🌊","Nile",["Amazon","Indus","Yangtze"]),
("Which is the highest mountain in the world?","دنیا کا سب سے اونچا پہاڑ کون سا ہے؟","🏔️","Mount Everest",["K2","Nanga Parbat","Kilimanjaro"]),
("Which is the largest hot desert in the world?","دنیا کا سب سے بڑا گرم صحرا کون سا ہے؟","🏜️","Sahara",["Thar","Gobi","Kalahari"]),
("Which is the largest country by area?","رقبے میں سب سے بڑا ملک کون سا ہے؟","🗺️","Russia",["China","Canada","USA"]),
("Which is the smallest country in the world?","دنیا کا سب سے چھوٹا ملک کون سا ہے؟","🏰","Vatican City",["Monaco","Maldives","Bahrain"]),
("Which is the largest continent?","سب سے بڑا براعظم کون سا ہے؟","🌏","Asia",["Africa","Europe","Antarctica"]),
("Which is the smallest continent?","سب سے چھوٹا براعظم کون سا ہے؟","🦘","Australia (Oceania)",["Europe","Antarctica","South America"]),
("Which is the coldest continent?","سب سے ٹھنڈا براعظم کون سا ہے؟","🐧","Antarctica",["Europe","Asia","North America"]),
("How many continents are there?","کتنے براعظم ہیں؟","🌍","7",["5","6","8"]),
("How many oceans are there?","کتنے سمندر (اوشن) ہیں؟","🌊","5",["4","7","3"]),
("Which is the fastest land animal?","زمین پر سب سے تیز دوڑنے والا جانور کون سا ہے؟","🐆","Cheetah",["Lion","Horse","Deer"]),
("Which is the largest animal in the world?","دنیا کا سب سے بڑا جانور کون سا ہے؟","🐋","Blue Whale",["Elephant","Giraffe","Shark"]),
("Which is the largest land animal?","خشکی کا سب سے بڑا جانور کون سا ہے؟","🐘","Elephant",["Rhino","Hippo","Giraffe"]),
("Which is the tallest animal?","سب سے لمبا جانور کون سا ہے؟","🦒","Giraffe",["Camel","Elephant","Horse"]),
("Which is the largest bird?","سب سے بڑا پرندہ کون سا ہے؟","🐦","Ostrich",["Eagle","Peacock","Swan"]),
("Which is the smallest bird?","سب سے چھوٹا پرندہ کون سا ہے؟","🐦","Hummingbird",["Sparrow","Parrot","Robin"]),
("Which bird cannot fly but runs fast?","کون سا پرندہ اڑ نہیں سکتا مگر تیز دوڑتا ہے؟","🏃","Ostrich",["Eagle","Pigeon","Crow"]),
("Which animal is called the 'Ship of the Desert'?","صحرا کا جہاز کسے کہتے ہیں؟","🐪","Camel",["Horse","Donkey","Elephant"]),
("Which animal is called the 'King of the Jungle'?","جنگل کا بادشاہ کسے کہتے ہیں؟","🦁","Lion",["Tiger","Elephant","Bear"]),
("Which animal has black and white stripes?","کس جانور پر کالی سفید دھاریاں ہوتی ہیں؟","🦓","Zebra",["Panda","Cow","Horse"]),
("Which animal changes its colour?","کون سا جانور رنگ بدلتا ہے؟","🦎","Chameleon",["Frog","Snake","Rabbit"]),
("Which animal carries its home on its back?","کون سا جانور اپنا گھر پیٹھ پر اٹھائے پھرتا ہے؟","🐌","Snail",["Rabbit","Frog","Ant"]),
("Which insect makes honey?","کون سا کیڑا شہد بناتا ہے؟","🐝","Honey bee",["Butterfly","Ant","Mosquito"]),
("Which insect makes silk?","کون سا کیڑا ریشم بناتا ہے؟","🐛","Silkworm",["Bee","Ant","Beetle"]),
("How many legs does an insect have?","کیڑے کی کتنی ٹانگیں ہوتی ہیں؟","🐞","6",["4","8","10"]),
("How many legs does a spider have?","مکڑی کی کتنی ٹانگیں ہوتی ہیں؟","🕷️","8",["6","4","10"]),
("How many days are in a week?","ہفتے میں کتنے دن ہوتے ہیں؟","📅","7",["5","6","10"]),
("How many months are in a year?","سال میں کتنے مہینے ہوتے ہیں؟","🗓️","12",["10","11","13"]),
("How many days are in a normal year?","عام سال میں کتنے دن ہوتے ہیں؟","🗓️","365",["366","360","354"]),
("How many days are in a leap year?","لیپ سال میں کتنے دن ہوتے ہیں؟","🗓️","366",["365","360","364"]),
("How many hours are in a day?","ایک دن میں کتنے گھنٹے ہوتے ہیں؟","⏰","24",["12","20","60"]),
("How many minutes are in an hour?","ایک گھنٹے میں کتنے منٹ ہوتے ہیں؟","⏱️","60",["100","30","24"]),
("How many seconds are in a minute?","ایک منٹ میں کتنے سیکنڈ ہوتے ہیں؟","⏱️","60",["100","30","12"]),
("Which is the first month of the year?","سال کا پہلا مہینہ کون سا ہے؟","🗓️","January",["March","December","June"]),
("Which is the last month of the year?","سال کا آخری مہینہ کون سا ہے؟","🗓️","December",["November","January","October"]),
("Which month has 28 or 29 days?","کس مہینے میں 28 یا 29 دن ہوتے ہیں؟","🗓️","February",["January","April","June"]),
("What colour do you get by mixing blue and yellow?","نیلا اور پیلا ملانے سے کون سا رنگ بنتا ہے؟","🎨","Green",["Orange","Purple","Brown"]),
("What colour do you get by mixing red and yellow?","لال اور پیلا ملانے سے کون سا رنگ بنتا ہے؟","🎨","Orange",["Green","Purple","Pink"]),
("What colour do you get by mixing red and blue?","لال اور نیلا ملانے سے کون سا رنگ بنتا ہے؟","🎨","Purple",["Green","Orange","Brown"]),
("What colour do you get by mixing red and white?","لال اور سفید ملانے سے کون سا رنگ بنتا ہے؟","🎨","Pink",["Orange","Purple","Grey"]),
("What colour do you get by mixing black and white?","کالا اور سفید ملانے سے کون سا رنگ بنتا ہے؟","🎨","Grey",["Pink","Brown","Blue"]),
("How many colours are in a rainbow?","قوسِ قزح میں کتنے رنگ ہوتے ہیں؟","🌈","7",["5","6","8"]),
("Which are the three primary colours?","تین بنیادی رنگ کون سے ہیں؟","🎨","Red, Blue, Yellow",["Red, Green, Pink","Black, White, Grey","Orange, Purple, Green"]),
("Which country has the most people in the world?","دنیا میں سب سے زیادہ آبادی کس ملک کی ہے؟","👨‍👩‍👧","India",["China","USA","Pakistan"]),
("Which is the tallest building in the world?","دنیا کی سب سے اونچی عمارت کون سی ہے؟","🏙️","Burj Khalifa",["Eiffel Tower","Empire State Building","Shanghai Tower"]),
("In which city is the Eiffel Tower?","ایفل ٹاور کس شہر میں ہے؟","🗼","Paris",["London","Rome","New York"]),
("In which country are the Great Pyramids of Giza?","اہرامِ مصر کس ملک میں ہیں؟","🔺","Egypt",["Mexico","Iraq","Sudan"]),
("In which country is the Great Wall?","دیوارِ چین کس ملک میں ہے؟","🧱","China",["Japan","Mongolia","India"]),
("In which country is the Taj Mahal?","تاج محل کس ملک میں ہے؟","🕌","India",["Pakistan","Iran","Bangladesh"]),
("In which city is the Statue of Liberty?","مجسمہ آزادی کس شہر میں ہے؟","🗽","New York",["Washington, D.C.","Paris","London"]),
("In which city is Big Ben?","بگ بین کس شہر میں ہے؟","🕰️","London",["Paris","Berlin","Dublin"]),
("Which country is known as the 'Land of the Rising Sun'?","چڑھتے سورج کی سرزمین کسے کہتے ہیں؟","🌅","Japan",["China","Korea","Thailand"]),
("Which is the largest rainforest?","سب سے بڑا برساتی جنگل کون سا ہے؟","🌳","Amazon",["Congo","Sundarbans","Black Forest"]),
("How many players are in a cricket team?","کرکٹ ٹیم میں کتنے کھلاڑی ہوتے ہیں؟","🏏","11",["10","12","9"]),
("How many players are in a football team on the field?","فٹ بال ٹیم کے میدان میں کتنے کھلاڑی ہوتے ہیں؟","⚽","11",["10","9","12"]),
("How many players are in a hockey team on the field?","ہاکی ٹیم کے میدان میں کتنے کھلاڑی ہوتے ہیں؟","🏑","11",["10","9","6"]),
("How many rings are on the Olympic flag?","اولمپک جھنڈے پر کتنے دائرے ہیں؟","⭕","5",["4","6","7"]),
("Which is the hottest planet?","سب سے گرم سیارہ کون سا ہے؟","🔥","Venus",["Mercury","Mars","Jupiter"]),
("Who was the first person to walk on the Moon?","چاند پر سب سے پہلے کس نے قدم رکھا؟","🌕","Neil Armstrong",["Yuri Gagarin","Buzz Aldrin","Michael Collins"]),
("Who was the first human in space?","خلا میں جانے والا پہلا انسان کون تھا؟","🚀","Yuri Gagarin",["Neil Armstrong","Buzz Aldrin","John Glenn"]),
("Which is the largest island in the world?","دنیا کا سب سے بڑا جزیرہ کون سا ہے؟","🏝️","Greenland",["Madagascar","Sri Lanka","Borneo"]),
("Which organization works for peace among all countries?","کون سی تنظیم سب ملکوں میں امن کے لیے کام کرتی ہے؟","🇺🇳","United Nations (UN)",["FIFA","NASA","ICC"]),
("Where is the headquarters of the United Nations?","اقوامِ متحدہ کا ہیڈکوارٹر کہاں ہے؟","🏢","New York",["Geneva","London","Paris"]),
("Which is the largest lake in the world?","دنیا کی سب سے بڑی جھیل کون سی ہے؟","🏞️","Caspian Sea",["Lake Superior","Lake Victoria","Manchar Lake"]),
("Which is the deepest ocean trench?","سمندر کی سب سے گہری کھائی کون سی ہے؟","🌊","Mariana Trench",["Java Trench","Puerto Rico Trench","Tonga Trench"]),
("Which animal sleeps hanging upside down?","کون سا جانور الٹا لٹک کر سوتا ہے؟","🦇","Bat",["Owl","Monkey","Parrot"]),
("Which animal is known for its long memory and trunk?","کون سا جانور اپنی سونڈ اور یادداشت کے لیے مشہور ہے؟","🐘","Elephant",["Giraffe","Camel","Horse"]),
("Which fruit is called the 'King of Fruits'?","پھلوں کا بادشاہ کسے کہتے ہیں؟","🥭","Mango",["Apple","Banana","Grapes"]),
("Which vegetable makes us cry when we cut it?","کون سی سبزی کاٹنے پر آنسو آتے ہیں؟","🧅","Onion",["Potato","Carrot","Tomato"]),
("Which vegetable is orange and good for the eyes?","کون سی نارنجی سبزی آنکھوں کے لیے اچھی ہے؟","🥕","Carrot",["Potato","Cabbage","Peas"]),
]
for q,qu,e,a,d in REC:
    B.add(q,qu,e,"",[a]+d,a,f"The answer is {a}.",f"صحیح جواب: {a}")
# days in month
DM=[("January",31),("February","28 or 29"),("March",31),("April",30),("May",31),("June",30),("July",31),("August",31),("September",30),("October",31),("November",30),("December",31)]
MU=["جنوری","فروری","مارچ","اپریل","مئی","جون","جولائی","اگست","ستمبر","اکتوبر","نومبر","دسمبر"]
for i,(m,d) in enumerate(DM):
    B.add(f"How many days are in {m}?", f"{MU[i]} میں کتنے دن ہوتے ہیں؟","🗓️",m,[str(d)]+[x for x in ["30","31","28 or 29","32"] if x!=str(d)][:3],str(d),f"{m} has {d} days.",f"{MU[i]} میں {d} دن ہوتے ہیں۔")
    B.add(f"Which month comes after {m}?", f"{MU[i]} کے بعد کون سا مہینہ آتا ہے؟","📅",m,[DM[(i+1)%12][0]]+pick([x[0] for x in DM],DM[(i+1)%12][0],3),DM[(i+1)%12][0],f"After {m} comes {DM[(i+1)%12][0]}.",f"{MU[i]} کے بعد {MU[(i+1)%12]} آتا ہے۔")
    B.add(f"Which month comes before {m}?", f"{MU[i]} سے پہلے کون سا مہینہ آتا ہے؟","📅",m,[DM[i-1][0]]+pick([x[0] for x in DM],DM[i-1][0],3),DM[i-1][0],f"Before {m} comes {DM[i-1][0]}.",f"{MU[i]} سے پہلے {MU[i-1]} آتا ہے۔")
    B.add(f"Which is month number {i+1} of the year?", f"سال کا {i+1} واں مہینہ کون سا ہے؟","🗓️",f"#{i+1}",[m]+pick([x[0] for x in DM],m,3),m,f"Month {i+1} is {m}.",f"{i+1} واں مہینہ {MU[i]} ہے۔")
DW=["Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"]; DWU=["پیر","منگل","بدھ","جمعرات","جمعہ","ہفتہ","اتوار"]
for i,d in enumerate(DW):
    for k in range(1,8):
        j=(i+k)%7
        B.add(f"If today is {d}, what day will it be after {k} day{'s' if k>1 else ''}?", f"اگر آج {DWU[i]} ہے تو {k} دن بعد کون سا دن ہوگا؟","📆",d,[DW[j]]+pick(DW,DW[j],3),DW[j],f"{k} day(s) after {d} is {DW[j]}.",f"{DWU[i]} کے {k} دن بعد {DWU[j]} ہوگا۔")
for i,d in enumerate(DW):
    B.add(f"Which day comes after {d}?", f"{DWU[i]} کے بعد کون سا دن آتا ہے؟","📆",d,[DW[(i+1)%7]]+pick(DW,DW[(i+1)%7],3),DW[(i+1)%7],f"After {d} comes {DW[(i+1)%7]}.",f"{DWU[i]} کے بعد {DWU[(i+1)%7]} آتا ہے۔")
    B.add(f"Which day comes before {d}?", f"{DWU[i]} سے پہلے کون سا دن آتا ہے؟","📆",d,[DW[i-1]]+pick(DW,DW[i-1],3),DW[i-1],f"Before {d} comes {DW[i-1]}.",f"{DWU[i]} سے پہلے {DWU[i-1]} آتا ہے۔")
    B.add(f"If yesterday was {d}, what day is tomorrow?", f"اگر کل (گزرا ہوا) {DWU[i]} تھا تو آنے والا کل کون سا دن ہوگا؟","🤔",d,[DW[(i+2)%7]]+pick(DW,DW[(i+2)%7],3),DW[(i+2)%7],f"Tomorrow is {DW[(i+2)%7]}.",f"آنے والا کل {DWU[(i+2)%7]} ہوگا۔")
LANG=[("Saudi Arabia","Arabic"),("Iran","Persian (Farsi)"),("China","Chinese (Mandarin)"),("Japan","Japanese"),("France","French"),("Germany","German"),("Spain","Spanish"),("Brazil","Portuguese"),("Turkey","Turkish"),("Russia","Russian"),("Bangladesh","Bengali"),("Italy","Italian"),("South Korea","Korean"),("Thailand","Thai"),("Egypt","Arabic"),("Mexico","Spanish"),("Argentina","Spanish"),("Portugal","Portuguese"),("Netherlands","Dutch"),("Greece","Greek"),("Indonesia","Indonesian"),("Malaysia","Malay"),("Nepal","Nepali"),("Vietnam","Vietnamese"),("Poland","Polish"),("Sweden","Swedish"),("Ethiopia","Amharic"),("United Kingdom","English"),("United States","English"),("Australia","English"),("Pakistan","Urdu"),("Afghanistan","Pashto and Dari"),("Tanzania","Swahili"),("Ukraine","Ukrainian"),("Norway","Norwegian"),("Finland","Finnish"),("Hungary","Hungarian")]
ls=sorted(set(l for _,l in LANG))
for c,l in LANG:
    B.add(f"Which is the main language of {c}?", f"{c} کی بڑی زبان کون سی ہے؟","🗣️",c,[l]+pick(ls,l,3),l,f"The main language of {c} is {l}.",f"{c} کی بڑی زبان {l} ہے۔")
print("gk", B.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/GENERAL_KNOWLEDGE.json'))
