import random, json, re
R = random.Random(2026)

class Bank:
    def __init__(self, cat, base):
        self.cat = cat; self.base = base; self.items = []; self.keys = set()
    def add(self, q, qu, emoji, hint, options, answer, x="", xu="", spoken=None, spoken_ur=None):
        options = [str(o) for o in options]; answer = str(answer)
        assert answer in options, (q, options, answer)
        assert len(set(options)) == len(options), (q, options)
        assert 2 <= len(options) <= 4, (q, options)
        key = q.strip().lower()
        if key in self.keys: return False
        self.keys.add(key)
        opts = options[:]; R.shuffle(opts)
        d = {"id": self.base + len(self.items) + 1, "q": q, "qu": qu, "e": emoji, "h": hint,
             "o": opts, "a": answer, "x": x, "xu": xu}
        if spoken: d["s"] = spoken
        if spoken_ur: d["su"] = spoken_ur
        self.items.append(d)
        return True
    def dump(self, path):
        json.dump(self.items, open(path, "w", encoding="utf-8"), ensure_ascii=False, separators=(",", ":"))
        return len(self.items)

def pick(pool, correct, n=3, key=lambda x: x):
    """pick n distractors from pool distinct from correct and from each other"""
    pool = [p for p in pool if correct is None or key(p) != key(correct)]
    seen = set(); out = []
    R.shuffle(pool)
    for p in pool:
        k = key(p)
        if k in seen: continue
        seen.add(k); out.append(p)
        if len(out) == n: break
    assert len(out) == n, (correct, len(pool))
    return out

def num_opts(ans, spread=None, n=3, lo=0):
    s = set(); spread = spread or max(3, abs(ans)//5 + 2)
    tries = 0
    while len(s) < n:
        tries += 1
        d = R.randint(-spread, spread)
        v = ans + d
        if d != 0 and v >= lo: s.add(v)
        if tries > 500: spread += 2
    return [ans] + list(s)

URDU_DIGITS = str.maketrans("0123456789", "۰۱۲۳۴۵۶۷۸۹")
