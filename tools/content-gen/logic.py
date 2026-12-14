from common import *
import string, math
L = Bank("LOGIC_BRAIN", 800000)
A = Bank("ARMY_IQ", 900000)
AZ = string.ascii_uppercase
def series_q(bank, seq, ans, rule_en, rule_ur, emoji="🧠", spread=None):
    shown = ", ".join(str(x) for x in seq) + ", ?"
    return bank.add(f"What comes next? {shown}", f"اگلا عدد کون سا ہوگا؟ {shown}", emoji, shown,
                    num_opts(ans, spread or max(2, abs(ans)//6+2)), ans, f"Rule: {rule_en}. Answer {ans}.", f"اصول: {rule_ur}۔ جواب {ans}۔",
                    spoken=f"What comes next? {', '.join(str(x) for x in seq)}, and then?", spoken_ur=f"اگلا عدد بتائیں: {'، '.join(str(x) for x in seq)}")
# ---- kids logic: simple series
for d in range(1,11):
    for s in range(0,31,1):
        if len(L.items)>330: break
        seq=[s+d*k for k in range(4)]
        series_q(L, seq, s+4*d, f"add {d} each time", f"ہر بار {d} جمع کریں")
for d in range(1,6):
    for s in range(30,60,2):
        seq=[s-d*k for k in range(4)]
        series_q(L, seq, s-4*d, f"subtract {d} each time", f"ہر بار {d} تفریق کریں")
# odd one out
CATS = {"Fruit":["🍎 Apple","🍌 Banana","🍇 Grapes","🥭 Mango","🍊 Orange","🍐 Pear","🍓 Strawberry","🍉 Watermelon","🍒 Cherry","🍍 Pineapple"],
"Animal":["🐶 Dog","🐱 Cat","🐄 Cow","🐐 Goat","🦁 Lion","🐘 Elephant","🐴 Horse","🐒 Monkey","🐰 Rabbit","🐻 Bear"],
"Vehicle":["🚗 Car","🚌 Bus","🚂 Train","✈️ Plane","🚲 Bicycle","🚢 Ship","🚚 Truck","🏍️ Motorbike","🚁 Helicopter","🛺 Rickshaw"],
"Colour":["🔴 Red","🔵 Blue","🟢 Green","🟡 Yellow","🟣 Purple","🟠 Orange colour","⚫ Black","⚪ White","🟤 Brown","🩷 Pink"],
"Shape":["⚪ Circle","🔺 Triangle","⬛ Square","▭ Rectangle","⭐ Star shape","❤️ Heart shape","🔷 Diamond shape","⬠ Pentagon"],
"Body part":["👁️ Eye","👂 Ear","👃 Nose","✋ Hand","🦶 Foot","🦷 Tooth","💪 Arm","🦵 Leg"],
"Vegetable":["🥕 Carrot","🥔 Potato","🧅 Onion","🍅 Tomato","🥒 Cucumber","🥬 Cabbage","🧄 Garlic","🌽 Corn"],
"Bird":["🐦 Sparrow","🦜 Parrot","🦅 Eagle","🦉 Owl","🦆 Duck","🐔 Hen","🦚 Peacock","🕊️ Pigeon"],
"Sea animal":["🐟 Fish","🐋 Whale","🐬 Dolphin","🐙 Octopus","🦀 Crab","🦈 Shark","🐢 Sea turtle","🦑 Squid"],
"Clothes":["👕 Shirt","👖 Trousers","🧦 Socks","🧢 Cap","👗 Dress","🧥 Coat","🧣 Scarf","🧤 Gloves"],
"Stationery":["✏️ Pencil","🖊️ Pen","📏 Ruler","📒 Notebook","✂️ Scissors","🖍️ Crayon","📎 Paper clip","🧽 Eraser"],
"Kitchen item":["🍳 Pan","🥄 Spoon","🍴 Fork","🔪 Knife","🍽️ Plate","🫖 Kettle","🥣 Bowl","☕ Cup"]}
CU = {"Fruit":"پھل","Animal":"جانور","Vehicle":"سواری","Colour":"رنگ","Shape":"شکل","Body part":"جسم کا حصہ","Vegetable":"سبزی","Bird":"پرندہ","Sea animal":"سمندری جانور","Clothes":"کپڑے","Stationery":"اسٹیشنری","Kitchen item":"باورچی خانے کی چیز"}
keys=list(CATS)
cnt=0
for c in keys:
    for o in keys:
        if c==o or (c,o) in (("Animal","Bird"),("Bird","Animal"),("Animal","Sea animal"),("Sea animal","Animal"),("Fruit","Vegetable"),("Vegetable","Fruit"),("Colour","Fruit"),("Fruit","Colour")): continue
        for k in range(3):
            three=R.sample(CATS[c],3); odd=R.choice(CATS[o])
            L.add(f"Which one is the odd one out? ({' , '.join(sorted(three+[odd]))})", f"ان میں سے کون سا مختلف ہے؟", "🔍", f"3 are {c}s", three+[odd], odd, f"{odd} is not a {c.lower()}.", f"{odd} {CU[c]} نہیں ہے، باقی سب {CU[c]} ہیں۔")
            three=R.sample(CATS[c],3); odd=R.choice(CATS[o])
            L.add(f"Which of these is a {o.lower()}?", f"ان میں سے کون سا {CU[o]} ہے؟", "🤔", "", three+[odd], odd, f"{odd} is a {o.lower()}.", f"{odd} {CU[o]} ہے۔")
# letter series kids
for step in (1,2,3):
    for s in range(0,26-4*step):
        seq=[AZ[s+step*k] for k in range(4)]; ans=AZ[s+4*step]
        L.add(f"Which letter comes next? {', '.join(seq)}, ?", f"اگلا حرف کون سا ہوگا؟ {', '.join(seq)}","🔤",", ".join(seq)+", ?",[ans]+pick(list(AZ),ans,3),ans,f"Skip {step-1} letter(s) each time." if step>1 else "Letters in ABC order.",f"جواب {ans}۔")
# bigger / smaller
for k in range(140):
    nums=R.sample(range(1,100),4)
    big=max(nums); sm=min(nums)
    L.add(f"Which number is the BIGGEST? {', '.join(map(str,nums))}", f"سب سے بڑا عدد کون سا ہے؟","🐘","",nums,big,f"{big} is the biggest.",f"سب سے بڑا عدد {big} ہے۔")
    nums=R.sample(range(1,100),4); sm=min(nums)
    L.add(f"Which number is the SMALLEST? {', '.join(map(str,nums))}", f"سب سے چھوٹا عدد کون سا ہے؟","🐜","",nums,sm,f"{sm} is the smallest.",f"سب سے چھوٹا عدد {sm} ہے۔")
# analogies kids
AN=[("Bird","Fly","Fish","Swim"),("Cow","Milk","Hen","Egg"),("Day","Sun","Night","Moon"),("Hand","Glove","Foot","Sock"),("Eye","See","Ear","Hear"),("Dog","Puppy","Cat","Kitten"),("Hot","Summer","Cold","Winter"),("Pen","Write","Knife","Cut"),("Bee","Hive","Bird","Nest"),("Car","Road","Ship","Sea"),("Doctor","Hospital","Teacher","School"),("Big","Small","Tall","Short"),("Up","Down","In","Out"),("Lion","Roar","Dog","Bark"),("Rain","Umbrella","Sun","Cap"),("Water","Drink","Food","Eat"),("Tree","Leaf","Flower","Petal"),("Book","Read","Song","Sing"),("Chair","Sit","Bed","Sleep"),("Key","Lock","Brush","Teeth"),("Baker","Bread","Farmer","Crops"),("Cow","Calf","Sheep","Lamb"),("Ice","Cold","Fire","Hot"),("Morning","Breakfast","Night","Dinner"),("Pilot","Plane","Driver","Car"),("Feather","Bird","Fur","Cat"),("Ear","Earring","Finger","Ring"),("Green","Grass","Blue","Sky"),("Mother","Daughter","Father","Son"),("Masjid","Namaz","School","Study")]
ans_pool=[a[3] for a in AN]
for a,b,c,d in AN:
    L.add(f"{a} is to {b} as {c} is to ...?", f"{a} کا تعلق {b} سے ہے، تو {c} کا تعلق کس سے ہے؟","🧩",f"{a} → {b}, {c} → ?",[d]+pick(ans_pool,d,3),d,f"{a} → {b}, so {c} → {d}.",f"{c} کا تعلق {d} سے ہے۔")
# simple story math
NAMES=[("Ali","علی"),("Sara","سارہ"),("Ahmed","احمد"),("Ayesha","عائشہ"),("Bilal","بلال"),("Fatima","فاطمہ"),("Hamza","حمزہ"),("Zainab","زینب")]
ITEMS=[("apples","سیب","🍎"),("balloons","غبارے","🎈"),("candies","ٹافیاں","🍬"),("pencils","پنسلیں","✏️"),("books","کتابیں","📚"),("marbles","کنچے","🔮"),("flowers","پھول","🌸"),("stars","ستارے","⭐")]
for k in range(260):
    n,nu=R.choice(NAMES); it,iu,e=R.choice(ITEMS)
    a=R.randint(3,15); b=R.randint(1,a-1)
    if k%2==0:
        L.add(f"{n} has {a} {it}. {n} gives away {b}. How many are left?", f"{nu} کے پاس {a} {iu} ہیں۔ {b} دے دیے۔ کتنے بچے؟", e, f"{a} - {b}", num_opts(a-b,3,lo=0), a-b, f"{a} - {b} = {a-b}.", f"{a} میں سے {b} گئے تو {a-b} بچے۔")
    else:
        L.add(f"{n} has {a} {it} and gets {b} more. How many now?", f"{nu} کے پاس {a} {iu} ہیں، {b} اور مل گئے۔ اب کتنے ہیں؟", e, f"{a} + {b}", num_opts(a+b,3,lo=0), a+b, f"{a} + {b} = {a+b}.", f"{a} اور {b} مل کر {a+b} ہوئے۔")
print("logic", L.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/LOGIC_BRAIN.json'))

# ================== ARMY / ISSB IQ ==================
primes=[p for p in range(2,200) if all(p%q for q in range(2,int(p**0.5)+1))]
def aq(seq, ans, en, ur): return series_q(A, seq, ans, en, ur, "🎖️")
for r in range(2,5):
    for s in range(1,8):
        seq=[s*r**k for k in range(4)]; aq(seq, s*r**4, f"multiply by {r}", f"ہر بار {r} سے ضرب")
for s in range(1,16):
    aq([(s+k)**2 for k in range(4)], (s+4)**2, "consecutive squares", "مسلسل مربع اعداد")
for s in range(1,9):
    aq([(s+k)**3 for k in range(4)], (s+4)**3, "consecutive cubes", "مسلسل مکعب اعداد")
for i in range(0,35):
    aq(primes[i:i+4], primes[i+4], "prime numbers", "مفرد (پرائم) اعداد")
for a in range(1,10):
    for b in range(1,10):
        if len(A.items)>520: break
        f=[a,b]
        while len(f)<6: f.append(f[-1]+f[-2])
        aq(f[:5], f[5], "add the two previous numbers", "پچھلے دو اعداد کا مجموعہ")
for s in range(1,25):
    for inc in (1,2):
        seq=[s]; d=inc
        for k in range(4): seq.append(seq[-1]+d); d+=inc
        aq(seq[:4], seq[4], f"differences grow by {inc}", f"فرق ہر بار {inc} بڑھتا ہے")
for s in range(2,30):
    seq=[s]
    for k in range(4): seq.append(seq[-1]*2+1 if k%2==0 else seq[-1]-3)
    aq(seq[:4], seq[4], "alternate ×2+1 and −3", "باری باری ×2+1 اور −3")
for s in range(1,25):
    for d1,d2 in ((2,5),(3,4),(5,2)):
        a1=[s+d1*k for k in range(3)]; a2=[s*2+d2*k for k in range(3)]
        seq=[a1[0],a2[0],a1[1],a2[1],a1[2]]
        aq(seq, a2[2], f"two mixed series (+{d1} and +{d2})", f"دو ملی ہوئی سیریز (+{d1} اور +{d2})")
# letter series harder
for step in (2,3,4,5):
    for s in range(0,26):
        idx=[(s+step*k)%26 for k in range(5)]
        seq=[AZ[i] for i in idx[:4]]; ans=AZ[idx[4]]
        A.add(f"Find the next letter: {', '.join(seq)}, ?", f"اگلا حرف معلوم کریں: {', '.join(seq)}","🔠",", ".join(seq)+", ?",[ans]+pick(list(AZ),ans,3),ans,f"Move {step} letters forward each time.",f"ہر بار {step} حروف آگے۔")
for s in range(0,20):
    seq=[AZ[s]+AZ[s+1], AZ[s+2]+AZ[s+3], AZ[s+4]+AZ[s+5]]
    if s+7<26:
        ans=AZ[s+6]+AZ[s+7]
        A.add(f"Find the next pair: {', '.join(seq)}, ?", f"اگلا جوڑا معلوم کریں: {', '.join(seq)}","🔠","",[ans]+[AZ[s+6]+AZ[s+8 if s+8<26 else s+5],AZ[s+7]+AZ[s+6],AZ[s+5]+AZ[s+7]],ans,"Pairs of consecutive letters.","مسلسل حروف کے جوڑے۔")
# coding-decoding
WL=["CAT","DOG","SUN","PEN","CUP","MAP","BOX","FAN","HAT","BUS","RED","TEN","BAT","JAM","KEY","OWL","FOX","EGG","ARMY","NAVY","FLAG","BOOK","TREE","FISH","STAR","LION","GOLD","BLUE","TANK","ROSE","MILK","DESK","SHIP","WIND","RAIN","CAMP","DRUM","FORT","SALT","HERO"]
def shift(w,k): return "".join(AZ[(AZ.index(c)+k)%26] for c in w)
for k in (1,2,3,-1):
    for i,w in enumerate(WL):
        w2=WL[(i+7)%len(WL)]
        ans=shift(w2,k)
        wrong=[shift(w2,k+1),shift(w2,k-1) if k-1!=0 else shift(w2,k+2),ans[::-1] if ans[::-1]!=ans else shift(w2,k+3)]
        if len(set([ans]+wrong))<4: continue
        A.add(f"If {w} is written as {shift(w,k)}, how is {w2} written?", f"اگر {w} کو {shift(w,k)} لکھا جائے تو {w2} کو کیسے لکھیں گے؟","🔐",f"{w} → {shift(w,k)}",[ans]+wrong,ans,f"Each letter moves {abs(k)} step{'s' if abs(k)>1 else ''} {'forward' if k>0 else 'back'}.",f"ہر حرف {abs(k)} قدم {'آگے' if k>0 else 'پیچھے'}۔")
for i,w in enumerate(WL):
    w2=WL[(i+3)%len(WL)]
    rev=lambda x:"".join(AZ[25-AZ.index(c)] for c in x)
    ans=rev(w2); wrong=[shift(w2,1),w2[::-1],shift(rev(w2),1)]
    if len(set([ans]+wrong))<4: continue
    A.add(f"In a code A=Z, B=Y, C=X ... If {w} = {rev(w)}, then {w2} = ?", f"کوڈ میں A=Z، B=Y ... اگر {w} = {rev(w)} تو {w2} = ؟","🔐","A↔Z",[ans]+wrong,ans,"Each letter is replaced by its opposite in the alphabet.","ہر حرف کی جگہ الٹا حرف۔")
def val(w): return sum(AZ.index(c)+1 for c in w)
for i,w in enumerate(WL):
    w2=WL[(i+11)%len(WL)]
    A.add(f"If A=1, B=2 ... Z=26 and {w} = {val(w)}, what is {w2}?", f"اگر A=1، B=2 ... اور {w} = {val(w)} ہو تو {w2} = ؟","🔢",f"{w} = {val(w)}",num_opts(val(w2),6,lo=3),val(w2),f"Add the letter values: {w2} = {val(w2)}.",f"حروف کی قیمتیں جمع کریں: {val(w2)}")
# direction sense
DIRS=["North","East","South","West"]; DU={"North":"شمال","East":"مشرق","South":"جنوب","West":"مغرب"}
for st in range(4):
    for turns in [("right",),("left",),("right","right"),("left","left"),("right","left"),("left","right"),("right","right","right"),("left","left","left"),("right","right","left"),("left","right","right")]:
        d=st
        for t in turns: d=(d+(1 if t=="right" else -1))%4
        ts=", then ".join(f"turns {t}" for t in turns)
        tu="، پھر ".join("دائیں مڑتا ہے" if t=="right" else "بائیں مڑتا ہے" for t in turns)
        A.add(f"A soldier faces {DIRS[st]}. He {ts}. Which direction is he facing now?", f"ایک سپاہی کا منہ {DU[DIRS[st]]} کی طرف ہے۔ وہ {tu}۔ اب اس کا منہ کس طرف ہے؟","🧭",DIRS[st],DIRS[:],DIRS[d],f"He now faces {DIRS[d]}.",f"اب اس کا منہ {DU[DIRS[d]]} کی طرف ہے۔")
        A.add(f"A soldier faces {DIRS[st]}. He {ts}, then turns about (180°). Which direction is he facing now?", f"سپاہی کا منہ {DU[DIRS[st]]} کی طرف ہے۔ وہ {tu}، پھر پیچھے مڑتا ہے۔ اب منہ کس طرف ہے؟","🧭",DIRS[st],DIRS[:],DIRS[(d+2)%4],f"He now faces {DIRS[(d+2)%4]}.",f"اب منہ {DU[DIRS[(d+2)%4]]} کی طرف ہے۔")
for k in range(60):
    a=R.randint(2,12); b=R.randint(2,12)
    A.add(f"A man walks {a*3} km North, then {b*4} km East... wait, he walks {a*3} km North and then {a*4} km East. How far is he from the start (straight line)?", f"ایک شخص {a*3} کلومیٹر شمال اور پھر {a*4} کلومیٹر مشرق چلتا ہے۔ وہ شروع کی جگہ سے سیدھا کتنا دور ہے؟","📐","3-4-5 triangle",num_opts(a*5,4,lo=1),a*5,f"√({a*3}² + {a*4}²) = {a*5} km.",f"فیثا غورث: {a*5} کلومیٹر۔") if False else None
for a in range(1,31):
    A.add(f"A man walks {a*3} km North and then {a*4} km East. How far is he from the start in a straight line?", f"ایک شخص {a*3} کلومیٹر شمال اور پھر {a*4} کلومیٹر مشرق چلتا ہے۔ وہ شروع کی جگہ سے سیدھا کتنا دور ہے؟","📐","",num_opts(a*5,max(2,a),lo=1),a*5,f"√({a*3}² + {a*4}²) = {a*5} km.",f"جواب {a*5} کلومیٹر (فیثا غورث)۔")
# clock angles
for h in range(1,13):
    for m in (0,30,15,45):
        ang=abs(30*h-5.5*m); ang=min(ang,360-ang)
        if ang!=int(ang): continue
        ang=int(ang)
        opts=num_opts(ang, 25, lo=0)
        A.add(f"What is the angle between the hour and minute hands at {h}:{m:02d}?", f"{h}:{m:02d} بجے گھنٹے اور منٹ کی سوئیوں کے درمیان زاویہ کتنا ہے؟","🕐",f"{h}:{m:02d}",[f"{x}°" for x in opts],f"{ang}°",f"Angle = |30×{h} − 5.5×{m}| = {ang}°.",f"زاویہ {ang} درجے۔")
# calendar
DW=["Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"]; DWU=["پیر","منگل","بدھ","جمعرات","جمعہ","ہفتہ","اتوار"]
for s in range(7):
    for day in (8,10,12,15,17,20,22,25,28,29,31):
        d=(s+day-1)%7
        A.add(f"If the 1st of a month is a {DW[s]}, what day is the {day}th?", f"اگر مہینے کی یکم {DWU[s]} ہو تو {day} تاریخ کو کون سا دن ہوگا؟","📅",DW[s],[DW[d]]+pick(DW,DW[d],3),DW[d],f"({day}−1) mod 7 = {(day-1)%7} days after {DW[s]} → {DW[d]}.",f"جواب: {DWU[d]}")
# blood relations
BR=[("Ali is the son of Ahmed. Ahmed is the son of Karim. How is Karim related to Ali?","علی احمد کا بیٹا ہے۔ احمد کریم کا بیٹا ہے۔ کریم علی کا کیا لگتا ہے؟","Grandfather",["Father","Uncle","Brother"]),
("Sara's mother is the sister of Bilal. How is Bilal related to Sara?","سارہ کی والدہ بلال کی بہن ہیں۔ بلال سارہ کا کیا لگتا ہے؟","Maternal uncle (Mamoon)",["Father","Brother","Paternal uncle (Chacha)"]),
("Hamza's father is the brother of Usman. How is Usman related to Hamza?","حمزہ کے والد عثمان کے بھائی ہیں۔ عثمان حمزہ کے کیا لگتے ہیں؟","Paternal uncle (Chacha)",["Maternal uncle (Mamoon)","Grandfather","Cousin"]),
("A is the brother of B. B is the daughter of C. How is A related to C?","A، B کا بھائی ہے۔ B، C کی بیٹی ہے۔ A کا C سے کیا رشتہ ہے؟","Son",["Daughter","Father","Brother"]),
("Pointing to a boy, Ayesha says: 'He is the son of my father's only son.' How is the boy related to Ayesha?","ایک لڑکے کی طرف اشارہ کر کے عائشہ کہتی ہے: یہ میرے والد کے اکلوتے بیٹے کا بیٹا ہے۔ لڑکا عائشہ کا کیا لگتا ہے؟","Nephew",["Brother","Son","Cousin"]),
("Zain says: 'Her mother is my mother's only daughter.' How is the girl related to Zain?","زین کہتا ہے: اس لڑکی کی والدہ میری والدہ کی اکلوتی بیٹی ہیں۔ لڑکی زین کی کیا لگتی ہے؟","Niece",["Sister","Cousin","Daughter"]),
("X is the father of Y. Y is the father of Z. How is Z related to X?","X، Y کا باپ ہے۔ Y، Z کا باپ ہے۔ Z کا X سے کیا رشتہ ہے؟","Grandchild",["Son","Brother","Nephew"]),
("Fatima's brother's father is Raza. How is Raza related to Fatima?","فاطمہ کے بھائی کے والد رضا ہیں۔ رضا فاطمہ کے کیا لگتے ہیں؟","Father",["Uncle","Brother","Grandfather"]),
("Omar's mother's mother is Khadija. How is Khadija related to Omar?","عمر کی والدہ کی والدہ خدیجہ ہیں۔ خدیجہ عمر کی کیا لگتی ہیں؟","Grandmother (Nani)",["Aunt","Mother","Sister"]),
("Usman's father's sister is Hina. How is Hina related to Usman?","عثمان کے والد کی بہن حنا ہیں۔ حنا عثمان کی کیا لگتی ہیں؟","Aunt (Phuppo)",["Aunt (Khala)","Sister","Grandmother"]),
("Saad's mother's sister is Maria. How is Maria related to Saad?","سعد کی والدہ کی بہن ماریہ ہیں۔ ماریہ سعد کی کیا لگتی ہیں؟","Aunt (Khala)",["Aunt (Phuppo)","Sister","Mother"]),
("Ahsan's uncle's son is Danish. How is Danish related to Ahsan?","احسن کے چچا کا بیٹا دانش ہے۔ دانش احسن کا کیا لگتا ہے؟","Cousin",["Brother","Nephew","Uncle"]),
("If P is the husband of Q and R is the mother of Q, how is R related to P?","اگر P، Q کا شوہر ہے اور R، Q کی والدہ ہے تو R کا P سے کیا رشتہ ہے؟","Mother-in-law",["Mother","Sister","Aunt"]),
("Nadia is the only daughter of Kamran's grandmother's only son. How is Nadia related to Kamran?","نادیہ کامران کی دادی کے اکلوتے بیٹے کی اکلوتی بیٹی ہے۔ نادیہ کامران کی کیا لگتی ہے؟","Sister",["Cousin","Aunt","Niece"]),
]
for q,qu,a,d in BR:
    A.add(q,qu,"👨‍👩‍👧","",[a]+d,a,f"Answer: {a}.",f"جواب: {a}")
# word analogies & odd one out (verbal)
VA=[("Soldier","Army","Sailor","Navy"),("Pilot","Aeroplane","Captain","Ship"),("Pen","Writer","Brush","Painter"),("Gun","Bullet","Bow","Arrow"),("Knife","Cut","Needle","Sew"),("Water","Thirst","Food","Hunger"),("Hot","Cold","Light","Dark"),("Book","Library","Weapon","Armoury"),("Lion","Pride","Wolf","Pack"),("Fish","Gills","Human","Lungs"),("Bird","Wings","Fish","Fins"),("Eye","Sight","Ear","Hearing"),("Doctor","Patient","Teacher","Student"),("Captain","Team","General","Army"),("Brick","Wall","Page","Book"),("Seed","Tree","Egg","Bird"),("Clock","Time","Thermometer","Temperature"),("Brave","Coward","Victory","Defeat"),("Map","Direction","Clock","Time"),("Cobbler","Shoes","Tailor","Clothes"),("Car","Petrol","Body","Food"),("Mile","Distance","Kilogram","Weight"),("Pupil","Eye","Nail","Finger"),("Square","Four","Triangle","Three"),("Ocean","Water","Desert","Sand"),("Cup","Tea","Plate","Food"),("Sword","Soldier","Pen","Writer"),("Wheel","Car","Wing","Plane"),("Grain","Granary","Water","Reservoir"),("Peace","War","Friend","Enemy"),("Shoot","Gun","Fly","Kite"),("Hockey","Stick","Cricket","Bat"),("Rank","Army","Grade","School"),("Tank","Army","Jet","Air Force"),("Submarine","Navy","Fighter jet","Air Force")]
vp=sorted(set(x[3] for x in VA))
for a,b,c,d in VA:
    A.add(f"{a} : {b} :: {c} : ?", f"{a} کا {b} سے وہی تعلق ہے جو {c} کا ... سے ہے؟","🧩",f"{a} : {b} :: {c} : ?",[d]+pick(vp,d,3),d,f"{a} relates to {b} as {c} relates to {d}.",f"جواب: {d}")
OO=[(["Square","Circle","Triangle","Rectangle"],"Circle","It has no straight sides."),(["Rose","Lily","Tulip","Mango"],"Mango","Others are flowers."),(["Pakistan","India","Iran","Asia"],"Asia","Asia is a continent; others are countries."),(["Lahore","Karachi","Punjab","Quetta"],"Punjab","Punjab is a province; others are cities."),(["2","3","5","9"],"9","9 is not a prime number."),(["11","13","17","21"],"21","21 is not prime."),(["4","9","16","20"],"20","20 is not a perfect square."),(["8","27","64","81"],"81","81 is not a perfect cube."),(["Iron","Copper","Silver","Wood"],"Wood","Wood is not a metal."),(["Eagle","Sparrow","Bat","Parrot"],"Bat","A bat is a mammal, not a bird."),(["Whale","Shark","Dolphin","Seal"],"Shark","A shark is a fish; others are mammals."),(["January","March","May","June"],"June","June has 30 days; others have 31."),(["Tank","Jet","Gun","Doctor"],"Doctor","Others are weapons."),(["Major","Captain","Colonel","Admiral"],"Admiral","Admiral is a Navy rank; others are Army ranks."),(["Hockey","Cricket","Football","Chess"],"Chess","Chess is an indoor board game."),(["Mercury","Venus","Moon","Mars"],"Moon","The Moon is not a planet."),(["Kilometre","Metre","Litre","Centimetre"],"Litre","Litre measures volume, others length."),(["Triangle","Pentagon","Cube","Hexagon"],"Cube","A cube is 3-D."),(["Nile","Indus","Amazon","Sahara"],"Sahara","Sahara is a desert; others are rivers."),(["Car","Bus","Truck","Boat"],"Boat","A boat moves on water."),(["Monday","Friday","March","Sunday"],"March","March is a month."),(["Red","Blue","Yellow","Sweet"],"Sweet","Sweet is a taste."),(["Run","Walk","Jump","Chair"],"Chair","Chair is a thing, not an action."),(["Brave","Bold","Fearless","Coward"],"Coward","Others mean courageous."),(["10","20","30","35"],"35","Others are multiples of 10."),(["121","144","169","180"],"180","Others are perfect squares."),(["Saturn","Jupiter","Sun","Neptune"],"Sun","The Sun is a star."),(["Lieutenant","Major","Squadron Leader","Brigadier"],"Squadron Leader","Squadron Leader is an Air Force rank."),(["Paper","Pencil","Eraser","Spoon"],"Spoon","Others are stationery."),(["Kabul","Tehran","Beijing","Lahore"],"Lahore","Lahore is not a capital city."),(["15","25","35","42"],"42","Others are multiples of 5."),(["Heart","Lungs","Kidney","Shirt"],"Shirt","Others are body organs."),(["Pound","Rupee","Dollar","Kilogram"],"Kilogram","Others are currencies."),(["Wheat","Rice","Maize","Rose"],"Rose","Others are crops."),(["Sword","Spear","Shield","Arrow"],"Shield","A shield defends; others attack."),(["Fork","Spoon","Knife","Pillow"],"Pillow","Others are cutlery.")]
for opts,ans,why in OO:
    A.add(f"Find the odd one out: {', '.join(opts)}", f"مختلف چیز تلاش کریں: {'، '.join(opts)}","🔍","",opts,ans,f"{ans}: {why}",f"{ans} — باقیوں سے مختلف ہے۔")
# age and work word problems
for k in range(90):
    a=R.randint(6,15); d=R.randint(20,35)
    A.add(f"Ali is {a} years old. His father is {d} years older. How old will his father be after 5 years?", f"علی {a} سال کا ہے۔ اس کے والد اس سے {d} سال بڑے ہیں۔ 5 سال بعد والد کی عمر کیا ہوگی؟","🎂","",num_opts(a+d+5,4,lo=1),a+d+5,f"{a} + {d} + 5 = {a+d+5}.",f"{a}+{d}+5 = {a+d+5} سال۔")
for k in range(90):
    sp=R.choice([30,40,45,50,60,70,80,90,100,120]); t=R.randint(2,9)
    A.add(f"An army truck moves at {sp} km/h. How far will it go in {t} hours?", f"فوجی ٹرک {sp} کلومیٹر فی گھنٹہ چلتا ہے۔ {t} گھنٹوں میں کتنا فاصلہ طے کرے گا؟","🚚","",num_opts(sp*t,sp,lo=1),sp*t,f"Distance = speed × time = {sp*t} km.",f"فاصلہ = رفتار × وقت = {sp*t} کلومیٹر۔")
for k in range(80):
    p=R.choice([5,10,20,25,50]); n=R.choice([40,60,80,100,120,200,240,400,500])
    v=p*n//100
    if p*n%100: continue
    A.add(f"What is {p}% of {n}?", f"{n} کا {p} فیصد کتنا ہے؟","💯","",num_opts(v,max(3,v//3),lo=0),v,f"{p}/100 × {n} = {v}.",f"{p} فیصد × {n} = {v}")
# Pakistan forces knowledge
FK=[("What is the lowest commissioned officer rank in the Pakistan Army?","پاک فوج میں سب سے پہلا کمیشنڈ افسر رینک کون سا ہے؟","Second Lieutenant",["Captain","Major","Havildar"]),
("Which rank comes after Captain in the Army?","فوج میں کیپٹن کے بعد کون سا رینک آتا ہے؟","Major",["Lieutenant","Colonel","Brigadier"]),
("Which rank comes after Major?","میجر کے بعد کون سا رینک آتا ہے؟","Lieutenant Colonel",["Colonel","Captain","Brigadier"]),
("Which rank comes after Lieutenant Colonel?","لیفٹیننٹ کرنل کے بعد کون سا رینک آتا ہے؟","Colonel",["Brigadier","Major","Major General"]),
("Which rank comes after Colonel?","کرنل کے بعد کون سا رینک آتا ہے؟","Brigadier",["Major General","Lieutenant Colonel","General"]),
("Which rank comes after Brigadier?","بریگیڈیئر کے بعد کون سا رینک آتا ہے؟","Major General",["Lieutenant General","Colonel","General"]),
("Which rank comes after Major General?","میجر جنرل کے بعد کون سا رینک آتا ہے؟","Lieutenant General",["General","Brigadier","Field Marshal"]),
("What is the head of the Pakistan Army called?","پاک فوج کے سربراہ کو کیا کہتے ہیں؟","Chief of Army Staff (COAS)",["Chief of Naval Staff","Chief of Air Staff","Corps Commander"]),
("Which is the first rank above Sepoy in the Army?","فوج میں سپاہی کے بعد پہلا رینک کون سا ہے؟","Lance Naik",["Naik","Havildar","Subedar"]),
("Which rank comes after Naik?","نائیک کے بعد کون سا رینک آتا ہے؟","Havildar",["Lance Naik","Subedar","Captain"]),
("Where is the Pakistan Military Academy (PMA)?","پاکستان ملٹری اکیڈمی کہاں ہے؟","Kakul, Abbottabad",["Risalpur","Karachi","Quetta"]),
("Where is the PAF Academy (Asghar Khan)?","پی اے ایف اکیڈمی (اصغر خان) کہاں ہے؟","Risalpur",["Kakul","Kamra","Sargodha"]),
("Where is the Pakistan Naval Academy?","پاکستان نیول اکیڈمی کہاں ہے؟","Karachi",["Gwadar","Lahore","Quetta"]),
("Where is the Command and Staff College of the Army?","آرمی کا کمانڈ اینڈ اسٹاف کالج کہاں ہے؟","Quetta",["Kakul","Rawalpindi","Lahore"]),
("Where are the Inter Services Selection Board (ISSB) centres? (one of them)","آئی ایس ایس بی کا ایک مرکز کہاں ہے؟","Kohat",["Murree","Gilgit","Hyderabad"]),
("Where is the Naval Headquarters of Pakistan?","پاک بحریہ کا ہیڈکوارٹر کہاں ہے؟","Islamabad",["Karachi","Gwadar","Ormara"]),
("Where is the Air Headquarters of Pakistan?","پاک فضائیہ کا ہیڈکوارٹر کہاں ہے؟","Islamabad",["Sargodha","Peshawar","Karachi"]),
("When is Pakistan Air Force Day (Youm-e-Fizaiya)?","یومِ فضائیہ کب منایا جاتا ہے؟","7 September",["6 September","8 September","23 March"]),
("When is Pakistan Navy Day?","یومِ بحریہ کب منایا جاتا ہے؟","8 September",["7 September","6 September","14 August"]),
("What is the highest military award of Pakistan?","پاکستان کا سب سے بڑا فوجی اعزاز کون سا ہے؟","Nishan-e-Haider",["Hilal-e-Jurat","Sitara-e-Jurat","Tamgha-e-Basalat"]),
("Who was the first recipient of Nishan-e-Haider?","نشانِ حیدر پانے والے پہلے شہید کون تھے؟","Captain Raja Muhammad Sarwar",["Major Aziz Bhatti","Rashid Minhas","Major Shabbir Sharif"]),
("Which Nishan-e-Haider recipient was the youngest, a Pilot Officer?","نشانِ حیدر پانے والے سب سے کم عمر پائلٹ آفیسر کون تھے؟","Rashid Minhas",["Major Tufail","Captain Karnal Sher Khan","Lance Naik Mahfuz"]),
("Major Raja Aziz Bhatti was martyred in which war?","میجر راجہ عزیز بھٹی کس جنگ میں شہید ہوئے؟","1965 war",["1971 war","1948 war","Kargil 1999"]),
("Captain Karnal Sher Khan was martyred in which conflict?","کیپٹن کرنل شیر خان کس معرکے میں شہید ہوئے؟","Kargil 1999",["1965 war","1971 war","1948 war"]),
("Havildar Lalak Jan was martyred in which conflict?","حوالدار لالک جان کس معرکے میں شہید ہوئے؟","Kargil 1999",["1971 war","1965 war","1948 war"]),
("How many people have been awarded Nishan-e-Haider (Pakistan Army, Navy, Air Force)?","نشانِ حیدر کتنے شہداء کو ملا ہے؟","11",["7","10","15"]),
("Which Nishan-e-Haider hero was from the Air Force?","کون سا نشانِ حیدر شہید فضائیہ سے تھا؟","Rashid Minhas",["Major Akram","Sawar Muhammad Hussain","Major Shabbir Sharif"]),
("Which Nishan-e-Haider hero was a Sawar (trooper)?","کون سا نشانِ حیدر شہید سوار تھا؟","Sawar Muhammad Hussain",["Lance Naik Muhammad Mahfuz","Major Tufail Muhammad","Captain Sarwar"]),
("What is the motto of the Pakistan Army?","پاک فوج کا ماٹو کیا ہے؟","Iman, Taqwa, Jihad fi Sabilillah",["Unity, Faith, Discipline","Peace and Progress","Service before Self"]),
("Which is the main battle tank built in Pakistan?","پاکستان میں بنایا گیا مرکزی جنگی ٹینک کون سا ہے؟","Al-Khalid",["T-90","Abrams","Leopard"]),
("Which fighter jet is jointly made by Pakistan and China?","پاکستان اور چین کا مشترکہ لڑاکا طیارہ کون سا ہے؟","JF-17 Thunder",["F-16","Mirage","Rafale"]),
("Where is the JF-17 assembled in Pakistan?","پاکستان میں جے ایف 17 کہاں تیار ہوتا ہے؟","Kamra (PAC)",["Kakul","Risalpur","Wah"]),
("Where is the Pakistan Ordnance Factories (POF)?","پاکستان آرڈیننس فیکٹریز کہاں ہیں؟","Wah Cantt",["Kamra","Taxila","Kohat"]),
("Who was the first Pakistani Commander-in-Chief of the Army?","پاک فوج کے پہلے پاکستانی کمانڈر انچیف کون تھے؟","General Ayub Khan",["General Gracey","General Yahya","General Musa"]),
("Who was the first Commander-in-Chief of the Pakistan Army (1947)?","1947 میں پاک فوج کے پہلے کمانڈر انچیف کون تھے؟","General Frank Messervy",["General Ayub Khan","General Gracey","General Musa"]),
("What is the Pakistan Army's peace-keeping work with the UN called?","اقوامِ متحدہ کے ساتھ پاک فوج کا امن کا کام کیا کہلاتا ہے؟","UN Peacekeeping Missions",["NATO duty","Border Patrol","Civil Defence"]),
("Which force guards Pakistan's coasts besides the Navy?","بحریہ کے علاوہ کون سی فورس ساحلوں کی حفاظت کرتی ہے؟","Pakistan Coast Guards / Maritime Security Agency",["Rangers","FC Balochistan","Police"]),
("What is the full form of ISSB?","آئی ایس ایس بی کا پورا نام کیا ہے؟","Inter Services Selection Board",["Indian Services Selection Board","Internal Security Service Board","Inter School Sports Board"]),
("What is the full form of GHQ?","جی ایچ کیو کا پورا نام کیا ہے؟","General Headquarters",["Great Headquarters","Ground Headquarters","Guard House Quarter"]),
("What is the full form of ISPR?","آئی ایس پی آر کا پورا نام کیا ہے؟","Inter-Services Public Relations",["Internal Security Police Reserve","International Services Press Room","Inter State Public Radio"]),
("What is the full form of PMA?","پی ایم اے کا پورا نام کیا ہے؟","Pakistan Military Academy",["Pakistan Medical Association","Punjab Military Academy","Pakistan Marine Academy"]),
("What is the full form of PAF?","پی اے ایف کا پورا نام کیا ہے؟","Pakistan Air Force",["Pakistan Army Force","Punjab Armed Force","Pakistan Armed Front"]),
("What is the full form of SSG?","ایس ایس جی کا پورا نام کیا ہے؟","Special Service Group",["Special Security Guard","Super Soldier Group","Strategic Support Group"]),
("Which day is celebrated for martyrs (Youm-e-Shuhada)?","یومِ شہداء کب منایا جاتا ہے؟","30 April",["6 September","23 March","5 February"]),
]
for q,qu,a,d in FK:
    A.add(q,qu,"🎖️","",[a]+d,a,f"Answer: {a}.",f"جواب: {a}")
print("army", A.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/ARMY_IQ.json'))
