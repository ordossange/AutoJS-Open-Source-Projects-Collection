# SwivCast Natural Flow — Generation Instructions

## Episode: Are Prediction Markets Efficient? (Natural Flow)

This version uses **variable response lengths** for natural conversation rhythm:

| Segment | Speaker | Length | Text |
|---------|---------|--------|------|
| 1 | swiv | medium | "Alpha, you've been trading Kalshi's 15-minute mark..." |
| 2 | alpha | long | "Here's the thing — everyone assumes these markets ..." |
| 3 | swiv | short | "Mm-hmm." |
| 4 | alpha | medium | "The strike is fixed at window open. So the questio..." |
| 5 | swiv | short | "Wait — are you saying the edge is just model speci..." |
| 6 | alpha | short | "Exactly! Most traders apply mean reversion to a ba..." |
| 7 | swiv | medium | "Okay, so the inefficiency is in participant models..." |
| 8 | alpha | long | "Some have figured it out — but not enough to close..." |
| 9 | swiv | medium | "That 15-point edge sounds compelling... but you're..." |
| 10 | alpha | medium | "Fair challenge — that's exactly why we validate wi..." |
| 11 | swiv | medium | "I think we're overcomplicating this. The question ..." |
| 12 | alpha | long | "Six months is fair. But don't confuse my convictio..." |
| 13 | swiv | short | "Show me six months of live returns and I'll believ..." |
| 14 | alpha | short | "Deal." |

## Generate TTS

For each segment, run:
```
tts "your text here"
```

Then copy the output MP3 to:
`episodes/2026-02-20-are-prediction-markets-efficient/natural-flow/[filename]`

## Segment Files

- `01-swiv-opening.mp3` — swiv (medium)
- `02-alpha-opening.mp3` — alpha (long)
- `03-swiv-mmhmm.mp3` — swiv (short)
- `04-alpha-continue.mp3` — alpha (medium)
- `05-swiv-interrupt.mp3` — swiv (short)
- `06-alpha-exactly.mp3` — alpha (short)
- `07-swiv-challenge.mp3` — swiv (medium)
- `08-alpha-data.mp3` — alpha (long)
- `09-swiv-pushback.mp3` — swiv (medium)
- `10-alpha-validation.mp3` — alpha (medium)
- `11-swiv-skeptic.mp3` — swiv (medium)
- `12-alpha-closing.mp3` — alpha (long)
- `13-swiv-demand.mp3` — swiv (short)
- `14-alpha-deal.mp3` — alpha (short)

## Gap Durations

The stitcher will use these gaps between segments:
- After short: 0.3s
- After medium: 0.5s
- After long: 0.7s

## Stitch Episode

Once all segments are generated:
```
node scripts/stitch-natural-flow.js
```

Output: `episode-natural.mp3`

---

*Natural flow = short reactions + medium exchanges + long arguments* 🔀