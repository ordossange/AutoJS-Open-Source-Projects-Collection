document.addEventListener('DOMContentLoaded', function() {
    // Tab switching functionality
    const tabs = document.querySelectorAll('.tab-btn');
    const tabContents = document.querySelectorAll('.tab-pane');

    tabs.forEach(tab => {
        tab.addEventListener('click', () => {
            // Remove active class from all tabs and tab contents
            tabs.forEach(t => t.classList.remove('active'));
            tabContents.forEach(c => c.classList.remove('active'));

            // Add active class to clicked tab and corresponding content
            tab.classList.add('active');
            const tabId = tab.getAttribute('data-tab');
            document.getElementById(tabId).classList.add('active');

            // Add a subtle animation to the tab contents
            document.getElementById(tabId).style.animation = 'none';
            setTimeout(() => {
                document.getElementById(tabId).style.animation = 'fadeIn 0.3s ease-in-out';
            }, 10);
        });
    });

    // Add hover class to option rows in settings tab
    const optionRows = document.querySelectorAll('.option-row');
    optionRows.forEach(row => {
        row.classList.add('with-hover');
    });

    // Debug functionality
    const forceInjectBtn = document.getElementById('force-inject');
    const checkUrlBtn = document.getElementById('check-url');
    const checkElementsBtn = document.getElementById('check-elements');
    const clearDebugLogsBtn = document.getElementById('clear-debug-logs');
    const debugLogsContainer = document.getElementById('debug-logs');
    const contentScriptStatus = document.getElementById('content-script-status');

    // Function to add debug log
    function addDebugLog(message, type = 'info') {
        const timestamp = new Date().toLocaleTimeString();
        const logEntry = document.createElement('div');
        logEntry.textContent = `[${timestamp}] ${message}`;

        if (type === 'error') {
            logEntry.style.color = '#d9534f';
        } else if (type === 'success') {
            logEntry.style.color = '#5cb85c';
        }

        debugLogsContainer.appendChild(logEntry);
        debugLogsContainer.scrollTop = debugLogsContainer.scrollHeight;
        console.log(`[Debug] ${message}`);
    }

    // Force inject content script
    if (forceInjectBtn) {
        forceInjectBtn.addEventListener('click', function() {
            addDebugLog('Attempting to force inject content script...');

            chrome.runtime.sendMessage(
                { action: "injectContentScript" },
                function(response) {
                    if (response && response.success) {
                        addDebugLog('Content script injected successfully!', 'success');
                        contentScriptStatus.textContent = 'Injected';
                        contentScriptStatus.style.color = '#5cb85c';
                    } else {
                        const errorMsg = response && response.error
                            ? `Injection failed: ${response.error}`
                            : 'Injection failed with unknown error';
                        addDebugLog(errorMsg, 'error');
                        contentScriptStatus.textContent = 'Failed';
                        contentScriptStatus.style.color = '#d9534f';
                    }
                }
            );
        });
    }

    // Check current URL
    if (checkUrlBtn) {
        checkUrlBtn.addEventListener('click', function() {
            chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
                const currentTab = tabs[0];
                addDebugLog(`Current URL: ${currentTab.url}`);

                // Check if URL is compatible
                if (currentTab.url.includes('test.html') || currentTab.url.includes('ris.gov.bd')) {
                    addDebugLog('URL is compatible with this extension', 'success');
                } else {
                    addDebugLog('URL is NOT compatible. Navigate to RIS website or test page.', 'error');
                }
            });
        });
    }

    // Check form elements
    if (checkElementsBtn) {
        checkElementsBtn.addEventListener('click', function() {
            addDebugLog('Checking for required form elements...');

            chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
                chrome.tabs.sendMessage(
                    tabs[0].id,
                    { action: "checkFormElements" },
                    function(response) {
                        if (chrome.runtime.lastError) {
                            addDebugLog(`Error: ${chrome.runtime.lastError.message}`, 'error');
                            addDebugLog('Try using "Force Inject Content Script" first', 'error');
                            contentScriptStatus.textContent = 'Not Available';
                            contentScriptStatus.style.color = '#d9534f';
                        } else if (response && response.success) {
                            addDebugLog('All required elements found!', 'success');
                            addDebugLog(`Found ${response.elements.length} elements`, 'success');
                            response.elements.forEach(element => {
                                addDebugLog(`- ${element}`, 'info');
                            });
                            contentScriptStatus.textContent = 'Active';
                            contentScriptStatus.style.color = '#5cb85c';
                        } else {
                            addDebugLog('Some elements are missing:', 'error');
                            if (response && response.missing) {
                                response.missing.forEach(element => {
                                    addDebugLog(`- Missing: ${element}`, 'error');
                                });
                            }
                        }
                    }
                );
            });
        });
    }

    // Clear debug logs
    if (clearDebugLogsBtn) {
        clearDebugLogsBtn.addEventListener('click', function() {
            debugLogsContainer.innerHTML = '';
            addDebugLog('Logs cleared');
        });
    }

    // Check content script status on popup open
    function checkContentScriptStatus() {
        chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
            chrome.tabs.sendMessage(
                tabs[0].id,
                { action: "ping" },
                function(response) {
                    if (chrome.runtime.lastError) {
                        contentScriptStatus.textContent = 'Not Injected';
                        contentScriptStatus.style.color = '#d9534f';
                    } else if (response && response.pong) {
                        contentScriptStatus.textContent = 'Active';
                        contentScriptStatus.style.color = '#5cb85c';
                    }
                }
            );
        });
    }

    // Call the check function when popup opens
    checkContentScriptStatus();

    // Update version information in both debug and developer tabs
    function updateVersionInfo() {
        const versionElements = [
            document.getElementById('version'),
            document.getElementById('dev-version')
        ];

        const manifest = chrome.runtime.getManifest();
        versionElements.forEach(element => {
            if (element) {
                element.textContent = manifest.version;
            }
        });

        // Set last updated date
        const lastUpdatedElement = document.getElementById('last-updated');
        if (lastUpdatedElement) {
            // You can update this manually when releasing new versions
            lastUpdatedElement.textContent = "June 2024";
        }
    }

    // Call the version update function when popup opens
    updateVersionInfo();

    // Event listeners for the Run Autofill buttons
    const runNewFormBtn = document.getElementById('run-new-form');
    const runCorrectionFormBtn = document.getElementById('run-correction-form');
    const runDeathFormBtn = document.getElementById('run-death-form');
    const runDeathOfficeBtn = document.getElementById('run-death-office');

    // Function to check if we're on a valid page for autofill
    function checkValidPage(callback) {
        chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
            const currentTab = tabs[0];
            // Log tab information for debugging
            console.log("Current tab:", currentTab);

            // Check if we're on the test page or the RIS website
            if (currentTab.url.includes('test.html') ||
                currentTab.url.includes('ris.gov.bd')) {
                callback(true);
            } else {
                showAlert('Please navigate to the RIS website or test page first!', 'error');
                callback(false);
            }
        });
    }

    if (runNewFormBtn) {
        runNewFormBtn.addEventListener('click', function() {
            checkValidPage(function(isValid) {
                if (!isValid) return;

                // Animate button to show processing
                runNewFormBtn.textContent = 'Processing...';
                runNewFormBtn.disabled = true;

                // Collect options from checkboxes
                const options = {
                    fillName: document.getElementById('fill-name-new').checked,
                    fillNationality: document.getElementById('fill-nationality-new').checked,
                    fillAddress: document.getElementById('fill-address-new').checked
                };

                // Log options for debugging
                console.log("Options selected:", options);

                // First, force inject the content script to ensure it's available
                chrome.runtime.sendMessage(
                    { action: "injectContentScript" },
                    function(injectionResponse) {
                        // Proceed regardless of injection result (it may already be injected)
                        console.log("Injection response:", injectionResponse);

                        // Get custom values from storage
                        chrome.storage.sync.get(['customValues'], function(result) {
                            const customValues = result.customValues || {};
                            console.log("Custom values:", customValues);

                            // Send message to background script for autofill
                            chrome.runtime.sendMessage(
                                {
                                    action: "runNewFormAutofill",
                                    options: options,
                                    customValues: customValues
                                },
                                function(response) {
                                    // Reset button state
                                    runNewFormBtn.innerHTML = '<span class="btn-icon">▶</span> Run Autofill';
                                    runNewFormBtn.disabled = false;

                                    console.log("Response received:", response);

                                    if (response && response.success) {
                                        showAlert('Autofill completed successfully!', 'success');
                                    } else {
                                        const errorMsg = response && response.error
                                            ? `Failed: ${response.error}`
                                            : 'Failed to complete autofill. Check console for errors.';
                                        showAlert(errorMsg, 'error');
                                        console.error('Autofill error:', response);

                                        // Add to debug logs if available
                                        if (debugLogsContainer) {
                                            addDebugLog(errorMsg, 'error');
                                            addDebugLog('Try using the debug tools to troubleshoot', 'info');
                                        }
                                    }
                                }
                            );
                        });
                    }
                );
            });
        });
    }

    if (runCorrectionFormBtn) {
        runCorrectionFormBtn.addEventListener('click', function() {
            checkValidPage(function(isValid) {
                if (!isValid) return;

                // Animate button to show processing
                runCorrectionFormBtn.textContent = 'Processing...';
                runCorrectionFormBtn.disabled = true;

                // Collect options from checkboxes
                const options = {
                    fillBirth: document.getElementById('fill-birth-correction').checked,
                    fillPermanent: document.getElementById('fill-permanent-correction').checked,
                    fillPresent: document.getElementById('fill-present-correction').checked
                };

                // Log options for debugging
                console.log("Correction options selected:", options);

                // First, force inject the content script to ensure it's available
                chrome.runtime.sendMessage(
                    { action: "injectContentScript" },
                    function(injectionResponse) {
                        // Proceed regardless of injection result (it may already be injected)
                        console.log("Injection response:", injectionResponse);

                        // Get custom values from storage
                        chrome.storage.sync.get(['customValues'], function(result) {
                            const customValues = result.customValues || {};
                            console.log("Custom values for correction:", customValues);

                            // Send message to background script for autofill
                            chrome.runtime.sendMessage(
                                {
                                    action: "runCorrectionFormAutofill",
                                    options: options,
                                    customValues: customValues
                                },
                                function(response) {
                                    // Reset button state
                                    runCorrectionFormBtn.innerHTML = '<span class="btn-icon">▶</span> Run Autofill';
                                    runCorrectionFormBtn.disabled = false;

                                    console.log("Correction response received:", response);

                                    if (response && response.success) {
                                        showAlert('Correction autofill completed successfully!', 'success');
                                    } else {
                                        const errorMsg = response && response.error
                                            ? `Failed: ${response.error}`
                                            : 'Failed to complete correction autofill. Check console for errors.';
                                        showAlert(errorMsg, 'error');
                                        console.error('Correction autofill error:', response);

                                        // Add to debug logs if available
                                        if (debugLogsContainer) {
                                            addDebugLog(errorMsg, 'error');
                                            addDebugLog('Try using the debug tools to troubleshoot', 'info');
                                        }
                                    }
                                }
                            );
                        });
                    }
                );
            });
        });
    }

    if (runDeathFormBtn) {
        runDeathFormBtn.addEventListener('click', function() {
            checkValidPage(function(isValid) {
                if (!isValid) return;

                // Animate button to show processing
                runDeathFormBtn.textContent = 'Processing...';
                runDeathFormBtn.disabled = true;

                // Log for debugging
                console.log("Death form autofill initiated");

                // First, force inject the content script to ensure it's available
                chrome.runtime.sendMessage(
                    { action: "injectContentScript" },
                    function(injectionResponse) {
                        // Proceed regardless of injection result (it may already be injected)
                        console.log("Injection response:", injectionResponse);

                        // Get custom values from storage
                        chrome.storage.sync.get(['customValues'], function(result) {
                            const customValues = result.customValues || {};
                            console.log("Custom values for death form:", customValues);

                            // Send message to background script for autofill
                            chrome.runtime.sendMessage(
                                {
                                    action: "runDeathFormAutofill",
                                    customValues: customValues
                                },
                                function(response) {
                                    // Reset button state
                                    runDeathFormBtn.innerHTML = '<span class="btn-icon">▶</span> Run Autofill';
                                    runDeathFormBtn.disabled = false;

                                    console.log("Death form response received:", response);

                                    if (response && response.success) {
                                        showAlert('Death form autofill completed successfully!', 'success');
                                    } else {
                                        const errorMsg = response && response.error
                                            ? `Failed: ${response.error}`
                                            : 'Failed to complete death form autofill. Check console for errors.';
                                        showAlert(errorMsg, 'error');
                                        console.error('Death form autofill error:', response);

                                        // Add to debug logs if available
                                        if (debugLogsContainer) {
                                            addDebugLog(errorMsg, 'error');
                                            addDebugLog('Try using the debug tools to troubleshoot', 'info');
                                        }
                                    }
                                }
                            );
                        });
                    }
                );
            });
        });
    }

    if (runDeathOfficeBtn) {
        runDeathOfficeBtn.addEventListener('click', function() {
            checkValidPage(function(isValid) {
                if (!isValid) return;

                // Animate button to show processing
                runDeathOfficeBtn.textContent = 'Processing...';
                runDeathOfficeBtn.disabled = true;

                // Log for debugging
                console.log("Death office autofill initiated");

                // First, force inject the content script to ensure it's available
                chrome.runtime.sendMessage(
                    { action: "injectContentScript" },
                    function(injectionResponse) {
                        // Proceed regardless of injection result (it may already be injected)
                        console.log("Injection response:", injectionResponse);

                        // Get custom values from storage
                        chrome.storage.sync.get(['customValues'], function(result) {
                            const customValues = result.customValues || {};
                            console.log("Custom values for death office:", customValues);

                            // Send message to background script for autofill
                            chrome.runtime.sendMessage(
                                {
                                    action: "runDeathOfficeAutofill",
                                    customValues: customValues
                                },
                                function(response) {
                                    // Reset button state
                                    runDeathOfficeBtn.innerHTML = '<span class="btn-icon">🏢</span> Death Office Auto Filler';
                                    runDeathOfficeBtn.disabled = false;

                                    console.log("Death office response received:", response);

                                    if (response && response.success) {
                                        showAlert('Death office autofill completed successfully!', 'success');
                                    } else {
                                        const errorMsg = response && response.error
                                            ? `Failed: ${response.error}`
                                            : 'Failed to complete death office autofill. Check console for errors.';
                                        showAlert(errorMsg, 'error');
                                        console.error('Death office autofill error:', response);

                                        // Add to debug logs if available
                                        if (debugLogsContainer) {
                                            addDebugLog(errorMsg, 'error');
                                            addDebugLog('Try using the debug tools to troubleshoot', 'info');
                                        }
                                    }
                                }
                            );
                        });
                    }
                );
            });
        });
    }

    // Form submission and settings functionality
    const autofillForm = document.getElementById('autofillForm');
    const settingsForm = document.getElementById('settingsForm');
    const resetSettingsBtn = document.getElementById('reset-settings');

    // Function to show alert message
    function showAlert(message, type = 'error') {
        console.log(`Showing alert: ${message} (${type})`);

        const alert = document.createElement('div');
        alert.className = `alert ${type}`;
        alert.textContent = message;
        document.body.appendChild(alert);

        // Trigger reflow for animation
        alert.offsetHeight;
        alert.classList.add('show');

        setTimeout(() => {
            alert.classList.remove('show');
            setTimeout(() => {
                document.body.removeChild(alert);
            }, 300);
        }, 3000);
    }

    // Function to load settings from storage
    function loadSettings() {
        chrome.storage.sync.get(['customValues'], function(result) {
            if (result.customValues) {
                const customValues = result.customValues;
                console.log("Loaded settings:", customValues);

                // Map from storage keys to HTML form IDs
                const keyToIdMap = {
                    'firstNameBn': 'custom-first-name-bn',
                    'firstNameEn': 'custom-first-name-en',
                    'division': 'custom-division',
                    'district': 'custom-district',
                    'upazila': 'custom-upazila',
                    'union': 'custom-union',
                    'postOfficeBn': 'custom-post-office-bn',
                    'postOfficeEn': 'custom-post-office-en',
                    'villageBn': 'custom-village-bn',
                    'villageEn': 'custom-village-en',
                    'houseBn': 'custom-house-bn',
                    'houseEn': 'custom-house-en'
                };

                // Fill in the input fields with stored values if they exist
                for (const [key, value] of Object.entries(customValues)) {
                    // Convert e.g. firstNameBn to custom-first-name-bn
                    const inputId = keyToIdMap[key] || key;
                    const input = document.getElementById(inputId);
                    if (input) {
                        input.value = value;
                        console.log(`Set ${inputId} to ${value}`);
                    } else {
                        console.warn(`Form field for ${key} (ID: ${inputId}) not found`);
                    }
                }
            }
        });
    }

    // Load settings when popup opens
    loadSettings();

    // Handle autofill form submission
    if (autofillForm) {
        autofillForm.addEventListener('submit', function(e) {
            e.preventDefault();

            // Get all checked checkboxes
            const checkedOptions = [];
            document.querySelectorAll('input[type="checkbox"]:checked').forEach(function(checkbox) {
                checkedOptions.push(checkbox.id);
            });

            if (checkedOptions.length === 0) {
                showAlert('Please select at least one option to autofill.');
                return;
            }

            // Animate button to show processing
            const submitBtn = document.getElementById('submitAutofill');
            submitBtn.textContent = 'Processing...';
            submitBtn.disabled = true;

            // Send message to content script
            chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
                chrome.tabs.sendMessage(
                    tabs[0].id,
                    {
                        action: "autofill",
                        options: checkedOptions
                    },
                    function(response) {
                        // Reset button state
                        submitBtn.textContent = 'Start Autofill';
                        submitBtn.disabled = false;

                        if (response && response.success) {
                            showAlert('Autofill completed successfully!', 'success');
                        } else {
                            showAlert('Failed to complete autofill. Please try again.');
                        }
                    }
                );
            });
        });
    }

    // Handle settings form submission
    if (settingsForm) {
        settingsForm.addEventListener('submit', function(e) {
            e.preventDefault();

            // Collect all custom values
            const customValues = {};

            // Map between the HTML form IDs and the expected customValues keys
            const idToKeyMap = {
                'custom-first-name-bn': 'firstNameBn',
                'custom-first-name-en': 'firstNameEn',
                'custom-division': 'division',
                'custom-district': 'district',
                'custom-upazila': 'upazila',
                'custom-union': 'union',
                'custom-post-office-bn': 'postOfficeBn',
                'custom-post-office-en': 'postOfficeEn',
                'custom-village-bn': 'villageBn',
                'custom-village-en': 'villageEn',
                'custom-house-bn': 'houseBn',
                'custom-house-en': 'houseEn'
            };

            // Collect values from form inputs using the mapping
            document.querySelectorAll('#settingsForm input[type="text"]').forEach(function(input) {
                if (input.value.trim() !== '') {
                    // Convert custom-first-name-bn to firstNameBn for example
                    const key = idToKeyMap[input.id] || input.id;
                    customValues[key] = input.value.trim();
                }
            });

            // Log for debugging
            console.log("Saving custom values with mapped keys:", customValues);

            // Animate button to show saving
            const saveBtn = document.getElementById('save-settings');
            saveBtn.textContent = 'Saving...';
            saveBtn.disabled = true;

            // Save to storage
            chrome.storage.sync.set({customValues: customValues}, function() {
                saveBtn.textContent = 'Save Settings';
                saveBtn.disabled = false;
                showAlert('Settings saved successfully!', 'success');
                console.log("Saved settings:", customValues);
            });
        });
    }

    // Handle reset settings button
    if (resetSettingsBtn) {
        resetSettingsBtn.addEventListener('click', function() {
            // Ask for confirmation
            if (confirm('Are you sure you want to reset all custom values to defaults?')) {
                // Clear all input fields
                document.querySelectorAll('#settingsForm input[type="text"]').forEach(function(input) {
                    input.value = '';
                });

                // Animate button to show resetting
                resetSettingsBtn.textContent = 'Resetting...';
                resetSettingsBtn.disabled = true;

                // Clear from storage
                chrome.storage.sync.remove('customValues', function() {
                    resetSettingsBtn.textContent = 'Reset to Defaults';
                    resetSettingsBtn.disabled = false;
                    showAlert('Settings have been reset to defaults.', 'success');
                    console.log("Reset all settings to defaults");
                });
            }
        });
    }

    // Add visual feedback when hovering over buttons
    const allButtons = document.querySelectorAll('button');
    allButtons.forEach(button => {
        button.addEventListener('mouseenter', function() {
            this.style.transform = 'translateY(-1px)';
        });

        button.addEventListener('mouseleave', function() {
            this.style.transform = 'translateY(0)';
        });
    });

    // Make inputs have a subtle animation on focus
    const allInputs = document.querySelectorAll('input');
    allInputs.forEach(input => {
        input.addEventListener('focus', function() {
            this.style.transition = 'all 0.3s ease';
            this.style.transform = 'translateY(-2px)';
        });

        input.addEventListener('blur', function() {
            this.style.transform = 'translateY(0)';
        });
    });

    // Add a header decoration element
    const header = document.querySelector('header');
    if (header && !document.querySelector('.header-decoration')) {
        const decoration = document.createElement('div');
        decoration.className = 'header-decoration';
        header.appendChild(decoration);
    }

    // Log extension info for debugging
    console.log("BDRIS Autofiller popup loaded");
    console.log("Extension version:", chrome.runtime.getManifest().version);

    // Fix autofill issues button
    const fixAutofillBtn = document.getElementById('fix-autofill');
    if (fixAutofillBtn) {
        fixAutofillBtn.addEventListener('click', function() {
            addDebugLog('Attempting to fix autofill issues...', 'info');

            // 1. Clear extension storage (which might have corrupted values)
            chrome.storage.sync.clear(function() {
                addDebugLog('Storage cleared', 'success');

                // 2. Force inject content script
                chrome.runtime.sendMessage(
                    { action: "injectContentScript" },
                    function(response) {
                        if (response && response.success) {
                            addDebugLog('Content script injected successfully', 'success');
                        } else {
                            addDebugLog('Content script injection failed', 'error');
                        }

                        // 3. Check for required elements
                        chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
                            chrome.tabs.sendMessage(
                                tabs[0].id,
                                { action: "checkFormElements" },
                                function(response) {
                                    if (chrome.runtime.lastError) {
                                        addDebugLog(`Error checking elements: ${chrome.runtime.lastError.message}`, 'error');
                                        addDebugLog('Reload the page and try again', 'info');
                                    } else if (response && response.elements) {
                                        addDebugLog(`Found ${response.elements.length} form elements`, 'success');

                                        if (response.missing && response.missing.length > 0) {
                                            addDebugLog(`Missing ${response.missing.length} elements. You might be on the wrong page.`, 'error');
                                        } else {
                                            addDebugLog('All required elements found. Try running autofill now.', 'success');
                                        }
                                    }
                                }
                            );
                        });
                    }
                );
            });
        });
    }
});