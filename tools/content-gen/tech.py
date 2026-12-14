from common import *
B = Bank("TECHNICAL_TECH", 400000)
EL = "Hydrogen H,Helium He,Lithium Li,Beryllium Be,Boron B,Carbon C,Nitrogen N,Oxygen O,Fluorine F,Neon Ne,Sodium Na,Magnesium Mg,Aluminium Al,Silicon Si,Phosphorus P,Sulfur S,Chlorine Cl,Argon Ar,Potassium K,Calcium Ca,Scandium Sc,Titanium Ti,Vanadium V,Chromium Cr,Manganese Mn,Iron Fe,Cobalt Co,Nickel Ni,Copper Cu,Zinc Zn".split(",")
EL = [(i+1,)+tuple(e.rsplit(" ",1)) for i,e in enumerate(EL)]
EXTRA = [(47,"Silver","Ag"),(79,"Gold","Au"),(50,"Tin","Sn"),(53,"Iodine","I"),(82,"Lead","Pb"),(80,"Mercury","Hg"),(78,"Platinum","Pt"),(92,"Uranium","U"),(74,"Tungsten","W"),(54,"Xenon","Xe"),(56,"Barium","Ba"),(88,"Radium","Ra"),(35,"Bromine","Br"),(36,"Krypton","Kr"),(86,"Radon","Rn"),(55,"Caesium","Cs")]
ALL = EL+EXTRA
nm=[e[1] for e in ALL]; sy=[e[2] for e in ALL]
for n,name,sym in ALL:
    B.add(f"What is the chemical symbol of {name}?", f"{name} کی کیمیائی علامت کیا ہے؟","⚗️",name,[sym]+pick(sy,sym,3),sym,f"The symbol of {name} is {sym}.",f"{name} کی علامت {sym} ہے۔")
    B.add(f"Which element has the symbol '{sym}'?", f"کس عنصر کی علامت '{sym}' ہے؟","🧪",sym,[name]+pick(nm,name,3),name,f"{sym} is {name}.",f"{sym} {name} کی علامت ہے۔")
    B.add(f"What is the atomic number of {name}?", f"{name} کا ایٹمی نمبر کیا ہے؟","⚛️",name,num_opts(n,4,lo=1) if n>4 else [n]+pick(list(range(1,9)),n,3),n,f"{name} has atomic number {n}.",f"{name} کا ایٹمی نمبر {n} ہے۔")
    B.add(f"Which element has atomic number {n}?", f"کس عنصر کا ایٹمی نمبر {n} ہے؟","🔢",f"Z = {n}",[name]+pick(nm,name,3),name,f"Atomic number {n} is {name}.",f"ایٹمی نمبر {n} {name} کا ہے۔")
INV = [("Telephone","Alexander Graham Bell","ٹیلی فون"),("Practical light bulb","Thomas Edison","بلب"),("Aeroplane","Wright Brothers","ہوائی جہاز"),("Radio","Guglielmo Marconi","ریڈیو"),("Printing press","Johannes Gutenberg","چھاپہ خانہ"),("Steam engine (improved)","James Watt","بھاپ کا انجن"),("World Wide Web","Tim Berners-Lee","ورلڈ وائڈ ویب"),("Analytical Engine (first computer design)","Charles Babbage","پہلا کمپیوٹر ڈیزائن"),("Dynamite","Alfred Nobel","ڈائنامائٹ"),("X-rays","Wilhelm Rontgen","ایکس رے"),("Smallpox vaccine","Edward Jenner","چیچک کی ویکسین"),("Penicillin","Alexander Fleming","پنسلین"),("Television","John Logie Baird","ٹیلی ویژن"),("Periodic Table","Dmitri Mendeleev","پیریاڈک ٹیبل"),("Laws of motion and gravity","Isaac Newton","حرکت اور کششِ ثقل کے قوانین"),("Theory of relativity","Albert Einstein","نظریۂ اضافیت"),("Theory of evolution","Charles Darwin","نظریۂ ارتقاء"),("Alternating current (AC) system","Nikola Tesla","اے سی بجلی"),("Electric battery","Alessandro Volta","بیٹری"),("Electromagnetic induction (dynamo)","Michael Faraday","ڈائنامو"),("Polio vaccine (injection)","Jonas Salk","پولیو ویکسین"),("Pasteurization","Louis Pasteur","پاسچرائزیشن"),("Radioactivity research (Radium)","Marie Curie","ریڈیم"),("Telescope astronomy (moons of Jupiter)","Galileo Galilei","دوربین سے فلکیات"),("Algebra (father of algebra)","Al-Khwarizmi","الجبرا"),("Optics and the camera obscura","Ibn al-Haytham","بصریات"),("The Canon of Medicine","Ibn Sina","القانون فی الطب"),("Modern surgery tools (Al-Tasrif)","Al-Zahrawi","سرجری کے آلات"),("Mobile phone (first handheld)","Martin Cooper","موبائل فون"),("Safety pin","Walter Hunt","سیفٹی پن"),("Sewing machine (practical)","Elias Howe","سلائی مشین"),("Microscope (early, observed microbes)","Antonie van Leeuwenhoek","خوردبین"),("Thermometer (mercury)","Daniel Fahrenheit","پارے کا تھرمامیٹر"),("Diesel engine","Rudolf Diesel","ڈیزل انجن"),("Motor car (first practical)","Karl Benz","موٹر کار"),("Helicopter (practical)","Igor Sikorsky","ہیلی کاپٹر"),("Braille script","Louis Braille","بریل"),("Morse code","Samuel Morse","مورس کوڈ"),("Gramophone (phonograph)","Thomas Edison","فونوگراف"),("Bicycle pedals","Kirkpatrick Macmillan","سائیکل کے پیڈل")]
invs = sorted(set(i[1] for i in INV))
for t,p,tu in INV:
    B.add(f"Who invented / discovered the {t.lower() if t[0].isupper() and t.split()[0] not in ('World','Theory','Laws','Periodic','The') else t}?", f"{tu} کس نے ایجاد / دریافت کیا؟","💡",tu,[p]+pick(invs,p,3),p,f"{p}: {t}.",f"{tu}: {p}")
    if p!="Thomas Edison":
        B.add(f"{p} is famous for which invention or discovery?", f"{p} کس ایجاد یا دریافت کے لیے مشہور ہیں؟","🏅",p,[t]+pick([x[0] for x in INV if x[1]!=p],t,3),t,f"{p}: {t}.",f"{p}: {tu}")
UN = [("Length","Metre (m)","لمبائی"),("Mass","Kilogram (kg)","کمیت"),("Time","Second (s)","وقت"),("Temperature","Kelvin (K)","درجہ حرارت"),("Electric current","Ampere (A)","برقی رو"),("Force","Newton (N)","قوت"),("Energy / Work","Joule (J)","توانائی"),("Power","Watt (W)","طاقت"),("Pressure","Pascal (Pa)","دباؤ"),("Voltage","Volt (V)","وولٹیج"),("Resistance","Ohm (Ω)","مزاحمت"),("Frequency","Hertz (Hz)","تعدد"),("Electric charge","Coulomb (C)","برقی چارج"),("Amount of substance","Mole (mol)","مادے کی مقدار"),("Brightness of light","Candela (cd)","روشنی کی شدت"),("Loudness of sound","Decibel (dB)","آواز کی بلندی")]
us=[u[1] for u in UN]
for q,u,qu in UN:
    B.add(f"What is the unit of {q.lower()}?", f"{qu} کی اکائی کیا ہے؟","📏",q,[u]+pick(us,u,3),u,f"The unit of {q.lower()} is the {u}.",f"{qu} کی اکائی {u} ہے۔")
    B.add(f"The {u} is the unit of what?", f"{u} کس چیز کی اکائی ہے؟","📐",u,[q]+pick([x[0] for x in UN],q,3),q,f"The {u} measures {q.lower()}.",f"{u} {qu} کی اکائی ہے۔")
AB = [("CPU","Central Processing Unit"),("RAM","Random Access Memory"),("ROM","Read Only Memory"),("USB","Universal Serial Bus"),("URL","Uniform Resource Locator"),("HTML","HyperText Markup Language"),("HTTP","HyperText Transfer Protocol"),("WWW","World Wide Web"),("PDF","Portable Document Format"),("GPS","Global Positioning System"),("AI","Artificial Intelligence"),("LED","Light Emitting Diode"),("LCD","Liquid Crystal Display"),("SIM","Subscriber Identity Module"),("SMS","Short Message Service"),("PC","Personal Computer"),("OS","Operating System"),("HDD","Hard Disk Drive"),("SSD","Solid State Drive"),("IT","Information Technology"),("ATM","Automated Teller Machine"),("DNA","Deoxyribonucleic Acid"),("NASA","National Aeronautics and Space Administration"),("SUPARCO","Space and Upper Atmosphere Research Commission"),("WHO","World Health Organization"),("UN","United Nations"),("UNICEF","United Nations Children's Fund"),("FIFA","Federation Internationale de Football Association"),("ICC","International Cricket Council"),("ISP","Internet Service Provider"),("LAN","Local Area Network"),("WAN","Wide Area Network"),("IP","Internet Protocol"),("JPEG","Joint Photographic Experts Group"),("VR","Virtual Reality"),("AR","Augmented Reality"),("CD","Compact Disc"),("DVD","Digital Versatile Disc"),("BIOS","Basic Input Output System"),("UPS","Uninterruptible Power Supply"),("CCTV","Closed-Circuit Television"),("MRI","Magnetic Resonance Imaging"),("ICU","Intensive Care Unit"),("GB","Gigabyte"),("MB","Megabyte"),("KB","Kilobyte"),("TB","Terabyte"),("GPU","Graphics Processing Unit"),("IoT","Internet of Things"),("QR (code)","Quick Response"),("PIN","Personal Identification Number"),("OTP","One-Time Password"),("NADRA","National Database and Registration Authority"),("CNIC","Computerized National Identity Card"),("WAPDA","Water and Power Development Authority"),("PTV","Pakistan Television")]
fulls=[a[1] for a in AB]; shorts=[a[0] for a in AB]
for s,f in AB:
    B.add(f"What does {s} stand for?", f"{s} کا پورا نام کیا ہے؟","💻",s,[f]+pick(fulls,f,3),f,f"{s} stands for {f}.",f"{s} کا مطلب ہے: {f}")
    B.add(f"What is the short form of '{f}'?", f"'{f}' کا مختصر نام کیا ہے؟","🔤",f,[s]+pick(shorts,s,3),s,f"{f} is {s}.",f"اس کا مختصر نام {s} ہے۔")
PL=["Mercury","Venus","Earth","Mars","Jupiter","Saturn","Uranus","Neptune"]
PU=["عطارد","زہرہ","زمین","مریخ","مشتری","زحل","یورینس","نیپچون"]
for i,p in enumerate(PL):
    B.add(f"Which planet is number {i+1} from the Sun?", f"سورج سے {i+1} نمبر سیارہ کون سا ہے؟","🪐",f"#{i+1}",[p]+pick(PL,p,3),p,f"Planet {i+1} from the Sun is {p}.",f"سورج سے {i+1} نمبر سیارہ {PU[i]} ہے۔")
    B.add(f"{p} is which planet from the Sun?", f"{PU[i]} سورج سے کون سے نمبر کا سیارہ ہے؟","☀️",p,[i+1]+pick(list(range(1,9)),i+1,3),i+1,f"{p} is planet number {i+1}.",f"{PU[i]} {i+1} نمبر سیارہ ہے۔")
    if i<7: B.add(f"Which planet comes after {p} (going away from the Sun)?", f"سورج سے دور جاتے ہوئے {PU[i]} کے بعد کون سا سیارہ ہے؟","🚀",p,[PL[i+1]]+pick(PL,PL[i+1],3),PL[i+1],f"After {p} comes {PL[i+1]}.",f"{PU[i]} کے بعد {PU[i+1]} ہے۔")
SF = [
("Which is the biggest planet?","سب سے بڑا سیارہ کون سا ہے؟","🪐","Jupiter",["Saturn","Earth","Neptune"]),
("Which planet is called the Red Planet?","سرخ سیارہ کسے کہتے ہیں؟","🔴","Mars",["Venus","Jupiter","Mercury"]),
("Which planet has beautiful rings?","کس سیارے کے خوبصورت حلقے مشہور ہیں؟","💍","Saturn",["Mars","Earth","Mercury"]),
("Which planet is closest to the Sun?","سورج کے سب سے قریب سیارہ کون سا ہے؟","☀️","Mercury",["Venus","Earth","Mars"]),
("Which is our home planet?","ہمارا گھر کون سا سیارہ ہے؟","🌍","Earth",["Mars","Venus","Jupiter"]),
("What is the natural satellite of the Earth?","زمین کا قدرتی سیارچہ کیا ہے؟","🌙","The Moon",["The Sun","Mars","A comet"]),
("How long does the Earth take to go around the Sun?","زمین سورج کے گرد کتنے دن میں چکر لگاتی ہے؟","🌍","About 365 days",["24 hours","30 days","7 days"]),
("How long does the Earth take to spin once?","زمین اپنے محور پر ایک چکر کتنے وقت میں لگاتی ہے؟","🔄","24 hours",["365 days","12 hours","1 week"]),
("What is the Sun?","سورج کیا ہے؟","☀️","A star",["A planet","A moon","A comet"]),
("What gas do we breathe in to live?","زندہ رہنے کے لیے ہم کون سی گیس سانس میں لیتے ہیں؟","🌬️","Oxygen",["Carbon dioxide","Nitrogen","Helium"]),
("What gas do plants take in from the air?","پودے ہوا سے کون سی گیس لیتے ہیں؟","🌿","Carbon dioxide",["Oxygen","Hydrogen","Helium"]),
("How do green plants make their food?","سبز پودے اپنی خوراک کیسے بناتے ہیں؟","🌱","Photosynthesis",["Digestion","Respiration","Evaporation"]),
("Which part of the plant makes food?","پودے کا کون سا حصہ خوراک بناتا ہے؟","🍃","Leaf",["Root","Stem","Flower"]),
("Which part of the plant takes water from soil?","پودے کا کون سا حصہ مٹی سے پانی لیتا ہے؟","🌱","Root",["Leaf","Flower","Fruit"]),
("What is the green colour in leaves called?","پتوں میں سبز رنگ کی چیز کو کیا کہتے ہیں؟","🍀","Chlorophyll",["Haemoglobin","Melanin","Glucose"]),
("What is the chemical formula of water?","پانی کا کیمیائی فارمولا کیا ہے؟","💧","H2O",["CO2","O2","NaCl"]),
("What is the formula of common salt?","عام نمک کا فارمولا کیا ہے؟","🧂","NaCl",["H2O","CO2","KCl"]),
("What is the formula of carbon dioxide?","کاربن ڈائی آکسائیڈ کا فارمولا کیا ہے؟","🫧","CO2",["CO","O2","H2O"]),
("At what temperature does water boil (at sea level)?","پانی کتنے درجے پر ابلتا ہے؟","♨️","100 °C",["0 °C","50 °C","212 °C"]),
("At what temperature does water freeze?","پانی کتنے درجے پر جمتا ہے؟","🧊","0 °C",["100 °C","10 °C","-10 °C"]),
("What are the three states of matter?","مادے کی تین حالتیں کون سی ہیں؟","🧊","Solid, Liquid, Gas",["Hot, Cold, Warm","Sun, Moon, Star","Iron, Wood, Water"]),
("Ice is which state of matter?","برف مادے کی کون سی حالت ہے؟","🧊","Solid",["Liquid","Gas","Plasma"]),
("Steam is which state of matter?","بھاپ مادے کی کون سی حالت ہے؟","♨️","Gas",["Solid","Liquid","Ice"]),
("Water changing into vapour is called?","پانی کا بھاپ بننا کیا کہلاتا ہے؟","☁️","Evaporation",["Condensation","Freezing","Melting"]),
("Vapour changing into water drops is called?","بھاپ کا پانی کے قطرے بننا کیا کہلاتا ہے؟","💧","Condensation",["Evaporation","Melting","Boiling"]),
("Which force pulls things down to the Earth?","کون سی قوت چیزوں کو زمین کی طرف کھینچتی ہے؟","🍎","Gravity",["Magnetism","Friction","Wind"]),
("Which force slows down a rolling ball?","کون سی قوت لڑھکتی گیند کو آہستہ کرتی ہے؟","⚽","Friction",["Gravity","Magnetism","Electricity"]),
("A magnet attracts which metal?","مقناطیس کس دھات کو کھینچتا ہے؟","🧲","Iron",["Copper","Gold","Aluminium"]),
("Which travels faster: light or sound?","روشنی تیز ہے یا آواز؟","⚡","Light",["Sound","Both same","Neither"]),
("What is the speed of light (approx.)?","روشنی کی رفتار تقریباً کتنی ہے؟","💡","300,000 km per second",["340 m per second","1,000 km per hour","3,000 km per second"]),
("What is the speed of sound in air (approx.)?","ہوا میں آواز کی رفتار تقریباً کتنی ہے؟","🔊","340 metres per second",["300,000 km per second","10 metres per second","3 km per second"]),
("What do we call materials that let electricity pass?","بجلی گزارنے والی چیزوں کو کیا کہتے ہیں؟","🔌","Conductors",["Insulators","Magnets","Mirrors"]),
("Rubber and plastic are good ...?","ربڑ اور پلاسٹک اچھے ... ہیں؟","🧤","Insulators",["Conductors","Magnets","Batteries"]),
("Which organ pumps blood in our body?","ہمارے جسم میں خون کون سا عضو پمپ کرتا ہے؟","❤️","Heart",["Lungs","Liver","Brain"]),
("Which organ helps us breathe?","سانس لینے میں کون سا عضو مدد کرتا ہے؟","🫁","Lungs",["Heart","Kidneys","Stomach"]),
("Which organ controls the whole body?","پورے جسم کو کون سا عضو کنٹرول کرتا ہے؟","🧠","Brain",["Heart","Liver","Lungs"]),
("Which organs clean our blood and make urine?","کون سے اعضاء خون صاف کر کے پیشاب بناتے ہیں؟","🫘","Kidneys",["Lungs","Heart","Eyes"]),
("Which is the largest organ of the body?","جسم کا سب سے بڑا عضو کون سا ہے؟","🧍","Skin",["Liver","Heart","Brain"]),
("Which is the largest internal organ?","جسم کے اندر سب سے بڑا عضو کون سا ہے؟","🩺","Liver",["Heart","Lungs","Stomach"]),
("How many bones does an adult human have?","بالغ انسان کے جسم میں کتنی ہڈیاں ہوتی ہیں؟","🦴","206",["300","106","256"]),
("How many teeth does an adult usually have?","بالغ انسان کے عام طور پر کتنے دانت ہوتے ہیں؟","🦷","32",["20","28","36"]),
("How many milk teeth does a child have?","بچے کے دودھ کے کتنے دانت ہوتے ہیں؟","🦷","20",["32","10","28"]),
("Which is the smallest bone in the body?","جسم کی سب سے چھوٹی ہڈی کون سی ہے؟","👂","Stapes (in the ear)",["Femur","Rib","Skull"]),
("Which is the longest bone in the body?","جسم کی سب سے لمبی ہڈی کون سی ہے؟","🦵","Femur (thigh bone)",["Stapes","Spine","Arm bone"]),
("What colour is blood because of haemoglobin?","ہیموگلوبن کی وجہ سے خون کا رنگ کیسا ہے؟","🩸","Red",["Blue","Green","Yellow"]),
("Which vitamin do we get from sunlight?","دھوپ سے کون سا وٹامن ملتا ہے؟","☀️","Vitamin D",["Vitamin C","Vitamin A","Vitamin B"]),
("Which vitamin is in oranges and lemons?","مالٹے اور لیموں میں کون سا وٹامن ہوتا ہے؟","🍊","Vitamin C",["Vitamin D","Vitamin K","Vitamin B12"]),
("Lack of Vitamin A can cause?","وٹامن اے کی کمی سے کیا ہو سکتا ہے؟","👁️","Night blindness",["Scurvy","Rickets","Cold"]),
("Lack of Vitamin C can cause?","وٹامن سی کی کمی سے کیا ہو سکتا ہے؟","🍋","Scurvy",["Rickets","Night blindness","Anaemia"]),
("Lack of Vitamin D can cause?","وٹامن ڈی کی کمی سے کیا ہو سکتا ہے؟","🦴","Rickets (weak bones)",["Scurvy","Night blindness","Fever"]),
("Which mineral is needed for strong bones and teeth?","مضبوط ہڈیوں اور دانتوں کے لیے کون سا معدنی جزو ضروری ہے؟","🥛","Calcium",["Iron","Sodium","Iodine"]),
("Which mineral is needed to make blood?","خون بنانے کے لیے کون سا معدنی جزو ضروری ہے؟","🩸","Iron",["Calcium","Iodine","Zinc"]),
("Which part of the computer is called its brain?","کمپیوٹر کا دماغ کسے کہتے ہیں؟","🖥️","CPU",["Monitor","Keyboard","Mouse"]),
("Which device is used to type?","ٹائپ کرنے کے لیے کون سا آلہ استعمال ہوتا ہے؟","⌨️","Keyboard",["Monitor","Speaker","Printer"]),
("Which device shows pictures on a computer?","کمپیوٹر پر تصویر کون سا آلہ دکھاتا ہے؟","🖥️","Monitor",["Keyboard","Mouse","Scanner"]),
("Which device prints on paper?","کاغذ پر چھاپنے کا آلہ کون سا ہے؟","🖨️","Printer",["Scanner","Monitor","Mouse"]),
("A keyboard is an ... device?","کی بورڈ کس قسم کا آلہ ہے؟","⌨️","Input",["Output","Storage","Power"]),
("A monitor is an ... device?","مانیٹر کس قسم کا آلہ ہے؟","🖥️","Output",["Input","Storage","Power"]),
("1 byte has how many bits?","ایک بائٹ میں کتنے بٹ ہوتے ہیں؟","💾","8",["2","10","16"]),
("1 kilobyte is about how many bytes?","ایک کلوبائٹ میں کتنے بائٹ ہوتے ہیں؟","💾","1024",["1000000","100","8"]),
("Computers understand which number system?","کمپیوٹر کون سا نمبر سسٹم سمجھتا ہے؟","🔢","Binary (0 and 1)",["Roman","Decimal only","Urdu digits"]),
("Which key makes capital letters for one letter?","ایک بڑا حرف لکھنے کے لیے کون سی کی دبائیں؟","⬆️","Shift",["Enter","Space","Delete"]),
("Which key starts a new line?","نئی لائن شروع کرنے کے لیے کون سی کی دبائیں؟","↩️","Enter",["Shift","Tab","Esc"]),
("What do we call harmful computer programs?","کمپیوٹر کو نقصان دینے والے پروگرام کو کیا کہتے ہیں؟","🦠","Virus (Malware)",["Browser","Website","Folder"]),
("What is a software to open websites called?","ویب سائٹ کھولنے والے سافٹ ویئر کو کیا کہتے ہیں؟","🌐","Web browser",["Spreadsheet","Antivirus","Compiler"]),
("Which simple machine is a see-saw?","سی سا کون سی سادہ مشین ہے؟","⚖️","Lever",["Pulley","Wheel and axle","Screw"]),
("Which simple machine helps lift water from a well with a rope?","کنویں سے رسی کے ذریعے پانی نکالنے کی سادہ مشین کون سی ہے؟","🪣","Pulley",["Lever","Wedge","Screw"]),
("A ramp is which simple machine?","ڈھلوان راستہ کون سی سادہ مشین ہے؟","📐","Inclined plane",["Pulley","Lever","Wheel"]),
("An axe blade is which simple machine?","کلہاڑی کا پھل کون سی سادہ مشین ہے؟","🪓","Wedge",["Pulley","Lever","Screw"]),
("Which energy does a solar panel use?","سولر پینل کون سی توانائی استعمال کرتا ہے؟","☀️","Sunlight (solar energy)",["Wind","Coal","Water"]),
("Which energy does a windmill use?","پون چکی کون سی توانائی استعمال کرتی ہے؟","🌬️","Wind energy",["Solar energy","Nuclear energy","Coal"]),
("Electricity made from falling water is called?","گرتے پانی سے بننے والی بجلی کو کیا کہتے ہیں؟","💧","Hydroelectricity",["Solar power","Wind power","Thermal power"]),
("What does a thermometer measure?","تھرمامیٹر کیا ناپتا ہے؟","🌡️","Temperature",["Weight","Speed","Time"]),
("What does a barometer measure?","بیرومیٹر کیا ناپتا ہے؟","🌦️","Air pressure",["Temperature","Rain","Speed"]),
("What does a speedometer measure?","سپیڈومیٹر کیا ناپتا ہے؟","🚗","Speed",["Distance","Fuel","Temperature"]),
("Which instrument is used to see tiny germs?","باریک جراثیم دیکھنے کے لیے کون سا آلہ ہے؟","🔬","Microscope",["Telescope","Periscope","Stethoscope"]),
("Which instrument is used to see stars?","ستارے دیکھنے کے لیے کون سا آلہ ہے؟","🔭","Telescope",["Microscope","Thermometer","Barometer"]),
("Which instrument do doctors use to hear the heartbeat?","ڈاکٹر دل کی دھڑکن سننے کے لیے کیا استعمال کرتے ہیں؟","🩺","Stethoscope",["Thermometer","Microscope","Syringe"]),
("Which instrument shows direction (North)?","کون سا آلہ سمت (شمال) بتاتا ہے؟","🧭","Compass",["Clock","Ruler","Barometer"]),
("Which animal is a mammal that can fly?","کون سا ممالیہ جانور اڑ سکتا ہے؟","🦇","Bat",["Penguin","Ostrich","Hen"]),
("Which animals lay eggs and have feathers?","انڈے دینے والے اور پروں والے جانور کیا کہلاتے ہیں؟","🐦","Birds",["Mammals","Fish","Insects"]),
("Animals that eat only plants are called?","صرف پودے کھانے والے جانور کیا کہلاتے ہیں؟","🐄","Herbivores",["Carnivores","Omnivores","Insectivores"]),
("Animals that eat only meat are called?","صرف گوشت کھانے والے جانور کیا کہلاتے ہیں؟","🦁","Carnivores",["Herbivores","Omnivores","Producers"]),
("Animals that eat both plants and meat are called?","پودے اور گوشت دونوں کھانے والے جانور کیا کہلاتے ہیں؟","🐻","Omnivores",["Herbivores","Carnivores","Plants"]),
("Which gas makes up most of the air?","ہوا میں سب سے زیادہ کون سی گیس ہے؟","🌬️","Nitrogen",["Oxygen","Carbon dioxide","Hydrogen"]),
("Which gas is used to fill party balloons so they float?","پارٹی غبارے اڑانے کے لیے کون سی گیس بھری جاتی ہے؟","🎈","Helium",["Oxygen","Nitrogen","Carbon dioxide"]),
("Which layer protects Earth from harmful sun rays?","کون سی تہہ زمین کو سورج کی نقصان دہ شعاعوں سے بچاتی ہے؟","🛡️","Ozone layer",["Cloud layer","Soil layer","Ice layer"]),
("What is the centre of an atom called?","ایٹم کے مرکز کو کیا کہتے ہیں؟","⚛️","Nucleus",["Electron","Shell","Orbit"]),
("Which particle of an atom has a negative charge?","ایٹم کا کون سا ذرہ منفی چارج رکھتا ہے؟","➖","Electron",["Proton","Neutron","Nucleus"]),
("Which particle of an atom has a positive charge?","ایٹم کا کون سا ذرہ مثبت چارج رکھتا ہے؟","➕","Proton",["Electron","Neutron","Photon"]),
("What do we call the smallest unit of life?","زندگی کی سب سے چھوٹی اکائی کیا ہے؟","🔬","Cell",["Atom","Organ","Tissue"]),
("What is the hardest natural substance?","سب سے سخت قدرتی چیز کون سی ہے؟","💎","Diamond",["Iron","Gold","Glass"]),
("Which metal is liquid at room temperature?","کون سی دھات کمرے کے درجہ حرارت پر مائع ہوتی ہے؟","🌡️","Mercury",["Iron","Silver","Copper"]),
("Rainbow forms when sunlight passes through?","قوسِ قزح کب بنتی ہے جب دھوپ گزرے؟","🌈","Raindrops",["Clouds only","Dust","Smoke"]),
("What do we call a shape with 3 sides?","تین اطراف والی شکل کو کیا کہتے ہیں؟","🔺","Triangle",["Square","Pentagon","Circle"]),
("What do we call a shape with 5 sides?","پانچ اطراف والی شکل کو کیا کہتے ہیں؟","⬠","Pentagon",["Hexagon","Square","Octagon"]),
("What do we call a shape with 6 sides?","چھ اطراف والی شکل کو کیا کہتے ہیں؟","⬡","Hexagon",["Pentagon","Octagon","Triangle"]),
("What do we call a shape with 8 sides?","آٹھ اطراف والی شکل کو کیا کہتے ہیں؟","🛑","Octagon",["Hexagon","Pentagon","Decagon"]),
]
for q,qu,e,a,d in SF:
    B.add(q,qu,e,"",[a]+d,a,f"The answer is {a}.",f"صحیح جواب: {a}")
# conversions
CONV = [("metres","centimetres","میٹر","سینٹی میٹر",100,range(1,41)),("kilometres","metres","کلومیٹر","میٹر",1000,range(1,31)),("kilograms","grams","کلوگرام","گرام",1000,range(1,31)),("hours","minutes","گھنٹے","منٹ",60,range(1,25)),("minutes","seconds","منٹ","سیکنڈ",60,range(1,31)),("days","hours","دن","گھنٹے",24,range(1,21)),("weeks","days","ہفتے","دن",7,range(1,31)),("litres","millilitres","لیٹر","ملی لیٹر",1000,range(1,21)),("dozens","items","درجن","چیزیں",12,range(1,21)),("years","months","سال","مہینے",12,range(1,21)),("centimetres","millimetres","سینٹی میٹر","ملی میٹر",10,range(1,31))]
for a,b,au,bu,f,rg in CONV:
    for n in rg:
        ans=n*f
        opts=[ans, ans+f, max(f, ans-f) if ans-f!=ans else ans+2*f, n*(10 if f!=10 else 100)]
        opts=list(dict.fromkeys(opts))
        while len(opts)<4: opts.append(opts[-1]+f)
        if len(set(opts))<4: continue
        B.add(f"How many {b} are in {n} {a if n>1 else a[:-1] if a!='dozens' else 'dozen'}?", f"{n} {au} میں کتنے {bu} ہوتے ہیں؟","📏",f"{n} {a}",opts[:4],ans,f"{n} × {f} = {ans} {b}.",f"{n} × {f} = {ans} {bu}")
for a,b,au,bu,f,rg in CONV:
    for n in rg:
        tot=n*f
        opts=list(dict.fromkeys([n,n+1,n*2 if n>1 else n+2,max(1,n-1) if n>1 else n+3]))
        if len(opts)<4: continue
        B.add(f"{tot} {b} make how many {a}?", f"{tot} {bu} کتنے {au} کے برابر ہیں؟","🔁",f"{tot} {b}",opts,n,f"{tot} ÷ {f} = {n} {a}.",f"{tot} ÷ {f} = {n} {au}")
print("tech", B.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/TECHNICAL_TECH.json'))
