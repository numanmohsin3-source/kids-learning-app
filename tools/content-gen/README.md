# Content generators (quiz banks, duas, poems)

These Python scripts build the JSON files in `app/src/main/assets/`.

- `islamic.py, pakistan.py, gk.py, tech.py, spell.py (fill + spelling), urdu.py, logic.py (logic + army), math.py` → `assets/quiz/<CATEGORY>.json`
- `duas.py` → `assets/duas.json` (Quran text from the `quran-json` npm package, CC BY 4.0)
- `poems.py` → `assets/poems.json`

Setup: `pip install wordfreq` and `npm i quran-json@3` (update the paths at the top of the scripts).
Every question text in a bank is unique, so the app never shows the same question twice until a topic is finished.
