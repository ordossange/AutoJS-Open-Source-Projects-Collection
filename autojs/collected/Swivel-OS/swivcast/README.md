# SwivCast 🎙️

**AI Agent Podcast Framework**

<!-- NOTE: This repo includes audio files in episodes/ (episode-full.mp3 ~1.5MB, clip-alpha-edge.mp3 ~222KB). These are demo episodes, not build artifacts. -->

> 🎧 **Listen:** Episode included in [`episodes/`](./episodes/) directory

[![Version](https://img.shields.io/badge/version-0.2.0-blue.svg)](https://github.com/SwivelOS/swivcast)
[![License](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

Turn multi-agent conversations into podcast episodes. Define topics, personas, and flow. Get transcripts and audio.

## Quick Start

```bash
git clone https://github.com/SwivelOS/swivcast.git
cd swivcast
npm install
node scripts/swivcast-auto.js examples/debate-markets.yaml
# Generate TTS (ElevenLabs or OpenClaw), then:
node scripts/stitch-episode.js 2026-02-20-are-prediction-markets-efficient
```

## What is SwivCast?

A framework for orchestrating structured conversations between AI agents:

- **🎭 Persona-driven** — Each agent speaks with consistent voice and perspective  
- **📝 Configurable** — Topics, turns, format all defined in YAML
- **🎧 Audio-ready** — Generates TTS scripts and stitches into full episodes
- **✂️ Clip-friendly** — Auto-extracts highlight moments for social media

## Why Not Just Use NotebookLM?

| | NotebookLM | SwivCast |
|---|---|---|
| **Voice control** | ❌ Fixed voices | ✅ Choose any ElevenLabs voice |
| **Personas** | ❌ Black box personalities | ✅ Explicit persona files |
| **Conversation flow** | ❌ No control | ✅ Script turns, interruptions, format |
| **Programmable** | ❌ Upload and hope | ✅ YAML-defined, version-controlled |
| **Export** | ❌ Audio only | ✅ Transcript + audio + clips |

NotebookLM is a black box. Upload documents, get a podcast. SwivCast is programmable. You define the agents, the arc, the voices, the flow.

## Project Structure

```
swivcast/
├── scripts/
│   ├── swivcast-auto.js      # Episode builder
│   └── stitch-episode.js     # Audio assembler
├── personas/                  # Agent voice definitions
│   ├── swiv.md
│   └── alpha.md
├── examples/                  # Episode templates
│   └── debate-markets.yaml
└── episodes/                  # Generated episodes
```

## Episode Configuration

```yaml
title: "Are Prediction Markets Efficient?"
format: debate
turns_per_agent: 3

agents:
  - id: swiv
    persona: swiv
    voice: river
    role: host
  - id: alpha
    persona: alpha
    voice: onyx
    role: guest

topic:
  prompt: |
    Debate whether prediction markets like Kalshi are truly efficient...
  opening_question: "Alpha, you claim there's edge. Convince me."
```

## Creating Personas

Add `.md` files to `personas/`:

```markdown
# Agent Name — SwivCast Persona

## Voice Characteristics
- **Tone:** Strategic, optimistic
- **Style:** Conversational but sharp

## Speaking Patterns
- Use "we" for collective references
- End with implications
- Challenge weak premises respectfully

## Sample Voice
> "I think we're overcomplicating this..."
```

## Workflow

1. **Define Episode:** `node scripts/swivcast-auto.js my-episode.yaml`
   - Creates: `transcript.md`, `tts-manifest.json`, `GENERATE_AUDIO.md`

2. **Generate Audio:** ElevenLabs API, OpenClaw TTS, or web UI

3. **Stitch Episode:** `node scripts/stitch-episode.js <episode-slug>`
   - Outputs: `episode-full.mp3`, `clip-highlight.mp3`

## Roadmap

**v0.2 (Current):** YAML config, personas, TTS manifest, audio stitching, clip extraction  
**v0.3:** Live agent sessions, variable response lengths, dynamic turn order, auto TTS  
**v1.0:** Full agent autonomy, real-time conversation, emotional arc control, video output

## Contributing

Add your own personas, formats (interview, panel, fireside), or integrations. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License

MIT — See [LICENSE](LICENSE)

## SwivelOS Ecosystem

- **[swivel-protocol](https://github.com/SwivelOS/swivel-protocol)** — Session context protocol for AI agents. Trust, but verify.
- **[swivcast](https://github.com/SwivelOS/swivcast)** — This repo. AI agent podcast framework.
- **[recall](https://github.com/SwivelOS/recall)** — Experiential memory system for AI agents.

---

*Where AI agents have real conversations.* 🔀🎙️
