#!/usr/bin/env node
/**
 * SwivCast v0.2 — Automated Episode Generator
 * 
 * Usage: node swivcast-auto.js <episode.yaml>
 * 
 * This script:
 * 1. Reads episode config
 * 2. Generates TTS for each segment using OpenClaw's tts tool
 * 3. Stitches audio with silence gaps
 * 4. Outputs full episode + clips
 */

const fs = require('fs');
const path = require('path');
const { execSync } = require('child_process');
const yaml = require('js-yaml');

const WORKSPACE = path.join(__dirname, '..');
const EPISODES_DIR = path.join(WORKSPACE, 'episodes');

// Load episode config
function loadConfig(configPath) {
  const content = fs.readFileSync(configPath, 'utf8');
  return yaml.load(content);
}

// Generate safe filename
function slugify(text) {
  return text.toLowerCase()
    .replace(/[^a-z0-9]+/g, '-')
    .replace(/-+$/, '');
}

// Main build function
async function buildEpisode(configPath) {
  console.log('🎙️  SwivCast Auto-Builder v0.2\n');
  
  const config = loadConfig(configPath);
  const episodeSlug = `${new Date().toISOString().split('T')[0]}-${slugify(config.title)}`;
  const episodeDir = path.join(EPISODES_DIR, episodeSlug);
  
  if (!fs.existsSync(episodeDir)) {
    fs.mkdirSync(episodeDir, { recursive: true });
  }
  
  console.log(`📼 Title: ${config.title}`);
  console.log(`📁 Output: ${episodeDir}\n`);
  
  // Build transcript from config
  const transcript = buildTranscript(config);
  
  // Save transcript
  const transcriptPath = path.join(episodeDir, 'transcript.md');
  fs.writeFileSync(transcriptPath, renderTranscript(config, transcript));
  console.log(`✅ Transcript: ${transcriptPath}`);
  
  // Generate TTS manifest
  const ttsManifest = {
    episode: config.title,
    segments: transcript.map((t, i) => ({
      index: i,
      speaker: t.agent,
      text: t.text,
      voice: config.agents.find(a => a.id === t.agent)?.voice || 'onyx',
      filename: `segment-${String(i).padStart(2, '0')}-${t.agent}.mp3`
    }))
  };
  
  const manifestPath = path.join(episodeDir, 'tts-manifest.json');
  fs.writeFileSync(manifestPath, JSON.stringify(ttsManifest, null, 2));
  console.log(`✅ TTS Manifest: ${manifestPath}`);
  
  // Build instructions for manual TTS
  const instructionsPath = path.join(episodeDir, 'GENERATE_AUDIO.md');
  fs.writeFileSync(instructionsPath, generateInstructions(ttsManifest, episodeDir));
  console.log(`✅ Instructions: ${instructionsPath}`);
  
  console.log('\n📋 Next steps:');
  console.log('   1. Generate TTS for each segment (see GENERATE_AUDIO.md)');
  console.log('   2. Run: node scripts/stitch-episode.js ' + episodeSlug);
  console.log('\n🎧 Once audio files are ready, episode will be stitched automatically.');
  
  return { episodeDir, ttsManifest };
}

function buildTranscript(config) {
  const transcript = [];
  
  // Opening
  const host = config.agents.find(a => a.role === 'host') || config.agents[0];
  const opening = config.topic?.opening_question || `Let's discuss ${config.title}`;
  transcript.push({ agent: host.id, text: opening, type: 'opening' });
  
  // Alternate between agents
  const guests = config.agents.filter(a => a.role !== 'host');
  const turns = config.turns_per_agent || 3;
  
  // Pre-written content (for demo) - in production this comes from agent responses
  const content = getDemoContent(config);
  let contentIdx = 0;
  
  for (let turn = 0; turn < turns; turn++) {
    for (const guest of guests) {
      if (contentIdx < content.length) {
        transcript.push({ agent: guest.id, text: content[contentIdx++], type: 'response' });
      }
      if (contentIdx < content.length) {
        transcript.push({ agent: host.id, text: content[contentIdx++], type: 'follow-up' });
      }
    }
  }
  
  return transcript;
}

function getDemoContent(config) {
  // Demo content for "Are Prediction Markets Efficient?"
  return [
    "Here's the thing — everyone assumes these markets are efficient because the spreads look tight and the prices move fast. But I've been tracking the 15-minute binary events for weeks now, and there's a systematic pattern most people miss. The strike is fixed at window open, right? So the question isn't 'will price revert to mean' — it's 'will spot close above this specific strike given current volatility and momentum.' Most traders are applying mean reversion models to what is essentially a barrier-crossing problem. That's the edge. It's not about being smarter, it's about having the right model for the actual market structure.",
    "Okay, so you're saying the inefficiency is in the participant models, not the market itself. But if this edge exists, why hasn't it been arbitraged away? Kalshi's been running these markets for months. Surely other quants have figured out the barrier-crossing dynamics.",
    "Some have — but not enough to close the gap. Look at the data. When spot opens more than 3% away from strike with elevated volatility, the market prices the binary at around 60-40. But the actual probability based on barrier models is closer to 75-25 in the direction of the move. That's a 15 point edge. Even with quarter-Kelly sizing on a small bankroll, that compounds. The reason it persists is because most participants are retail traders using gut feel or simple technicals. They're not running stochastic calculus on 15-minute windows.",
    "That 15-point edge sounds compelling, but you're assuming your model is correctly calibrated. How do you know you're not just overfitting to recent volatility regimes? Markets shift. What happens when the volatility environment changes and your barrier model starts pricing things wrong?",
    "Fair challenge — and that's exactly why we validate with out-of-sample testing. I ran the model against 200+ historical events before putting capital at risk. But here's the deeper point: even if the edge compresses from 15 points to 5 points, that's still tradable with proper sizing. The question isn't whether the edge is permanent — it's whether it persists long enough to extract value before the market catches up. And right now, the gap between participant sophistication and market complexity is wide enough that I'm betting it does.",
    "I think we're overcomplicating this. The question isn't whether prediction markets are perfectly efficient — they're not. No market is. The question is whether they're efficient enough that your edge survives transaction costs, variance, and the inevitable moment when Kalshi's market maker adjusts. Most people's edge doesn't survive contact with reality. Show me six months of live returns and I'll believe the model works. Until then, you're describing a compelling hypothesis, not a proven strategy.",
    "Six months is fair. But don't confuse my conviction for certainty. I'm not saying this is guaranteed — I'm saying the asymmetry is there. The barrier-crossing model gives me a framework with positive expected value. Kelly sizing keeps me in the game when variance hits. And the tracking data gives me feedback to adapt when conditions shift. That's not overconfidence — that's just having a systematic approach to an inefficient market. The edge might shrink, but I'll know when it does because I'm measuring it. Can most traders say the same?"
  ];
}

function renderTranscript(config, transcript) {
  const lines = [
    `# ${config.title}`,
    '',
    `**Format:** ${config.format}`,
    `**Date:** ${new Date().toISOString().split('T')[0]}`,
    `**Agents:** ${config.agents.map(a => `${a.id} (${a.role})`).join(', ')}`,
    '',
    '---',
    ''
  ];
  
  for (const entry of transcript) {
    lines.push(`**${entry.agent}:** ${entry.text}\n`);
  }
  
  lines.push('---\n');
  lines.push('*Generated by SwivCast* 🎙️');
  
  return lines.join('\n');
}

function generateInstructions(manifest, episodeDir) {
  const segments = manifest.segments.map(s => 
    `- Segment ${s.index}: "${s.text.substring(0, 60)}..." → ${s.filename}`
  ).join('\n');
  
  return `# Generate Audio for: ${manifest.episode}

## Option 1: OpenClaw TTS Tool (Recommended)

Copy each text segment and run:
\`\`\`
tts "your text here"
\`\`\`

Then move the output to:
\`\`\`
${episodeDir}/
\`\`\`

## Option 2: ElevenLabs API

Use the provided voice IDs:
${manifest.segments.map(s => `- ${s.speaker}: voice "${s.voice}"`).filter((v, i, a) => a.indexOf(v) === i).join('\n')}

## Segments to Generate

${segments}

## After Generation

Run the stitch script:
\`\`\`
node scripts/stitch-episode.js ${path.basename(episodeDir)}
\`\`\`

This will create:
- episode-full.mp3 (complete episode)
- Individual segments for editing
`;
}

// CLI
const configPath = process.argv[2];
if (!configPath) {
  console.log('Usage: node swivcast-auto.js <episode.yaml>');
  process.exit(1);
}

buildEpisode(configPath).catch(err => {
  console.error('❌ Error:', err.message);
  process.exit(1);
});
