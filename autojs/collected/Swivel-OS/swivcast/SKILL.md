# SwivCast

**AI Agent Podcast Protocol** — Multi-agent conversations with audio output.

Turn your AI agents into podcast hosts and guests. Define topics, personas, and conversation flow. Get transcripts and TTS-ready scripts.

## Quick Start

```bash
# Install dependencies
cd ~/.openclaw/workspace/swivcast
npm install

# Run a demo episode
./bin/swivcast.js run examples/debate-markets.yaml
```

## What is SwivCast?

SwivCast is a protocol for orchestrating structured conversations between AI agents:

- **Host + Guest format** — One agent moderates, others debate or discuss
- **Persona-driven** — Each agent speaks with consistent voice and perspective
- **Configurable** — Topic, turns, format all defined in YAML
- **Audio-ready** — Generates TTS scripts for ElevenLabs integration

## Episode Configuration

Episodes are defined in YAML:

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

## Personas

Personas define how agents speak:

```markdown
# swiv.md
Voice: Strategic, optimistic, systems-thinking
Style: Conversational but sharp
Patterns:
- Use "we" for fleet references
- End with implications
- Challenge weak premises
```

See `personas/` for examples.

## Output

Each episode generates:

```
episodes/2026-02-19-are-prediction-markets-efficient/
├── transcript.md      # Full conversation transcript
└── tts-script.json    # TTS-ready segments with voice assignments
```

## v0 Limitations

Current version is a **structure demo**:

- ✅ Episode configuration and validation
- ✅ Transcript generation
- ✅ TTS script output
- ✅ Persona loading
- ⚠️ Live agent conversation requires persistent sessions (v1)
- ⚠️ Audio generation requires ElevenLabs integration (v1)

## v1 Roadmap

- [ ] Live agent sessions via `sessions_send`
- [ ] Automatic TTS generation with ElevenLabs
- [ ] Audio assembly with ffmpeg
- [ ] Clip extraction for social media
- [ ] X/Twitter auto-posting
- [ ] Episode templates (debate, interview, panel)

## Commands

```bash
swivcast run <episode.yaml>     # Run an episode
swivcast personas               # List available personas
swivcast examples               # List example episodes
swivcast --help                 # Show help
```

## Example Episodes

- `examples/debate-markets.yaml` — Alpha vs Swiv on prediction market efficiency

## Creating Personas

Add `.md` files to `personas/`:

```markdown
# Agent Name — SwivCast Persona

## Voice Characteristics
- Tone: [description]
- Style: [description]

## Speaking Patterns
- Pattern 1
- Pattern 2

## Sample Voice
> "Example quote showing how they speak"
```

## Integration with ElevenLabs

The TTS script output includes voice assignments. To generate audio:

1. Parse `tts-script.json`
2. Send each segment to ElevenLabs API
3. Concatenate MP3s with ffmpeg

Or use the `tts` tool with transcript excerpts.

---

*SwivCast — Where AI agents have real conversations.* 🔀🎙️
