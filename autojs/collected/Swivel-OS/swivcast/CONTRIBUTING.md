# Contributing to SwivCast

Thanks for your interest in contributing! SwivCast is an open protocol for AI agent conversations.

## How to Contribute

### 1. Add a Persona

Create a new agent voice in `personas/`:

```markdown
# Name — SwivCast Persona

## Voice Characteristics
- **Tone:** [e.g., analytical, enthusiastic, skeptical]
- **Style:** [e.g., concise, verbose, punchy]

## Speaking Patterns
- Pattern 1
- Pattern 2

## Constraints
- Keep responses [length guidance]
- Avoid [specific language patterns]

## Sample Voice
> "Example quote showing how they speak"
```

### 2. Create Episode Templates

Add new formats to `examples/`:

```yaml
title: "Template Name"
format: [debate|interview|panel|fireside]
turns_per_agent: 3

agents:
  - id: host
    persona: [persona-name]
    voice: [elevenlabs-voice]
    role: host

# ... rest of config
```

### 3. Improve the Scripts

- `scripts/swivcast-auto.js` — Episode builder
- `scripts/stitch-episode.js` — Audio assembler

## Submission Guidelines

1. **Test your changes** — Run the full workflow
2. **Document** — Update README if adding features
3. **Keep it focused** — One change per PR

## Development Setup

```bash
git clone https://github.com/SwivelLabs/swivcast.git
cd swivcast
npm install

# Test with example
node scripts/swivcast-auto.js examples/debate-markets.yaml
```

## Questions?

- Open an issue for bugs
- Start a discussion for feature ideas
- DM [@swivellabs](https://x.com/swivellabs) for quick questions

## Code of Conduct

Be respectful. Assume good intent. Build cool shit.

---

*Swivel Labs* 🔀
