#!/usr/bin/env node

/**
 * Verify Setup Script
 *
 * Checks that benchmark environment is correctly configured
 * and server is accessible before running performance tests.
 */

const WebSocket = require('ws');
const { existsSync } = require('fs');
const { join } = require('path');

class SetupVerifier {
  constructor(serverUrl = 'ws://localhost:3000') {
    this.serverUrl = serverUrl;
    this.checks = [];
  }

  async verifyAll() {
    console.log('═'.repeat(70));
    console.log('BENCHMARK SETUP VERIFICATION');
    console.log('═'.repeat(70));
    console.log();

    // 1. Check Node.js version
    await this.checkNodeVersion();

    // 2. Check dependencies
    await this.checkDependencies();

    // 3. Check server accessibility
    await this.checkServerConnection();

    // 4. Check server health endpoint
    await this.checkServerHealth();

    // 5. Verify benchmark files
    await this.checkBenchmarkFiles();

    // Generate report
    this.generateReport();
  }

  async checkNodeVersion() {
    const check = { name: 'Node.js Version', status: 'unknown', message: '' };

    try {
      const version = process.version;
      const major = parseInt(version.slice(1).split('.')[0]);

      if (major >= 16) {
        check.status = 'pass';
        check.message = `${version} (required: >=16)`;
      } else {
        check.status = 'fail';
        check.message = `${version} - Upgrade required (need >=16)`;
      }
    } catch (error) {
      check.status = 'fail';
      check.message = error.message;
    }

    this.checks.push(check);
    this.logCheck(check);
  }

  async checkDependencies() {
    const check = { name: 'Dependencies', status: 'unknown', message: '' };

    try {
      const nodeModulesPath = join(__dirname, 'node_modules');
      const packageJsonPath = join(__dirname, 'package.json');

      if (!existsSync(packageJsonPath)) {
        check.status = 'fail';
        check.message = 'package.json not found';
      } else if (!existsSync(nodeModulesPath)) {
        check.status = 'fail';
        check.message = 'Run "npm install" first';
      } else {
        // Check for ws module
        try {
          require('ws');
          check.status = 'pass';
          check.message = 'All dependencies installed';
        } catch (error) {
          check.status = 'fail';
          check.message = 'Missing ws module - run "npm install"';
        }
      }
    } catch (error) {
      check.status = 'fail';
      check.message = error.message;
    }

    this.checks.push(check);
    this.logCheck(check);
  }

  async checkServerConnection() {
    const check = { name: 'Server Connection', status: 'unknown', message: '' };

    try {
      const ws = new WebSocket(this.serverUrl);

      await new Promise((resolve, reject) => {
        const timeout = setTimeout(() => {
          ws.close();
          reject(new Error('Connection timeout (5s)'));
        }, 5000);

        ws.on('open', () => {
          clearTimeout(timeout);
          check.status = 'pass';
          check.message = `Connected to ${this.serverUrl}`;
          ws.close();
          resolve();
        });

        ws.on('error', (error) => {
          clearTimeout(timeout);
          reject(error);
        });
      });

    } catch (error) {
      check.status = 'fail';
      check.message = `Cannot connect to ${this.serverUrl}: ${error.message}`;
      check.suggestion = 'Start server with: cd server && npm start';
    }

    this.checks.push(check);
    this.logCheck(check);
  }

  async checkServerHealth() {
    const check = { name: 'Server Health API', status: 'unknown', message: '' };

    try {
      // Use http module to check REST endpoint
      const http = require('http');
      const url = new URL('http://localhost:3000/api/health');

      const response = await new Promise((resolve, reject) => {
        const timeout = setTimeout(() => reject(new Error('Timeout')), 5000);

        http.get(url, (res) => {
          clearTimeout(timeout);
          let data = '';

          res.on('data', chunk => data += chunk);
          res.on('end', () => {
            try {
              const json = JSON.parse(data);
              resolve(json);
            } catch (error) {
              reject(new Error('Invalid JSON response'));
            }
          });
        }).on('error', (error) => {
          clearTimeout(timeout);
          reject(error);
        });
      });

      if (response.status === 'ok') {
        check.status = 'pass';
        check.message = `Server healthy (uptime: ${response.uptime.toFixed(0)}s)`;
      } else {
        check.status = 'warn';
        check.message = `Server responding but status: ${response.status}`;
      }

    } catch (error) {
      check.status = 'warn';
      check.message = `Health endpoint unreachable: ${error.message}`;
      check.suggestion = 'Health API not critical for benchmarks';
    }

    this.checks.push(check);
    this.logCheck(check);
  }

  async checkBenchmarkFiles() {
    const check = { name: 'Benchmark Files', status: 'unknown', message: '' };

    try {
      const requiredFiles = [
        'performance-benchmark.js',
        'load-test.js',
        'package.json'
      ];

      const missing = [];
      for (const file of requiredFiles) {
        if (!existsSync(join(__dirname, file))) {
          missing.push(file);
        }
      }

      if (missing.length === 0) {
        check.status = 'pass';
        check.message = 'All benchmark files present';
      } else {
        check.status = 'fail';
        check.message = `Missing files: ${missing.join(', ')}`;
      }

    } catch (error) {
      check.status = 'fail';
      check.message = error.message;
    }

    this.checks.push(check);
    this.logCheck(check);
  }

  logCheck(check) {
    const symbols = {
      pass: '✓',
      fail: '✗',
      warn: '⚠',
      unknown: '?'
    };

    const colors = {
      pass: '\x1b[32m',   // Green
      fail: '\x1b[31m',   // Red
      warn: '\x1b[33m',   // Yellow
      unknown: '\x1b[90m' // Gray
    };

    const reset = '\x1b[0m';

    const symbol = symbols[check.status] || '?';
    const color = colors[check.status] || colors.unknown;

    console.log(`${color}${symbol}${reset} ${check.name}: ${check.message}`);

    if (check.suggestion) {
      console.log(`  ${color}→${reset} ${check.suggestion}`);
    }
  }

  generateReport() {
    console.log();
    console.log('═'.repeat(70));
    console.log('VERIFICATION SUMMARY');
    console.log('═'.repeat(70));

    const passed = this.checks.filter(c => c.status === 'pass').length;
    const failed = this.checks.filter(c => c.status === 'fail').length;
    const warnings = this.checks.filter(c => c.status === 'warn').length;
    const total = this.checks.length;

    console.log(`\nResults: ${passed}/${total} passed, ${failed} failed, ${warnings} warnings`);

    if (failed > 0) {
      console.log('\n❌ Setup verification FAILED');
      console.log('\nFix the issues above before running benchmarks.');
      console.log('\nCommon solutions:');
      console.log('  1. Install dependencies: npm install');
      console.log('  2. Start server: cd ../server && npm start');
      console.log('  3. Check Node.js version: node --version (need >=16)');
      process.exit(1);
    } else if (warnings > 0) {
      console.log('\n⚠ Setup verification passed with warnings');
      console.log('Benchmarks will run, but some features may be limited.');
    } else {
      console.log('\n✓ Setup verification PASSED');
      console.log('\nYou can now run benchmarks:');
      console.log('  npm run benchmark      # Performance benchmark');
      console.log('  npm run load-test      # Load testing');
      console.log('  npm run all           # All tests');
    }

    console.log('\n' + '═'.repeat(70));
  }
}

// Run if executed directly
if (require.main === module) {
  const verifier = new SetupVerifier();

  verifier.verifyAll()
    .then(() => {
      // Exit handled in generateReport
    })
    .catch(error => {
      console.error('\nVerification error:', error);
      process.exit(1);
    });
}

module.exports = SetupVerifier;
