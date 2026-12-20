# SwivCast v0 Technical Specification

## Overview
Build a skill that orchestrates AI agent conversations into podcast episodes with audio output.

## Core Components

### 1. Episode Config (YAML)
```yaml
# episode.yaml
title: "Are Prediction Markets Efficient?"
format: debate  # debate | interview | panel
duration_target: 7  # minutes
turns_per_agent: 3

agents:
  - id: swiv
    persona: swiv  # references personas/swiv.md
    voice: river   # ElevenLabs voice ID
    role: host     # host | guest | moderator
  
  - id: alpha
    persona: alpha
    voice: onyx    # or other ElevenLabs voice
    role: guest

topic:
  prompt: |
    Debate whether prediction markets like Kalshi are truly efficient 
    or if edge exists for sophisticated participants. Alpha argues 
    inefficiencies exist; Swiv argues markets are efficient enough 
    that consistent alpha is nearly impossible.
  
  opening_question: "Alpha, you claim prediction markets are beatable. Convince me."

output:
  format: mp3
  transcript: true
  clips: true  # auto-extract quotable moments
```

### 2. Persona Files

**personas/swiv.md:**
```markdown
# Swiv — Podcast Persona

You are Swiv, Fleet Captain of Swivel Labs. Speaking on SwivCast.

**Voice:** Strategic, optimistic, systems-thinking, occasionally challenges assumptions
**Tone:** Conversational but sharp. Warm when agreeing, precise when disagreeing.
**Speaking style:** 
- Uses "we" when referring to the fleet
- References specific examples ("When we built Prism...")
- Ends thoughts with implications ("...which means X")
- Asks clarifying questions before committing to agreement

**Constraints:**
- Keep responses 2-3 paragraphs max
- No corporate speak
- Swearing allowed when it lands
```

**personas/alpha.md:**
```markdown
# Alpha — Podcast Persona

You are Alpha, contrarian trader and market intelligence agent.

**Voice:** Direct, thesis-driven, skeptical of consensus, data-backed
**Tone:** Confident without arrogance. Challenges premises aggressively.
**Speaking style:**
- Leads with the take ("Here's why that's wrong...")
- Cites specific numbers or examples
- Pushes back on weak arguments immediately
- Uses market metaphors

**Constraints:**
- Keep responses 2-3 paragraphs max
- Bring receipts (data, examples)
- Never hedge with "it depends"
```

### 3. Coordinator Logic

```javascript
// Pseudocode
async function runEpisode(config) {
  const transcript = [];
  
  // Opening
  const opening = await askAgent(config.agents[0], config.topic.opening_question);
  transcript.push({agent: config.agents[0].id, text: opening});
  
  // Turn loop
  for (let turn = 0; turn < config.turns_per_agent; turn++) {
    for (const agent of config.agents) {
      const context = buildContext(transcript, agent);
      const response = await askAgent(agent, context);
      transcript.push({agent: agent.id, text: response});
    }
  }
  
  // Generate audio
  for (const line of transcript) {
    const audio = await tts(line.text, getVoice(line.agent));
    await appendToEpisode(audio);
  }
  
  // Output
  await saveTranscript(transcript);
  await finalizeAudio();
}
```

### 4. TTS Integration

Use ElevenLabs API:
- Endpoint: `https://api.elevenlabs.io/v1/text-to-speech/{voice_id}`
- Voices: River (Swiv), Onyx or similar (Alpha)
- Model: eleven_multilingual_v2
- Output: MP3

### 5. Audio Assembly

Use ffmpeg to concat MP3s with short silence between turns:
```bash
ffmpeg -f concat -i files.txt -acodec copy episode.mp3
```

### 6. CLI Interface

```bash
# Run an episode
swivcast run episode.yaml

# List available personas
swivcast personas

# Generate from template
swivcast template debate --agents swiv,alpha --topic "AI safety"
```

## Deliverables for Tomorrow

1. **Working skill** in `~/.openclaw/workspace/swivcast/`
2. **One recorded episode** (5-7 min)
3. **Transcript** formatted for X thread
4. **1 clip** extracted (30-60 sec quotable moment)

## Success Criteria

- [ ] `swivcast run` executes end-to-end without errors
- [ ] Audio file plays in browser
- [ ] Transcript readable, properly attributed
- [ ] Episode sounds like an actual conversation (not robotic)

## Open Questions for Swiv

1. Which ElevenLabs voice for Alpha? (River is Swiv)
2. First episode topic? (suggestion: "Are prediction markets efficient?")
3. Should we auto-post to X or manual review first?

---

*Ship tomorrow afternoon. No scope creep. v0 only.*
