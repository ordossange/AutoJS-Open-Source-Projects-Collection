#!/usr/bin/env node

/**
 * Claude Code Chrome Bridge - Setup Wizard
 * Guides users through installation and configuration
 */

import { fileURLToPath } from 'url';
import { dirname, join } from 'path';
import { readFileSync, writeFileSync, existsSync } from 'fs';
import { platform, homedir } from 'os';

const __filename = fileURLToPath(import.meta.url);
const __dirname = dirname(__filename);
const projectRoot = join(__dirname, '..');

console.log('\n' + '='.repeat(70));
console.log('  Claude Code Chrome Bridge - Setup Wizard');
console.log('='.repeat(70) + '\n');

// Detect installation type
const isGlobalInstall = !__dirname.includes('node_modules');
const mcpServerPath = join(projectRoot, 'mcp-server', 'index.js');

console.log('[*] Installation Type:', isGlobalInstall ? 'Global (npm -g)' : 'Local (project)');
console.log('[*] Project Root:', projectRoot);
console.log('');

// Step 1: Check prerequisites
console.log('Step 1: Checking Prerequisites...\n');

const nodeVersion = process.version;
console.log('  [+] Node.js version:', nodeVersion);

if (parseInt(nodeVersion.slice(1)) < 18) {
  console.error('  [!] Error: Node.js 18+ required. Current:', nodeVersion);
  console.error('  [!] Please upgrade: https://nodejs.org/');
  process.exit(1);
}

// Check if Playwright browsers are installed
console.log('  [*] Checking Playwright browsers...');
try {
  const playwrightPath = join(projectRoot, 'node_modules', 'playwright');
  if (existsSync(playwrightPath)) {
    console.log('  [+] Playwright installed');
    console.log('  [!] Run: npx playwright install chromium (if not done)');
  } else {
    console.log('  [!] Playwright not found - will be installed with npm install');
  }
} catch (e) {
  console.log('  [!] Could not check Playwright status');
}

console.log('');

// Step 2: Generate MCP Configuration
console.log('Step 2: Claude Desktop Configuration\n');

const mcpConfig = {
  "chrome-bridge": {
    "command": "node",
    "args": [mcpServerPath]
  }
};

console.log('Add this to your Claude Desktop configuration:\n');
console.log(JSON.stringify({ mcpServers: mcpConfig }, null, 2));
console.log('');

// Detect Claude Desktop config path
let claudeConfigPath;
const plat = platform();

if (plat === 'darwin') {
  claudeConfigPath = join(homedir(), 'Library', 'Application Support', 'Claude', 'claude_desktop_config.json');
} else if (plat === 'win32') {
  claudeConfigPath = join(process.env.APPDATA || join(homedir(), 'AppData', 'Roaming'), 'Claude', 'claude_desktop_config.json');
} else {
  claudeConfigPath = join(homedir(), '.config', 'Claude', 'claude_desktop_config.json');
}

console.log('[*] Config Location:', claudeConfigPath);

// Check if config exists
if (existsSync(claudeConfigPath)) {
  console.log('[+] Config file exists');
  console.log('[!] Please add the "chrome-bridge" section to mcpServers');
  console.log('[!] Then restart Claude Desktop');
} else {
  console.log('[!] Config file not found');
  console.log('[!] Create it with the content above');
}

console.log('');

// Step 3: Chrome Extension Installation
console.log('Step 3: Chrome Extension Installation\n');

const extensionPath = join(projectRoot, 'chrome-extension');
console.log('[*] Extension Path:', extensionPath);
console.log('');
console.log('Manual Steps:');
console.log('  1. Open Chrome/Edge');
console.log('  2. Go to: chrome://extensions/');
console.log('  3. Enable "Developer mode" (toggle top-right)');
console.log('  4. Click "Load unpacked"');
console.log('  5. Select:', extensionPath);
console.log('  6. Extension installed!');
console.log('');
console.log('[!] Verify: Click extension icon, should show "Ansluten" (Connected)');
console.log('');

// Step 4: Quick Start
console.log('Step 4: Quick Start\n');

console.log('Test the CLI tool directly:');
console.log('  cd', projectRoot);
console.log('  node cli-test-auto.js https://example.com "Quick test"');
console.log('');

console.log('Or use from anywhere (if installed globally):');
console.log('  chrome-test https://example.com "Quick test"');
console.log('');

// Step 5: Verification
console.log('Step 5: Verification\n');

console.log('To verify everything works:');
console.log('');
console.log('1. Test Playwright mode:');
console.log('   node cli-test-auto.js https://example.com');
console.log('');
console.log('2. Test extension mode (after installing extension):');
console.log('   - Open http://localhost:3000 in Chrome');
console.log('   - Extension popup should show "Ansluten"');
console.log('   - Create a test via Web UI');
console.log('');
console.log('3. Test with Claude Desktop:');
console.log('   - Restart Claude Desktop');
console.log('   - In conversation: "Please test https://example.com"');
console.log('');

// Summary
console.log('='.repeat(70));
console.log('Setup Summary:');
console.log('='.repeat(70));
console.log('');
console.log('[*] MCP Server Path:', mcpServerPath);
console.log('[*] Extension Path:', extensionPath);
console.log('[*] Claude Config:', claudeConfigPath);
console.log('');
console.log('[!] Next Steps:');
console.log('    1. Add MCP config to Claude Desktop (shown above)');
console.log('    2. Restart Claude Desktop');
console.log('    3. Install Chrome Extension (follow steps above)');
console.log('    4. Test with: node cli-test-auto.js https://example.com');
console.log('');
console.log('='.repeat(70));
console.log('For help: https://github.com/your-org/claude-code-chrome-bridge');
console.log('='.repeat(70) + '\n');
