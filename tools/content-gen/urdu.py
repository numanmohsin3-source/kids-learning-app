from common import *
from words import WORDS
B = Bank("URDU_PEHCHAN", 700000)
AL = "ا ب پ ت ٹ ث ج چ ح خ د ڈ ذ ر ڑ ز ژ س ش ص ض ط ظ ع غ ف ق ک گ ل م ن و ہ ھ ء ی ے".split()
NM = "Alif,Bay,Pay,Tay,Ttay,Say,Jeem,Chay,Bari Hay,Khay,Daal,Ddaal,Zaal,Ray,Rray,Zay,Zhay,Seen,Sheen,Suad,Zuad,Toay,Zoay,Ain,Ghain,Fay,Qaaf,Kaaf,Gaaf,Laam,Meem,Noon,Wao,Choti Hay,Do-chashmi Hay,Hamza,Choti Yay,Bari Yay".split(",")
assert len(AL)==len(NM)==38, (len(AL),len(NM))
for i,(a,n) in enumerate(AL and zip(AL,NM)):
    if i<len(AL)-1:
        nx=AL[i+1]
        B.add(f"Which Urdu letter comes after '{a}' ({n})?", f"حرف '{a}' کے بعد کون سا حرف آتا ہے؟","🌙",a,[nx]+pick(AL,nx,3),nx,f"After {n} comes {NM[i+1]}.",f"'{a}' کے بعد '{nx}' آتا ہے۔")
    if i>0:
        pv=AL[i-1]
        B.add(f"Which Urdu letter comes before '{a}' ({n})?", f"حرف '{a}' سے پہلے کون سا حرف آتا ہے؟","🌙",a,[pv]+pick(AL,pv,3),pv,f"Before {n} comes {NM[i-1]}.",f"'{a}' سے پہلے '{pv}' آتا ہے۔")
    B.add(f"Which letter is called '{n}'?", f"'{n}' کس حرف کا نام ہے؟","🔤",n,[a]+pick(AL,a,3),a,f"{n} is '{a}'.",f"{n} حرف '{a}' ہے۔")
    B.add(f"What is the name of the letter '{a}'?", f"حرف '{a}' کا نام کیا ہے؟","🔤",a,[n]+pick(NM,n,3),n,f"'{a}' is called {n}.",f"'{a}' کو {n} کہتے ہیں۔")
    B.add(f"Which is letter number {i+1} of the Urdu alphabet?", f"اردو حروفِ تہجی کا {i+1} واں حرف کون سا ہے؟","🔢",f"#{i+1}",[a]+pick(AL,a,3),a,f"Letter {i+1} is {n}.",f"{i+1} واں حرف '{a}' ہے۔")
def first(u):
    c=u[0]
    return "ا" if c=="آ" else c
ws=[w for w in WORDS]
uw=[w[2] for w in ws]; ew=[w[0].capitalize() for w in ws]
for w,e,u in ws:
    W=w.capitalize()
    B.add(f"What is {e} '{W}' called in Urdu?", f"'{W}' کو اردو میں کیا کہتے ہیں؟", e, W, [u]+pick(uw,u,3), u, f"{W} in Urdu is {u}.", f"{W} کو اردو میں {u} کہتے ہیں۔")
    B.add(f"What is '{u}' in English?", f"'{u}' کو انگریزی میں کیا کہتے ہیں؟", e, u, [W]+pick([x[0].capitalize() for x in ws if x[2]!=u],W,3), W, f"{u} in English is {W}.", f"{u} کو انگریزی میں {W} کہتے ہیں۔")
    f=first(u)
    if f in AL:
        B.add(f"With which Urdu letter does '{u}' start?", f"لفظ '{u}' کس حرف سے شروع ہوتا ہے؟", e, u, [f]+pick(AL,f,3), f, f"{u} starts with '{f}'.", f"'{u}' حرف '{f}' سے شروع ہوتا ہے۔")
        others=[x for x in ws if first(x[2])!=f]
        d=pick(others,None,3,key=lambda x:x[2])
        B.add(f"Which Urdu word starts with the letter '{f}'?", f"کون سا لفظ '{f}' سے شروع ہوتا ہے؟","🌙",f,[f"{e} {u}"]+[f"{x[1]} {x[2]}" for x in d],f"{e} {u}",f"{u} starts with '{f}'.",f"'{u}' حرف '{f}' سے شروع ہوتا ہے۔")
# Urdu counting words
UN=["ایک","دو","تین","چار","پانچ","چھ","سات","آٹھ","نو","دس","گیارہ","بارہ","تیرہ","چودہ","پندرہ","سولہ","سترہ","اٹھارہ","انیس","بیس"]
for i,n in enumerate(UN):
    k=i+1
    B.add(f"How do we write {k} in Urdu words?", f"{k} کو اردو میں کیسے لکھتے ہیں؟","🔢",str(k),[n]+pick(UN,n,3),n,f"{k} is {n}.",f"{k} کو {n} لکھتے ہیں۔")
    B.add(f"Which number is '{n}'?", f"'{n}' کون سا عدد ہے؟","🔢",n,[k]+pick(list(range(1,21)),k,3),k,f"{n} is {k}.",f"{n} یعنی {k}۔")
    B.add(f"Which Urdu digit is {k if k<10 else k}?", f"عدد {k} اردو ہندسوں میں کیسے لکھا جاتا ہے؟","🔢",str(k),[str(k).translate(URDU_DIGITS)]+[str(x).translate(URDU_DIGITS) for x in pick(list(range(1,21)),k,3)],str(k).translate(URDU_DIGITS),f"{k} in Urdu digits.",f"{k} = {str(k).translate(URDU_DIGITS)}")
print("urdu", B.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/URDU_PEHCHAN.json'))
