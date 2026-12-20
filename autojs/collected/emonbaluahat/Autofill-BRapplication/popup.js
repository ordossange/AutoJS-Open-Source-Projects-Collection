// BDRIS Auto-fill Assistant - Popup Script

class BDRISPopup {
    constructor() {
        this.villages = [
            { name: "বাগবাড়ী", en: "Bagbari", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "রাখালগাছি", en: "Rakhalgachhi", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "চকসৈয়দপুর", en: "Choksoiyodpur", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "কুশারঘোপ", en: "Kusharghop", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "দিঘীরপাড়া", en: "Dighirpara", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "দাউদপুর", en: "Daudpur", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "পুরকায়েত", en: "Purkayet", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "আগাবরগাছা", en: "Agaborgacha", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "কর্ণিপাড়া", en: "Kornipara", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "ছোটবালুয়া", en: "Choto Baluya", wardValue: "30473", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "গবারপাড়া", en: "Gobarpara", wardValue: "30473", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "উত্তর আটকড়িয়া", en: "Uttar Atkoria", wardValue: "30474", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "ঝিনারপাড়া", en: "Jhinarpara", wardValue: "30474", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "দক্ষিণ আটকড়িয়া", en: "Dokkhin Atkoria", wardValue: "30475", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "বামুনিয়া", en: "Bamunia", wardValue: "30475", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "হাড়িয়াকান্দি", en: "Hariyakandi", wardValue: "30476", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "উত্তর দিঘলকান্দি", en: "Uttar Digholkandi", wardValue: "30476", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "বালুয়াপাড়া", en: "Baluapara", wardValue: "30476", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "রশিদপুর", en: "Rashidpur", wardValue: "30477", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "পাতিলাকুড়া", en: "Patilakuda", wardValue: "30477", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "রশিনাবাড়ি", en: "Roshinabari", wardValue: "30477", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "ধর্মকূল", en: "Dhormokul", wardValue: "30478", postOffice: "কর্পূর-৫৮২১", postOfficeEn: "Karpur-5821" },
            { name: "মহিষাবাড়ী", en: "Mohishabari", wardValue: "30478", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "পুগলিয়া", en: "Pugliya", wardValue: "30478", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "নগরপাড়া", en: "Nogorpara", wardValue: "30479", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "বড় বালুয়া", en: "Boro Baluya", wardValue: "30479", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
            { name: "সমজাতাইড়", en: "Somojatair", wardValue: "30479", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" }
        ];

        this.genderList = [
            { value: "MALE", label: "পুরুষ", firstNameBn: "মোঃ", firstNameEn: "MD" },
            { value: "FEMALE", label: "মহিলা", firstNameBn: "মোছাঃ", firstNameEn: "MST" },
            { value: "THIRD_GENDER", label: "তৃতীয় লিঙ্গ", firstNameBn: "মোছাঃ", firstNameEn: "MST" }
        ];

        this.init();
    }

    async init() {
        // Check if sidebar mode is preferred and supported
        await this.checkAndSwitchToSidebar();

        await this.loadSavedData();
        this.setupEventListeners();
        this.populateDropdowns();
        this.checkPageStatus();
    }

    async checkAndSwitchToSidebar() {
        try {
            // Check if sidebar is supported and preferred
            const settings = await chrome.storage.sync.get(['preferredMode']);
            const preferredMode = settings.preferredMode || 'sidebar'; // Default to sidebar

            if (preferredMode === 'sidebar' && chrome.sidePanel) {
                // Show switching notice
                const notice = document.getElementById('sidebar-switch-notice');
                if (notice) {
                    notice.style.display = 'block';
                }

                // Wait a moment for user to see the notice
                await new Promise(resolve => setTimeout(resolve, 800));

                // Try to open sidebar and close popup
                const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });
                await chrome.sidePanel.open({ tabId: tab.id });
                window.close();
                return;
            }
        } catch (error) {
            console.log('Sidebar not supported, using popup mode:', error);
            // Hide notice if shown
            const notice = document.getElementById('sidebar-switch-notice');
            if (notice) {
                notice.style.display = 'none';
            }
            // Continue with popup mode
        }
    }

    async loadSavedData() {
        try {
            const result = await chrome.storage.sync.get(['selectedGender', 'selectedBirthOrder', 'selectedVillage']);

            if (result.selectedGender) {
                document.getElementById('gender-select').value = result.selectedGender;
            }
            if (result.selectedBirthOrder) {
                document.getElementById('birth-order').value = result.selectedBirthOrder;
            }
            if (result.selectedVillage) {
                document.getElementById('village-select').value = result.selectedVillage;
            }
        } catch (error) {
            console.error('Error loading saved data:', error);
        }
    }

    async saveData() {
        try {
            const data = {
                selectedGender: document.getElementById('gender-select').value,
                selectedBirthOrder: document.getElementById('birth-order').value,
                selectedVillage: document.getElementById('village-select').value
            };
            await chrome.storage.sync.set(data);
        } catch (error) {
            console.error('Error saving data:', error);
        }
    }

    setupEventListeners() {
        // Form change listeners
        document.getElementById('gender-select').addEventListener('change', () => {
            this.saveData();
            this.validateForm();
        });

        document.getElementById('birth-order').addEventListener('change', () => {
            this.saveData();
            this.validateForm();
        });

        document.getElementById('village-select').addEventListener('change', () => {
            this.saveData();
            this.validateForm();
        });

        // Button listeners
        document.getElementById('fill-form-btn').addEventListener('click', () => {
            this.fillForm();
        });

        document.getElementById('clear-form-btn').addEventListener('click', () => {
            this.clearForm();
        });

        // Mode switcher listener
        document.getElementById('sidebar-mode-btn').addEventListener('click', () => {
            this.switchToSidebarMode();
        });

        // Footer button listeners
        document.getElementById('settings-btn').addEventListener('click', () => {
            chrome.runtime.openOptionsPage();
        });

        document.getElementById('help-btn').addEventListener('click', () => {
            this.showHelp();
        });

        document.getElementById('about-btn').addEventListener('click', () => {
            this.showAbout();
        });
    }

    populateDropdowns() {
        // Populate birth order dropdown
        const birthOrderSelect = document.getElementById('birth-order');
        for (let i = 1; i <= 20; i++) {
            const option = document.createElement('option');
            option.value = i;
            option.textContent = i;
            birthOrderSelect.appendChild(option);
        }

        // Populate village dropdown
        const villageSelect = document.getElementById('village-select');
        this.villages.forEach((village, index) => {
            const option = document.createElement('option');
            option.value = index;
            option.textContent = `${village.name} (ওয়ার্ড: ${village.wardValue.slice(-1)})`;
            villageSelect.appendChild(option);
        });
    }

    async checkPageStatus() {
        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            if (!tab.url.includes('bdris.gov.bd')) {
                this.showError('This page is not BDRIS page! Please visit BDRIS website.');
                return;
            }

            // Check for different form types
            const results = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: () => {
                    // Birth form detection
                    const genderField = document.getElementById('gender');
                    const thChildField = document.getElementById('thChild');

                    // Death form detection
                    const deathPlaceDiv = document.getElementById('deathPlaceDiv');
                    const deathPlaceDist = document.getElementById('deathPlaceDist');

                    // Correction form detection
                    const addMoreBtn = document.getElementById('add-more-correction-info-btn');
                    const birthPlaceCorrectionCheckbox = document.getElementById('birthPlaceCorrectionCheckbox');

                    // Check for any BDRIS form indicators
                    const bdrisIndicators = [
                        document.querySelector('form[action*="bdris"]'),
                        document.querySelector('.form-control'),
                        document.querySelector('select[name*="division"]'),
                        document.querySelector('select[name*="district"]'),
                        document.querySelector('input[name*="name"]'),
                        document.title.toLowerCase().includes('bdris'),
                        window.location.href.includes('bdris.gov.bd')
                    ].filter(Boolean);

                    if (genderField && thChildField) {
                        return 'birth';
                    } else if (deathPlaceDiv && deathPlaceDist) {
                        return 'death';
                    } else if (addMoreBtn && birthPlaceCorrectionCheckbox) {
                        return 'correction';
                    } else if (bdrisIndicators.length > 0) {
                        return 'bdris-page';
                    }

                    return null;
                }
            });

            const formType = results[0].result;
            if (formType) {
                let formTypeText = '';
                if (formType === 'birth') {
                    formTypeText = 'Birth Registration';
                } else if (formType === 'death') {
                    formTypeText = 'Death Registration';
                } else if (formType === 'correction') {
                    formTypeText = 'BR Correction';
                } else if (formType === 'bdris-page') {
                    formTypeText = 'BDRIS পৃষ্ঠা (ফর্ম টাইপ নির্ধারণ করা যায়নি)';
                }

                this.showSuccess(`${formTypeText} Form Found`);
            } else {
                this.showError('BDRIS Form Not Found! Please wait for the page to load completely.');
            }
        } catch (error) {
            console.error('Error checking page status:', error);
            this.showError('Error checking page status');
        }
    }

    validateForm() {
        const gender = document.getElementById('gender-select').value;
        const birthOrder = document.getElementById('birth-order').value;
        const village = document.getElementById('village-select').value;

        const isValid = gender && birthOrder && village;
        document.getElementById('fill-form-btn').disabled = !isValid;
    }

    async fillForm() {
        const gender = document.getElementById('gender-select').value;
        const birthOrder = parseInt(document.getElementById('birth-order').value);
        const villageIndex = parseInt(document.getElementById('village-select').value);

        if (!gender || !birthOrder || isNaN(villageIndex)) {
            alert('অনুগ্রহ করে সব ক্ষেত্র পূরণ করুন।');
            return;
        }

        const selectedGender = this.genderList.find(g => g.value === gender);
        const selectedVillage = this.villages[villageIndex];

        this.showProgress(0, 'ফর্ম পূরণ শুরু করা হচ্ছে...');

        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            // Send message to content script instead of injecting
            await chrome.tabs.sendMessage(tab.id, {
                action: 'fillForm',
                data: {
                    selectedGender,
                    birthOrder,
                    selectedVillage
                }
            });

            this.showProgress(100, 'ফর্ম সফলভাবে পূরণ হয়েছে!');

            setTimeout(() => {
                this.hideProgress();
                this.showSuccess('ফর্ম পূরণ সম্পন্ন হয়েছে।');
            }, 1500);

        } catch (error) {
            console.error('Error filling form:', error);
            this.hideProgress();
            this.showError('ফর্ম পূরণে ত্রুটি।', 'আবার চেষ্টা করুন।');
        }
    }

    // This function will be injected into the page
    injectAutoFillScript(selectedGender, birthOrder, selectedVillage) {
        // Enhanced version of the original auto.js logic
        console.log("✅ BDRIS Auto-fill শুরু হয়েছে...");

        const fillField = (id, value) => {
            const el = document.getElementById(id);
            if (el) {
                el.value = value;
                el.dispatchEvent(new Event('change', { bubbles: true }));
                console.log(`✅ ${id} = "${value}"`);
                return true;
            }
            return false;
        };

        // Fill gender
        fillField('gender', selectedGender.value);

        // Fill birth order
        fillField('thChild', birthOrder.toString());

        // Fill name prefixes based on gender
        fillField('personFirstNameBn', selectedGender.firstNameBn);
        fillField('personFirstNameEn', selectedGender.firstNameEn);

        // Fill nationality and country fields
        fillField('fatherNationality', "1");
        fillField('motherNationality', "1");
        fillField('birthPlaceCountry', "1");

        // Enhanced cascading dropdown handling
        const waitUntilReady = (id, callback, timeout = 10000) => {
            const startTime = Date.now();
            const interval = setInterval(() => {
                const el = document.getElementById(id);
                if (el && el.options && el.options.length > 1) {
                    clearInterval(interval);
                    callback(el);
                } else if (Date.now() - startTime > timeout) {
                    clearInterval(interval);
                    console.error(`Timeout waiting for ${id}`);
                }
            }, 500);
        };

        // Fill location information with better error handling
        waitUntilReady('birthPlaceDiv', (divEl) => {
            divEl.value = "6"; // রাজশাহী বিভাগ
            divEl.dispatchEvent(new Event('change', { bubbles: true }));

            waitUntilReady('birthPlaceDist', (distEl) => {
                distEl.value = "52"; // বগুড়া জেলা
                distEl.dispatchEvent(new Event('change', { bubbles: true }));

                waitUntilReady('birthPlaceCityCorpCantOrUpazila', (upaEl) => {
                    upaEl.value = "121"; // সোনাতলা উপজেলা
                    upaEl.dispatchEvent(new Event('change', { bubbles: true }));

                    waitUntilReady('birthPlacePaurasavaOrUnion', (unionEl) => {
                        unionEl.value = "1356"; // ইউনিয়ন
                        unionEl.dispatchEvent(new Event('change', { bubbles: true }));

                        waitUntilReady('birthPlaceWardInPaurasavaOrUnion', (wardEl) => {
                            wardEl.value = selectedVillage.wardValue;
                            wardEl.dispatchEvent(new Event('change', { bubbles: true }));

                            // Fill remaining fields
                            fillField('birthPlacePostOfc', selectedVillage.postOffice);
                            fillField('birthPlacePostOfcEn', selectedVillage.postOfficeEn);
                            fillField('birthPlaceVilAreaTownBn', "ডাকঘরঃ");
                            fillField('birthPlaceVilAreaTownEn', "Post Office:");
                            fillField('birthPlaceHouseRoadBn', `গ্রাম/রাস্তাঃ ${selectedVillage.name},`);
                            fillField('birthPlaceHouseRoadEn', `Village/Road: ${selectedVillage.en},`);

                            // Check declaration checkbox
                            const declarationEl = document.getElementById('declaration');
                            if (declarationEl) {
                                declarationEl.checked = true;
                                declarationEl.dispatchEvent(new Event('change', { bubbles: true }));
                            }

                            console.log("✅ ফর্ম পূরণ সম্পন্ন হয়েছে!");
                        });
                    });
                });
            });
        });
    }

    clearForm() {
        document.getElementById('gender-select').value = '';
        document.getElementById('birth-order').value = '';
        document.getElementById('village-select').value = '';
        this.validateForm();
        chrome.storage.sync.clear();
    }

    showProgress(percentage, text) {
        document.getElementById('progress-section').style.display = 'block';
        document.getElementById('progress-fill').style.width = percentage + '%';
        document.getElementById('progress-text').textContent = text;
    }

    hideProgress() {
        document.getElementById('progress-section').style.display = 'none';
    }

    showSuccess(message) {
        const statusIndicator = document.getElementById('status-indicator');
        const statusText = document.getElementById('status-text');

        statusIndicator.className = 'status-indicator success';
        statusText.textContent = message;

        document.getElementById('main-form').style.display = 'block';
        document.getElementById('error-section').style.display = 'none';

        this.validateForm();
    }

    showError(message, help = '') {
        const statusIndicator = document.getElementById('status-indicator');
        const statusText = document.getElementById('status-text');

        statusIndicator.className = 'status-indicator error';
        statusText.textContent = message;

        document.getElementById('main-form').style.display = 'none';
        document.getElementById('error-section').style.display = 'block';

        if (help) {
            document.querySelector('.error-help').textContent = help;
        }
    }

    showHelp() {
        alert(`BDRIS Auto-fill Assistant সাহায্য:

১. BDRIS জন্ম নিবন্ধন পৃষ্ঠায় যান
২. লিঙ্গ, জন্মক্রম এবং গ্রাম নির্বাচন করুন
৩. "ফর্ম পূরণ করুন" বাটনে ক্লিক করুন
৪. ফর্ম স্বয়ংক্রিয়ভাবে পূরণ হবে

সমস্যার ক্ষেত্রে পৃষ্ঠা রিফ্রেশ করে আবার চেষ্টা করুন।`);
    }

    async switchToSidebarMode() {
        try {
            // Save mode preference
            await chrome.storage.sync.set({ preferredMode: 'sidebar' });

            // Try to open sidebar
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });
            await chrome.sidePanel.open({ tabId: tab.id });

            // Close popup
            window.close();
        } catch (error) {
            console.error('Failed to switch to sidebar mode:', error);
            alert('সাইডবার মোড সাপোর্ট করা হয় না। Chrome 114+ প্রয়োজন।');
        }
    }

    showAbout() {
        alert(`BDRIS Auto-fill Assistant v1.0.0

বাংলাদেশ জন্ম ও মৃত্যু নিবন্ধন তথ্য সিস্টেম (BDRIS) এর জন্য স্বয়ংক্রিয় ফর্ম পূরণ সহায়ক।

🎯 দুটি মোড উপলব্ধ:
• পপআপ মোড - দ্রুত অ্যাক্সেস
• সাইডবার মোড - বর্ধিত ইন্টারফেস

বৈশিষ্ট্য:
• স্বয়ংক্রিয় ফর্ম পূরণ
• ডেটা সংরক্ষণ
• বাংলা ভাষা সাপোর্ট
• ব্যবহারকারী-বান্ধব ইন্টারফেস
• রিয়েল-টাইম প্রগ্রেস ট্র্যাকিং

© 2024 BDRIS Helper Team`);
    }
}

// Initialize popup when DOM is loaded
document.addEventListener('DOMContentLoaded', () => {
    new BDRISPopup();
});
