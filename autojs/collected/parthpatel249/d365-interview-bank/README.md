# D365 CRM Interview Bank

Interview preparation for **Dynamics 365 CRM Functional Consultant** and **Lead Functional Consultant** roles.

- **305 questions with model answers** across 16 topics, from easy concepts to hard design decisions, including 93 real project scenarios.
- Search, difficulty and type filters, progress tracking, saved questions and a flashcard practice mode.
- **Animated answers with voice-over, music, sound effects and subtitles** (pilot):
  - `SEC-06`: a hand-built walkthrough on recreated Dynamics 365, Power Apps and admin center screens.
  - `MIG-03`: an explainer generated automatically from the written answer by a template, with no script.

Live site: https://d365-interview-bank.vercel.app (hosted on Vercel; every push to `main` redeploys automatically)

The animated walkthroughs use screens recreated for learning. They are not Microsoft software, and small layout details may differ from a real environment. Licensing, feature names and limits change with each release wave, so confirm them on Microsoft Learn.

## Project layout

| Path | What it holds |
| --- | --- |
| `data/01-…16-*.js` | Questions and answers, one file per topic (`[difficulty, question, answer, "S" for scenario]`) |
| `data/scenes/*.js` | Animated answers: hand-built scenes, auto-explainer registrations and generated `*.voice.js` narration |
| `src/` | Page template, styles, app logic, scene player, audio engine (music and effects) and the auto-explainer template |
| `tts/gen.py` | Renders narration with the Kokoro neural voice and writes the `*.voice.js` file |
| `build.py` | Validates the data and builds `index.html` (static hosting) and `dist/` |

## Build

```bash
python3 build.py          # needs Python 3 and Node.js; writes index.html
```

## Add an animated explainer to any answer

1. Register it, e.g. `data/scenes/lead-04.auto.js`:
   ```js
   (function(){for(var i=0;i<QS.length;i++)if(QS[i].id==="LDR-04"){window.SCENES["LDR-04"]=window.autoScene(QS[i]);break}})();
   ```
2. Build once (`python3 build.py`), then render the voice:
   ```bash
   pip install kokoro-onnx soundfile
   cd tts
   curl -LO https://github.com/thewh1teagle/kokoro-onnx/releases/download/model-files-v1.0/kokoro-v1.0.onnx
   curl -LO https://github.com/thewh1teagle/kokoro-onnx/releases/download/model-files-v1.0/voices-v1.0.bin
   python3 gen.py ../data/scenes/lead-04.auto.js LDR-04 af_heart 1.0
   ```
   `ffmpeg` must be on your PATH.
3. Build again and open `index.html`.

Each narrated answer adds about 0.4–0.7 MB of audio to the page. Past a few dozen answers, the audio should move to separate files loaded on demand.
