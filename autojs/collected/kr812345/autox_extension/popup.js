document.addEventListener('DOMContentLoaded', () => {
    // Elements
    const powerToggle = document.getElementById('powerToggle');
    const statusIndicator = document.querySelector('.status-indicator');
    const statusText = document.getElementById('statusText');
    const apiKeyInput = document.getElementById('apiKey');
    const licenseKeyInput = document.getElementById('licenseKey');
    const customPromptInput = document.getElementById('customPrompt');
    const customPromptGroup = document.getElementById('customPromptGroup');
    const minDelayInput = document.getElementById('minDelay');
    const maxDelayInput = document.getElementById('maxDelay');
    const autoLikeInput = document.getElementById('autoLike');
    const saveBtn = document.getElementById('saveBtn');
    const saveMessage = document.getElementById('saveMessage');

    // Load saved settings
    chrome.storage.sync.get(
        ['isActive', 'apiKey', 'minDelay', 'maxDelay', 'autoLike', 'licenseKey', 'customPrompt', 'isPro'], 
        (items) => {
            if (items.isActive !== undefined) {
                powerToggle.checked = items.isActive;
                updateStatusUI(items.isActive);
            }
            if (items.apiKey) apiKeyInput.value = items.apiKey;
            if (items.licenseKey) licenseKeyInput.value = items.licenseKey;
            if (items.customPrompt) customPromptInput.value = items.customPrompt;
            updateProUI(items.isPro);
            
            if (items.minDelay) minDelayInput.value = items.minDelay;
            if (items.maxDelay) maxDelayInput.value = items.maxDelay;
            if (items.autoLike !== undefined) autoLikeInput.checked = items.autoLike;
        }
    );

    function updateProUI(isPro) {
        if (isPro) {
            customPromptGroup.classList.remove('locked');
            customPromptInput.disabled = false;
        } else {
            customPromptGroup.classList.add('locked');
            customPromptInput.disabled = true;
        }
    }

    function updateStatusUI(isActive) {
        if (isActive) {
            statusIndicator.classList.add('active');
            statusText.textContent = 'Active & Monitoring';
            statusText.style.color = 'var(--success)';
        } else {
            statusIndicator.classList.remove('active');
            statusText.textContent = 'Off';
            statusText.style.color = 'var(--text-secondary)';
        }
    }

    // Toggle listener
    powerToggle.addEventListener('change', (e) => {
        const isActive = e.target.checked;
        chrome.storage.sync.set({ isActive: isActive });
        updateStatusUI(isActive);
        
        // Notify content script of state change
        chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
            if (tabs[0] && tabs[0].url && tabs[0].url.includes('x.com')) {
                 chrome.tabs.sendMessage(tabs[0].id, { action: "toggleState", isActive: isActive }).catch(() => {
                     // Tab might not have the content script loaded yet
                 });
            }
        });
    });

    // Save button listener
    saveBtn.addEventListener('click', async () => {
        const apiKey = apiKeyInput.value.trim();
        const licenseKey = licenseKeyInput.value.trim();
        const customPrompt = customPromptInput.value.trim();
        const minDelay = parseInt(minDelayInput.value, 10);
        const maxDelay = parseInt(maxDelayInput.value, 10);
        const autoLike = autoLikeInput.checked;

        if (minDelay >= maxDelay) {
            showSaveMessage("Min delay must be less than max delay", true);
            return;
        }

        saveBtn.disabled = true;
        saveBtn.textContent = 'Saving...';

        let isPro = false;
        if (licenseKey) {
            try {
                // Call the custom Vercel proxy backend for Paddle License Verification
                
                const res = await fetch('https://auto-x-omega.vercel.app/api/verify-license', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        product_id: 'pro_01kka3w4ck66awjtx2fcnsbpn8',
                        license_code: licenseKey
                    })
                });
                
                const data = await res.json();
                
                // Assuming the proxy returns { valid: true } after checking with Paddle
                if (data.valid) {
                    isPro = true;
                } else {
                    showSaveMessage("Invalid License Key", true);
                    saveBtn.disabled = false;
                    saveBtn.textContent = 'Save Settings';
                    return;
                }
            } catch (e) {
                showSaveMessage("Error validating key", true);
                saveBtn.disabled = false;
                saveBtn.textContent = 'Save Settings';
                return;
            }
        }

        updateProUI(isPro);

        chrome.storage.sync.set(
            {
                apiKey,
                licenseKey,
                customPrompt,
                isPro,
                minDelay,
                maxDelay,
                autoLike
            }, 
            () => {
                showSaveMessage("Settings saved successfully!");
                saveBtn.disabled = false;
                saveBtn.textContent = 'Save Settings';
            }
        );
    });

    function showSaveMessage(msg, isError = false) {
        saveMessage.textContent = msg;
        saveMessage.style.color = isError ? 'var(--danger)' : 'var(--success)';
        saveMessage.classList.add('show');
        
        setTimeout(() => {
            saveMessage.classList.remove('show');
        }, 2500);
    }
});
