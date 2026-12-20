// BDRIS Auto-fill Assistant - Sidebar Script

class BDRISSidebar {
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

        this.currentStep = 0;
        this.totalSteps = 3;
        this.currentFormType = 'birth'; // Default to birth form

        // Sequential location selection state
        this.locationSequence = {
            birth: { currentStep: 0, completed: [] },
            death: { currentStep: 0, completed: [] },
            correction: { currentStep: 0, completed: [] }
        };

        // Location hierarchy steps
        this.locationSteps = {
            birth: ['country', 'division', 'district', 'upazila', 'union', 'ward'],
            death: ['country', 'division', 'district', 'upazila', 'union', 'ward'],
            correction: ['country', 'division', 'district', 'upazila', 'union', 'ward', 'others']
        };

        this.init();
    }

    async init() {
        // Set sidebar as default mode
        await chrome.storage.sync.set({ preferredMode: 'sidebar' });

        await this.loadSavedData();
        this.setupEventListeners();
        this.populateDropdowns();
        this.initializeSequentialButtons();
        this.checkPageStatus();
        this.loadStatistics();
        this.setupSidebarMode();
    }

    setupSidebarMode() {
        // Enable sidebar-specific features
        this.enableAdvancedOptions();
        this.setupProgressTracking();
        this.enableRealTimeUpdates();
    }

    enableAdvancedOptions() {
        // Load advanced settings
        chrome.storage.sync.get(['autoSubmit', 'showProgress', 'fillSpeed'], (result) => {
            document.getElementById('auto-submit').checked = result.autoSubmit || false;
            document.getElementById('show-progress').checked = result.showProgress !== false;
            document.getElementById('fill-speed').value = result.fillSpeed || 'normal';
        });
    }

    setupProgressTracking() {
        // Enhanced progress tracking for sidebar
        this.progressSteps = [
            { id: 'step-1', name: 'প্রাথমিক তথ্য', completed: false },
            { id: 'step-2', name: 'স্থান তথ্য', completed: false },
            { id: 'step-3', name: 'সম্পূর্ণ', completed: false }
        ];
    }

    enableRealTimeUpdates() {
        // Set up real-time updates every 5 seconds
        setInterval(() => {
            this.checkPageStatus();
            // Only reload statistics display, don't increment them
            this.loadStatistics();
        }, 5000);
    }

    async loadSavedData() {
        try {
            const result = await chrome.storage.sync.get([
                'selectedGender', 'selectedBirthOrder', 'selectedVillage',
                'autoSubmit', 'showProgress', 'fillSpeed', 'deathFormData', 'correctionFormData'
            ]);

            if (result.selectedGender) {
                document.getElementById('sidebar-gender-select').value = result.selectedGender;
            }
            if (result.selectedBirthOrder) {
                document.getElementById('sidebar-birth-order').value = result.selectedBirthOrder;
            }
            if (result.selectedVillage) {
                document.getElementById('sidebar-village-select').value = result.selectedVillage;
            }

            // Load death form data
            if (result.deathFormData) {
                const deathData = result.deathFormData;
                document.getElementById('death-village-select').value = deathData.selectedVillage || '';
                document.getElementById('death-post-office-bn').value = deathData.postOfficeBn || '';
                document.getElementById('death-post-office-en').value = deathData.postOfficeEn || '';
                document.getElementById('death-village-bn').value = deathData.villageBn || '';
                document.getElementById('death-village-en').value = deathData.villageEn || '';
                document.getElementById('death-house-bn').value = deathData.houseBn || '';
                document.getElementById('death-house-en').value = deathData.houseEn || '';
            }

            // Load correction form data
            if (result.correctionFormData) {
                const correctionData = result.correctionFormData;
                document.getElementById('correction-village-select').value = correctionData.selectedVillage || '';
            }
        } catch (error) {
            console.error('Error loading saved data:', error);
        }
    }

    async saveData() {
        try {
            const data = {
                selectedGender: document.getElementById('sidebar-gender-select').value,
                selectedBirthOrder: document.getElementById('sidebar-birth-order').value,
                selectedVillage: document.getElementById('sidebar-village-select').value,
                autoSubmit: document.getElementById('auto-submit').checked,
                showProgress: document.getElementById('show-progress').checked,
                fillSpeed: document.getElementById('fill-speed').value
            };
            await chrome.storage.sync.set(data);
        } catch (error) {
            console.error('Error saving data:', error);
        }
    }

    async saveDeathFormData() {
        try {
            const deathFormData = {
                selectedVillage: document.getElementById('death-village-select').value,
                postOfficeBn: document.getElementById('death-post-office-bn').value,
                postOfficeEn: document.getElementById('death-post-office-en').value,
                villageBn: document.getElementById('death-village-bn').value,
                villageEn: document.getElementById('death-village-en').value,
                houseBn: document.getElementById('death-house-bn').value,
                houseEn: document.getElementById('death-house-en').value
            };
            await chrome.storage.sync.set({ deathFormData });
        } catch (error) {
            console.error('Error saving death form data:', error);
        }
    }

    switchFormType(formType) {
        this.currentFormType = formType;

        // Update tab appearance
        document.querySelectorAll('.form-tab').forEach(tab => {
            tab.classList.remove('active');
        });
        document.getElementById(`${formType}-form-tab`).classList.add('active');

        // Show/hide form configurations
        document.getElementById('birth-form-config').style.display = formType === 'birth' ? 'block' : 'none';
        document.getElementById('death-form-config').style.display = formType === 'death' ? 'block' : 'none';
        document.getElementById('correction-form-config').style.display = formType === 'correction' ? 'block' : 'none';

        // Show/hide specific actions
        document.getElementById('death-specific-actions').style.display = formType === 'death' ? 'block' : 'none';

        // Update button text
        const quickFillBtn = document.getElementById('quick-fill-btn');
        const btnText = quickFillBtn.querySelector('.btn-text');
        if (formType === 'birth') {
            btnText.textContent = 'দ্রুত পূরণ';
        } else if (formType === 'death') {
            btnText.textContent = 'মৃত্যু ফর্ম পূরণ';
        } else if (formType === 'correction') {
            btnText.textContent = 'সংশোধন BR পূরণ';
        }

        // Initialize sequential buttons for current form type
        this.updateSequentialButtonStates(formType);

        // Validate form for current type
        this.validateForm();
    }

    updateDeathFormFields() {
        const villageIndex = document.getElementById('death-village-select').value;
        if (villageIndex !== '') {
            const selectedVillage = this.villages[parseInt(villageIndex)];

            // Auto-fill address fields if they're empty
            if (!document.getElementById('death-post-office-bn').value) {
                document.getElementById('death-post-office-bn').value = selectedVillage.postOffice;
            }
            if (!document.getElementById('death-post-office-en').value) {
                document.getElementById('death-post-office-en').value = selectedVillage.postOfficeEn;
            }
            if (!document.getElementById('death-village-bn').value) {
                document.getElementById('death-village-bn').value = "ডাকঘরঃ";
            }
            if (!document.getElementById('death-village-en').value) {
                document.getElementById('death-village-en').value = "Post Office:";
            }
            if (!document.getElementById('death-house-bn').value) {
                document.getElementById('death-house-bn').value = `গ্রাম/রাস্তাঃ ${selectedVillage.name},`;
            }
            if (!document.getElementById('death-house-en').value) {
                document.getElementById('death-house-en').value = `Village/Road: ${selectedVillage.en},`;
            }
        }
    }

    setupEventListeners() {
        // Form tab listeners
        document.getElementById('birth-form-tab').addEventListener('click', () => {
            this.switchFormType('birth');
        });

        document.getElementById('death-form-tab').addEventListener('click', () => {
            this.switchFormType('death');
        });

        document.getElementById('correction-form-tab').addEventListener('click', () => {
            this.switchFormType('correction');
        });

        // Form change listeners
        document.getElementById('sidebar-gender-select').addEventListener('change', () => {
            this.saveData();
            this.validateForm();
        });

        document.getElementById('sidebar-birth-order').addEventListener('change', () => {
            this.saveData();
            this.validateForm();
        });

        document.getElementById('sidebar-village-select').addEventListener('change', () => {
            this.saveData();
            this.validateForm();
        });

        // Death form village selection
        document.getElementById('death-village-select').addEventListener('change', () => {
            this.saveDeathFormData();
            this.validateForm();
            this.updateDeathFormFields();
        });

        // Death form field listeners
        document.getElementById('death-post-office-bn').addEventListener('input', () => {
            this.saveDeathFormData();
            this.validateForm();
        });

        document.getElementById('death-post-office-en').addEventListener('input', () => {
            this.saveDeathFormData();
            this.validateForm();
        });

        document.getElementById('death-village-bn').addEventListener('input', () => {
            this.saveDeathFormData();
            this.validateForm();
        });

        document.getElementById('death-village-en').addEventListener('input', () => {
            this.saveDeathFormData();
            this.validateForm();
        });

        document.getElementById('death-house-bn').addEventListener('input', () => {
            this.saveDeathFormData();
            this.validateForm();
        });

        document.getElementById('death-house-en').addEventListener('input', () => {
            this.saveDeathFormData();
            this.validateForm();
        });

        // Correction form village selection
        document.getElementById('correction-village-select').addEventListener('change', () => {
            this.saveCorrectionFormData();
            this.validateForm();
        });

        // Advanced options listeners
        document.getElementById('auto-submit').addEventListener('change', () => {
            this.saveData();
        });

        document.getElementById('show-progress').addEventListener('change', () => {
            this.saveData();
        });

        document.getElementById('fill-speed').addEventListener('change', () => {
            this.saveData();
        });

        // Action button listeners
        document.getElementById('quick-fill-btn').addEventListener('click', () => {
            this.quickFillForm();
        });

        document.getElementById('clear-all-btn').addEventListener('click', () => {
            this.clearAllData();
        });

        document.getElementById('debug-btn').addEventListener('click', () => {
            // Show both debug options
            const choice = confirm('Debug Options:\nOK = Page Debug\nCancel = Button States Debug');
            if (choice) {
                this.debugCurrentPage();
            } else {
                this.debugButtonStates();
            }
        });

        document.getElementById('test-connection-btn').addEventListener('click', () => {
            this.testConnection();
        });

        document.getElementById('force-correction-btn').addEventListener('click', () => {
            this.forceCorrectionTest();
        });

        document.getElementById('stop-progress-btn').addEventListener('click', () => {
            this.stopProgress();
        });

        // Correction action buttons
        document.getElementById('correction-setup-btn').addEventListener('click', () => {
            this.runCorrectionSetup();
        });

        document.getElementById('correction-address-btn').addEventListener('click', () => {
            this.runCorrectionAddress();
        });

        // Death-specific action listeners
        document.getElementById('death-office-fill-btn').addEventListener('click', () => {
            this.fillDeathOfficeAddress();
        });



        // Mode switch listener
        document.getElementById('switch-to-popup').addEventListener('click', () => {
            this.switchToPopupMode();
        });

        // Footer button listeners
        document.getElementById('settings-btn').addEventListener('click', () => {
            chrome.runtime.openOptionsPage();
        });

        document.getElementById('about-btn').addEventListener('click', () => {
            this.showAbout();
        });

        // Error section listeners
        document.getElementById('retry-btn').addEventListener('click', () => {
            this.checkPageStatus();
        });

        document.getElementById('help-btn').addEventListener('click', () => {
            this.showHelp();
        });

        // Hidden feature: Double-click on statistics section to reset
        document.querySelector('.statistics h2').addEventListener('dblclick', () => {
            if (confirm('আপনি কি নিশ্চিত যে আপনি সব পরিসংখ্যান রিসেট করতে চান?')) {
                this.resetStatistics();
            }
        });

        // Sequential location selection listeners
        this.setupSequentialLocationListeners();
    }

    populateDropdowns() {
        // Populate birth order dropdown
        const birthOrderSelect = document.getElementById('sidebar-birth-order');
        for (let i = 1; i <= 20; i++) {
            const option = document.createElement('option');
            option.value = i;
            option.textContent = i;
            birthOrderSelect.appendChild(option);
        }

        // Populate birth form village dropdown
        const villageSelect = document.getElementById('sidebar-village-select');
        this.villages.forEach((village, index) => {
            const option = document.createElement('option');
            option.value = index;
            option.textContent = `${village.name} (ওয়ার্ড: ${village.wardValue.slice(-1)})`;
            villageSelect.appendChild(option);
        });

        // Populate death form village dropdown
        const deathVillageSelect = document.getElementById('death-village-select');
        this.villages.forEach((village, index) => {
            const option = document.createElement('option');
            option.value = index;
            option.textContent = `${village.name} (ওয়ার্ড: ${village.wardValue.slice(-1)})`;
            deathVillageSelect.appendChild(option);
        });

        // Populate correction form village dropdown
        const correctionVillageSelect = document.getElementById('correction-village-select');
        this.villages.forEach((village, index) => {
            const option = document.createElement('option');
            option.value = index;
            option.textContent = `${village.name} (ওয়ার্ড: ${village.wardValue.slice(-1)})`;
            correctionVillageSelect.appendChild(option);
        });
    }

    async checkPageStatus() {
        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            if (!tab.url.includes('bdris.gov.bd')) {
                this.showError('This page is not BDRIS page! Please visit BDRIS website.');
                return;
            }

            // Check if form elements exist
            const results = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: () => {
                    // Check for birth registration form
                    const genderField = document.getElementById('gender');
                    const thChildField = document.getElementById('thChild');

                    // Check for death registration form
                    const deathPlaceDiv = document.getElementById('deathPlaceDiv');
                    const deathPlaceDist = document.getElementById('deathPlaceDist');

                    // Check for correction form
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
                    formTypeText = 'জন্ম নিবন্ধন';
                } else if (formType === 'death') {
                    formTypeText = 'মৃত্যু নিবন্ধন';
                } else if (formType === 'correction') {
                    formTypeText = 'সংশোধন BR';
                } else if (formType === 'bdris-page') {
                    formTypeText = 'BDRIS পৃষ্ঠা (ফর্ম টাইপ নির্ধারণ করা যায়নি)';
                }

                this.showSuccess(`BDRIS ${formTypeText} ফর্ম পাওয়া গেছে। ফর্ম পূরণের জন্য প্রস্তুত।`);

                // Auto-switch to detected form type (only for specific forms)
                if (['birth', 'death', 'correction'].includes(formType)) {
                    this.switchFormType(formType);
                }
            } else {
                this.showError('BDRIS ফর্ম এলিমেন্ট পাওয়া যায়নি।', 'পৃষ্ঠা সম্পূর্ণ লোড হওয়ার জন্য অপেক্ষা করুন অথবা ডিবাগ বাটন ব্যবহার করুন।');
                // Show debug button when form elements are not found
                document.getElementById('debug-btn').style.display = 'block';
            }
        } catch (error) {
            console.error('Error checking page status:', error);
            this.showError('Error checking page status');
        }
    }

    validateForm() {
        let isValid = false;

        if (this.currentFormType === 'birth') {
            const gender = document.getElementById('sidebar-gender-select').value;
            const birthOrder = document.getElementById('sidebar-birth-order').value;
            const village = document.getElementById('sidebar-village-select').value;
            isValid = gender && birthOrder && village;
        } else if (this.currentFormType === 'death') {
            // For death form, village selection is required
            const deathVillage = document.getElementById('death-village-select').value;
            isValid = deathVillage !== '';
        } else if (this.currentFormType === 'correction') {
            // For correction form, village selection is required
            const correctionVillage = document.getElementById('correction-village-select').value;
            isValid = correctionVillage !== '';
        }

        document.getElementById('quick-fill-btn').disabled = !isValid;

        // Enable/disable specific action buttons
        if (this.currentFormType === 'death') {
            document.getElementById('death-office-fill-btn').disabled = false;
        } else if (this.currentFormType === 'correction') {
            // Enable correction buttons when village is selected
            document.getElementById('correction-setup-btn').disabled = !isValid;
            document.getElementById('correction-address-btn').disabled = !isValid;
        }
    }

    async quickFillForm() {
        if (this.currentFormType === 'birth') {
            await this.fillBirthForm();
        } else if (this.currentFormType === 'death') {
            await this.fillDeathForm();
        } else if (this.currentFormType === 'correction') {
            await this.fillCorrectionForm();
        }
    }

    async fillBirthForm() {
        const gender = document.getElementById('sidebar-gender-select').value;
        const birthOrder = parseInt(document.getElementById('sidebar-birth-order').value);
        const villageIndex = parseInt(document.getElementById('sidebar-village-select').value);

        if (!gender || !birthOrder || isNaN(villageIndex)) {
            this.showNotification('অনুগ্রহ করে সব ক্ষেত্র পূরণ করুন।', 'warning');
            return;
        }

        const selectedGender = this.genderList.find(g => g.value === gender);
        const selectedVillage = this.villages[villageIndex];
        const fillSpeed = document.getElementById('fill-speed').value;

        this.showProgress(0, 'জন্ম ফর্ম পূরণ শুরু করা হচ্ছে...');

        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            await chrome.tabs.sendMessage(tab.id, {
                action: 'fillForm',
                data: {
                    selectedGender,
                    birthOrder,
                    selectedVillage,
                    fillSpeed,
                    sidebarMode: true
                }
            });

            this.animateProgress();

        } catch (error) {
            console.error('Error filling birth form:', error);
            this.hideProgress();
            this.showError('জন্ম ফর্ম পূরণে ত্রুটি।', 'আবার চেষ্টা করুন।');
        }
    }

    async fillDeathForm() {
        const villageIndex = document.getElementById('death-village-select').value;

        if (villageIndex === '') {
            this.showNotification('অনুগ্রহ করে গ্রাম নির্বাচন করুন।', 'warning');
            return;
        }

        const selectedVillage = this.villages[parseInt(villageIndex)];

        // Get custom values or use defaults from selected village
        const customValues = {
            postOfficeBn: document.getElementById('death-post-office-bn').value || selectedVillage.postOffice,
            postOfficeEn: document.getElementById('death-post-office-en').value || selectedVillage.postOfficeEn,
            villageBn: document.getElementById('death-village-bn').value || "ডাকঘরঃ",
            villageEn: document.getElementById('death-village-en').value || "Post Office:",
            houseBn: document.getElementById('death-house-bn').value || `গ্রাম/রাস্তাঃ ${selectedVillage.name},`,
            houseEn: document.getElementById('death-house-en').value || `Village/Road: ${selectedVillage.en},`
        };

        console.log('Death form data to send:', { selectedVillage, customValues });

        this.showProgress(0, 'মৃত্যু ফর্ম পূরণ শুরু করা হচ্ছে...');

        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            // First check if we're on the right page
            const pageCheck = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: () => {
                    const deathPlaceDiv = document.getElementById('deathPlaceDiv');
                    const deathPlaceDist = document.getElementById('deathPlaceDist');
                    return {
                        hasDeathForm: !!(deathPlaceDiv && deathPlaceDist),
                        url: window.location.href,
                        deathPlaceDivExists: !!deathPlaceDiv,
                        deathPlaceDistExists: !!deathPlaceDist
                    };
                }
            });

            const pageInfo = pageCheck[0].result;
            console.log('Page check result:', pageInfo);

            if (!pageInfo.hasDeathForm) {
                throw new Error(`Death form elements not found. Page info: ${JSON.stringify(pageInfo)}`);
            }

            const response = await chrome.tabs.sendMessage(tab.id, {
                action: 'fillDeathForm',
                data: {
                    selectedVillage,
                    customValues,
                    sidebarMode: true
                }
            });

            console.log('Death form response:', response);

            this.animateProgress();

        } catch (error) {
            console.error('Error filling death form:', error);
            console.error('Error details:', {
                message: error.message,
                stack: error.stack,
                name: error.name
            });

            this.hideProgress();

            let errorMessage = 'মৃত্যু ফর্ম পূরণে ত্রুটি।';
            let helpText = 'আবার চেষ্টা করুন।';

            if (error.message && error.message.includes('not found')) {
                errorMessage = 'মৃত্যু ফর্ম পাওয়া যায়নি।';
                helpText = 'অনুগ্রহ করে BDRIS মৃত্যু নিবন্ধন পৃষ্ঠায় যান।';
            } else if (error.message && error.message.includes('Timeout')) {
                errorMessage = 'ফর্ম লোড হতে সময় লাগছে।';
                helpText = 'পৃষ্ঠা সম্পূর্ণ লোড হওয়ার জন্য অপেক্ষা করুন এবং আবার চেষ্টা করুন।';
            } else if (error.message && error.message.includes('Could not establish connection')) {
                errorMessage = 'পৃষ্ঠার সাথে সংযোগ স্থাপন করা যায়নি।';
                helpText = 'পৃষ্ঠা রিফ্রেশ করুন এবং আবার চেষ্টা করুন।';
            }

            // Show detailed error in console for debugging
            console.log(`🔍 Detailed error for user: ${errorMessage} - ${helpText}`);
            console.log(`🔍 Technical error: ${error.message}`);

            this.showError(errorMessage, `${helpText}\n\nTechnical details: ${error.message}`);

            // Show debug button for easier troubleshooting
            document.getElementById('debug-btn').style.display = 'block';
        }
    }

    async fillDeathOfficeAddress() {
        this.showProgress(0, 'অফিসের ঠিকানা পূরণ শুরু করা হচ্ছে...');

        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            // First check if we're on the right page and office address fields exist
            const pageCheck = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: () => {
                    const officeAddrCountry = document.getElementById('officeAddrCountry');
                    const officeAddrDiv = document.getElementById('officeAddrDiv');
                    const officeAddrDist = document.getElementById('officeAddrDist');
                    const officeAddrCityCorpCantOrUpazila = document.getElementById('officeAddrCityCorpCantOrUpazila');
                    const officeAddrPaurasavaOrUnion = document.getElementById('officeAddrPaurasavaOrUnion');

                    return {
                        hasOfficeFields: !!(officeAddrCountry && officeAddrDiv && officeAddrDist && officeAddrCityCorpCantOrUpazila && officeAddrPaurasavaOrUnion),
                        url: window.location.href,
                        officeAddrCountryExists: !!officeAddrCountry,
                        officeAddrDivExists: !!officeAddrDiv,
                        officeAddrDistExists: !!officeAddrDist,
                        officeAddrUpazilaExists: !!officeAddrCityCorpCantOrUpazila,
                        officeAddrUnionExists: !!officeAddrPaurasavaOrUnion
                    };
                }
            });

            const pageInfo = pageCheck[0].result;
            console.log('Office address page check result:', pageInfo);

            if (!pageInfo.hasOfficeFields) {
                throw new Error(`Office address fields not found. Page info: ${JSON.stringify(pageInfo)}`);
            }

            const response = await chrome.tabs.sendMessage(tab.id, {
                action: 'fillDeathOfficeAddress',
                data: {
                    sidebarMode: true
                }
            });

            console.log('Death office address response:', response);

            this.animateProgress();

        } catch (error) {
            console.error('Error filling death office address:', error);
            console.error('Error details:', {
                message: error.message,
                stack: error.stack,
                name: error.name
            });

            this.hideProgress();

            let errorMessage = 'অফিসের ঠিকানা পূরণে ত্রুটি।';
            let helpText = 'আবার চেষ্টা করুন।';

            if (error.message && error.message.includes('not found')) {
                errorMessage = 'অফিসের ঠিকানা ক্ষেত্র পাওয়া যায়নি।';
                helpText = 'অনুগ্রহ করে BDRIS মৃত্যু নিবন্ধন পৃষ্ঠায় যান এবং নিশ্চিত করুন যে অফিসের ঠিকানা বিভাগ দৃশ্যমান।';
            } else if (error.message && error.message.includes('Timeout')) {
                errorMessage = 'ফর্ম লোড হতে সময় লাগছে।';
                helpText = 'পৃষ্ঠা সম্পূর্ণ লোড হওয়ার জন্য অপেক্ষা করুন এবং আবার চেষ্টা করুন।';
            } else if (error.message && error.message.includes('Could not establish connection')) {
                errorMessage = 'পৃষ্ঠার সাথে সংযোগ স্থাপন করা যায়নি।';
                helpText = 'পৃষ্ঠা রিফ্রেশ করুন এবং আবার চেষ্টা করুন।';
            }

            // Show detailed error in console for debugging
            console.log(`🔍 Detailed error for user: ${errorMessage} - ${helpText}`);
            console.log(`🔍 Technical error: ${error.message}`);

            this.showError(errorMessage, `${helpText}\n\nTechnical details: ${error.message}`);

            // Show debug button for easier troubleshooting
            document.getElementById('debug-btn').style.display = 'block';
        }
    }

    async saveCorrectionFormData() {
        try {
            const correctionFormData = {
                selectedVillage: document.getElementById('correction-village-select').value
            };
            await chrome.storage.sync.set({ correctionFormData });
        } catch (error) {
            console.error('Error saving correction form data:', error);
        }
    }

    async fillCorrectionForm() {
        console.log('🔧 fillCorrectionForm called');

        const villageIndex = document.getElementById('correction-village-select').value;

        if (villageIndex === '') {
            this.showNotification('অনুগ্রহ করে গ্রাম নির্বাচন করুন।', 'warning');
            return;
        }

        const selectedVillage = this.villages[parseInt(villageIndex)];

        console.log('Correction form data to send:', { selectedVillage });

        this.showProgress(0, 'সংশোধন BR পূরণ শুরু করা হচ্ছে...');

        // Add emergency timeout to prevent infinite loading
        const emergencyTimeout = setTimeout(() => {
            console.log('🚨 Emergency timeout triggered - stopping stuck progress');
            this.hideProgress();
            this.showError('সংশোধন ফর্ম পূরণে সময় বেশি লাগছে।', 'পৃষ্ঠা রিফ্রেশ করে আবার চেষ্টা করুন।');
        }, 5000); // 5 second emergency timeout

        // Add a small delay to show progress
        await new Promise(resolve => setTimeout(resolve, 500));

        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            // Check if we're in test mode (not on BDRIS page)
            const isTestMode = !tab.url.includes('bdris.gov.bd');

            if (isTestMode) {
                console.log('🧪 Test mode detected - simulating correction form fill');

                // Force show progress and complete it quickly
                setTimeout(() => {
                    this.updateProgress(25, 'টেস্ট মোডে সংশোধন ফর্ম সিমুলেশন...');
                }, 100);

                setTimeout(() => {
                    this.updateProgress(50, 'সংশোধন ডেটা প্রস্তুত করা হচ্ছে...');
                }, 600);

                setTimeout(() => {
                    this.updateProgress(75, 'ফর্ম পূরণ করা হচ্ছে...');
                }, 1100);

                setTimeout(() => {
                    this.updateProgress(100, 'টেস্ট সম্পূর্ণ!');
                }, 1600);

                setTimeout(() => {
                    clearTimeout(emergencyTimeout); // Clear emergency timeout
                    this.hideProgress();
                    this.showSuccess('টেস্ট মোডে সংশোধন ফর্ম সফলভাবে সিমুলেট করা হয়েছে!');
                }, 2100);

                return;
            }

            // First check if we're on the right page
            const pageCheck = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: () => {
                    // Check for correction form elements
                    const addMoreBtn = document.getElementById('add-more-correction-info-btn');
                    const birthPlaceCorrectionCheckbox = document.getElementById('birthPlaceCorrectionCheckbox');

                    return {
                        hasCorrectionForm: !!(addMoreBtn && birthPlaceCorrectionCheckbox),
                        url: window.location.href,
                        addMoreBtnExists: !!addMoreBtn,
                        birthPlaceCorrectionCheckboxExists: !!birthPlaceCorrectionCheckbox
                    };
                }
            });

            const pageInfo = pageCheck[0].result;
            console.log('Correction page check result:', pageInfo);

            if (!pageInfo.hasCorrectionForm) {
                throw new Error(`Correction form elements not found. Page info: ${JSON.stringify(pageInfo)}`);
            }

            // Add timeout for the message
            const messagePromise = chrome.tabs.sendMessage(tab.id, {
                action: 'fillCorrectionForm',
                data: {
                    selectedVillage,
                    sidebarMode: true
                }
            });

            const timeoutPromise = new Promise((_, reject) => {
                setTimeout(() => reject(new Error('Timeout: Form filling took too long')), 30000); // 30 second timeout
            });

            const response = await Promise.race([messagePromise, timeoutPromise]);

            console.log('Correction form response:', response);

            clearTimeout(emergencyTimeout); // Clear emergency timeout
            this.animateProgress();

        } catch (error) {
            clearTimeout(emergencyTimeout); // Clear emergency timeout
            console.error('Error filling correction form:', error);
            console.error('Error details:', {
                message: error.message,
                stack: error.stack,
                name: error.name
            });

            this.hideProgress();

            let errorMessage = 'সংশোধন BR পূরণে ত্রুটি।';
            let helpText = 'আবার চেষ্টা করুন।';

            if (error.message && error.message.includes('not found')) {
                errorMessage = 'সংশোধন ফর্ম পাওয়া যায়নি।';
                helpText = 'অনুগ্রহ করে BDRIS সংশোধন পৃষ্ঠায় যান।';
            } else if (error.message && error.message.includes('Timeout')) {
                errorMessage = 'সময় শেষ হয়ে গেছে।';
                helpText = 'ফর্ম পূরণে অনেক সময় লাগছে। পৃষ্ঠা রিফ্রেশ করে আবার চেষ্টা করুন।';
            } else if (error.message && error.message.includes('Could not establish connection')) {
                errorMessage = 'পৃষ্ঠার সাথে সংযোগ স্থাপন করা যায়নি।';
                helpText = 'পৃষ্ঠা রিফ্রেশ করুন এবং আবার চেষ্টা করুন।';
            } else if (error.message && error.message.includes('took too long')) {
                errorMessage = 'ফর্ম পূরণে অনেক সময় লাগছে।';
                helpText = 'পৃষ্ঠা রিফ্রেশ করে আবার চেষ্টা করুন অথবা টেস্ট মোড ব্যবহার করুন।';
            }

            // Show detailed error in console for debugging
            console.log(`🔍 Detailed error for user: ${errorMessage} - ${helpText}`);
            console.log(`🔍 Technical error: ${error.message}`);

            this.showError(errorMessage, helpText);

            // Show debug button for easier troubleshooting
            document.getElementById('debug-btn').style.display = 'block';
        }
    }

    async runCorrectionSetup() {
        console.log('🔧 Running correction setup...');

        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            // Check if we're in test mode (not on BDRIS page)
            const isTestMode = !tab.url.includes('bdris.gov.bd');

            if (isTestMode) {
                console.log('🧪 Test mode - simulating correction setup');
                alert('🧪 টেস্ট মোড: সেটআপ সিমুলেশন\n\n✅ Add More Correction Info বাটন 8 বার ক্লিক\n✅ ড্রপডাউন ভ্যালু সেট\n✅ চেকবক্স চেক\n✅ কারণ ড্রপডাউন সেট\n\nসেটআপ সম্পূর্ণ!');
                return;
            }

            // Direct script execution for better reliability
            const results = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: () => {
                    // Function to simulate a full user-like click
                    function simulateRealClick(element) {
                        ['mousedown', 'mouseup', 'click'].forEach(eventType => {
                            const event = new MouseEvent(eventType, {
                                view: window,
                                bubbles: true,
                                cancelable: true
                            });
                            element.dispatchEvent(event);
                        });
                    }

                    try {
                        console.log('🔧 Starting Correction Setup...');

                        // 1. Click the "Add More Correction Info" button 8 times
                        const addButton = document.getElementById('add-more-correction-info-btn');
                        if (addButton) {
                            console.log('✅ Found add-more-correction-info-btn, clicking 8 times...');
                            for (let i = 0; i < 8; i++) {
                                simulateRealClick(addButton);
                            }
                        } else {
                            return { success: false, error: 'Add button not found' };
                        }

                        // 2. Wait and then fill dropdowns
                        setTimeout(() => {
                            const dropdownValues = [
                                "personFirstNameBn",
                                "personLastNameBn",
                                "personFirstNameEn",
                                "personLastNameEn",
                                "fatherNameBn",
                                "motherNameBn",
                                "fatherNameEn",
                                "motherNameEn"
                            ];

                            const dropdowns = document.querySelectorAll('select.birthInfoKey');
                            console.log(`✅ Found ${dropdowns.length} birthInfoKey dropdowns`);

                            dropdowns.forEach((dropdown, index) => {
                                if (index < dropdownValues.length) {
                                    dropdown.value = dropdownValues[index];
                                    dropdown.dispatchEvent(new Event('change', { bubbles: true }));
                                }
                            });

                            // Check checkboxes
                            const checkboxIds = [
                                'birthPlaceCorrectionCheckbox',
                                'permAddrCorrectionCheckbox',
                                'prsntAddrCorrectionCheckbox',
                                'self'
                            ];

                            checkboxIds.forEach(id => {
                                const checkbox = document.getElementById(id);
                                if (checkbox && !checkbox.checked) {
                                    simulateRealClick(checkbox);
                                }
                            });

                            // Set cause dropdowns
                            setTimeout(() => {
                                const causeDropdowns = document.querySelectorAll('select[id$="_cause"]');
                                causeDropdowns.forEach(dropdown => {
                                    dropdown.value = "2";
                                    dropdown.dispatchEvent(new Event('change', { bubbles: true }));
                                });
                            }, 500);

                        }, 1500);

                        return { success: true, message: 'Setup completed' };

                    } catch (error) {
                        return { success: false, error: error.message };
                    }
                }
            });

            const result = results[0].result;
            if (result.success) {
                setTimeout(() => {
                    this.showSuccess('✅ সেটআপ সম্পূর্ণ হয়েছে!\n\nএখন "ঠিকানা পূরণ করুন" বাটনে ক্লিক করুন।');
                }, 2000);
            } else {
                throw new Error(result.error);
            }

        } catch (error) {
            console.error('Error in correction setup:', error);
            this.showError('সেটআপে ত্রুটি।', `${error.message || 'পৃষ্ঠা রিফ্রেশ করে আবার চেষ্টা করুন।'}`);
        }
    }

    async runCorrectionAddress() {
        console.log('🔧 Running correction address fill...');

        const villageIndex = document.getElementById('correction-village-select').value;
        const selectedVillage = this.villages[parseInt(villageIndex)];

        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            // Check if we're in test mode (not on BDRIS page)
            const isTestMode = !tab.url.includes('bdris.gov.bd');

            if (isTestMode) {
                console.log('🧪 Test mode - simulating correction address fill');
                alert('🧪 টেস্ট মোড: ঠিকানা পূরণ সিমুলেশন\n\n✅ দেশ: বাংলাদেশ\n✅ বিভাগ: রাজশাহী\n✅ জেলা: বগুড়া\n✅ উপজেলা: সোনাতলা\n✅ ইউনিয়ন: বালুয়া\n✅ ওয়ার্ড: নির্বাচিত গ্রাম অনুযায়ী\n✅ পোস্ট অফিস সেট\n✅ কপি চেকবক্স চেক\n\nঠিকানা পূরণ সম্পূর্ণ!');
                return;
            }

            // Get village data for custom values
            const customValues = {};
            if (selectedVillage) {
                customValues.wardValue = selectedVillage.wardValue; // Add ward value
                customValues.postOfficeBn = selectedVillage.postOffice;
                customValues.postOfficeEn = selectedVillage.postOfficeEn;
                customValues.villageBn = "ডাকঘরঃ";
                customValues.villageEn = "Post Office:";
                customValues.houseBn = `গ্রাম/মৌজাঃ ${selectedVillage.name},`;
                customValues.houseEn = `Village/Mouza: ${selectedVillage.en},`;
            }

            // Direct script execution for better reliability
            const results = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: (customValues) => {
                    // Default values
                    const DEFAULT_VALUES = {
                        postOfficeBn: 'বালুয়াহাট-৫৮২৬',
                        postOfficeEn: 'Baluahat-5826',
                        villageBn: 'ডাকঘরঃ',
                        villageEn: 'Post Office:',
                        houseBn: 'গ্রাম/মৌজাঃ ,',
                        houseEn: 'Village/Mouza: ,'
                    };

                    function getValueOrDefault(key) {
                        return customValues[key] && customValues[key].trim() !== ''
                            ? customValues[key]
                            : DEFAULT_VALUES[key];
                    }

                    try {
                        console.log('🔧 Starting Correction Address Fill...');

                        // Set country to Bangladesh
                        const birthCountrySelect = document.getElementById('birthPlaceCountry');
                        if (birthCountrySelect) {
                            birthCountrySelect.value = "1";
                            birthCountrySelect.dispatchEvent(new Event('change', { bubbles: true }));

                            // Set division after delay
                            setTimeout(() => {
                                const birthDivSelect = document.getElementById('birthPlaceDiv');
                                if (birthDivSelect) {
                                    birthDivSelect.value = "6"; // Rajshahi
                                    birthDivSelect.dispatchEvent(new Event('change', { bubbles: true }));

                                    // Set district after delay
                                    setTimeout(() => {
                                        const birthDistSelect = document.getElementById('birthPlaceDist');
                                        if (birthDistSelect) {
                                            birthDistSelect.value = "52"; // Bogura
                                            birthDistSelect.dispatchEvent(new Event('change', { bubbles: true }));

                                            // Set upazila after delay
                                            setTimeout(() => {
                                                const birthUpazilaSelect = document.getElementById('birthPlaceCityCorpCantOrUpazila');
                                                if (birthUpazilaSelect) {
                                                    birthUpazilaSelect.value = "121"; // Sonatola
                                                    birthUpazilaSelect.dispatchEvent(new Event('change', { bubbles: true }));

                                                    // Set union after delay
                                                    setTimeout(() => {
                                                        const birthUnionSelect = document.getElementById('birthPlacePaurasavaOrUnion');
                                                        if (birthUnionSelect) {
                                                            birthUnionSelect.value = "1356"; // Balua
                                                            birthUnionSelect.dispatchEvent(new Event('change', { bubbles: true }));

                                                            // Set ward after delay
                                                            setTimeout(() => {
                                                                const birthWardSelect = document.getElementById('birthPlaceWardInPaurasavaOrUnion');
                                                                if (birthWardSelect) {
                                                                    // Use custom ward value or default to first available ward
                                                                    const wardValue = customValues.wardValue || "30471"; // Default to Ward - 1
                                                                    console.log(`🔧 Setting ward to: ${wardValue} (from customValues: ${customValues.wardValue})`);
                                                                    birthWardSelect.value = wardValue;
                                                                    birthWardSelect.dispatchEvent(new Event('change', { bubbles: true }));
                                                                    console.log(`✅ Ward set to ${wardValue} successfully`);
                                                                } else {
                                                                    console.log('⚠️ Ward select element not found');
                                                                }

                                                                // Set post office and other fields
                                                                setTimeout(() => {
                                                                const fields = {
                                                                    'birthPlacePostOfc': getValueOrDefault('postOfficeBn'),
                                                                    'birthPlacePostOfcEn': getValueOrDefault('postOfficeEn'),
                                                                    'birthPlaceVilAreaTownBn': getValueOrDefault('villageBn'),
                                                                    'birthPlaceVilAreaTownEn': getValueOrDefault('villageEn'),
                                                                    'birthPlaceHouseRoadBn': getValueOrDefault('houseBn'),
                                                                    'birthPlaceHouseRoadEn': getValueOrDefault('houseEn')
                                                                };

                                                                Object.entries(fields).forEach(([id, value]) => {
                                                                    const field = document.getElementById(id);
                                                                    if (field) {
                                                                        field.value = value;
                                                                        field.textContent = value;
                                                                        ['input', 'change', 'blur', 'keyup'].forEach(eventType => {
                                                                            field.dispatchEvent(new Event(eventType, { bubbles: true }));
                                                                        });
                                                                    }
                                                                });

                                                                // Set copy checkboxes
                                                                setTimeout(() => {
                                                                    const checkbox1 = document.getElementById('copyBirthPlaceToPermAddr');
                                                                    if (checkbox1) {
                                                                        checkbox1.checked = true;
                                                                        checkbox1.dispatchEvent(new Event('change'));
                                                                    }

                                                                    const checkbox2 = document.getElementById('copyPermAddrToPrsntAddr');
                                                                    if (checkbox2) {
                                                                        checkbox2.checked = true;
                                                                        checkbox2.dispatchEvent(new Event('change'));
                                                                    }
                                                                }, 500);

                                                                }, 500);
                                                            }, 500);
                                                        }
                                                    }, 500);
                                                }
                                            }, 500);
                                        }
                                    }, 500);
                                }
                            }, 500);
                        } else {
                            return { success: false, error: 'Birth place country field not found' };
                        }

                        return { success: true, message: 'Address fill completed' };

                    } catch (error) {
                        return { success: false, error: error.message };
                    }
                },
                args: [customValues]
            });

            const result = results[0].result;
            if (result.success) {
                setTimeout(() => {
                    this.showSuccess('✅ ঠিকানা পূরণ সম্পূর্ণ হয়েছে!\n\n✅ দেশ, বিভাগ, জেলা, উপজেলা, ইউনিয়ন সেট\n✅ ওয়ার্ড নম্বর সেট\n✅ পোস্ট অফিস এবং ঠিকানা পূরণ\n✅ কপি চেকবক্স সক্রিয়\n\nসংশোধন ফর্ম সফলভাবে পূরণ করা হয়েছে।');
                }, 3000);
            } else {
                throw new Error(result.error);
            }

        } catch (error) {
            console.error('Error in correction address fill:', error);
            this.showError('ঠিকানা পূরণে ত্রুটি।', `${error.message || 'পৃষ্ঠা রিফ্রেশ করে আবার চেষ্টা করুন।'}`);
        }
    }

    stopProgress() {
        console.log('🛑 Manual progress stop triggered');
        this.hideProgress();
        this.showNotification('প্রক্রিয়া বন্ধ করা হয়েছে।', 'info');
    }

    forceCorrectionTest() {
        console.log('🔧 Force Correction Test...');

        // Force switch to correction form
        this.switchFormType('correction');

        // Select first village
        const correctionVillageSelect = document.getElementById('correction-village-select');
        if (correctionVillageSelect.options.length > 1) {
            correctionVillageSelect.value = '0'; // Select first village
            correctionVillageSelect.dispatchEvent(new Event('change'));
        }

        // Force enable buttons
        const quickFillBtn = document.getElementById('quick-fill-btn');
        const setupBtn = document.getElementById('correction-setup-btn');
        const addressBtn = document.getElementById('correction-address-btn');

        quickFillBtn.disabled = false;
        setupBtn.disabled = false;
        addressBtn.disabled = false;

        alert('সংশোধন ফর্ম টেস্ট মোড সক্রিয় করা হয়েছে!\n\n' +
              '✅ সংশোধন ফর্মে স্যুইচ করা হয়েছে\n' +
              '✅ প্রথম গ্রাম নির্বাচন করা হয়েছে\n' +
              '✅ সব বাটন সক্রিয় করা হয়েছে\n\n' +
              'এখন আপনি দুটি বাটন দেখতে পাবেন:\n' +
              '1. "সেটআপ করুন" - প্রথমে এটি ক্লিক করুন\n' +
              '2. "ঠিকানা পূরণ করুন" - তারপর এটি ক্লিক করুন');
    }

    debugButtonStates() {
        console.log('🔍 Debugging button states...');

        const quickFillBtn = document.getElementById('quick-fill-btn');
        const deathOfficeBtn = document.getElementById('death-office-fill-btn');

        const currentFormType = this.currentFormType;

        let debugInfo = `🔍 Button States Debug:\n\n`;
        debugInfo += `Current Form Type: ${currentFormType}\n\n`;

        debugInfo += `Quick Fill Button:\n`;
        debugInfo += `  - Disabled: ${quickFillBtn.disabled}\n`;
        debugInfo += `  - Display: ${quickFillBtn.style.display}\n`;
        debugInfo += `  - Text: ${quickFillBtn.querySelector('.btn-text').textContent}\n\n`;

        debugInfo += `Death Office Button:\n`;
        debugInfo += `  - Disabled: ${deathOfficeBtn.disabled}\n`;
        debugInfo += `  - Display: ${deathOfficeBtn.style.display}\n`;
        debugInfo += `  - Parent Display: ${deathOfficeBtn.parentElement.style.display}\n\n`;

        // Check form values
        if (currentFormType === 'correction') {
            const correctionVillage = document.getElementById('correction-village-select').value;
            debugInfo += `Correction Form Values:\n`;
            debugInfo += `  - Village Selected: ${correctionVillage !== '' ? 'Yes' : 'No'}\n`;
            debugInfo += `  - Village Value: ${correctionVillage}\n\n`;
        }

        // Check if event listeners are attached
        debugInfo += `Event Listeners:\n`;
        debugInfo += `  - Quick Fill: ${quickFillBtn.onclick ? 'Has onclick' : 'No onclick'}\n\n`;

        console.log(debugInfo);
        alert(debugInfo);

        // Force enable buttons for testing
        if (confirm('Do you want to force enable the quick fill button for testing?')) {
            quickFillBtn.disabled = false;
            deathOfficeBtn.disabled = false;
            alert('Buttons have been force-enabled for testing.');
        }
    }

    animateProgress() {
        let progress = 0;
        const interval = setInterval(() => {
            progress += 10;
            this.updateProgress(progress, this.getProgressMessage(progress));

            if (progress >= 100) {
                clearInterval(interval);
                setTimeout(() => {
                    this.hideProgress();
                    this.showSuccess('ফর্ম সফলভাবে পূরণ হয়েছে!');
                    // Only update statistics when form is actually completed
                    this.updateStatistics();
                }, 1000);
            }
        }, 300);
    }

    getProgressMessage(progress) {
        if (progress <= 30) return 'প্রাথমিক তথ্য পূরণ করা হচ্ছে...';
        if (progress <= 70) return 'স্থান তথ্য পূরণ করা হচ্ছে...';
        if (progress <= 90) return 'চূড়ান্ত পর্যায়...';
        return 'ফর্ম পূরণ সম্পন্ন!';
    }

    showProgress(percentage, text) {
        document.getElementById('progress-section').style.display = 'block';
        this.updateProgress(percentage, text);
    }

    updateProgress(percentage, text) {
        document.getElementById('progress-fill').style.width = percentage + '%';
        document.getElementById('progress-text').textContent = text;
        document.getElementById('progress-percentage').textContent = Math.round(percentage) + '%';

        // Update step indicators
        this.updateStepIndicators(percentage);
    }

    updateStepIndicators(percentage) {
        const steps = document.querySelectorAll('.step');
        steps.forEach((step, index) => {
            const stepPercentage = ((index + 1) / this.totalSteps) * 100;
            if (percentage >= stepPercentage) {
                step.classList.add('completed');
                step.classList.remove('active');
            } else if (percentage >= stepPercentage - 33) {
                step.classList.add('active');
                step.classList.remove('completed');
            } else {
                step.classList.remove('active', 'completed');
            }
        });
    }

    hideProgress() {
        document.getElementById('progress-section').style.display = 'none';
    }

    clearAllData() {
        const confirmed = confirm('আপনি কি নিশ্চিত যে আপনি সব নির্বাচন পরিষ্কার করতে চান?');
        if (!confirmed) return;

        // Clear birth form data
        document.getElementById('sidebar-gender-select').value = '';
        document.getElementById('sidebar-birth-order').value = '';
        document.getElementById('sidebar-village-select').value = '';

        // Clear death form data
        document.getElementById('death-village-select').value = '';
        document.getElementById('death-post-office-bn').value = '';
        document.getElementById('death-post-office-en').value = '';
        document.getElementById('death-village-bn').value = '';
        document.getElementById('death-village-en').value = '';
        document.getElementById('death-house-bn').value = '';
        document.getElementById('death-house-en').value = '';

        // Clear correction form data
        document.getElementById('correction-village-select').value = '';

        this.validateForm();
        this.saveData();
        this.saveDeathFormData();
        this.saveCorrectionFormData();
        this.showNotification('সব ডেটা পরিষ্কার করা হয়েছে।', 'info');
    }

    async debugCurrentPage() {
        try {
            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            const debugInfo = await chrome.scripting.executeScript({
                target: { tabId: tab.id },
                function: () => {
                    // Check for birth form elements
                    const genderField = document.getElementById('gender');
                    const thChildField = document.getElementById('thChild');

                    // Check for death form elements
                    const deathPlaceDiv = document.getElementById('deathPlaceDiv');
                    const deathPlaceDist = document.getElementById('deathPlaceDist');
                    const deathPlaceUpazila = document.getElementById('deathPlaceCityCorpCantOrUpazila');
                    const deathPlaceUnion = document.getElementById('deathPlacePaurasavaOrUnion');
                    const deathPlaceWard = document.getElementById('deathPlaceWardInPaurasavaOrUnion');

                    return {
                        url: window.location.href,
                        title: document.title,
                        birthForm: {
                            hasGender: !!genderField,
                            hasThChild: !!thChildField,
                            genderOptions: genderField ? genderField.options.length : 0
                        },
                        deathForm: {
                            hasDeathPlaceDiv: !!deathPlaceDiv,
                            hasDeathPlaceDist: !!deathPlaceDist,
                            hasDeathPlaceUpazila: !!deathPlaceUpazila,
                            hasDeathPlaceUnion: !!deathPlaceUnion,
                            hasDeathPlaceWard: !!deathPlaceWard,
                            divisionOptions: deathPlaceDiv ? deathPlaceDiv.options.length : 0,
                            districtOptions: deathPlaceDist ? deathPlaceDist.options.length : 0
                        },
                        correctionForm: {
                            hasAddMoreBtn: !!document.getElementById('add-more-correction-info-btn'),
                            hasBirthPlaceCorrectionCheckbox: !!document.getElementById('birthPlaceCorrectionCheckbox'),
                            hasPermAddrCorrectionCheckbox: !!document.getElementById('permAddrCorrectionCheckbox'),
                            hasPrsntAddrCorrectionCheckbox: !!document.getElementById('prsntAddrCorrectionCheckbox'),
                            hasSelfCheckbox: !!document.getElementById('self'),
                            birthInfoKeyDropdowns: document.querySelectorAll('select.birthInfoKey').length
                        },
                        allFormElements: Array.from(document.querySelectorAll('select, input')).map(el => ({
                            id: el.id,
                            name: el.name,
                            type: el.type || el.tagName,
                            hasOptions: el.options ? el.options.length : 'N/A'
                        })).filter(el => el.id || el.name)
                    };
                }
            });

            const info = debugInfo[0].result;

            let message = `🔍 পৃষ্ঠা ডিবাগ তথ্য:\n\n`;
            message += `📄 URL: ${info.url}\n`;
            message += `📝 Title: ${info.title}\n\n`;

            message += `👶 জন্ম ফর্ম:\n`;
            message += `  - Gender Field: ${info.birthForm.hasGender ? '✅' : '❌'}\n`;
            message += `  - ThChild Field: ${info.birthForm.hasThChild ? '✅' : '❌'}\n`;
            message += `  - Gender Options: ${info.birthForm.genderOptions}\n\n`;

            message += `🕊️ মৃত্যু ফর্ম:\n`;
            message += `  - Division Field: ${info.deathForm.hasDeathPlaceDiv ? '✅' : '❌'}\n`;
            message += `  - District Field: ${info.deathForm.hasDeathPlaceDist ? '✅' : '❌'}\n`;
            message += `  - Upazila Field: ${info.deathForm.hasDeathPlaceUpazila ? '✅' : '❌'}\n`;
            message += `  - Union Field: ${info.deathForm.hasDeathPlaceUnion ? '✅' : '❌'}\n`;
            message += `  - Ward Field: ${info.deathForm.hasDeathPlaceWard ? '✅' : '❌'}\n`;
            message += `  - Division Options: ${info.deathForm.divisionOptions}\n`;
            message += `  - District Options: ${info.deathForm.districtOptions}\n\n`;

            message += `📝 সংশোধন ফর্ম:\n`;
            message += `  - Add More Button: ${info.correctionForm.hasAddMoreBtn ? '✅' : '❌'}\n`;
            message += `  - Birth Place Correction Checkbox: ${info.correctionForm.hasBirthPlaceCorrectionCheckbox ? '✅' : '❌'}\n`;
            message += `  - Perm Addr Correction Checkbox: ${info.correctionForm.hasPermAddrCorrectionCheckbox ? '✅' : '❌'}\n`;
            message += `  - Present Addr Correction Checkbox: ${info.correctionForm.hasPrsntAddrCorrectionCheckbox ? '✅' : '❌'}\n`;
            message += `  - Self Checkbox: ${info.correctionForm.hasSelfCheckbox ? '✅' : '❌'}\n`;
            message += `  - Birth Info Key Dropdowns: ${info.correctionForm.birthInfoKeyDropdowns}\n\n`;

            message += `📋 সব ফর্ম এলিমেন্ট (প্রথম ১০টি):\n`;
            info.allFormElements.slice(0, 10).forEach(el => {
                message += `  - ${el.id || el.name} (${el.type})\n`;
            });

            // Also copy to clipboard for easy sharing
            if (navigator.clipboard) {
                navigator.clipboard.writeText(message).then(() => {
                    console.log('Debug info copied to clipboard');
                }).catch(err => {
                    console.log('Could not copy to clipboard:', err);
                });
            }

            alert(message + '\n\n(Debug info has been copied to clipboard)');

        } catch (error) {
            console.error('Debug error:', error);
            alert(`ডিবাগ ত্রুটি: ${error.message}`);
        }
    }

    async testConnection() {
        try {
            this.showNotification('কানেকশন টেস্ট করা হচ্ছে...', 'info');

            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            console.log('🧪 Testing connection to tab:', tab.id);

            // Test basic connection
            const response = await chrome.tabs.sendMessage(tab.id, {
                action: 'checkForm'
            });

            console.log('🧪 Connection test response:', response);

            if (response && response.formType) {
                this.showNotification(`✅ কানেকশন সফল! ফর্ম টাইপ: ${response.formType}`, 'success');
            } else {
                this.showNotification('⚠️ কানেকশন আছে কিন্তু ফর্ম পাওয়া যায়নি', 'warning');
            }

        } catch (error) {
            console.error('🧪 Connection test failed:', error);
            this.showNotification(`❌ কানেকশন ব্যর্থ: ${error.message}`, 'error');

            // Show specific error messages
            if (error.message.includes('Could not establish connection')) {
                alert(`কানেকশন সমস্যা:\n\n1. পৃষ্ঠা রিফ্রেশ করুন\n2. এক্সটেনশন রিলোড করুন\n3. ব্রাউজার রিস্টার্ট করুন\n\nTechnical: ${error.message}`);
            }
        }
    }

    switchToPopupMode() {
        // Save current mode preference
        chrome.storage.sync.set({ preferredMode: 'popup' });
        this.showNotification('পপআপ মোড সক্রিয় করা হয়েছে। এক্সটেনশন আইকনে ক্লিক করুন।', 'info');
    }

    async loadStatistics() {
        try {
            const stats = await chrome.storage.local.get(['formsFilledCount', 'successRate', 'timeSaved']);

            document.getElementById('forms-filled').textContent = stats.formsFilledCount || 0;
            document.getElementById('success-rate').textContent = (stats.successRate || 100) + '%';
            document.getElementById('time-saved').textContent = stats.timeSaved || 0;
        } catch (error) {
            console.error('Error loading statistics:', error);
        }
    }

    async updateStatistics() {
        try {
            const stats = await chrome.storage.local.get(['formsFilledCount', 'timeSaved']);
            const newCount = (stats.formsFilledCount || 0) + 1;
            const newTimeSaved = (stats.timeSaved || 0) + 5; // Assume 5 minutes saved per form

            await chrome.storage.local.set({
                formsFilledCount: newCount,
                timeSaved: newTimeSaved,
                lastUsed: new Date().toISOString()
            });

            // Reload the statistics display after updating
            this.loadStatistics();
        } catch (error) {
            console.error('Error updating statistics:', error);
        }
    }

    async resetStatistics() {
        try {
            await chrome.storage.local.set({
                formsFilledCount: 0,
                timeSaved: 0,
                successRate: 100,
                lastUsed: null
            });
            this.loadStatistics();
            this.showNotification('পরিসংখ্যান রিসেট করা হয়েছে।', 'info');
        } catch (error) {
            console.error('Error resetting statistics:', error);
        }
    }

    showSuccess(message) {
        const statusIndicator = document.getElementById('status-indicator');
        const statusText = document.getElementById('status-text');

        statusIndicator.className = 'status-indicator success';
        statusText.textContent = message;

        document.getElementById('error-section').style.display = 'none';
        this.validateForm();
    }

    showError(message, help = '') {
        const statusIndicator = document.getElementById('status-indicator');
        const statusText = document.getElementById('status-text');

        statusIndicator.className = 'status-indicator error';
        statusText.textContent = message;

        document.getElementById('error-section').style.display = 'block';
        document.getElementById('error-message').textContent = help || message;
    }

    showNotification(message, type = 'info') {
        // Create a temporary notification in the sidebar
        const notification = document.createElement('div');
        notification.className = `sidebar-notification ${type}`;
        notification.textContent = message;
        notification.style.cssText = `
            position: fixed;
            top: 20px;
            right: 20px;
            background: ${type === 'success' ? '#28a745' : type === 'warning' ? '#ffc107' : '#007bff'};
            color: white;
            padding: 12px 16px;
            border-radius: 6px;
            font-size: 13px;
            z-index: 1000;
            animation: slideInRight 0.3s ease-out;
        `;

        document.body.appendChild(notification);

        setTimeout(() => {
            notification.style.animation = 'slideOutRight 0.3s ease-in forwards';
            setTimeout(() => notification.remove(), 300);
        }, 3000);
    }

    showHelp() {
        alert(`BDRIS Auto-fill Assistant সাইডবার সাহায্য:

🔧 সাইডবার বৈশিষ্ট্য:
• বর্ধিত ইন্টারফেস
• রিয়েল-টাইম প্রগ্রেস ট্র্যাকিং
• উন্নত অপশন
• পরিসংখ্যান দেখুন
• জন্ম ও মৃত্যু উভয় ফর্ম সাপোর্ট

📋 ব্যবহারের নিয়ম:
1. BDRIS নিবন্ধন পৃষ্ঠায় যান (জন্ম বা মৃত্যু)
2. সাইডবারে উপযুক্ত ফর্ম ট্যাব নির্বাচন করুন
3. প্রয়োজনীয় তথ্য পূরণ করুন
4. "দ্রুত পূরণ" বাটনে ক্লিক করুন
5. প্রগ্রেস দেখুন এবং সম্পূর্ণ হওয়ার অপেক্ষা করুন

📝 ফর্মের ধরন:
• জন্ম নিবন্ধন: লিঙ্গ, জন্মক্রম, গ্রাম নির্বাচন
• মৃত্যু নিবন্ধন: ঠিকানার তথ্য কাস্টমাইজ করুন

⚙️ উন্নত অপশন:
• স্বয়ংক্রিয় জমা দিন
• প্রগ্রেস দেখান/লুকান
• পূরণের গতি নিয়ন্ত্রণ

সমস্যার ক্ষেত্রে "পুনরায় চেষ্টা" বাটন ব্যবহার করুন।`);
    }

    showAbout() {
        alert(`BDRIS Auto-fill Assistant v1.0.0 - সাইডবার মোড

🌟 বৈশিষ্ট্য:
• পেশাদার সাইডবার ইন্টারফেস
• রিয়েল-টাইম প্রগ্রেস ট্র্যাকিং
• উন্নত কনফিগারেশন অপশন
• ব্যবহারের পরিসংখ্যান
• দ্রুত ফর্ম পূরণ
• জন্ম ও মৃত্যু উভয় ফর্ম সাপোর্ট
• কাস্টমাইজেবল ঠিকানা ক্ষেত্র

🎯 সাইডবার সুবিধা:
• বড় স্ক্রিন স্পেস
• একাধিক অপশন একসাথে দেখুন
• ইন্সপেক্ট প্যানেলের মতো অভিজ্ঞতা
• উন্নত নিয়ন্ত্রণ

© 2024 BDRIS Helper Team`);
    }

    // Sequential Location Selection Methods
    setupSequentialLocationListeners() {
        // Birth form sequential buttons
        document.getElementById('birth-fill-country').addEventListener('click', () => {
            this.fillLocationStep('birth', 'country');
        });
        document.getElementById('birth-fill-division').addEventListener('click', () => {
            this.fillLocationStep('birth', 'division');
        });
        document.getElementById('birth-fill-district').addEventListener('click', () => {
            this.fillLocationStep('birth', 'district');
        });
        document.getElementById('birth-fill-upazila').addEventListener('click', () => {
            this.fillLocationStep('birth', 'upazila');
        });
        document.getElementById('birth-fill-union').addEventListener('click', () => {
            this.fillLocationStep('birth', 'union');
        });
        document.getElementById('birth-fill-ward').addEventListener('click', () => {
            this.fillLocationStep('birth', 'ward');
        });

        // Death form sequential buttons
        document.getElementById('death-fill-country').addEventListener('click', () => {
            this.fillLocationStep('death', 'country');
        });
        document.getElementById('death-fill-division').addEventListener('click', () => {
            this.fillLocationStep('death', 'division');
        });
        document.getElementById('death-fill-district').addEventListener('click', () => {
            this.fillLocationStep('death', 'district');
        });
        document.getElementById('death-fill-upazila').addEventListener('click', () => {
            this.fillLocationStep('death', 'upazila');
        });
        document.getElementById('death-fill-union').addEventListener('click', () => {
            this.fillLocationStep('death', 'union');
        });
        document.getElementById('death-fill-ward').addEventListener('click', () => {
            this.fillLocationStep('death', 'ward');
        });

        // Correction form sequential buttons
        document.getElementById('correction-fill-country').addEventListener('click', () => {
            this.fillLocationStep('correction', 'country');
        });
        document.getElementById('correction-fill-division').addEventListener('click', () => {
            this.fillLocationStep('correction', 'division');
        });
        document.getElementById('correction-fill-district').addEventListener('click', () => {
            this.fillLocationStep('correction', 'district');
        });
        document.getElementById('correction-fill-upazila').addEventListener('click', () => {
            this.fillLocationStep('correction', 'upazila');
        });
        document.getElementById('correction-fill-union').addEventListener('click', () => {
            this.fillLocationStep('correction', 'union');
        });
        document.getElementById('correction-fill-ward').addEventListener('click', () => {
            this.fillLocationStep('correction', 'ward');
        });
        document.getElementById('correction-fill-others').addEventListener('click', () => {
            this.fillLocationStep('correction', 'others');
        });
    }

    initializeSequentialButtons() {
        // Initialize button states for all form types
        ['birth', 'death', 'correction'].forEach(formType => {
            this.updateSequentialButtonStates(formType);
        });
    }

    updateSequentialButtonStates(formType) {
        const steps = this.locationSteps[formType];
        const sequence = this.locationSequence[formType];

        steps.forEach((step, index) => {
            const button = document.getElementById(`${formType}-fill-${step}`);
            if (!button) return;

            // Reset button classes
            button.classList.remove('ready', 'completed', 'processing');
            button.disabled = true;

            if (sequence.completed.includes(step)) {
                // Step is completed
                button.classList.add('completed');
                button.disabled = false;
            } else if (index === sequence.currentStep) {
                // Step is ready to be executed
                button.classList.add('ready');
                button.disabled = false;
            } else if (index < sequence.currentStep) {
                // Step should have been completed but isn't
                button.classList.add('ready');
                button.disabled = false;
            }
        });
    }

    async fillLocationStep(formType, step) {
        try {
            const button = document.getElementById(`${formType}-fill-${step}`);
            button.classList.add('processing');
            button.disabled = true;

            const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });

            // Send message to content script to fill specific location step
            const response = await chrome.tabs.sendMessage(tab.id, {
                action: 'fillLocationStep',
                data: {
                    formType,
                    step,
                    sidebarMode: true
                }
            });

            if (response && response.success) {
                // Mark step as completed
                const sequence = this.locationSequence[formType];
                if (!sequence.completed.includes(step)) {
                    sequence.completed.push(step);
                }

                // Move to next step if this was the current step
                const stepIndex = this.locationSteps[formType].indexOf(step);
                if (stepIndex === sequence.currentStep) {
                    sequence.currentStep = stepIndex + 1;
                }

                // Update button states
                this.updateSequentialButtonStates(formType);

                // Show success message
                this.showLocationStepSuccess(formType, step);
            } else {
                throw new Error(response?.error || 'Location step filling failed');
            }

        } catch (error) {
            console.error(`Error filling ${step} for ${formType}:`, error);

            // Reset button state
            const button = document.getElementById(`${formType}-fill-${step}`);
            button.classList.remove('processing');
            button.classList.add('ready');
            button.disabled = false;

            this.showError(`${step} পূরণে ত্রুটি`, error.message);
        }
    }

    showLocationStepSuccess(formType, step) {
        const stepNames = {
            country: 'বাংলাদেশ',
            division: 'রাজশাহী',
            district: 'বগুড়া',
            upazila: 'সোনাতলা',
            union: 'বালুয়া',
            ward: 'ওয়ার্ড',
            others: 'অন্যান্য'
        };

        const formNames = {
            birth: 'জন্ম',
            death: 'মৃত্যু',
            correction: 'সংশোধন'
        };

        const message = `${formNames[formType]} ফর্মে ${stepNames[step]} সফলভাবে পূরণ হয়েছে!`;
        this.showSuccess(message);
    }

    resetSequentialSelection(formType) {
        // Reset the sequence for a specific form type
        this.locationSequence[formType] = { currentStep: 0, completed: [] };
        this.updateSequentialButtonStates(formType);
    }

    resetAllSequentialSelections() {
        // Reset all form sequences
        Object.keys(this.locationSequence).forEach(formType => {
            this.resetSequentialSelection(formType);
        });
    }
}

// Initialize sidebar when DOM is loaded
document.addEventListener('DOMContentLoaded', () => {
    new BDRISSidebar();
});
