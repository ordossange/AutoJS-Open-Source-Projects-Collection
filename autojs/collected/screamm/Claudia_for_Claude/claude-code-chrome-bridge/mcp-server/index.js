#!/usr/bin/env node

import { Server } from '@modelcontextprotocol/sdk/server/index.js';
import { StdioServerTransport } from '@modelcontextprotocol/sdk/server/stdio.js';
import {
    CallToolRequestSchema,
    ListToolsRequestSchema,
} from '@modelcontextprotocol/sdk/types.js';
import { BridgeServerManager } from './server-manager.js';
import { BridgeClient } from './client.js';
import { EnhancedBridgeClient } from './enhanced-bridge-client.js';

/**
 * Claude Chrome Bridge MCP Server
 *
 * Provides tools for Claude Code to test web applications through Chrome browser
 * Supports dual-mode execution: Extension (primary) and MCP-Chrome (fallback)
 */

// Global instances
const serverManager = new BridgeServerManager();
const client = new BridgeClient();
const enhancedClient = new EnhancedBridgeClient();
let isServerStarted = false;

// Create MCP server
const server = new Server(
    {
        name: 'claude-chrome-bridge',
        version: '1.0.0',
    },
    {
        capabilities: {
            tools: {},
        },
    }
);

/**
 * Ensure bridge server and client are ready
 */
async function ensureReady() {
    if (!isServerStarted) {
        console.error('Initializing Chrome Bridge...');
        const started = await serverManager.start();
        if (!started) {
            throw new Error('Failed to start bridge server');
        }
        isServerStarted = true;

        // Give server a moment to fully initialize
        await new Promise(resolve => setTimeout(resolve, 1000));
    }

    if (!client.connected) {
        await client.connect();
    }

    return true;
}

/**
 * List available tools
 */
server.setRequestHandler(ListToolsRequestSchema, async () => {
    return {
        tools: [
            {
                name: 'chrome_bridge_test',
                description: 'Create a browser test for a web application. Supports dual-mode execution: tries extension first, automatically falls back to direct browser automation if needed. Test results are returned automatically.',
                inputSchema: {
                    type: 'object',
                    properties: {
                        url: {
                            type: 'string',
                            description: 'The URL of the website to test (e.g., https://example.com or http://localhost:3000)',
                        },
                        actions: {
                            type: 'array',
                            description: 'Optional array of actions to perform (click, input, wait, scroll, screenshot)',
                            items: {
                                type: 'object',
                                properties: {
                                    type: {
                                        type: 'string',
                                        enum: ['click', 'input', 'wait', 'scroll', 'screenshot'],
                                        description: 'Type of action to perform',
                                    },
                                    selector: {
                                        type: 'string',
                                        description: 'CSS selector for the element (required for click, input, scroll)',
                                    },
                                    value: {
                                        type: 'string',
                                        description: 'Value to input (required for input action)',
                                    },
                                    ms: {
                                        type: 'number',
                                        description: 'Milliseconds to wait (required for wait action)',
                                    },
                                },
                                required: ['type'],
                            },
                        },
                        description: {
                            type: 'string',
                            description: 'Description of what the test is checking',
                            default: 'Web Application Test',
                        },
                        timeout: {
                            type: 'number',
                            description: 'How long to wait for results in seconds (default: 300)',
                            default: 300,
                        },
                        execution_mode: {
                            type: 'string',
                            enum: ['auto', 'extension', 'mcp-chrome'],
                            description: 'Execution mode: auto (try extension first, fallback to mcp-chrome), extension (extension only), mcp-chrome (direct browser only)',
                            default: 'auto',
                        },
                    },
                    required: ['url'],
                },
            },
            {
                name: 'chrome_bridge_status',
                description: 'Check the status of the Chrome Bridge server, execution paths availability, and recovery statistics. Provides recommendations for optimal execution path.',
                inputSchema: {
                    type: 'object',
                    properties: {
                        detailed: {
                            type: 'boolean',
                            description: 'Include detailed recovery statistics and error patterns',
                            default: false,
                        },
                    },
                },
            },
            {
                name: 'chrome_bridge_get_results',
                description: 'Get results for a specific test by ID',
                inputSchema: {
                    type: 'object',
                    properties: {
                        test_id: {
                            type: 'string',
                            description: 'The test ID to get results for',
                        },
                    },
                    required: ['test_id'],
                },
            },
            {
                name: 'chrome_bridge_force_fallback',
                description: 'Force all future tests to use mcp-chrome (direct browser automation) instead of extension. Useful when extension is unavailable or for debugging.',
                inputSchema: {
                    type: 'object',
                    properties: {
                        enable: {
                            type: 'boolean',
                            description: 'Enable (true) or disable (false) forced fallback mode',
                            default: true,
                        },
                    },
                },
            },
        ],
    };
});

/**
 * Handle tool calls
 */
server.setRequestHandler(CallToolRequestSchema, async (request) => {
    const { name, arguments: args } = request.params;

    try {
        switch (name) {
            case 'chrome_bridge_test': {
                const {
                    url,
                    actions = [],
                    description = 'Web Application Test',
                    timeout = 300,
                    execution_mode = 'auto'
                } = args;

                // Configure execution mode
                if (execution_mode === 'mcp-chrome') {
                    enhancedClient.forcePath('mcp-chrome');
                } else if (execution_mode === 'extension') {
                    enhancedClient.forcePath('extension');
                } else {
                    enhancedClient.forcePath(null); // Auto mode
                    enhancedClient.setPreferredPath('auto');
                }

                // Execute test with enhanced client
                const result = await enhancedClient.executeTest(
                    url,
                    actions,
                    description,
                    timeout * 1000
                );

                const executionInfo = `
Execution Details:
- Path: ${result.executionPath}
- Attempts: ${result.attempts}
- Mode: ${execution_mode}
`;

                return {
                    content: [
                        {
                            type: 'text',
                            text: `Test completed successfully!\n${executionInfo}\n${result.formatted}`,
                        },
                    ],
                };
            }

            case 'chrome_bridge_status': {
                const { detailed = false } = args;

                // Get enhanced status
                const enhancedStatus = await enhancedClient.getStatus();
                const serverStatus = await serverManager.getStatus();

                let statusText = `Chrome Bridge Status:
═══════════════════════════════════════════════════════════

SERVER STATUS:
Bridge Server:   ${serverStatus.running ? '✓ Running' : '✗ Not running'}
${serverStatus.running ? `Claude Code:     ${serverStatus.connections?.claudeCode ? '✓ Connected' : '✗ Not connected'}
Web UI:          ${serverStatus.connections?.webUI > 0 ? `✓ ${serverStatus.connections.webUI} client(s)` : '✗ Not connected'}
Extension:       ${serverStatus.connections?.extension ? '✓ Connected' : '✗ Not connected'}

Active Tests:    ${serverStatus.activeTests || 0}
Completed Tests: ${serverStatus.completedTests || 0}` : ''}

EXECUTION PATHS:
Extension:       ${enhancedStatus.availability.extension.available ? '✓ Available' : '✗ Not available'}
${enhancedStatus.availability.extension.available ? `  Latency: ${enhancedStatus.availability.extension.latency}ms` : `  Error: ${enhancedStatus.availability.extension.error || 'Unknown'}`}
MCP-Chrome:      ${enhancedStatus.availability.mcpChrome.available ? '✓ Available' : '✗ Not available'}
${enhancedStatus.availability.mcpChrome.available ? `  Latency: ${enhancedStatus.availability.mcpChrome.latency}ms` : `  Error: ${enhancedStatus.availability.mcpChrome.error || 'Unknown'}`}

Recommended:     ${enhancedStatus.availability.recommendedPath}
Reason:          ${enhancedStatus.availability.reason}

CONFIGURATION:
Preferred Path:  ${enhancedStatus.configuration.preferredPath}
Force Mode:      ${enhancedStatus.configuration.forceMode || 'None (auto)'}

Web UI: http://localhost:3000
═══════════════════════════════════════════════════════════`;

                if (detailed) {
                    const stats = enhancedStatus.recovery.statistics;
                    const patterns = enhancedStatus.recovery.patterns;

                    statusText += `\n
RECOVERY STATISTICS:
Total Tests:              ${stats.totalTests}
Successful Recoveries:    ${stats.successfulRecoveries}
Failed Recoveries:        ${stats.failedRecoveries}
Fallback Usage:           ${stats.fallbackUsage}
Average Attempts/Test:    ${stats.averageAttemptsPerTest}

ERROR PATTERNS:`;

                    if (patterns.frequentErrors.length > 0) {
                        patterns.frequentErrors.forEach(([error, count]) => {
                            statusText += `\n  ${error}: ${count} occurrences`;
                        });
                    } else {
                        statusText += `\n  No errors recorded`;
                    }

                    if (patterns.recommendations.length > 0) {
                        statusText += `\n\nRECOMMENDATIONS:`;
                        patterns.recommendations.forEach(rec => {
                            statusText += `\n  • ${rec}`;
                        });
                    }
                }

                return {
                    content: [
                        {
                            type: 'text',
                            text: statusText,
                        },
                    ],
                };
            }

            case 'chrome_bridge_get_results': {
                await ensureReady();

                const { test_id } = args;
                const testData = await client.getTestStatus(test_id);

                if (!testData) {
                    return {
                        content: [
                            {
                                type: 'text',
                                text: `Test ${test_id} not found.`,
                            },
                        ],
                    };
                }

                const statusInfo = `Test: ${testData.description}
URL: ${testData.url}
Status: ${testData.status}
Created: ${new Date(testData.timestamp).toLocaleString()}
${testData.completedAt ? `Completed: ${new Date(testData.completedAt).toLocaleString()}` : ''}
Actions: ${testData.actions.length}`;

                return {
                    content: [
                        {
                            type: 'text',
                            text: statusInfo,
                        },
                    ],
                };
            }

            case 'chrome_bridge_force_fallback': {
                const { enable = true } = args;

                if (enable) {
                    enhancedClient.forcePath('mcp-chrome');
                    return {
                        content: [
                            {
                                type: 'text',
                                text: '✓ Forced fallback mode enabled\n\nAll future tests will use mcp-chrome (direct browser automation) instead of extension.\n\nTo disable, call this tool with enable=false.',
                            },
                        ],
                    };
                } else {
                    enhancedClient.forcePath(null);
                    return {
                        content: [
                            {
                                type: 'text',
                                text: '✓ Forced fallback mode disabled\n\nTests will now use automatic path selection (try extension first, fallback to mcp-chrome if needed).',
                            },
                        ],
                    };
                }
            }

            default:
                throw new Error(`Unknown tool: ${name}`);
        }
    } catch (error) {
        return {
            content: [
                {
                    type: 'text',
                    text: `Error: ${error.message}\n\nPlease ensure:\n1. The bridge server can start (if using extension mode)\n2. Chrome/Chromium is installed (if using mcp-chrome mode)\n3. You have internet access\n4. The URL is accessible`,
                },
            ],
            isError: true,
        };
    }
});

/**
 * Cleanup on exit
 */
process.on('SIGINT', async () => {
    console.error('\nShutting down Chrome Bridge MCP Server...');
    client.disconnect();
    await enhancedClient.cleanup();
    serverManager.stop();
    process.exit(0);
});

process.on('SIGTERM', async () => {
    console.error('\nShutting down Chrome Bridge MCP Server...');
    client.disconnect();
    await enhancedClient.cleanup();
    serverManager.stop();
    process.exit(0);
});

/**
 * Start the MCP server
 */
async function main() {
    console.error('Starting Claude Chrome Bridge MCP Server...');

    const transport = new StdioServerTransport();
    await server.connect(transport);

    console.error('✓ MCP Server ready');
    console.error('  The bridge server will start automatically when needed');
    console.error('  Use chrome_bridge_test tool to create tests\n');
}

main().catch((error) => {
    console.error('Fatal error:', error);
    process.exit(1);
});
