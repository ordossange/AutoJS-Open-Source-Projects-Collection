// BDRIS Auto-fill Assistant - Background Script (Service Worker)

console.log('🚀 BDRIS Auto-fill Background Script Loading...');

// Initialize extension
initializeExtension();

function initializeExtension() {
    console.log('✅ BDRIS Auto-fill Background Script initialized');
    setupEventListeners();
    setupContextMenu();
}

function setupEventListeners() {
    console.log('🔧 Setting up event listeners...');

    // Extension installation/update handler
    chrome.runtime.onInstalled.addListener((details) => {
        console.log('📦 Extension installed/updated:', details.reason);
        if (details.reason === 'install') {
            handleFirstInstall();
        } else if (details.reason === 'update') {
            handleUpdate(details.previousVersion);
        }
    });

    // Tab update listener to inject content script if needed
    chrome.tabs.onUpdated.addListener((tabId, changeInfo, tab) => {
        if (changeInfo.status === 'complete' && tab.url && tab.url.includes('bdris.gov.bd')) {
            console.log('🌐 BDRIS page detected, injecting content script...');
            injectContentScriptIfNeeded(tabId);
        }
    });

    // Message handler for communication between components
    chrome.runtime.onMessage.addListener((request, sender, sendResponse) => {
        console.log('📨 Message received:', request.action);
        handleMessage(request, sender, sendResponse);
        return true; // Keep message channel open for async responses
    });

    // Browser action click handler - Default to sidebar
    chrome.action.onClicked.addListener((tab) => {
        console.log('🖱️ Extension icon clicked');
        handleActionClick(tab);
    });

    console.log('✅ Event listeners setup complete');
}

function setupContextMenu() {
    console.log('📋 Setting up context menu...');
    chrome.contextMenus.removeAll(() => {
            // Main parent menu
            chrome.contextMenus.create({
                id: 'bdris-main',
                title: '🇧🇩 BDRIS Auto-fill Assistant',
                contexts: ['page', 'selection', 'link', 'editable', 'frame']
            });

            // Quick actions submenu
            chrome.contextMenus.create({
                id: 'bdris-quick-actions',
                parentId: 'bdris-main',
                title: '⚡ দ্রুত কার্যক্রম',
                contexts: ['page']
            });

            chrome.contextMenus.create({
                id: 'bdris-autofill',
                parentId: 'bdris-quick-actions',
                title: '📝 ফর্ম পূরণ করুন',
                contexts: ['page'],
                documentUrlPatterns: ['*://*.bdris.gov.bd/*']
            });

            chrome.contextMenus.create({
                id: 'bdris-clear',
                parentId: 'bdris-quick-actions',
                title: '🗑️ ফর্ম পরিষ্কার করুন',
                contexts: ['page'],
                documentUrlPatterns: ['*://*.bdris.gov.bd/*']
            });

            // Interface options submenu
            chrome.contextMenus.create({
                id: 'bdris-interface',
                parentId: 'bdris-main',
                title: '🖥️ ইন্টারফেস',
                contexts: ['page']
            });

            chrome.contextMenus.create({
                id: 'bdris-sidebar',
                parentId: 'bdris-interface',
                title: '📋 সাইডবার খুলুন (ডিফল্ট)',
                contexts: ['page']
            });

            chrome.contextMenus.create({
                id: 'bdris-popup',
                parentId: 'bdris-interface',
                title: '🔲 পপআপ মোড',
                contexts: ['page']
            });

            // Separator
            chrome.contextMenus.create({
                id: 'bdris-separator1',
                parentId: 'bdris-main',
                type: 'separator',
                contexts: ['page']
            });

            // Tools submenu
            chrome.contextMenus.create({
                id: 'bdris-tools',
                parentId: 'bdris-main',
                title: '🔧 টুলস',
                contexts: ['page']
            });

            chrome.contextMenus.create({
                id: 'bdris-settings',
                parentId: 'bdris-tools',
                title: '⚙️ সেটিংস',
                contexts: ['page']
            });

            chrome.contextMenus.create({
                id: 'bdris-help',
                parentId: 'bdris-tools',
                title: '❓ সাহায্য',
                contexts: ['page']
            });

            chrome.contextMenus.create({
                id: 'bdris-about',
                parentId: 'bdris-tools',
                title: 'ℹ️ সম্পর্কে',
                contexts: ['page']
            });

            // Separator
            chrome.contextMenus.create({
                id: 'bdris-separator2',
                parentId: 'bdris-main',
                type: 'separator',
                contexts: ['page']
            });

            // Enable/Disable toggle
            chrome.contextMenus.create({
                id: 'bdris-toggle',
                parentId: 'bdris-main',
                title: '✅ এক্সটেনশন সক্রিয় আছে',
                contexts: ['page']
            });
        });

        chrome.contextMenus.onClicked.addListener((info, tab) => {
            handleContextMenuClick(info, tab);
        });

        console.log('✅ Context menu setup complete');
    });
}

async function handleFirstInstall() {
        console.log('BDRIS Auto-fill Extension installed for the first time');

        // Set default settings
        await chrome.storage.sync.set({
            extensionEnabled: true,
            autoDetectForms: true,
            showNotifications: true,
            language: 'bn',
            version: '1.0.0'
        });

        // Open welcome page
        chrome.tabs.create({
            url: chrome.runtime.getURL('options.html?welcome=true')
        });
    }

    async handleUpdate(previousVersion) {
        console.log(`BDRIS Auto-fill Extension updated from ${previousVersion} to 1.0.0`);

        // Handle any migration logic here
        const settings = await chrome.storage.sync.get();
        if (!settings.version) {
            settings.version = '1.0.0';
            await chrome.storage.sync.set(settings);
        }

        // Show update notification
        showUpdateNotification();
    }

async function injectContentScriptIfNeeded(tabId) {
        try {
            // Check if content script is already injected
            const response = await chrome.tabs.sendMessage(tabId, { action: 'ping' });
            if (response && response.pong) {
                return; // Content script already active
            }
        } catch (error) {
            // Content script not injected, inject it
            try {
                await chrome.scripting.executeScript({
                    target: { tabId: tabId },
                    files: ['content.js']
                });
                console.log('Content script injected into tab:', tabId);
            } catch (injectError) {
                console.error('Failed to inject content script:', injectError);
            }
        }
    }

async function handleMessage(request, sender, sendResponse) {
        switch (request.action) {
            case 'getSettings':
                const settings = await chrome.storage.sync.get();
                sendResponse(settings);
                break;

            case 'saveSettings':
                await chrome.storage.sync.set(request.settings);
                sendResponse({ success: true });
                break;

            case 'checkBDRISPage':
                const isValidPage = sender.tab && sender.tab.url && sender.tab.url.includes('bdris.gov.bd');
                sendResponse({ isValidPage });
                break;

            case 'showNotification':
                showNotification(request.title, request.message, request.type);
                sendResponse({ success: true });
                break;

            case 'openOptionsPage':
                chrome.runtime.openOptionsPage();
                sendResponse({ success: true });
                break;

            default:
                sendResponse({ error: 'Unknown action' });
        }
    }

async function handleActionClick(tab) {
        // Default to sidebar mode
        try {
            await chrome.sidePanel.open({ tabId: tab.id });
        } catch (error) {
            console.error('Failed to open sidebar, falling back to popup:', error);
            // Fallback to popup if sidebar not supported
            if (tab.url && tab.url.includes('bdris.gov.bd')) {
                try {
                    await chrome.tabs.sendMessage(tab.id, { action: 'showQuickFill' });
                } catch (error) {
                    console.error('Failed to communicate with content script:', error);
                    await injectContentScriptIfNeeded(tab.id);
                }
            } else {
                showNotification(
                    'BDRIS Auto-fill',
                    'অনুগ্রহ করে BDRIS ওয়েবসাইটে যান',
                    'info'
                );
            }
        }
    }

async function handleContextMenuClick(info, tab) {
        switch (info.menuItemId) {
            case 'bdris-autofill':
                try {
                    await chrome.tabs.sendMessage(tab.id, { action: 'fillForm' });
                } catch (error) {
                    console.error('Context menu autofill failed:', error);
                    await injectContentScriptIfNeeded(tab.id);
                }
                break;

            case 'bdris-clear':
                try {
                    await chrome.tabs.sendMessage(tab.id, { action: 'clearForm' });
                } catch (error) {
                    console.error('Context menu clear failed:', error);
                }
                break;

            case 'bdris-sidebar':
                try {
                    await chrome.sidePanel.open({ tabId: tab.id });
                } catch (error) {
                    console.error('Failed to open sidebar:', error);
                    showNotification(
                        'সাইডবার সাপোর্ট',
                        'আপনার ব্রাউজার সাইডবার সাপোর্ট করে না।',
                        'error'
                    );
                }
                break;

            case 'bdris-popup':
                try {
                    // Create popup window
                    await chrome.windows.create({
                        url: chrome.runtime.getURL('popup.html'),
                        type: 'popup',
                        width: 400,
                        height: 600,
                        focused: true
                    });
                } catch (error) {
                    console.error('Failed to open popup:', error);
                }
                break;

            case 'bdris-settings':
                chrome.runtime.openOptionsPage();
                break;

            case 'bdris-help':
                showHelp();
                break;

            case 'bdris-about':
                showAbout();
                break;

            case 'bdris-toggle':
                await toggleExtension();
                break;
        }
    }

function showNotification(title, message, type = 'info') {
        const iconPath = type === 'error' ? 'icons/icon32.png' : 'icons/icon32.png';

        chrome.notifications.create({
            type: 'basic',
            iconUrl: iconPath,
            title: title,
            message: message,
            priority: type === 'error' ? 2 : 1
        });
    }

function showUpdateNotification() {
    showNotification(
        'BDRIS Auto-fill আপডেট',
        'এক্সটেনশন সফলভাবে আপডেট হয়েছে!',
        'info'
    );
}

// Utility method to check if extension is enabled
async function isExtensionEnabled() {
        const settings = await chrome.storage.sync.get(['extensionEnabled']);
        return settings.extensionEnabled !== false; // Default to true
    }

// Method to get extension statistics
async function getExtensionStats() {
        const stats = await chrome.storage.local.get(['formsFilledCount', 'lastUsed']);
        return {
            formsFilledCount: stats.formsFilledCount || 0,
            lastUsed: stats.lastUsed || null
        };
    }

// Method to update extension statistics
async function updateStats() {
    const stats = await getExtensionStats();
    await chrome.storage.local.set({
        formsFilledCount: stats.formsFilledCount + 1,
        lastUsed: new Date().toISOString()
    });
}

// Show help from context menu
function showHelp() {
        const helpText = `BDRIS Auto-fill Assistant সাহায্য

🔧 ব্যবহারের নিয়ম:
1. BDRIS জন্ম নিবন্ধন পৃষ্ঠায় যান
2. এক্সটেনশন আইকনে ক্লিক করুন (সাইডবার খুলবে)
3. অথবা রাইট-ক্লিক করে মেনু ব্যবহার করুন

📋 সাইডবার মোড (ডিফল্ট):
• বর্ধিত ইন্টারফেস
• রিয়েল-টাইম প্রগ্রেস
• উন্নত অপশন

🔲 পপআপ মোড:
• কমপ্যাক্ট ইন্টারফেস
• দ্রুত অ্যাক্সেস

⚡ রাইট-ক্লিক মেনু:
• দ্রুত ফর্ম পূরণ
• ইন্টারফেস পরিবর্তন
• সেটিংস ও সাহায্য`;

        showNotification('BDRIS সাহায্য', helpText, 'info');
    }

// Show about from context menu
function showAbout() {
        const aboutText = `BDRIS Auto-fill Assistant v1.0.0

🇧🇩 বাংলাদেশ জন্ম ও মৃত্যু নিবন্ধন তথ্য সিস্টেম (BDRIS) এর জন্য পেশাদার স্বয়ংক্রিয় ফর্ম পূরণ সহায়ক।

🌟 বৈশিষ্ট্য:
• সাইডবার ও পপআপ মোড
• স্বয়ংক্রিয় ফর্ম পূরণ
• রাইট-ক্লিক মেনু সাপোর্ট
• বাংলা ভাষা সাপোর্ট
• ডেটা সংরক্ষণ ও ব্যাকআপ

© 2024 BDRIS Helper Team`;

        showNotification('BDRIS সম্পর্কে', aboutText, 'info');
    }

// Toggle extension on/off
async function toggleExtension() {
        const settings = await chrome.storage.sync.get(['extensionEnabled']);
        const newState = !settings.extensionEnabled;

        await chrome.storage.sync.set({ extensionEnabled: newState });

        // Update context menu
        chrome.contextMenus.update('bdris-toggle', {
            title: newState ? '✅ এক্সটেনশন সক্রিয় আছে' : '❌ এক্সটেনশন নিষ্ক্রিয় আছে'
        });

        showNotification(
            'BDRIS Auto-fill',
            newState ? 'এক্সটেনশন সক্রিয় করা হয়েছে' : 'এক্সটেনশন নিষ্ক্রিয় করা হয়েছে',
            newState ? 'info' : 'warning'
        );
    }
