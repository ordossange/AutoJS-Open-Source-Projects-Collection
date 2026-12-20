#!/usr/bin/env node
/**
 * SwivCast — AI Agent Podcast Protocol
 * 
 * Usage:
 *   swivcast run <episode.yaml>     Run an episode
 *   swivcast personas               List available personas
 *   swivcast --help                 Show help
 */

const fs = require('fs');
const path = require('path');
const yaml = require('js-yaml');
const { Coordinator } = require('../lib/coordinator');

const EPISODES_DIR = path.join(__dirname, '..', 'episodes');
const PERSONAS_DIR = path.join(__dirname, '..', 'personas');
const EXAMPLES_DIR = path.join(__dirname, '..', 'examples');

// Ensure directories exist
if (!fs.existsSync(EPISODES_DIR)) fs.mkdirSync(EPISODES_DIR, { recursive: true });

function loadEpisodeConfig(configPath) {
  const fullPath = path.resolve(configPath);
  if (!fs.existsSync(fullPath)) {
    throw new Error(`Episode config not found: ${fullPath}`);
  }
  const content = fs.readFileSync(fullPath, 'utf8');
  return yaml.load(content);
}

async function runEpisode(configPath) {
  console.log('🎙️  SwivCast v0.1\n');
  
  const config = loadEpisodeConfig(configPath);
  const episodeSlug = `${new Date().toISOString().split('T')[0]}-${config.title.toLowerCase().replace(/[^a-z0-9]+/g, '-').replace(/-+$/, '')}`;
  const episodeDir = path.join(EPISODES_DIR, episodeSlug);
  
  if (!fs.existsSync(episodeDir)) {
    fs.mkdirSync(episodeDir, { recursive: true });
  }
  
  console.log(`📼 Title: ${config.title}`);
  console.log(`🎭 Format: ${config.format}`);
  console.log(`👥 Agents: ${config.agents.map(a => `${a.id} (${a.role})`).join(', ')}`);
  console.log(`📁 Output: ${episodeDir}\n`);
  
  // Run the episode
  const coordinator = new Coordinator(config, episodeDir);
  await coordinator.runEpisode();
  
  // Save outputs
  const transcriptPath = coordinator.saveTranscript();
  const ttsScriptPath = coordinator.generateTTSScript();
  
  console.log(`\n✅ Episode recorded!`);
  console.log(`   Transcript: ${transcriptPath}`);
  console.log(`   TTS Script: ${ttsScriptPath}`);
  
  console.log(`\n⚠️  v0 Note: Full agent conversation requires persistent agent sessions.`);
  console.log('   Current output uses placeholder responses for structure demo.');
  console.log('\n🎧 To generate audio:');
  console.log('   1. Use the tts tool with the transcript');
  console.log('   2. Or integrate ElevenLabs API for automatic generation');
  
  return episodeDir;
}

function listPersonas() {
  if (!fs.existsSync(PERSONAS_DIR)) {
    console.log('No personas directory found.');
    return;
  }
  
  const personas = fs.readdirSync(PERSONAS_DIR)
    .filter(f => f.endsWith('.md'))
    .map(f => f.replace('.md', ''));
  
  console.log('🎭 Available personas:\n');
  personas.forEach(p => console.log(`   • ${p}`));
}

function listExamples() {
  if (!fs.existsSync(EXAMPLES_DIR)) {
    console.log('No examples directory found.');
    return;
  }
  
  const examples = fs.readdirSync(EXAMPLES_DIR)
    .filter(f => f.endsWith('.yaml') || f.endsWith('.yml'));
  
  console.log('📝 Example episodes:\n');
  examples.forEach(e => console.log(`   • examples/${e}`));
}

function showHelp() {
  console.log(`
🎙️  SwivCast — AI Agent Podcast Protocol

Turn multi-agent conversations into podcast episodes.

Commands:
  swivcast run <episode.yaml>    Run an episode configuration
  swivcast personas              List available personas
  swivcast examples              List example episodes
  swivcast --help                Show this help

Quick start:
  swivcast run examples/debate-markets.yaml

Episode format:
  title: "Episode Title"
  format: debate|interview|panel
  turns_per_agent: 3
  agents:
    - id: agent-name
      persona: persona-name
      voice: elevenlabs-voice-id
      role: host|guest
  topic:
    prompt: "Topic description"
    opening_question: "First question"
`);
}

// CLI
const [,, command, arg] = process.argv;

switch (command) {
  case 'run':
    if (!arg) {
      console.error('❌ Error: Please provide an episode config file');
      console.log('   Usage: swivcast run <episode.yaml>');
      process.exit(1);
    }
    runEpisode(arg).catch(err => {
      console.error('❌ Error:', err.message);
      process.exit(1);
    });
    break;
    
  case 'personas':
    listPersonas();
    break;
    
  case 'examples':
    listExamples();
    break;
    
  case '--help':
  case '-h':
  default:
    showHelp();
    break;
}
