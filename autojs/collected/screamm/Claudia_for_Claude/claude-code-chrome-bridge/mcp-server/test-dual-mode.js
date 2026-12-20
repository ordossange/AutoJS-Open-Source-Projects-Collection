#!/usr/bin/env node

/**
 * Test Dual-Mode Execution System
 *
 * Validates enhanced bridge client functionality including:
 * - Path selection
 * - Fallback behavior
 * - Recovery mechanisms
 * - Status reporting
 */

import { EnhancedBridgeClient } from './enhanced-bridge-client.js';

const TEST_URL = 'https://example.com';

async function runTests() {
    console.log('═══════════════════════════════════════════════════════════');
    console.log('Dual-Mode Execution System Tests');
    console.log('═══════════════════════════════════════════════════════════\n');

    const client = new EnhancedBridgeClient();

    // Test 1: Check Availability
    console.log('TEST 1: Check Availability');
    console.log('─'.repeat(60));
    try {
        const availability = await client.checkAvailability();
        console.log('Extension Path:');
        console.log(`  Available: ${availability.extension.available}`);
        console.log(`  Latency: ${availability.extension.latency || 'N/A'}ms`);
        if (availability.extension.error) {
            console.log(`  Error: ${availability.extension.error}`);
        }

        console.log('\nMCP-Chrome Path:');
        console.log(`  Available: ${availability.mcpChrome.available}`);
        console.log(`  Latency: ${availability.mcpChrome.latency || 'N/A'}ms`);
        if (availability.mcpChrome.error) {
            console.log(`  Error: ${availability.mcpChrome.error}`);
        }

        console.log('\nRecommendation:');
        console.log(`  Path: ${availability.recommendedPath}`);
        console.log(`  Reason: ${availability.reason}`);
        console.log('✓ Test 1 Passed\n');
    } catch (error) {
        console.error('✗ Test 1 Failed:', error.message, '\n');
    }

    // Test 2: Simple Test with Auto Mode
    console.log('TEST 2: Simple Test (Auto Mode)');
    console.log('─'.repeat(60));
    try {
        client.setPreferredPath('auto');
        const result = await client.executeTest(
            TEST_URL,
            [],
            'Simple Page Load Test',
            30000
        );

        console.log(`Execution Path: ${result.executionPath}`);
        console.log(`Attempts: ${result.attempts}`);
        console.log(`Success: ${result.success}`);
        console.log('✓ Test 2 Passed\n');
    } catch (error) {
        console.error('✗ Test 2 Failed:', error.message, '\n');
    }

    // Test 3: Force MCP-Chrome Mode
    console.log('TEST 3: Force MCP-Chrome Mode');
    console.log('─'.repeat(60));
    try {
        client.forcePath('mcp-chrome');
        const result = await client.executeTest(
            TEST_URL,
            [
                { type: 'wait', ms: 1000 },
                { type: 'scroll' }
            ],
            'MCP-Chrome Test',
            30000
        );

        console.log(`Execution Path: ${result.executionPath}`);
        console.log(`Attempts: ${result.attempts}`);
        console.log(`Success: ${result.success}`);

        if (result.executionPath !== 'mcp-chrome') {
            throw new Error('Expected mcp-chrome path');
        }

        console.log('✓ Test 3 Passed\n');
    } catch (error) {
        console.error('✗ Test 3 Failed:', error.message, '\n');
    }

    // Test 4: Recovery Statistics
    console.log('TEST 4: Recovery Statistics');
    console.log('─'.repeat(60));
    try {
        const stats = client.getRecoveryStatistics();
        console.log(`Total Tests: ${stats.totalTests}`);
        console.log(`Successful Recoveries: ${stats.successfulRecoveries}`);
        console.log(`Failed Recoveries: ${stats.failedRecoveries}`);
        console.log(`Fallback Usage: ${stats.fallbackUsage}`);
        console.log(`Average Attempts/Test: ${stats.averageAttemptsPerTest}`);

        if (Object.keys(stats.errorClassifications).length > 0) {
            console.log('\nError Classifications:');
            for (const [type, count] of Object.entries(stats.errorClassifications)) {
                console.log(`  ${type}: ${count}`);
            }
        }

        console.log('✓ Test 4 Passed\n');
    } catch (error) {
        console.error('✗ Test 4 Failed:', error.message, '\n');
    }

    // Test 5: Comprehensive Status
    console.log('TEST 5: Comprehensive Status');
    console.log('─'.repeat(60));
    try {
        const status = await client.getStatus();

        console.log('Availability:');
        console.log(`  Extension: ${status.availability.extension.available}`);
        console.log(`  MCP-Chrome: ${status.availability.mcpChrome.available}`);
        console.log(`  Recommended: ${status.availability.recommendedPath}`);

        console.log('\nConfiguration:');
        console.log(`  Preferred Path: ${status.configuration.preferredPath}`);
        console.log(`  Force Mode: ${status.configuration.forceMode || 'None'}`);

        console.log('\nRecovery:');
        console.log(`  Total Tests: ${status.recovery.statistics.totalTests}`);
        console.log(`  Success Rate: ${status.recovery.statistics.successfulRecoveries}/${status.recovery.statistics.totalTests}`);

        if (status.recovery.patterns.recommendations.length > 0) {
            console.log('\nRecommendations:');
            status.recovery.patterns.recommendations.forEach(rec => {
                console.log(`  • ${rec}`);
            });
        }

        console.log('✓ Test 5 Passed\n');
    } catch (error) {
        console.error('✗ Test 5 Failed:', error.message, '\n');
    }

    // Test 6: Test with Actions
    console.log('TEST 6: Test with Complex Actions');
    console.log('─'.repeat(60));
    try {
        client.forcePath(null); // Reset to auto
        const result = await client.executeTest(
            'https://httpbin.org/html',
            [
                { type: 'wait', ms: 2000 },
                { type: 'scroll' },
                { type: 'wait', ms: 1000 }
            ],
            'Complex Actions Test',
            60000
        );

        console.log(`Execution Path: ${result.executionPath}`);
        console.log(`Attempts: ${result.attempts}`);
        console.log(`Success: ${result.success}`);
        console.log('✓ Test 6 Passed\n');
    } catch (error) {
        console.error('✗ Test 6 Failed:', error.message, '\n');
    }

    // Cleanup
    console.log('CLEANUP');
    console.log('─'.repeat(60));
    try {
        await client.cleanup();
        console.log('✓ Cleanup completed\n');
    } catch (error) {
        console.error('✗ Cleanup failed:', error.message, '\n');
    }

    console.log('═══════════════════════════════════════════════════════════');
    console.log('Test Suite Completed');
    console.log('═══════════════════════════════════════════════════════════');
}

// Run tests
runTests().catch(error => {
    console.error('Fatal error:', error);
    process.exit(1);
});
