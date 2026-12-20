#!/usr/bin/env node

/**
 * Test script for Chrome Bridge MCP Server
 * Tests that the MCP server can start and respond to requests
 */

import { spawn } from 'child_process';
import { fileURLToPath } from 'url';
import { dirname, join } from 'path';

const __filename = fileURLToPath(import.meta.url);
const __dirname = dirname(__filename);

console.log('🧪 Testing Chrome Bridge MCP Server...\n');

// Start MCP server
console.log('1. Starting MCP server...');
const mcpProcess = spawn('node', [join(__dirname, 'index.js')], {
    stdio: ['pipe', 'pipe', 'pipe']
});

let responseCount = 0;
const responses = [];

mcpProcess.stdout.on('data', (data) => {
    const lines = data.toString().split('\n').filter(l => l.trim());
    lines.forEach(line => {
        try {
            const json = JSON.parse(line);
            responses.push(json);
            responseCount++;
            console.log(`   ✓ Response ${responseCount}: ${json.result ? 'Success' : 'Data'}`);
        } catch (e) {
            // Not JSON, probably a message
        }
    });
});

mcpProcess.stderr.on('data', (data) => {
    console.log(`   [Log] ${data.toString().trim()}`);
});

mcpProcess.on('error', (error) => {
    console.error(`❌ Failed to start MCP server: ${error.message}`);
    process.exit(1);
});

// Wait for server to start
await new Promise(resolve => setTimeout(resolve, 2000));

console.log('\n2. Sending initialize request...');

// Send initialize request (required by MCP protocol)
const initRequest = {
    jsonrpc: '2.0',
    id: 1,
    method: 'initialize',
    params: {
        protocolVersion: '2024-11-05',
        capabilities: {},
        clientInfo: {
            name: 'test-client',
            version: '1.0.0'
        }
    }
};

mcpProcess.stdin.write(JSON.stringify(initRequest) + '\n');

// Wait for initialize response
await new Promise(resolve => setTimeout(resolve, 1000));

console.log('\n3. Sending initialized notification...');

const initializedNotification = {
    jsonrpc: '2.0',
    method: 'notifications/initialized'
};

mcpProcess.stdin.write(JSON.stringify(initializedNotification) + '\n');

// Wait a bit
await new Promise(resolve => setTimeout(resolve, 500));

console.log('\n4. Requesting tools list...');

const toolsRequest = {
    jsonrpc: '2.0',
    id: 2,
    method: 'tools/list',
    params: {}
};

mcpProcess.stdin.write(JSON.stringify(toolsRequest) + '\n');

// Wait for tools response
await new Promise(resolve => setTimeout(resolve, 2000));

console.log('\n5. Checking server status...');

const statusRequest = {
    jsonrpc: '2.0',
    id: 3,
    method: 'tools/call',
    params: {
        name: 'chrome_bridge_status',
        arguments: {}
    }
};

mcpProcess.stdin.write(JSON.stringify(statusRequest) + '\n');

// Wait for status response
await new Promise(resolve => setTimeout(resolve, 2000));

// Cleanup
console.log('\n6. Cleaning up...');
mcpProcess.kill('SIGINT');

// Wait for graceful shutdown
await new Promise(resolve => setTimeout(resolve, 1000));

// Summary
console.log('\n' + '═'.repeat(70));
console.log('TEST SUMMARY');
console.log('═'.repeat(70));

if (responses.length > 0) {
    console.log(`✅ MCP server responded to ${responses.length} requests`);
    console.log('\nReceived responses:');
    responses.forEach((resp, i) => {
        if (resp.result?.tools) {
            console.log(`  ${i + 1}. Tools list: ${resp.result.tools.length} tools available`);
            resp.result.tools.forEach(tool => {
                console.log(`     - ${tool.name}: ${tool.description.substring(0, 60)}...`);
            });
        } else if (resp.result?.content) {
            console.log(`  ${i + 1}. Tool response: ${resp.result.content[0].text.substring(0, 80)}...`);
        } else {
            console.log(`  ${i + 1}. Response: ${JSON.stringify(resp).substring(0, 80)}...`);
        }
    });

    console.log('\n✅ MCP Server Test: PASSED');
    console.log('\nNext steps:');
    console.log('  1. Add MCP server to Claude Code config');
    console.log('  2. Restart Claude Code');
    console.log('  3. Try: "test https://example.com"');
} else {
    console.log('❌ No responses received from MCP server');
    console.log('\nTroubleshooting:');
    console.log('  1. Check that Node.js version >= 18');
    console.log('  2. Run: npm install');
    console.log('  3. Check logs above for errors');
}

console.log('═'.repeat(70) + '\n');

process.exit(responses.length > 0 ? 0 : 1);
