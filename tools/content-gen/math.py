from common import *
B = Bank("MATH_OPERATIONS", 1000000)
U=lambda n: str(n)
for a in range(1,21):
    for b in range(1,21):
        if (a+b)%2==0 or a<=10 and b<=10:
            B.add(f"{a} + {b} = ?", f"{a} جمع {b} کتنے ہوتے ہیں؟","➕",f"{a} + {b}",num_opts(a+b,3,lo=0),a+b,f"{a} plus {b} equals {a+b}.",f"{a} جمع {b} برابر {a+b}۔",spoken=f"What is {a} plus {b}?",spoken_ur=f"{a} جمع {b} کتنے ہوتے ہیں؟")
for a in range(2,31):
    for b in range(1,a):
        if (a*7+b)%3==0:
            B.add(f"{a} − {b} = ?", f"{a} تفریق {b} کتنے ہوتے ہیں؟","➖",f"{a} − {b}",num_opts(a-b,3,lo=0),a-b,f"{a} minus {b} equals {a-b}.",f"{a} میں سے {b} نکالیں تو {a-b}۔",spoken=f"What is {a} minus {b}?",spoken_ur=f"{a} تفریق {b} کتنے ہوتے ہیں؟")
for a in range(1,13):
    for b in range(1,13):
        B.add(f"{a} × {b} = ?", f"{a} ضرب {b} کتنے ہوتے ہیں؟","✖️",f"{a} × {b}",num_opts(a*b,max(3,a*b//8),lo=0),a*b,f"{a} times {b} equals {a*b}.",f"{a} ضرب {b} برابر {a*b}۔",spoken=f"What is {a} times {b}?",spoken_ur=f"{a} ضرب {b} کتنے ہوتے ہیں؟")
for b in range(1,11):
    for q in range(1,11):
        a=b*q
        B.add(f"{a} ÷ {b} = ?", f"{a} تقسیم {b} کتنے ہوتے ہیں؟","➗",f"{a} ÷ {b}",num_opts(q,3,lo=0),q,f"{a} divided by {b} equals {q}.",f"{a} کو {b} پر تقسیم کریں تو {q}۔",spoken=f"What is {a} divided by {b}?",spoken_ur=f"{a} تقسیم {b} کتنے ہوتے ہیں؟")
for a in range(1,10):
    for b in range(1,10):
        s=a+b
        B.add(f"{a} + ? = {s}", f"{a} میں کیا جمع کریں کہ {s} بن جائے؟","❓",f"{a} + ? = {s}",num_opts(b,3,lo=0),b,f"{a} + {b} = {s}.",f"{a} + {b} = {s}")
for n in range(10,100,7):
    B.add(f"What is half of {n*2}?", f"{n*2} کا آدھا کتنا ہے؟","🍰","",num_opts(n,4,lo=1),n,f"Half of {n*2} is {n}.",f"{n*2} کا آدھا {n} ہے۔")
for n in range(2,50,3):
    B.add(f"What is double of {n}?", f"{n} کا دگنا کتنا ہے؟","✌️","",num_opts(2*n,4,lo=1),2*n,f"Double {n} is {2*n}.",f"{n} کا دگنا {2*n} ہے۔")
for a in range(11,13+9):
    for b in range(2,11):
        B.add(f"{a} × {b} = ?", f"{a} ضرب {b} کتنے ہوتے ہیں؟","✖️",f"{a} × {b}",num_opts(a*b,max(3,a*b//8),lo=0),a*b,f"{a} times {b} equals {a*b}.",f"{a} ضرب {b} برابر {a*b}۔",spoken=f"What is {a} times {b}?",spoken_ur=f"{a} ضرب {b} کتنے ہوتے ہیں؟")
for a in range(21,60,2):
    for b in range(11,40,3):
        B.add(f"{a} + {b} = ?", f"{a} جمع {b} کتنے ہوتے ہیں؟","➕",f"{a} + {b}",num_opts(a+b,5,lo=0),a+b,f"{a} plus {b} equals {a+b}.",f"{a} جمع {b} برابر {a+b}۔",spoken=f"What is {a} plus {b}?",spoken_ur=f"{a} جمع {b} کتنے ہوتے ہیں؟")
for a in range(40,100,3):
    for b in range(11,40,4):
        B.add(f"{a} − {b} = ?", f"{a} تفریق {b} کتنے ہوتے ہیں؟","➖",f"{a} − {b}",num_opts(a-b,5,lo=0),a-b,f"{a} minus {b} equals {a-b}.",f"{a} میں سے {b} نکالیں تو {a-b}۔",spoken=f"What is {a} minus {b}?",spoken_ur=f"{a} تفریق {b} کتنے ہوتے ہیں؟")
print("math", B.dump('/home/claude/kids-learning-app/app/src/main/assets/quiz/MATH_OPERATIONS.json'))
