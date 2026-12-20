# SwivCast Episode Fix — Audio Debugging

If the episode stops playing early (~13 seconds), try these fixes:

## Fix 1: Re-encode (recommended)

```bash
cd episodes/2026-02-20-are-prediction-markets-efficient

# Re-encode with consistent settings
ffmpeg -i episode-full.mp3 -c:a libmp3lame -q:a 2 episode-fixed.mp3

# Test
duration=$(ffprobe -v error -show_entries format=duration -of csv=p=0 episode-fixed.mp3)
echo "Fixed duration: ${duration}s"
```

## Fix 2: Check File Integrity

```bash
# Verify file isn't corrupted
ffprobe -v error episode-full.mp3

# Should show no errors and duration ~210s
```

## Fix 3: Player-Specific Issues

Some players have issues with:
- Variable bitrate (VBR) MP3s
- Concatenated files with different sample rates
- Metadata gaps

**Try playing in:**
- VLC (most tolerant)
- QuickTime Player
- Browser (drag file to new tab)

## Current File Status

```
File: episode-full.mp3
Duration: 210 seconds (3:30)
Codec: MP3 (MPEG audio layer 3)
Sample Rate: 44100 Hz
Channels: Mono
```

## Alternative Downloads

If episode-full.mp3 fails, use individual segments:

```
swiv-01-opening.mp3      (6s)
clip-alpha-edge.mp3      (30s) ← Alpha's best take
swiv-02-response.mp3     (17s)
alpha-02-data.mp3        (38s) ← The data argument
swiv-03-challenge.mp3    (18s)
alpha-03-validation.mp3  (33s)
swiv-04-skeptic.mp3      (32s)
alpha-04-closing.mp3     (35s)
```

## Natural Flow Version

For the variable-length version with reactions/interruptions:

```bash
node scripts/generate-natural-flow.js
# Follow instructions in natural-flow/INSTRUCTIONS.md
```

---

**Most likely cause:** Discord or your player has a buffer issue with concatenated MP3s. Try downloading and playing locally in VLC. 🔀
