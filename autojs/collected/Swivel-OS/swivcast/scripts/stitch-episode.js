#!/usr/bin/env node
/**
 * SwivCast Stitcher — Assembles audio segments into full episode
 * 
 * Usage: node stitch-episode.js <episode-slug>
 * Example: node stitch-episode.js 2026-02-20-are-prediction-markets-efficient
 */

const fs = require('fs');
const path = require('path');
const { execSync } = require('child_process');

const EPISODES_DIR = path.join(__dirname, '..', 'episodes');
const GAP_DURATION = 0.5; // seconds of silence between segments

function stitchEpisode(episodeSlug) {
  const episodeDir = path.join(EPISODES_DIR, episodeSlug);
  
  if (!fs.existsSync(episodeDir)) {
    console.error(`❌ Episode not found: ${episodeDir}`);
    process.exit(1);
  }
  
  const manifestPath = path.join(episodeDir, 'tts-manifest.json');
  if (!fs.existsSync(manifestPath)) {
    console.error(`❌ TTS manifest not found: ${manifestPath}`);
    console.log('   Run: node scripts/swivcast-auto.js <episode.yaml>');
    process.exit(1);
  }
  
  const manifest = JSON.parse(fs.readFileSync(manifestPath, 'utf8'));
  
  console.log(`🎧 Stitching: ${manifest.episode}\n`);
  
  // Check which segments exist
  const existingSegments = [];
  const missingSegments = [];
  
  for (const segment of manifest.segments) {
    const segmentPath = path.join(episodeDir, segment.filename);
    if (fs.existsSync(segmentPath)) {
      existingSegments.push(segment);
    } else {
      missingSegments.push(segment);
    }
  }
  
  if (missingSegments.length > 0) {
    console.log(`⚠️  Missing ${missingSegments.length} segments:`);
    missingSegments.forEach(s => console.log(`   - ${s.filename}: "${s.text.substring(0, 50)}..."`));
    console.log('\nGenerate these files first, then re-run.');
    process.exit(1);
  }
  
  console.log(`✅ Found ${existingSegments.length} segments`);
  
  // Create silence gap
  const gapPath = path.join(episodeDir, '_gap.mp3');
  console.log('🔧 Creating silence gaps...');
  try {
    execSync(`ffmpeg -f lavfi -i anullsrc=r=24000:cl=1 -t ${GAP_DURATION} -acodec libmp3lame -q:a 4 "${gapPath}" -y`, {
      stdio: 'ignore'
    });
  } catch (e) {
    console.error('❌ ffmpeg failed. Is it installed?');
    process.exit(1);
  }
  
  // Build concat file
  const concatPath = path.join(episodeDir, '_concat.txt');
  const lines = [];
  
  existingSegments.forEach((segment, i) => {
    lines.push(`file '${segment.filename}'`);
    if (i < existingSegments.length - 1) {
      lines.push(`file '_gap.mp3'`);
    }
  });
  
  fs.writeFileSync(concatPath, lines.join('\n'));
  
  // Stitch
  const outputPath = path.join(episodeDir, 'episode-full.mp3');
  console.log('🎵 Stitching episode...');
  
  try {
    execSync(`ffmpeg -f concat -i "${concatPath}" -acodec copy "${outputPath}" -y`, {
      stdio: 'pipe'
    });
    
    // Get duration
    const duration = execSync(`ffprobe -v error -show_entries format=duration -of default=noprint_wrappers=1:nokey=1 "${outputPath}"`).toString().trim();
    const minutes = Math.floor(parseFloat(duration) / 60);
    const seconds = Math.round(parseFloat(duration) % 60);
    
    console.log(`✅ Episode stitched: ${outputPath}`);
    console.log(`   Duration: ${minutes}:${seconds.toString().padStart(2, '0')}`);
    
    // Create clip (first guest response is usually strong)
    const clipSegment = existingSegments.find(s => s.type === 'response' || s.speaker !== manifest.segments[0].speaker);
    if (clipSegment) {
      const clipSource = path.join(episodeDir, clipSegment.filename);
      const clipOutput = path.join(episodeDir, 'clip-highlight.mp3');
      fs.copyFileSync(clipSource, clipOutput);
      console.log(`✅ Highlight clip: ${clipOutput}`);
    }
    
    // Cleanup temp files
    fs.unlinkSync(gapPath);
    fs.unlinkSync(concatPath);
    
    console.log('\n🎙️  Episode complete!');
    console.log(`   Full: ${outputPath}`);
    
  } catch (e) {
    console.error('❌ Stitching failed:', e.message);
    process.exit(1);
  }
}

const episodeSlug = process.argv[2];
if (!episodeSlug) {
  console.log('Usage: node stitch-episode.js <episode-slug>');
  console.log('Example: node stitch-episode.js 2026-02-20-are-prediction-markets-efficient');
  process.exit(1);
}

stitchEpisode(episodeSlug);
