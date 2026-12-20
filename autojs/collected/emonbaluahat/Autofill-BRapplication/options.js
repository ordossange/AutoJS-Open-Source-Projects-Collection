// BDRIS Auto-fill Assistant - Options Page Script

class BDRISOptions {
    constructor() {
        this.defaultSettings = {
            extensionEnabled: true,
            autoDetectForms: true,
            showNotifications: true,
            language: 'bn',
            debugMode: false,
            fillDelay: 500,
            dropdownTimeout: 15000
        };
        
        this.init();
    }

    async init() {
        await this.loadSettings();
        this.setupEventListeners();
        this.setupTabs();
        this.loadStats();
        this.checkWelcomeMode();
    }

    async loadSettings() {
        try {
            const settings = await chrome.storage.sync.get();
            
            // Apply settings to UI
            document.getElementById('extension-enabled').checked = settings.extensionEnabled !== false;
            document.getElementById('auto-detect-forms').checked = settings.autoDetectForms !== false;
            document.getElementById('show-notifications').checked = settings.showNotifications !== false;
            document.getElementById('language-select').value = settings.language || 'bn';
            document.getElementById('debug-mode').checked = settings.debugMode || false;
            document.getElementById('fill-delay').value = settings.fillDelay || 500;
            document.getElementById('dropdown-timeout').value = settings.dropdownTimeout || 15000;
            
            console.log('Settings loaded:', settings);
        } catch (error) {
            console.error('Error loading settings:', error);
            this.showNotification('সেটিংস লোড করতে ত্রুটি', 'error');
        }
    }

    async saveSettings() {
        try {
            const settings = {
                extensionEnabled: document.getElementById('extension-enabled').checked,
                autoDetectForms: document.getElementById('auto-detect-forms').checked,
                showNotifications: document.getElementById('show-notifications').checked,
                language: document.getElementById('language-select').value,
                debugMode: document.getElementById('debug-mode').checked,
                fillDelay: parseInt(document.getElementById('fill-delay').value),
                dropdownTimeout: parseInt(document.getElementById('dropdown-timeout').value),
                lastUpdated: new Date().toISOString()
            };

            await chrome.storage.sync.set(settings);
            this.showNotification('সেটিংস সফলভাবে সংরক্ষিত হয়েছে!', 'success');
            console.log('Settings saved:', settings);
        } catch (error) {
            console.error('Error saving settings:', error);
            this.showNotification('সেটিংস সংরক্ষণে ত্রুটি', 'error');
        }
    }

    setupEventListeners() {
        // Save settings button
        document.getElementById('save-settings-btn').addEventListener('click', () => {
            this.saveSettings();
        });

        // Auto-save on change
        const autoSaveElements = [
            'extension-enabled', 'auto-detect-forms', 'show-notifications',
            'language-select', 'debug-mode', 'fill-delay', 'dropdown-timeout'
        ];

        autoSaveElements.forEach(id => {
            const element = document.getElementById(id);
            if (element) {
                element.addEventListener('change', () => {
                    this.saveSettings();
                });
            }
        });

        // Data management buttons
        document.getElementById('export-data-btn').addEventListener('click', () => {
            this.exportData();
        });

        document.getElementById('import-data-btn').addEventListener('click', () => {
            this.importData();
        });

        document.getElementById('clear-data-btn').addEventListener('click', () => {
            this.clearData();
        });

        document.getElementById('reset-settings-btn').addEventListener('click', () => {
            this.resetSettings();
        });

        // About section buttons
        document.getElementById('help-btn').addEventListener('click', () => {
            this.showHelp();
        });

        document.getElementById('feedback-btn').addEventListener('click', () => {
            this.showFeedback();
        });

        document.getElementById('github-btn').addEventListener('click', () => {
            window.open('https://github.com/bdris-helper/extension', '_blank');
        });

        // File import handler
        document.getElementById('import-file-input').addEventListener('change', (e) => {
            this.handleFileImport(e);
        });
    }

    setupTabs() {
        const tabButtons = document.querySelectorAll('.nav-tab');
        const tabContents = document.querySelectorAll('.tab-content');

        tabButtons.forEach(button => {
            button.addEventListener('click', () => {
                const targetTab = button.getAttribute('data-tab');
                
                // Remove active class from all tabs and contents
                tabButtons.forEach(btn => btn.classList.remove('active'));
                tabContents.forEach(content => content.classList.remove('active'));
                
                // Add active class to clicked tab and corresponding content
                button.classList.add('active');
                document.getElementById(`${targetTab}-tab`).classList.add('active');
            });
        });
    }

    async loadStats() {
        try {
            const stats = await chrome.storage.local.get(['formsFilledCount', 'lastUsed']);
            
            document.getElementById('forms-filled-count').textContent = stats.formsFilledCount || 0;
            
            if (stats.lastUsed) {
                const lastUsedDate = new Date(stats.lastUsed);
                document.getElementById('last-used-date').textContent = lastUsedDate.toLocaleDateString('bn-BD');
            } else {
                document.getElementById('last-used-date').textContent = 'কখনো নয়';
            }
            
            document.getElementById('extension-version').textContent = '1.0.0';
        } catch (error) {
            console.error('Error loading stats:', error);
        }
    }

    async exportData() {
        try {
            const syncData = await chrome.storage.sync.get();
            const localData = await chrome.storage.local.get();
            
            const exportData = {
                settings: syncData,
                stats: localData,
                exportDate: new Date().toISOString(),
                version: '1.0.0'
            };

            const dataStr = JSON.stringify(exportData, null, 2);
            const dataBlob = new Blob([dataStr], { type: 'application/json' });
            
            const url = URL.createObjectURL(dataBlob);
            const link = document.createElement('a');
            link.href = url;
            link.download = `bdris-autofill-backup-${new Date().toISOString().split('T')[0]}.json`;
            link.click();
            
            URL.revokeObjectURL(url);
            this.showNotification('ডেটা সফলভাবে এক্সপোর্ট হয়েছে!', 'success');
        } catch (error) {
            console.error('Export error:', error);
            this.showNotification('ডেটা এক্সপোর্টে ত্রুটি', 'error');
        }
    }

    importData() {
        document.getElementById('import-file-input').click();
    }

    async handleFileImport(event) {
        const file = event.target.files[0];
        if (!file) return;

        try {
            const text = await file.text();
            const importData = JSON.parse(text);
            
            if (!importData.settings || !importData.version) {
                throw new Error('Invalid backup file format');
            }

            // Confirm import
            const confirmed = confirm('আপনি কি নিশ্চিত যে আপনি এই ডেটা ইমপোর্ট করতে চান? এটি বর্তমান সেটিংস প্রতিস্থাপন করবে।');
            if (!confirmed) return;

            // Import settings
            await chrome.storage.sync.set(importData.settings);
            
            // Import stats if available
            if (importData.stats) {
                await chrome.storage.local.set(importData.stats);
            }

            // Reload UI
            await this.loadSettings();
            await this.loadStats();
            
            this.showNotification('ডেটা সফলভাবে ইমপোর্ট হয়েছে!', 'success');
        } catch (error) {
            console.error('Import error:', error);
            this.showNotification('ডেটা ইমপোর্টে ত্রুটি। ফাইল সঠিক কিনা পরীক্ষা করুন।', 'error');
        }
        
        // Clear file input
        event.target.value = '';
    }

    async clearData() {
        const confirmed = confirm('আপনি কি নিশ্চিত যে আপনি সব সংরক্ষিত ডেটা মুছে ফেলতে চান? এই কাজটি পূর্বাবস্থায় ফেরানো যাবে না।');
        if (!confirmed) return;

        try {
            await chrome.storage.sync.clear();
            await chrome.storage.local.clear();
            
            // Reset to defaults
            await chrome.storage.sync.set(this.defaultSettings);
            
            // Reload UI
            await this.loadSettings();
            await this.loadStats();
            
            this.showNotification('সব ডেটা সফলভাবে মুছে ফেলা হয়েছে!', 'success');
        } catch (error) {
            console.error('Clear data error:', error);
            this.showNotification('ডেটা মুছতে ত্রুটি', 'error');
        }
    }

    async resetSettings() {
        const confirmed = confirm('আপনি কি নিশ্চিত যে আপনি সব সেটিংস ডিফল্ট অবস্থায় ফিরিয়ে আনতে চান?');
        if (!confirmed) return;

        try {
            // Keep user data but reset settings
            const userData = await chrome.storage.sync.get(['selectedGender', 'selectedBirthOrder', 'selectedVillage']);
            
            await chrome.storage.sync.clear();
            await chrome.storage.sync.set({ ...this.defaultSettings, ...userData });
            
            // Reload UI
            await this.loadSettings();
            
            this.showNotification('সেটিংস ডিফল্ট অবস্থায় ফিরিয়ে আনা হয়েছে!', 'success');
        } catch (error) {
            console.error('Reset settings error:', error);
            this.showNotification('সেটিংস রিসেট করতে ত্রুটি', 'error');
        }
    }

    showHelp() {
        const helpText = `
BDRIS Auto-fill Assistant সাহায্য

🔧 ব্যবহারের নিয়ম:
1. BDRIS জন্ম নিবন্ধন পৃষ্ঠায় যান
2. এক্সটেনশন আইকনে ক্লিক করুন
3. লিঙ্গ, জন্মক্রম এবং গ্রাম নির্বাচন করুন
4. "ফর্ম পূরণ করুন" বাটনে ক্লিক করুন

⚙️ সেটিংস:
• এক্সটেনশন সক্রিয়/নিষ্ক্রিয় করুন
• স্বয়ংক্রিয় ফর্ম সনাক্তকরণ চালু/বন্ধ করুন
• বিজ্ঞপ্তি দেখানো/লুকানো
• ভাষা পরিবর্তন

💾 ডেটা ব্যবস্থাপনা:
• আপনার সেটিংস এক্সপোর্ট/ইমপোর্ট করুন
• ডেটা ব্যাকআপ নিন
• সব ডেটা মুছে ফেলুন

❓ সমস্যা সমাধান:
• পৃষ্ঠা রিফ্রেশ করুন
• এক্সটেনশন পুনরায় লোড করুন
• ব্রাউজার রিস্টার্ট করুন
        `;
        
        alert(helpText);
    }

    showFeedback() {
        const feedbackText = `
আপনার মতামত আমাদের কাছে গুরুত্বপূর্ণ!

📧 ইমেইল: support@bdris-helper.com
🐙 GitHub: https://github.com/bdris-helper/extension
💬 ফিডব্যাক ফর্ম: https://forms.gle/bdris-feedback

আপনার অভিজ্ঞতা, সমস্যা বা পরামর্শ শেয়ার করুন।
আমরা ক্রমাগত এক্সটেনশনটি উন্নত করার চেষ্টা করছি।
        `;
        
        alert(feedbackText);
    }

    checkWelcomeMode() {
        const urlParams = new URLSearchParams(window.location.search);
        if (urlParams.get('welcome') === 'true') {
            // Show welcome message
            setTimeout(() => {
                this.showNotification('BDRIS Auto-fill Assistant এ স্বাগতম! 🎉', 'success');
            }, 500);
        }
    }

    showNotification(message, type = 'info') {
        // Remove existing notifications
        const existingNotifications = document.querySelectorAll('.notification');
        existingNotifications.forEach(n => n.remove());

        const notification = document.createElement('div');
        notification.className = `notification notification-${type}`;
        notification.innerHTML = `
            <div style="
                position: fixed;
                top: 20px;
                right: 20px;
                background: ${type === 'success' ? '#28a745' : type === 'error' ? '#dc3545' : '#007bff'};
                color: white;
                padding: 15px 20px;
                border-radius: 8px;
                font-size: 14px;
                font-weight: 500;
                box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);
                z-index: 10000;
                animation: slideInRight 0.3s ease-out;
                max-width: 350px;
            ">
                ${message}
            </div>
            <style>
                @keyframes slideInRight {
                    from { transform: translateX(100%); opacity: 0; }
                    to { transform: translateX(0); opacity: 1; }
                }
                @keyframes slideOutRight {
                    from { transform: translateX(0); opacity: 1; }
                    to { transform: translateX(100%); opacity: 0; }
                }
            </style>
        `;
        
        document.body.appendChild(notification);

        // Auto remove after 4 seconds
        setTimeout(() => {
            if (notification.parentNode) {
                notification.style.animation = 'slideOutRight 0.3s ease-in forwards';
                setTimeout(() => notification.remove(), 300);
            }
        }, 4000);
    }
}

// Initialize options page when DOM is loaded
document.addEventListener('DOMContentLoaded', () => {
    new BDRISOptions();
});
