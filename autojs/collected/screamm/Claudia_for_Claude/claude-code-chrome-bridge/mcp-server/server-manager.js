import { spawn } from 'child_process';
import { fileURLToPath } from 'url';
import { dirname, join } from 'path';
import http from 'http';

const __filename = fileURLToPath(import.meta.url);
const __dirname = dirname(__filename);

/**
 * Manages the lifecycle of the Bridge Server
 */
export class BridgeServerManager {
    constructor(port = 3000) {
        this.port = port;
        this.serverProcess = null;
        this.serverUrl = `http://localhost:${port}`;
        this.healthCheckUrl = `${this.serverUrl}/api/health`;
    }

    /**
     * Check if the bridge server is already running
     */
    async isRunning() {
        return new Promise((resolve) => {
            const req = http.get(this.healthCheckUrl, (res) => {
                resolve(res.statusCode === 200);
            });

            req.on('error', () => {
                resolve(false);
            });

            req.setTimeout(2000, () => {
                req.destroy();
                resolve(false);
            });
        });
    }

    /**
     * Start the bridge server
     */
    async start() {
        // Check if already running
        if (await this.isRunning()) {
            console.error('Bridge server is already running');
            return true;
        }

        console.error('Starting bridge server...');

        // Get server directory path
        const serverDir = join(__dirname, '..', 'server');
        const serverScript = join(serverDir, 'server.js');

        // Spawn server process
        this.serverProcess = spawn('node', [serverScript], {
            cwd: serverDir,
            stdio: ['ignore', 'pipe', 'pipe'],
            detached: false
        });

        // Handle server output
        this.serverProcess.stdout.on('data', (data) => {
            console.error(`[Bridge Server] ${data.toString().trim()}`);
        });

        this.serverProcess.stderr.on('data', (data) => {
            console.error(`[Bridge Server Error] ${data.toString().trim()}`);
        });

        this.serverProcess.on('error', (error) => {
            console.error(`Failed to start bridge server: ${error.message}`);
        });

        this.serverProcess.on('exit', (code, signal) => {
            console.error(`Bridge server exited with code ${code}, signal ${signal}`);
            this.serverProcess = null;
        });

        // Wait for server to be ready
        const maxAttempts = 30;
        for (let i = 0; i < maxAttempts; i++) {
            await this.sleep(1000);
            if (await this.isRunning()) {
                console.error('✓ Bridge server started successfully');
                return true;
            }
        }

        console.error('✗ Bridge server failed to start within timeout');
        this.stop();
        return false;
    }

    /**
     * Stop the bridge server
     */
    stop() {
        if (this.serverProcess) {
            console.error('Stopping bridge server...');
            this.serverProcess.kill();
            this.serverProcess = null;
        }
    }

    /**
     * Get server status
     */
    async getStatus() {
        const running = await this.isRunning();
        if (!running) {
            return {
                running: false,
                message: 'Bridge server is not running'
            };
        }

        try {
            const data = await this.fetchJson(this.healthCheckUrl);
            return {
                running: true,
                status: data.status,
                connections: data.connections,
                activeTests: data.activeTests,
                completedTests: data.completedTests
            };
        } catch (error) {
            return {
                running: false,
                error: error.message
            };
        }
    }

    /**
     * Helper: Fetch JSON from URL
     */
    fetchJson(url) {
        return new Promise((resolve, reject) => {
            http.get(url, (res) => {
                let data = '';
                res.on('data', (chunk) => data += chunk);
                res.on('end', () => {
                    try {
                        resolve(JSON.parse(data));
                    } catch (error) {
                        reject(error);
                    }
                });
            }).on('error', reject);
        });
    }

    /**
     * Helper: Sleep for ms
     */
    sleep(ms) {
        return new Promise(resolve => setTimeout(resolve, ms));
    }
}
