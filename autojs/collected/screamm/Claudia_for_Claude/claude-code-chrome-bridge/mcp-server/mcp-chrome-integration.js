import puppeteer from 'puppeteer';

/**
 * MCP Chrome Integration
 *
 * Provides fallback browser automation using Puppeteer when extension is unavailable.
 * Implements Chrome DevTools Protocol (CDP) integration for direct browser control.
 */
export class McpChromeIntegration {
    constructor() {
        this.browser = null;
        this.page = null;
        this.isInitialized = false;
        this.activeRequests = new Map();
        this.consoleLogs = [];
        this.errors = [];
    }

    /**
     * Initialize browser instance
     */
    async initialize() {
        if (this.isInitialized && this.browser) {
            return true;
        }

        try {
            console.error('[MCP-Chrome] Initializing Puppeteer browser...');

            this.browser = await puppeteer.launch({
                headless: false, // Keep visible for debugging
                args: [
                    '--no-sandbox',
                    '--disable-setuid-sandbox',
                    '--disable-web-security',
                    '--disable-features=IsolateOrigins,site-per-process'
                ],
                defaultViewport: {
                    width: 1280,
                    height: 720
                }
            });

            this.isInitialized = true;
            console.error('[MCP-Chrome] ✓ Browser initialized successfully');
            return true;
        } catch (error) {
            console.error('[MCP-Chrome] ✗ Failed to initialize:', error.message);
            this.isInitialized = false;
            return false;
        }
    }

    /**
     * Execute test via Puppeteer
     */
    async executeTest(url, actions = [], description = 'Browser Test', timeout = 60000) {
        if (!this.isInitialized) {
            const initialized = await this.initialize();
            if (!initialized) {
                throw new Error('Failed to initialize mcp-chrome');
            }
        }

        this.consoleLogs = [];
        this.errors = [];
        this.activeRequests.clear();

        let page = null;

        try {
            // Create new page
            page = await this.browser.newPage();
            this.page = page;

            // Set timeout
            page.setDefaultTimeout(timeout);

            // Setup monitoring
            await this.setupMonitoring(page);

            console.error(`[MCP-Chrome] Navigating to ${url}...`);

            // Navigate to URL
            const response = await page.goto(url, {
                waitUntil: 'networkidle2',
                timeout
            });

            if (!response || !response.ok()) {
                throw new Error(`Failed to load page: ${response?.status() || 'unknown status'}`);
            }

            console.error(`[MCP-Chrome] ✓ Page loaded successfully`);

            // Execute actions
            if (actions && actions.length > 0) {
                console.error(`[MCP-Chrome] Executing ${actions.length} actions...`);
                await this.executeActions(page, actions);
                console.error(`[MCP-Chrome] ✓ All actions completed`);
            }

            // Wait for final network idle
            await page.waitForNetworkIdle({ timeout: 5000 }).catch(() => {});

            // Collect final results
            const results = await this.collectResults(page);

            console.error(`[MCP-Chrome] ✓ Test completed successfully`);

            return {
                success: true,
                results,
                executionPath: 'mcp-chrome',
                timestamp: Date.now()
            };

        } catch (error) {
            console.error(`[MCP-Chrome] ✗ Test failed:`, error.message);

            return {
                success: false,
                error: error.message,
                results: {
                    errors: this.errors.concat([{ message: error.message, stack: error.stack }]),
                    logs: this.consoleLogs,
                    network: Array.from(this.activeRequests.values())
                },
                executionPath: 'mcp-chrome',
                timestamp: Date.now()
            };

        } finally {
            // Cleanup page
            if (page) {
                await page.close().catch(() => {});
            }
            this.page = null;
        }
    }

    /**
     * Setup page monitoring (console, errors, network)
     */
    async setupMonitoring(page) {
        // Console logs
        page.on('console', msg => {
            const type = msg.type();
            const text = msg.text();

            this.consoleLogs.push({
                type,
                message: text,
                timestamp: Date.now()
            });
        });

        // Page errors
        page.on('pageerror', error => {
            this.errors.push({
                message: error.message,
                stack: error.stack,
                timestamp: Date.now()
            });
        });

        // Request failed events
        page.on('requestfailed', request => {
            const failure = request.failure();
            this.activeRequests.set(request.url(), {
                url: request.url(),
                method: request.method(),
                status: 0,
                error: failure?.errorText || 'Request failed',
                timestamp: Date.now()
            });
        });

        // Response events
        page.on('response', response => {
            this.activeRequests.set(response.url(), {
                url: response.url(),
                method: response.request().method(),
                status: response.status(),
                timestamp: Date.now()
            });
        });
    }

    /**
     * Execute test actions
     */
    async executeActions(page, actions) {
        for (let i = 0; i < actions.length; i++) {
            const action = actions[i];
            console.error(`[MCP-Chrome] Action ${i + 1}/${actions.length}: ${action.type}`);

            try {
                await this.executeAction(page, action);
            } catch (error) {
                console.error(`[MCP-Chrome] ✗ Action failed:`, error.message);
                this.errors.push({
                    message: `Action ${i + 1} (${action.type}) failed: ${error.message}`,
                    action,
                    timestamp: Date.now()
                });
                throw error;
            }
        }
    }

    /**
     * Execute single action
     */
    async executeAction(page, action) {
        switch (action.type) {
            case 'click':
                if (!action.selector) {
                    throw new Error('Click action requires selector');
                }
                await page.waitForSelector(action.selector, { visible: true, timeout: 10000 });
                await page.click(action.selector);
                break;

            case 'input':
                if (!action.selector || action.value === undefined) {
                    throw new Error('Input action requires selector and value');
                }
                await page.waitForSelector(action.selector, { visible: true, timeout: 10000 });
                await page.type(action.selector, String(action.value));
                break;

            case 'wait':
                const waitTime = action.ms || 1000;
                await page.waitForTimeout(waitTime);
                break;

            case 'scroll':
                if (action.selector) {
                    await page.waitForSelector(action.selector, { timeout: 10000 });
                    await page.evaluate(selector => {
                        document.querySelector(selector)?.scrollIntoView({
                            behavior: 'smooth',
                            block: 'center'
                        });
                    }, action.selector);
                } else {
                    await page.evaluate(() => {
                        window.scrollTo({
                            top: document.body.scrollHeight,
                            behavior: 'smooth'
                        });
                    });
                }
                await page.waitForTimeout(500);
                break;

            case 'screenshot':
                const filename = action.filename || `screenshot-${Date.now()}.png`;
                await page.screenshot({
                    path: filename,
                    fullPage: action.fullPage !== false
                });
                console.error(`[MCP-Chrome] Screenshot saved: ${filename}`);
                break;

            default:
                throw new Error(`Unknown action type: ${action.type}`);
        }
    }

    /**
     * Collect test results
     */
    async collectResults(page) {
        // Get page title
        const title = await page.title().catch(() => 'Unknown');

        // Get final URL
        const finalUrl = page.url();

        // Get page metrics
        const metrics = await page.metrics().catch(() => ({}));

        // Get performance timing
        const performanceMetrics = await page.evaluate(() => {
            const timing = window.performance.timing;
            return {
                domContentLoaded: timing.domContentLoadedEventEnd - timing.navigationStart,
                loadComplete: timing.loadEventEnd - timing.navigationStart,
                firstPaint: window.performance.getEntriesByType('paint')
                    .find(entry => entry.name === 'first-contentful-paint')?.startTime || 0
            };
        }).catch(() => ({}));

        // Filter network for failures
        const networkIssues = Array.from(this.activeRequests.values())
            .filter(req => req.status >= 400 || req.error);

        return {
            title,
            url: finalUrl,
            errors: this.errors,
            logs: this.consoleLogs.slice(-50), // Last 50 logs
            network: networkIssues,
            metrics: {
                ...metrics,
                ...performanceMetrics
            },
            summary: {
                errorCount: this.errors.length,
                logCount: this.consoleLogs.length,
                networkIssuesCount: networkIssues.length,
                networkRequestCount: this.activeRequests.size
            }
        };
    }

    /**
     * Check if browser is available
     */
    async isAvailable() {
        if (!this.isInitialized) {
            return await this.initialize();
        }

        try {
            // Check if browser is still connected
            if (this.browser && this.browser.isConnected()) {
                return true;
            }

            // Try to reconnect
            this.isInitialized = false;
            return await this.initialize();
        } catch (error) {
            return false;
        }
    }

    /**
     * Cleanup resources
     */
    async cleanup() {
        try {
            if (this.page) {
                await this.page.close().catch(() => {});
                this.page = null;
            }

            if (this.browser) {
                await this.browser.close().catch(() => {});
                this.browser = null;
            }

            this.isInitialized = false;
            this.consoleLogs = [];
            this.errors = [];
            this.activeRequests.clear();

            console.error('[MCP-Chrome] ✓ Cleanup completed');
        } catch (error) {
            console.error('[MCP-Chrome] Cleanup error:', error.message);
        }
    }

    /**
     * Get current status
     */
    getStatus() {
        return {
            initialized: this.isInitialized,
            browserConnected: this.browser?.isConnected() || false,
            activePages: this.browser?.pages?.length || 0,
            available: this.isInitialized && (this.browser?.isConnected() || false)
        };
    }
}
