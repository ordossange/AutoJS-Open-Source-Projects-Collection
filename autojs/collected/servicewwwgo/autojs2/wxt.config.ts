import { readFileSync } from 'node:fs';
import { resolve } from 'node:path';
import { defineConfig } from 'wxt';

const packageJson = JSON.parse(readFileSync(resolve(__dirname, 'package.json'), 'utf-8'));
const appVersion = packageJson.version;

export default defineConfig({
    entrypointsDir: './src/entrypoints',
    modules: ['@wxt-dev/module-vue'],
    browser: 'chrome',
    manifest: {
        version: appVersion,
        name: 'AutoJS2',
        description: 'AutoJS2 - 浏览器自动化扩展（任务脚本架构）',
        permissions: [
            'activeTab',
            'tabs',
            'storage',
            'scripting',
            'alarms',
            'debugger',
            'cookies',
            'background',
            'webNavigation',
        ],
        host_permissions: ['<all_urls>'],
        action: {
            default_title: '打开 AutoJS2',
        },
        background: {
            persistent: true,
            type: 'module',
        },
    },
    dev: {
        server: {
            port: 3001,
        },
    },
    vite: () => ({
        base: '',
        build: {
            sourcemap: false,
            rollupOptions: {
                output: {
                    assetFileNames: 'assets/[name].[hash][extname]',
                    chunkFileNames: 'chunks/[name].[hash].js',
                },
            },
        },
    }),
    webExt: {
        binaries: {
            chrome: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe',
        },
        startUrls: ['https://www.facebook.com'],
        chromiumProfile: resolve('.chrome-profile'),
        keepProfileChanges: true,
        chromiumArgs: [
            '--remote-debugging-port=9222',
            '--no-first-run',
            '--no-default-browser-check',
            '--disable-features=VizDisplayCompositor',
        ],
    },
});
