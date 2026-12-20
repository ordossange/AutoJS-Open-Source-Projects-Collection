#!/usr/bin/env node

/**
 * Chrome Test CLI - Wrapper for cli-test-auto.js
 * Allows global command: chrome-test <url> <description>
 */

import { fileURLToPath } from 'url';
import { dirname, join } from 'path';
import { spawn } from 'child_process';

const __filename = fileURLToPath(import.meta.url);
const __dirname = dirname(__filename);
const projectRoot = join(__dirname, '..');
const testScript = join(projectRoot, 'cli-test-auto.js');

// Forward all arguments to cli-test-auto.js
const child = spawn('node', [testScript, ...process.argv.slice(2)], {
  stdio: 'inherit',
  shell: true
});

child.on('exit', (code) => {
  process.exit(code || 0);
});
