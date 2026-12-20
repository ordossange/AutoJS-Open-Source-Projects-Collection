#!/usr/bin/env node
/**
 * SwivCast Natural Flow Generator
 * 
 * Creates episodes with variable response lengths for natural conversation rhythm.
 * 
 * Usage: node generate-natural-flow.js
 * 
 * This generates a transcript with mixed-length segments:
 * - Short (1-5 sec): Reactions, acknowledgments, interruptions
 * - Medium (10-20 sec): Counter-arguments, clarifications  
 * - Long (25-40 sec): Opening thesis, data-backed claims
 */

const fs = require('fs');
const path = require('path');

const EPISODE_DIR = path.join(__dirname, '..', 'episodes', '2026-02-20-are-prediction-markets-efficient', 'natural-flow');

// Natural flow transcript with length annotations
const segments = [
  { speaker: 'swiv', text: "Alpha, you've been trading Kalshi's 15-minute markets. You claim there's edge. Convince me.", length: 'medium', file: '01-swiv-opening.mp3' },
  { speaker: 'alpha', text: "Here's the thing — everyone assumes these markets are efficient because the spreads look tight. But I've been tracking them for weeks now, and there's a systematic pattern most people miss.", length: 'long', file: '02-alpha-opening.mp3' },
  { speaker: 'swiv', text: "Mm-hmm.", length: 'short', file: '03-swiv-mmhmm.mp3' },
  { speaker: 'alpha', text: "The strike is fixed at window open. So the question isn't \"will price revert to mean\" — it's \"will spot close above this specific strike given current volatility and momentum.\"", length: 'medium', file: '04-alpha-continue.mp3' },
  { speaker: 'swiv', text: "Wait — are you saying the edge is just model specification?", length: 'short', file: '05-swiv-interrupt.mp3' },
  { speaker: 'alpha', text: "Exactly! Most traders apply mean reversion to a barrier-crossing problem. That's the edge.", length: 'short', file: '06-alpha-exactly.mp3' },
  { speaker: 'swiv', text: "Okay, so the inefficiency is in participant models, not the market itself. But if this edge exists, why hasn't it been arbitraged away? Kalshi's been running these markets for months.", length: 'medium', file: '07-swiv-challenge.mp3' },
  { speaker: 'alpha', text: "Some have figured it out — but not enough to close the gap. Look at the data. When spot opens more than 3% away from strike with elevated volatility, the market prices the binary at around 60-40. But the actual probability based on barrier models is closer to 75-25 in the direction of the move. That's a 15 point edge. Even with quarter-Kelly sizing on a small bankroll, that compounds. The reason it persists is because most participants are retail traders using gut feel. They're not running stochastic calculus on 15-minute windows.", length: 'long', file: '08-alpha-data.mp3' },
  { speaker: 'swiv', text: "That 15-point edge sounds compelling... but you're assuming your model is correctly calibrated. How do you know you're not just overfitting to recent volatility regimes?", length: 'medium', file: '09-swiv-pushback.mp3' },
  { speaker: 'alpha', text: "Fair challenge — that's exactly why we validate with out-of-sample testing. I ran the model against 200+ historical events before putting capital at risk. But here's the deeper point: even if the edge compresses from 15 points to 5 points, that's still tradable with proper sizing.", length: 'medium', file: '10-alpha-validation.mp3' },
  { speaker: 'swiv', text: "I think we're overcomplicating this. The question isn't whether prediction markets are perfectly efficient — they're not. The question is whether they're efficient enough that your edge survives transaction costs, variance, and the inevitable moment when Kalshi's market maker adjusts.", length: 'medium', file: '11-swiv-skeptic.mp3' },
  { speaker: 'alpha', text: "Six months is fair. But don't confuse my conviction for certainty. I'm not saying this is guaranteed — I'm saying the asymmetry is there. The barrier-crossing model gives me positive expected value. Kelly sizing keeps me in the game when variance hits. And the tracking data gives me feedback to adapt when conditions shift. That's not overconfidence — that's just having a systematic approach to an inefficient market.", length: 'long', file: '12-alpha-closing.mp3' },
  { speaker: 'swiv', text: "Show me six months of live returns and I'll believe the model works.", length: 'short', file: '13-swiv-demand.mp3' },
  { speaker: 'alpha', text: "Deal.", length: 'short', file: '14-alpha-deal.mp3' }
];

// Gap durations based on segment length
const gaps = {
  short: 0.3,   // Quick back-and-forth
  medium: 0.5,  // Normal pause
  long: 0.7     // Let it breathe after big takes
};

function generateInstructions() {
  const lines = [
    '# SwivCast Natural Flow — Generation Instructions',
    '',
    '## Episode: Are Prediction Markets Efficient? (Natural Flow)',
    '',
    'This version uses **variable response lengths** for natural conversation rhythm:',
    '',
    '| Segment | Speaker | Length | Text |',
    '|---------|---------|--------|------|'
  ];
  
  segments.forEach((seg, i) => {
    const shortText = seg.text.length > 50 ? seg.text.substring(0, 50) + '...' : seg.text;
    lines.push(`| ${i + 1} | ${seg.speaker} | ${seg.length} | "${shortText}" |`);
  });
  
  lines.push('');
  lines.push('## Generate TTS');
  lines.push('');
  lines.push('For each segment, run:');
  lines.push('```');
  lines.push('tts "your text here"');
  lines.push('```');
  lines.push('');
  lines.push('Then copy the output MP3 to:');
  lines.push(`\`${EPISODE_DIR}/[filename]\``);
  lines.push('');
  lines.push('## Segment Files');
  lines.push('');
  
  segments.forEach(seg => {
    lines.push(`- \`${seg.file}\` — ${seg.speaker} (${seg.length})`);
  });
  
  lines.push('');
  lines.push('## Gap Durations');
  lines.push('');
  lines.push('The stitcher will use these gaps between segments:');
  lines.push(`- After short: ${gaps.short}s`);
  lines.push(`- After medium: ${gaps.medium}s`);
  lines.push(`- After long: ${gaps.long}s`);
  lines.push('');
  lines.push('## Stitch Episode');
  lines.push('');
  lines.push('Once all segments are generated:');
  lines.push('```');
  lines.push('node scripts/stitch-natural-flow.js');
  lines.push('```');
  lines.push('');
  lines.push('Output: `episode-natural.mp3`');
  lines.push('');
  lines.push('---');
  lines.push('');
  lines.push('*Natural flow = short reactions + medium exchanges + long arguments* 🔀');
  
  return lines.join('\n');
}

function generateStitchScript() {
  return `#!/usr/bin/env node
/**
 * Stitch Natural Flow Episode
 * 
 * Usage: node stitch-natural-flow.js
 */

const fs = require('fs');
const path = require('path');
const { execSync } = require('child_process');

const EPISODE_DIR = '${EPISODE_DIR}';
const gaps = ${JSON.stringify(gaps)};

const segments = ${JSON.stringify(segments, null, 2)};

// Check all files exist
const missing = segments.filter(s => !fs.existsSync(path.join(EPISODE_DIR, s.file)));
if (missing.length > 0) {
  console.log('❌ Missing segments:');
  missing.forEach(m => console.log('   - ' + m.file));
  console.log('\\nGenerate these first, then re-run.');
  process.exit(1);
}

console.log('🎧 Stitching natural flow episode...\\n');

// Create gaps
const gapFiles = {};
Object.entries(gaps).forEach(([length, duration]) => {
  const gapPath = path.join(EPISODE_DIR, \`_gap-\${length}.mp3\`);
  execSync(\`ffmpeg -f lavfi -i anullsrc=r=24000:cl=1 -t \${duration} -acodec libmp3lame -q:a 4 "\${gapPath}" -y\`, { stdio: 'ignore' });
  gapFiles[length] = gapPath;
});

// Build concat list
const concatLines = [];
segments.forEach((seg, i) => {
  concatLines.push(\`file '\${seg.file}'\`);
  if (i < segments.length - 1) {
    concatLines.push(\`file '_gap-\${seg.length}.mp3'\`);
  }
});

const concatPath = path.join(EPISODE_DIR, '_concat.txt');
fs.writeFileSync(concatPath, concatLines.join('\\n'));

// Stitch
const outputPath = path.join(EPISODE_DIR, 'episode-natural.mp3');
execSync(\`ffmpeg -f concat -i "\${concatPath}" -acodec copy "\${outputPath}" -y\`, { stdio: 'pipe' });

// Get duration
const duration = execSync(\`ffprobe -v error -show_entries format=duration -of default=noprint_wrappers=1:nokey=1 "\${outputPath}"\`).toString().trim();
const mins = Math.floor(parseFloat(duration) / 60);
const secs = Math.round(parseFloat(duration) % 60);

console.log(\`✅ Natural flow episode: \${outputPath}\`);
console.log(\`   Duration: \${mins}:\${secs.toString().padStart(2, '0')}\`);

// Cleanup
Object.values(gapFiles).forEach(g => fs.unlinkSync(g));
fs.unlinkSync(concatPath);

console.log('\\n🎙️ Natural flow complete!');
`;
}

// Main
if (!fs.existsSync(EPISODE_DIR)) {
  fs.mkdirSync(EPISODE_DIR, { recursive: true });
}

// Write instructions
const instructionsPath = path.join(EPISODE_DIR, 'INSTRUCTIONS.md');
fs.writeFileSync(instructionsPath, generateInstructions());
console.log('✅ Instructions:', instructionsPath);

// Write stitch script
const stitchScriptPath = path.join(__dirname, 'stitch-natural-flow.js');
fs.writeFileSync(stitchScriptPath, generateStitchScript());
execSync(`chmod +x "${stitchScriptPath}"`);
console.log('✅ Stitch script:', stitchScriptPath);

console.log('\n📋 Next steps:');
console.log('   1. Read:', instructionsPath);
console.log('   2. Generate TTS for each segment');
console.log('   3. Run: node scripts/stitch-natural-flow.js');
console.log('\n🎧 Natural flow = variable lengths for realistic conversation');
