from common import *
from words import WORDS
from wordfreq import zipf_frequency as zf
import string
VOW="aeiou"; CONS=[c for c in string.ascii_lowercase if c not in VOW]
def isword(w): return zf(w,'en')>=2.2
# ---------- FILL IN THE BLANKS ----------
B = Bank("FILL_IN_BLANKS", 500000)
for w,e,u in WORDS:
    if not w.isalpha(): continue
    positions=list(range(len(w))); R.shuffle(positions)
    made=0
    for i in positions:
        if made>=5: break
        c=w[i]
        pool = [x for x in (VOW if c in VOW else CONS) if x!=c]
        pool += [x for x in string.ascii_lowercase if x not in pool and x!=c]
        good=[x for x in pool if not isword(w[:i]+x+w[i+1:])]
        # prefer same class letters first
        same=[x for x in good if (x in VOW)==(c in VOW)]
        other=[x for x in good if x not in same]
        R.shuffle(same); R.shuffle(other)
        d=(same+other)[:3]
        if len(d)<3: continue
        disp=" ".join(ch.upper() if j!=i else "_" for j,ch in enumerate(w))
        hint=" - ".join(ch.upper() if j!=i else "[ ? ]" for j,ch in enumerate(w))
        spoken=", ".join(ch.upper() if j!=i else "blank" for j,ch in enumerate(w))
        if B.add(f"Which letter is missing? {disp}", f"کون سا حرف غائب ہے؟ ({u})", e, hint,
              [c.upper()]+[x.upper() for x in d], c.upper(), f"The missing letter is {c.upper()}. The word is {w.upper()}.",
              f"غائب حرف {c.upper()} ہے۔ لفظ ہے {w.upper()} یعنی {u}۔",
              spoken=f"Which letter is missing? {spoken}.", spoken_ur=f"خالی جگہ میں کون سا حرف آئے گا؟ یہ لفظ ہے {u}۔"):
            made+=1
print("fill", B.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/FILL_IN_BLANKS.json'))

# ---------- SPELLING & PHONICS ----------
S = Bank("SPELLING_PHONICS", 600000)
def misspell(w):
    out=set(); tries=0
    while len(out)<12 and tries<300:
        tries+=1; k=R.randint(0,4); i=R.randrange(len(w))
        if k==0 and i<len(w)-1 and w[i]!=w[i+1]: m=w[:i]+w[i+1]+w[i]+w[i+2:]
        elif k==1 and len(w)>3: m=w[:i]+w[i+1:]
        elif k==2: m=w[:i]+w[i]+w[i:]
        elif k==3 and w[i] in VOW: m=w[:i]+R.choice([v for v in VOW if v!=w[i]])+w[i+1:]
        elif k==4 and w[i] in "ckszfvbpdtgjmn": m=w[:i]+{"c":"k","k":"c","s":"z","z":"s","f":"ph","v":"w","b":"p","p":"b","d":"t","t":"d","g":"j","j":"g","m":"n","n":"m"}[w[i]]+w[i+1:]
        else: continue
        if m!=w and not isword(m): out.add(m)
    return list(out)
words=[x for x in WORDS if x[0].isalpha()]
for w,e,u in words:
    ms=misspell(w)
    if len(ms)>=3:
        d=R.sample(ms,3)
        S.add(f"Which is the correct spelling? {e}", f"صحیح ہجے کون سے ہیں؟ ({u})", e, u, [w.upper()]+[m.upper() for m in d], w.upper(), f"The correct spelling is {w.upper()}.", f"صحیح ہجے {w.upper()} ہیں۔")
    first=w[0]
    d=pick([x for x in words if x[0][0]!=first],None,3,key=lambda x:x[0])
    S.add(f"Which word starts with the letter '{first.upper()}'?", f"کون سا لفظ '{first.upper()}' سے شروع ہوتا ہے؟","🔤",first.upper(),[f"{e} {w.capitalize()}"]+[f"{x[1]} {x[0].capitalize()}" for x in d],f"{e} {w.capitalize()}",f"{w.capitalize()} starts with {first.upper()}.",f"{u} یعنی {w.capitalize()} {first.upper()} سے شروع ہوتا ہے۔")
    last=w[-1]
    d=pick([x for x in words if x[0][-1]!=last],None,3,key=lambda x:x[0])
    S.add(f"Which word ends with the letter '{last.upper()}'?", f"کون سا لفظ '{last.upper()}' پر ختم ہوتا ہے؟","🔚",last.upper(),[f"{e} {w.capitalize()}"]+[f"{x[1]} {x[0].capitalize()}" for x in d],f"{e} {w.capitalize()}",f"{w.capitalize()} ends with {last.upper()}.",f"{w.capitalize()} {last.upper()} پر ختم ہوتا ہے۔")
    n=len(w)
    S.add(f"How many letters are in the word {w.upper()}?", f"لفظ {w.upper()} ({u}) میں کتنے حروف ہیں؟", e, w.upper(), [n]+pick([k for k in range(2,12)],n,3), n, f"{w.upper()} has {n} letters.", f"{w.upper()} میں {n} حروف ہیں۔")
    S.add(f"What is the first letter of {e} {w.capitalize()}?", f"{u} ({w.capitalize()}) کا پہلا حرف کون سا ہے؟", e, "", [first.upper()]+pick([c.upper() for c in string.ascii_lowercase],first.upper(),3), first.upper(), f"{w.capitalize()} starts with {first.upper()}.", f"پہلا حرف {first.upper()} ہے۔")
RH = [["cat","hat","bat","mat","rat","fat","sat","pat"],["dog","log","fog","frog","jog","hog"],["sun","fun","run","bun","gun"],["cake","lake","make","bake","snake","take"],["ball","wall","tall","call","fall","hall","small"],["star","car","jar","far","bar"],["bee","tree","see","free","three","knee"],["king","ring","sing","wing","thing","swing"],["moon","spoon","soon","noon","balloon"],["boat","coat","goat","float"],["bell","shell","well","tell","smell"],["night","light","kite","white","bite"],["pen","hen","ten","men","den"],["fish","dish","wish"],["house","mouse"],["bear","pear","chair","hair"],["bed","red","shed","bread","head"],["book","cook","look","hook"],["rain","train","chain","brain","plain"],["clock","sock","rock","lock","block"],["nose","rose","hose"],["duck","truck","luck"],["toy","boy","joy"],["bug","mug","rug","hug","jug"],["pin","bin","tin","win","fin"],["cow","now","how","bow"],["cap","map","tap","nap","lap"],["peach","beach","teach","reach"]]
allw=sorted(set(x for f in RH for x in f))
for fam in RH:
    for a in fam:
        for b in fam:
            if a==b: continue
            d=pick([x for x in allw if x not in fam],None,3)
            S.add(f"Which word rhymes with '{a.upper()}'?", f"کون سا لفظ '{a.upper()}' کا ہم آواز (قافیہ) ہے؟","🎵",a.upper(),[b.upper()]+[x.upper() for x in d],b.upper(),f"{a.upper()} and {b.upper()} rhyme!",f"{a.upper()} اور {b.upper()} ہم آواز ہیں۔")
OPP=[("big","small"),("hot","cold"),("up","down"),("happy","sad"),("fast","slow"),("tall","short"),("day","night"),("open","close"),("in","out"),("old","new"),("wet","dry"),("full","empty"),("hard","soft"),("light","dark"),("thick","thin"),("clean","dirty"),("rich","poor"),("strong","weak"),("early","late"),("first","last"),("give","take"),("push","pull"),("win","lose"),("buy","sell"),("laugh","cry"),("left","right"),("front","back"),("near","far"),("high","low"),("heavy","light"),("sweet","sour"),("loud","quiet"),("young","old"),("good","bad"),("yes","no"),("come","go"),("question","answer"),("friend","enemy"),("true","false"),("inside","outside"),("start","finish"),("asleep","awake"),("brave","afraid"),("cheap","expensive"),("long","short"),("above","below"),("before","after"),("boy","girl"),("king","queen"),("summer","winter")]
oppw=sorted(set(x for p in OPP for x in p))
for a,b in OPP:
    for x,y in ((a,b),(b,a)):
        bad={y}|{p[1] for p in OPP if p[0]==x}|{p[0] for p in OPP if p[1]==x}
        d=pick([z for z in oppw if z not in bad and z!=x],None,3)
        S.add(f"What is the opposite of '{x.upper()}'?", f"'{x.upper()}' کا الٹ (متضاد) کیا ہے؟","↔️",x.upper(),[y.upper()]+[z.upper() for z in d],y.upper(),f"The opposite of {x} is {y}.",f"{x.upper()} کا متضاد {y.upper()} ہے۔")
PLU=[("child","children"),("man","men"),("woman","women"),("tooth","teeth"),("foot","feet"),("mouse","mice"),("goose","geese"),("ox","oxen"),("sheep","sheep"),("fish","fish"),("box","boxes"),("bus","buses"),("baby","babies"),("lady","ladies"),("leaf","leaves"),("knife","knives"),("wolf","wolves"),("potato","potatoes"),("tomato","tomatoes"),("city","cities"),("toy","toys"),("day","days"),("church","churches"),("watch","watches"),("glass","glasses"),("dish","dishes"),("person","people"),("cactus","cacti"),("deer","deer"),("half","halves")]
for s,p in PLU:
    wrong=list(dict.fromkeys([s+"s",s+"es",p+"s" if p!=s else s+"en",s+"ies" if not s.endswith("y") else s+"s",s[:-1]+"ves" if len(s)>3 else s+"ses"]))
    wrong=[x for x in wrong if x!=p][:3]
    if len(wrong)<3: continue
    S.add(f"What is the plural of '{s.upper()}'?", f"'{s.upper()}' کی جمع کیا ہے؟","👥",s.upper(),[p.upper()]+[x.upper() for x in wrong],p.upper(),f"One {s}, many {p}.",f"ایک {s}، بہت سے {p}۔")
print("spell", S.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/SPELLING_PHONICS.json'))
