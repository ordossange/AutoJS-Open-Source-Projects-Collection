#!/usr/bin/env node

/**
 * CLI tool for Claude Code to test websites via Chrome Extension
 * Usage: node cli-test.js <url> [description]
 */

import WebSocket from 'ws';

const SERVER_URL = 'ws://localhost:8080';

async function runTest(url, description = 'CLI Test', actions = []) {
    return new Promise((resolve, reject) => {
        const ws = new WebSocket(SERVER_URL);
        let testId = null;
        const timeout = setTimeout(() => {
            ws.close();
            reject(new Error('Timeout waiting for test results (60s)'));
        }, 60000);

        ws.on('open', () => {
            console.log('[*] Connected to Chrome Bridge');

            // Register as Claude Code client
            ws.send(JSON.stringify({
                type: 'register_claude_code'
            }));
        });

        ws.on('message', (data) => {
            const message = JSON.parse(data.toString());

            if (message.type === 'registered') {
                console.log('[*] Registered with bridge server');
                console.log(`[*] Starting test: ${url}`);

                // Start the test
                ws.send(JSON.stringify({
                    type: 'start_test',
                    url: url,
                    description: description,
                    actions: actions
                }));
            }
            else if (message.type === 'test_created') {
                testId = message.testId;
                console.log(`[+] Test created: ${testId}`);
                console.log('[*] Waiting for Chrome Extension to execute...');
            }
            else if (message.type === 'test_completed' && message.testId === testId) {
                clearTimeout(timeout);
                console.log('[+] Test completed!');
                console.log('\n' + '='.repeat(70));
                console.log('TEST RESULTS:');
                console.log('='.repeat(70));

                const results = message.results;

                // Format results
                if (results.error) {
                    console.log('\n[ERROR] Test execution failed:');
                    console.log(results.error);
                } else {
                    // Errors
                    if (results.errors && results.errors.length > 0) {
                        console.log('\n[ERRORS DETECTED]:');
                        results.errors.forEach((err, i) => {
                            console.log(`\nError ${i + 1}:`);
                            console.log(`  Message: ${err.message}`);
                            if (err.url) console.log(`  File: ${err.url}:${err.line || '?'}`);
                        });
                    }

                    // Console logs
                    if (results.logs && results.logs.length > 0) {
                        console.log('\n[CONSOLE LOGS]:');
                        results.logs.slice(0, 10).forEach(log => {
                            console.log(`  [${log.type.toUpperCase()}] ${log.message || log.args}`);
                        });
                        if (results.logs.length > 10) {
                            console.log(`  ... and ${results.logs.length - 10} more`);
                        }
                    }

                    // Network issues
                    if (results.network) {
                        const failed = results.network.filter(r => r.status >= 400);
                        if (failed.length > 0) {
                            console.log('\n[NETWORK ISSUES]:');
                            failed.forEach(req => {
                                console.log(`  ${req.status} - ${req.url}`);
                            });
                        }
                    }

                    // Performance
                    if (results.performance) {
                        console.log('\n[PERFORMANCE]:');
                        console.log(`  Load Complete: ${results.performance.loadComplete.toFixed(0)}ms`);
                        console.log(`  DOM Content Loaded: ${results.performance.domContentLoaded.toFixed(0)}ms`);
                        console.log(`  Resources: ${results.performance.resourceCount}`);
                        console.log(`  Transfer Size: ${(results.performance.transferSize / 1024).toFixed(2)} KB`);
                    }

                    // Summary
                    console.log('\n[SUMMARY]:');
                    const errorCount = results.errors ? results.errors.length : 0;
                    const networkIssues = results.network ? results.network.filter(r => r.status >= 400).length : 0;
                    console.log(`  Errors: ${errorCount}`);
                    console.log(`  Network Issues: ${networkIssues}`);
                    console.log(`  Status: ${errorCount === 0 && networkIssues === 0 ? 'PASSED' : 'FAILED'}`);
                }

                console.log('='.repeat(70));

                ws.close();
                resolve(results);
            }
        });

        ws.on('error', (error) => {
            clearTimeout(timeout);
            reject(new Error(`WebSocket error: ${error.message}`));
        });

        ws.on('close', () => {
            clearTimeout(timeout);
        });
    });
}

// Main
const args = process.argv.slice(2);
if (args.length === 0) {
    console.error('Usage: node cli-test.js <url> [description]');
    console.error('Example: node cli-test.js https://example.com "Quick test"');
    process.exit(1);
}

const url = args[0];
const description = args[1] || 'CLI Test';

console.log('Chrome Bridge CLI Test Tool');
console.log('='.repeat(70));
console.log(`URL: ${url}`);
console.log(`Description: ${description}`);
console.log('='.repeat(70));
console.log('');

runTest(url, description)
    .then(() => {
        console.log('\n[+] Test completed successfully');
        process.exit(0);
    })
    .catch((error) => {
        console.error(`\n[ERROR] ${error.message}`);
        console.error('\nMake sure:');
        console.error('1. Bridge server is running (node server/server.js)');
        console.error('2. Chrome Extension is installed and connected');
        console.error('3. You have a page open in Chrome where the extension can run');
        process.exit(1);
    });
