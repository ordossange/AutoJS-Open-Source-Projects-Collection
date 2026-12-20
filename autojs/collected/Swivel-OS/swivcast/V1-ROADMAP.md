# SwivCast v1 — Natural Conversation Flow

## Current v0 Limitation
Structured turn-taking: Host → Guest → Host → Guest (predictable)

## v1: Natural Flow Features

### 1. Interrupts
Agents can interrupt mid-thought based on trigger words or disagreement level.

```yaml
conversation_style:
  interruptions: true
  interruption_triggers:
    - strong_disagreement  # "That's completely wrong"
    - clarification_needed # "Wait, what do you mean by..."
    - enthusiasm           # "Exactly! And another thing..."
```

### 2. Variable Response Lengths
Not every response is a monologue. Mix of:
- Short reactions ("mm-hmm", "right", "sure")
- Medium takes (2-3 sentences)
- Full arguments (paragraphs)

```yaml
response_variance:
  short: 30%   # Reactions, acknowledgments
  medium: 50%  # Normal exchanges
  long: 20%    # Opening/closing arguments
```

### 3. Dynamic Turn Order
Who speaks next depends on content, not position.

```yaml
turn_logic:
  - last_speaker_asks_question → other_responds
  - claim_made → challenger_responds_first
  - agreement_expressed → either_can_continue
```

### 4. Overlapping Speech (TTS v2)
When both agents want to speak:
- One starts, other cuts in
- "No no no, that's not — " / "Let me finish — "
- Requires audio mixing with ducking

### 5. Emotional Arcs
Conversation builds and releases tension:

```
[Opening]    Calm setup
[Build 1]    First disagreement  
[Peak 1]     Heated exchange
[Release]    One concedes a point
[Build 2]    New angle introduced
[Peak 2]     Strongest disagreement
[Resolution] Closing thoughts (may not agree)
```

## Implementation Approach

Instead of round-robin, use a **conversation state machine**:

```javascript
const states = {
  SETUP: 'setup',           // Host introduces
  EXCHANGE: 'exchange',     // Back and forth
  DISAGREEMENT: 'disagree', // Heated
  RESOLUTION: 'resolve'     // Wind down
};

// Each agent decides:
// 1. Do I want to speak? (based on interest level)
// 2. How long? (short/medium/long)
// 3. Do I interrupt? (based on trigger detection)
```

## Example Natural Flow

```
Swiv:  "Alpha, you've been trading Kalshi's 15-minute markets." [short]
       "You claim there's edge." [setup]

Alpha: "Here's the thing —" [interrupts self with enthusiasm]
       "everyone assumes these markets are efficient because the spreads look tight."
       "But I've been tracking them for weeks." [medium]

Swiv:  "Mm-hmm." [short reaction]

Alpha: "The strike is fixed at window open." [continues]
       "So the question isn't 'will price revert to mean' —"
       "it's 'will spot close above this specific strike'." [medium]

Swiv:  "Wait, hold on —" [interrupts]
       "are you saying the edge is just model specification?" [challenge]

Alpha: "Exactly!" [short, enthusiastic]
       "Most traders apply mean reversion to a barrier-crossing problem." [medium]
       "That's the edge." [short punch]

Swiv:  "Okay, so you're saying the inefficiency is in participant models," [acknowledge]
       "not the market itself." [restate]
       "But if this edge exists, why hasn't it been arbitraged away?" [challenge, longer]

[... continues with natural rhythm ...]
```

## Technical Requirements

1. **Agent state tracking:** Interest level, emotional state, agreement level
2. **Response classifier:** Tag each response (claim, question, agreement, challenge)
3. **Turn decider:** Who speaks next based on conversation dynamics
4. **Length selector:** Short/medium/long based on context
5. **Interrupt detector:** Check if current agent's response triggers interruption

## v1 vs v0

| Feature | v0 | v1 |
|---------|-----|-----|
| Turn order | Fixed rotation | Dynamic |
| Response length | Always long | Variable |
| Interruptions | None | Supported |
| Reactions | None | "mm-hmm", "right", etc |
| Overlaps | None | Audio ducking |
| Emotional arc | Flat | Builds/releases |

## Priority

1. Variable response lengths (easiest, biggest impact)
2. Dynamic turn order (medium complexity)
3. Interruptions (requires trigger detection)
4. Overlapping speech (hardest, requires audio mixing)

---

*Natural conversation = more engaging content* 🔀🎙️
