#!/usr/bin/env node

/**
 * FULLY AUTOMATIC CLI tool using MCP-Chrome (Playwright)
 * No manual steps needed!
 *
 * Usage: node cli-test-auto.js <url> [description]
 */

import { chromium } from 'playwright';

async function runTest(url, description = 'Auto CLI Test') {
    console.log('Chrome Bridge - Automatic Test (MCP-Chrome)');
    console.log('='.repeat(70));
    console.log(`URL: ${url}`);
    console.log(`Description: ${description}`);
    console.log('='.repeat(70));
    console.log('');

    console.log('[*] Launching browser...');
    const browser = await chromium.launch({ headless: true }); // false = see browser, true = hidden
    const context = await browser.newContext();
    const page = await context.newPage();

    const results = {
        logs: [],
        errors: [],
        network: [],
        performance: {},
        timestamp: Date.now()
    };

    // Collect console logs
    page.on('console', msg => {
        results.logs.push({
            type: msg.type(),
            message: msg.text(),
            timestamp: Date.now()
        });
    });

    // Collect JavaScript errors
    page.on('pageerror', error => {
        results.errors.push({
            message: error.message,
            stack: error.stack,
            timestamp: Date.now()
        });
    });

    // Collect network requests
    page.on('response', async response => {
        const request = response.request();

        results.network.push({
            url: request.url(),
            method: request.method(),
            status: response.status(),
            statusText: response.statusText(),
            timestamp: Date.now()
        });
    });

    console.log(`[*] Navigating to ${url}...`);

    try {
        // Navigate to URL
        const startTime = Date.now();
        await page.goto(url, { waitUntil: 'networkidle', timeout: 30000 });
        const loadTime = Date.now() - startTime;

        console.log(`[+] Page loaded in ${loadTime}ms`);

        // Get performance metrics
        const performanceMetrics = await page.evaluate(() => {
            const perf = window.performance;
            const timing = perf.timing;
            const navigation = perf.getEntriesByType('navigation')[0];

            return {
                domContentLoaded: timing.domContentLoadedEventEnd - timing.navigationStart,
                loadComplete: timing.loadEventEnd - timing.navigationStart,
                domInteractive: timing.domInteractive - timing.navigationStart,
                resourceCount: perf.getEntriesByType('resource').length,
                transferSize: navigation ? navigation.transferSize : 0
            };
        });

        results.performance = performanceMetrics;

        // Wait a bit for any async operations
        await page.waitForTimeout(2000);

        // Print results
        console.log('\n' + '='.repeat(70));
        console.log('TEST RESULTS:');
        console.log('='.repeat(70));

        // Errors
        if (results.errors.length > 0) {
            console.log('\n[ERRORS DETECTED]:');
            results.errors.forEach((err, i) => {
                console.log(`\nError ${i + 1}:`);
                console.log(`  Message: ${err.message}`);
                if (err.stack) {
                    const lines = err.stack.split('\n').slice(0, 3);
                    console.log(`  Stack:\n    ${lines.join('\n    ')}`);
                }
            });
        } else {
            console.log('\n[ERRORS]: None');
        }

        // Console logs
        if (results.logs.length > 0) {
            console.log('\n[CONSOLE LOGS]:');
            results.logs.slice(0, 15).forEach(log => {
                console.log(`  [${log.type.toUpperCase()}] ${log.message}`);
            });
            if (results.logs.length > 15) {
                console.log(`  ... and ${results.logs.length - 15} more`);
            }
        }

        // Network issues
        const failedRequests = results.network.filter(r => r.status >= 400);
        if (failedRequests.length > 0) {
            console.log('\n[NETWORK ISSUES]:');
            failedRequests.forEach(req => {
                console.log(`  ${req.status} - ${req.url}`);
            });
        }

        // Performance
        console.log('\n[PERFORMANCE]:');
        console.log(`  Load Complete: ${performanceMetrics.loadComplete.toFixed(0)}ms`);
        console.log(`  DOM Content Loaded: ${performanceMetrics.domContentLoaded.toFixed(0)}ms`);
        console.log(`  DOM Interactive: ${performanceMetrics.domInteractive.toFixed(0)}ms`);
        console.log(`  Resources: ${performanceMetrics.resourceCount}`);
        console.log(`  Transfer Size: ${(performanceMetrics.transferSize / 1024).toFixed(2)} KB`);

        // Summary
        console.log('\n[SUMMARY]:');
        const errorCount = results.errors.length;
        const networkIssues = failedRequests.length;
        console.log(`  Errors: ${errorCount}`);
        console.log(`  Network Issues: ${networkIssues}`);
        console.log(`  Status: ${errorCount === 0 && networkIssues === 0 ? 'PASSED' : 'FAILED'}`);

        console.log('='.repeat(70));

    } catch (error) {
        console.error(`\n[ERROR] Navigation failed: ${error.message}`);
        results.error = error.message;
    } finally {
        console.log('\n[*] Closing browser...');
        await browser.close();
    }

    return results;
}

// Main
const args = process.argv.slice(2);
if (args.length === 0) {
    console.error('Usage: node cli-test-auto.js <url> [description]');
    console.error('Example: node cli-test-auto.js https://example.com "Quick test"');
    process.exit(1);
}

const url = args[0];
const description = args[1] || 'Auto CLI Test';

runTest(url, description)
    .then(() => {
        console.log('\n[+] Test completed successfully');
        process.exit(0);
    })
    .catch((error) => {
        console.error(`\n[ERROR] ${error.message}`);
        console.error(error.stack);
        process.exit(1);
    });
