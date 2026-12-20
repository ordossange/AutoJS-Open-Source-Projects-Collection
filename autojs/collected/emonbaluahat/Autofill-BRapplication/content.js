// BDRIS Auto-fill Assistant - Content Script

class BDRISContentScript {
    constructor() {
        this.init();
    }

    init() {
        console.log('✅ BDRIS Auto-fill Content Script loaded');
        this.setupMessageListener();
        this.addPageIndicator();
    }

    setupMessageListener() {
        chrome.runtime.onMessage.addListener((request, sender, sendResponse) => {
            if (request.action === 'fillForm') {
                this.fillForm(request.data);
                sendResponse({ success: true });
            } else if (request.action === 'fillDeathForm') {
                console.log('🔍 Content script received fillDeathForm request:', request);
                try {
                    this.fillDeathForm(request.data);
                    sendResponse({ success: true });
                } catch (error) {
                    console.error('🔍 Error in fillDeathForm:', error);
                    sendResponse({ success: false, error: error.message });
                }
            } else if (request.action === 'fillDeathOfficeAddress') {
                console.log('🔍 Content script received fillDeathOfficeAddress request:', request);
                try {
                    this.fillDeathOfficeAddress(request.data);
                    sendResponse({ success: true });
                } catch (error) {
                    console.error('🔍 Error in fillDeathOfficeAddress:', error);
                    sendResponse({ success: false, error: error.message });
                }
            } else if (request.action === 'fillCorrectionForm') {
                console.log('🔍 Content script received fillCorrectionForm request:', request);
                try {
                    this.fillCorrectionForm(request.data);
                    sendResponse({ success: true });
                } catch (error) {
                    console.error('🔍 Error in fillCorrectionForm:', error);
                    sendResponse({ success: false, error: error.message });
                }
            } else if (request.action === 'runCorrectionSetup') {
                console.log('🔍 Content script received runCorrectionSetup request:', request);
                try {
                    this.runCorrectionSetup();
                    sendResponse({ success: true });
                } catch (error) {
                    console.error('🔍 Error in runCorrectionSetup:', error);
                    sendResponse({ success: false, error: error.message });
                }
            } else if (request.action === 'runCorrectionAddress') {
                console.log('🔍 Content script received runCorrectionAddress request:', request);
                try {
                    this.runCorrectionAddress(request.data);
                    sendResponse({ success: true });
                } catch (error) {
                    console.error('🔍 Error in runCorrectionAddress:', error);
                    sendResponse({ success: false, error: error.message });
                }
            } else if (request.action === 'fillLocationStep') {
                console.log('🔍 Content script received fillLocationStep request:', request);
                try {
                    this.fillLocationStep(request.data);
                    sendResponse({ success: true });
                } catch (error) {
                    console.error('🔍 Error in fillLocationStep:', error);
                    sendResponse({ success: false, error: error.message });
                }
            } else if (request.action === 'checkForm') {
                const formType = this.checkFormExists();
                sendResponse({ formType });
            }
            return true;
        });
    }

    checkFormExists() {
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

    addPageIndicator() {
        const formType = this.checkFormExists();
        if (!formType) return;

        let formTypeText = '';
        let formIcon = '';

        if (formType === 'birth') {
            formTypeText = 'জন্ম নিবন্ধন';
            formIcon = '👶';
        } else if (formType === 'death') {
            formTypeText = 'মৃত্যু নিবন্ধন';
            formIcon = '🕊️';
        } else if (formType === 'correction') {
            formTypeText = 'সংশোধন BR';
            formIcon = '📝';
        } else if (formType === 'bdris-page') {
            formTypeText = 'BDRIS পৃষ্ঠা';
            formIcon = '🇧🇩';
        }

        // Add a subtle indicator that the extension is active
        const indicator = document.createElement('div');
        indicator.id = 'bdris-extension-indicator';
        indicator.innerHTML = `
            <div style="
                position: fixed;
                top: 10px;
                right: 10px;
                background: linear-gradient(135deg, #28a745, #20c997);
                color: white;
                padding: 8px 12px;
                border-radius: 20px;
                font-size: 12px;
                font-weight: 500;
                box-shadow: 0 2px 10px rgba(40, 167, 69, 0.3);
                z-index: 10000;
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                display: flex;
                align-items: center;
                gap: 6px;
                animation: slideIn 0.3s ease-out;
            ">
                <span style="font-size: 14px;">${formIcon}</span>
                BDRIS ${formTypeText} সক্রিয়
            </div>
            <style>
                @keyframes slideIn {
                    from { transform: translateX(100%); opacity: 0; }
                    to { transform: translateX(0); opacity: 1; }
                }
            </style>
        `;
        document.body.appendChild(indicator);

        // Auto-hide after 3 seconds
        setTimeout(() => {
            const elem = document.getElementById('bdris-extension-indicator');
            if (elem) {
                elem.style.animation = 'slideOut 0.3s ease-in forwards';
                elem.style.setProperty('--slide-out', 'translateX(100%)');
                setTimeout(() => elem.remove(), 300);
            }
        }, 3000);
    }

    fillForm(data) {
        const { selectedGender, birthOrder, selectedVillage } = data;

        console.log("✅ BDRIS Auto-fill শুরু হয়েছে...");
        console.log("নির্বাচিত ডেটা:", { selectedGender, birthOrder, selectedVillage });

        this.showProgressNotification('ফর্ম পূরণ শুরু করা হচ্ছে...');

        // Enhanced field filling function
        const fillField = (id, value, delay = 0) => {
            return new Promise((resolve) => {
                setTimeout(() => {
                    const el = document.getElementById(id);
                    if (el) {
                        el.value = value;
                        el.dispatchEvent(new Event('change', { bubbles: true }));
                        el.dispatchEvent(new Event('input', { bubbles: true }));
                        console.log(`✅ ${id} = "${value}"`);
                        resolve(true);
                    } else {
                        console.warn(`⚠️ Element not found: ${id}`);
                        resolve(false);
                    }
                }, delay);
            });
        };

        // Enhanced cascading dropdown handler
        const waitUntilReady = (id, timeout = 15000) => {
            return new Promise((resolve, reject) => {
                const startTime = Date.now();
                const interval = setInterval(() => {
                    const el = document.getElementById(id);
                    if (el && el.options && el.options.length > 1) {
                        clearInterval(interval);
                        resolve(el);
                    } else if (Date.now() - startTime > timeout) {
                        clearInterval(interval);
                        reject(new Error(`Timeout waiting for ${id}`));
                    }
                }, 500);
            });
        };

        // Start filling form
        this.executeFormFilling(fillField, waitUntilReady, selectedGender, birthOrder, selectedVillage);
    }

    async executeFormFilling(fillField, waitUntilReady, selectedGender, birthOrder, selectedVillage) {
        try {
            // Fill basic fields
            await fillField('gender', selectedGender.value);
            await fillField('thChild', birthOrder.toString());

            // Fill name prefixes
            await fillField('personFirstNameBn', selectedGender.firstNameBn);
            await fillField('personFirstNameEn', selectedGender.firstNameEn);

            // Fill nationality fields
            await fillField('fatherNationality', "1");
            await fillField('motherNationality', "1");
            await fillField('birthPlaceCountry', "1");

            this.updateProgressNotification('স্থান তথ্য পূরণ করা হচ্ছে...');

            // Fill location cascade
            await this.fillLocationCascade(fillField, waitUntilReady, selectedVillage);

            this.updateProgressNotification('ফর্ম পূরণ সম্পন্ন!');

            setTimeout(() => {
                this.hideProgressNotification();
                this.showSuccessNotification('ফর্ম সফলভাবে পূরণ হয়েছে! ✅');
            }, 1000);

        } catch (error) {
            console.error('Form filling error:', error);
            this.hideProgressNotification();
            this.showErrorNotification('ফর্ম পূরণে ত্রুটি হয়েছে। আবার চেষ্টা করুন।');
        }
    }

    async fillDeathForm(data) {
        console.log("✅ BDRIS Death Form Auto-fill শুরু হয়েছে...");
        console.log("নির্বাচিত ডেটা:", data);

        this.showProgressNotification('মৃত্যু ফর্ম পূরণ শুরু করা হচ্ছে...');

        // Add update method for progress
        this.updateProgressNotification = (message) => {
            const progressEl = document.getElementById('bdris-progress-notification');
            if (progressEl) {
                const messageEl = progressEl.querySelector('.progress-message');
                if (messageEl) {
                    messageEl.textContent = message;
                }
            }
        };

        try {
            // Check if death form elements exist
            const deathPlaceDiv = document.getElementById('deathPlaceDiv');
            if (!deathPlaceDiv) {
                throw new Error('Death form elements not found on this page');
            }

            // Execute death form autofill directly
            await this.executeDeathFormAutofillDirect(data);

            this.hideProgressNotification();
            this.showSuccessNotification('মৃত্যু ফর্ম সফলভাবে পূরণ হয়েছে! ✅');

        } catch (error) {
            console.error('Death form filling error:', error);
            this.hideProgressNotification();
            this.showErrorNotification(`মৃত্যু ফর্ম পূরণে ত্রুটি: ${error.message}`);
        }
    }

    executeDeathFormAutofill(data) {
        // Create a script element to inject the death form autofill script
        const script = document.createElement('script');
        script.src = chrome.runtime.getURL('death-form-autofill.js');
        script.onload = () => {
            // Prepare custom values including ward value from selected village
            const customValues = data.customValues || {};
            if (data.selectedVillage && data.selectedVillage.wardValue) {
                customValues.wardValue = data.selectedVillage.wardValue;
            }

            // Send message to the injected script with custom values
            window.postMessage({
                source: 'bdris-autofiller-content-script',
                action: 'runDeathFormAutofill',
                customValues: customValues
            }, '*');
        };
        document.head.appendChild(script);
    }

    async executeDeathFormAutofillDirect(data) {
        console.log("🚀 Starting direct death form autofill...");

        // Enhanced field filling function
        const fillField = (id, value, delay = 0) => {
            return new Promise((resolve) => {
                setTimeout(() => {
                    const el = document.getElementById(id);
                    if (el) {
                        el.value = value;
                        el.dispatchEvent(new Event('change', { bubbles: true }));
                        el.dispatchEvent(new Event('input', { bubbles: true }));
                        console.log(`✅ Death form ${id} = "${value}"`);
                        resolve(true);
                    } else {
                        console.warn(`⚠️ Death form element not found: ${id}`);
                        resolve(false);
                    }
                }, delay);
            });
        };

        // Enhanced cascading dropdown handler for death form
        const waitUntilReady = (id, timeout = 20000) => {
            return new Promise((resolve, reject) => {
                const startTime = Date.now();
                let attempts = 0;
                const maxAttempts = timeout / 500;

                const interval = setInterval(() => {
                    attempts++;
                    const el = document.getElementById(id);

                    console.log(`Attempt ${attempts}/${maxAttempts} for ${id}: element exists=${!!el}, options=${el?.options?.length || 0}`);

                    if (el && el.options && el.options.length > 1) {
                        clearInterval(interval);
                        console.log(`✅ Element ${id} ready with ${el.options.length} options`);
                        resolve(el);
                    } else if (attempts >= maxAttempts) {
                        clearInterval(interval);
                        const errorMsg = `Timeout waiting for death form element: ${id}. Element exists: ${!!el}, Options: ${el?.options?.length || 0}`;
                        console.error(errorMsg);
                        reject(new Error(errorMsg));
                    }
                }, 500);
            });
        };

        // Get custom values or defaults
        const customValues = data.customValues || {};
        const selectedVillage = data.selectedVillage;

        // Default values
        const defaults = {
            division: '6', // Rajshahi Division
            district: '52', // Bogura District
            upazila: '121', // Sonatala Upazila
            union: '1356', // Balua Union
            wardValue: selectedVillage?.wardValue || '30471',
            postOfficeBn: customValues.postOfficeBn || selectedVillage?.postOffice || 'বালুয়াহাট-৫৮২৬',
            postOfficeEn: customValues.postOfficeEn || selectedVillage?.postOfficeEn || 'Baluahat-5826',
            villageBn: customValues.villageBn || 'ডাকঘরঃ',
            villageEn: customValues.villageEn || 'Post Office:',
            houseBn: customValues.houseBn || `গ্রাম/রাস্তাঃ ${selectedVillage?.name || 'বাগবাড়ী'},`,
            houseEn: customValues.houseEn || `Village/Road: ${selectedVillage?.en || 'Bagbari'},`
        };

        try {
            this.updateProgressNotification('বিভাগ নির্বাচন করা হচ্ছে...');

            // Step 1: Division (বিভাগ)
            const divEl = await waitUntilReady('deathPlaceDiv');
            divEl.value = defaults.division;
            divEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ Death Division selected: রাজশাহী');

            this.updateProgressNotification('জেলা নির্বাচন করা হচ্ছে...');

            // Step 2: District (জেলা)
            const distEl = await waitUntilReady('deathPlaceDist');
            distEl.value = defaults.district;
            distEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ Death District selected: বগুড়া');

            this.updateProgressNotification('উপজেলা নির্বাচন করা হচ্ছে...');

            // Step 3: Upazila (উপজেলা)
            const upaEl = await waitUntilReady('deathPlaceCityCorpCantOrUpazila');
            upaEl.value = defaults.upazila;
            upaEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ Death Upazila selected: সোনাতলা');

            this.updateProgressNotification('ইউনিয়ন নির্বাচন করা হচ্ছে...');

            // Step 4: Union (ইউনিয়ন)
            const unionEl = await waitUntilReady('deathPlacePaurasavaOrUnion');
            unionEl.value = defaults.union;
            unionEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ Death Union selected');

            this.updateProgressNotification('ওয়ার্ড নির্বাচন করা হচ্ছে...');

            // Step 5: Ward (ওয়ার্ড)
            const wardEl = await waitUntilReady('deathPlaceWardInPaurasavaOrUnion');
            wardEl.value = defaults.wardValue;
            wardEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log(`✅ Death Ward selected: ${defaults.wardValue}`);

            this.updateProgressNotification('ঠিকানার তথ্য পূরণ করা হচ্ছে...');

            // Fill remaining address fields
            await fillField('deathPlacePostOfc', defaults.postOfficeBn, 500);
            await fillField('deathPlacePostOfcEn', defaults.postOfficeEn, 600);
            await fillField('deathPlaceVilAreaTownBn', defaults.villageBn, 700);
            await fillField('deathPlaceVilAreaTownEn', defaults.villageEn, 800);
            await fillField('deathPlaceHouseRoadBn', defaults.houseBn, 900);
            await fillField('deathPlaceHouseRoadEn', defaults.houseEn, 1000);

            console.log("✅ Death form autofill completed successfully!");

        } catch (error) {
            console.error('Death form cascade error:', error);
            throw error;
        }
    }

    async fillDeathOfficeAddress(data) {
        console.log("✅ BDRIS Death Office Address Auto-fill শুরু হয়েছে...");
        console.log("ডেটা:", data);

        this.showProgressNotification('অফিসের ঠিকানা পূরণ শুরু করা হচ্ছে...');

        // Add update method for progress
        this.updateProgressNotification = (message) => {
            const progressEl = document.getElementById('bdris-progress-notification');
            if (progressEl) {
                const messageEl = progressEl.querySelector('#progress-message');
                if (messageEl) {
                    messageEl.textContent = message;
                }
            }
        };

        try {
            // Check if office address elements exist
            const officeAddrCountry = document.getElementById('officeAddrCountry');
            if (!officeAddrCountry) {
                throw new Error('Office address elements not found on this page');
            }

            // Execute death office address autofill
            await this.executeDeathOfficeAddressAutofill(data);

            this.hideProgressNotification();
            this.showSuccessNotification('অফিসের ঠিকানা সফলভাবে পূরণ হয়েছে! ✅');

        } catch (error) {
            console.error('Death office address filling error:', error);
            this.hideProgressNotification();
            this.showErrorNotification(`অফিসের ঠিকানা পূরণে ত্রুটি: ${error.message}`);
        }
    }

    async executeDeathOfficeAddressAutofill(data) {
        console.log("🚀 Starting death office address autofill...");

        // Enhanced field filling function
        const fillElementValue = (elementId, value) => {
            const element = document.getElementById(elementId);
            if (element) {
                element.value = value;
                element.dispatchEvent(new Event('change', { bubbles: true }));
                return true;
            }
            console.warn(`⚠️ Element '${elementId}' not found!`);
            return false;
        };

        // Enhanced cascading dropdown handler for office address
        const waitForElementWithOptions = (elementId, timeout = 20000) => {
            return new Promise((resolve, reject) => {
                const startTime = Date.now();
                let attempts = 0;
                const maxAttempts = timeout / 500;

                const interval = setInterval(() => {
                    attempts++;
                    const el = document.getElementById(elementId);

                    console.log(`Attempt ${attempts}/${maxAttempts} for ${elementId}: element exists=${!!el}, options=${el?.options?.length || 0}`);

                    if (el && el.options && el.options.length > 1) {
                        clearInterval(interval);
                        console.log(`✅ Element ${elementId} ready with ${el.options.length} options`);
                        resolve(el);
                    } else if (attempts >= maxAttempts) {
                        clearInterval(interval);
                        const errorMsg = `Timeout waiting for office address element: ${elementId}. Element exists: ${!!el}, Options: ${el?.options?.length || 0}`;
                        console.error(errorMsg);
                        reject(new Error(errorMsg));
                    }
                }, 500);
            });
        };

        // Check required elements function
        const checkRequiredElementsForDeathOfficeForm = () => {
            const requiredElements = [
                'officeAddrCountry',
                'officeAddrDiv',
                'officeAddrDist',
                'officeAddrCityCorpCantOrUpazila',
                'officeAddrPaurasavaOrUnion'
            ];

            const missing = [];
            const found = [];

            requiredElements.forEach(elementId => {
                const element = document.getElementById(elementId);
                if (element) {
                    found.push(elementId);
                } else {
                    missing.push(elementId);
                }
            });

            return {
                allFound: missing.length === 0,
                missing: missing,
                found: found
            };
        };

        // Show notification function
        const showNotification = (message, type = 'info') => {
            console.log(`${type.toUpperCase()}: ${message}`);
        };

        // Default values (same as provided in user's code)
        const customValues = data.customValues || {};
        const divisionValue = customValues.division || '6'; // Rajshahi Division
        const districtValue = customValues.district || '52'; // Bogura District
        const upazilaValue = customValues.upazila || '121'; // Sonatala Upazila
        const unionValue = customValues.union || '1356'; // Balua Union

        try {
            console.log("Starting death office autofill with custom values:", customValues);

            // Check if required elements exist
            const requiredElements = checkRequiredElementsForDeathOfficeForm();
            if (!requiredElements.allFound) {
                const missingElements = requiredElements.missing.join(", ");
                const error = new Error(`Cannot find required elements for death office form: ${missingElements}. Make sure you're on the correct page.`);
                console.error(error);
                showNotification('Error: Missing death office form elements!', 'error');
                throw error;
            }

            // Step 1: Select Country: বাংলাদেশ
            console.log("Setting office address country to Bangladesh (1)");
            this.updateProgressNotification('দেশ নির্বাচন করা হচ্ছে...');
            const countryField = document.getElementById('officeAddrCountry');
            if (countryField) {
                countryField.value = "1";
                countryField.dispatchEvent(new Event('change', { bubbles: true }));
                console.log("🌍 Country selected: বাংলাদেশ");
            } else {
                throw new Error("Country field not found");
            }

            // Wait for the change event to be processed
            await new Promise(resolve => setTimeout(resolve, 500));

            // Step 2: Wait for Division dropdown and select Rajshahi
            console.log("Waiting for office address division element...");
            this.updateProgressNotification('বিভাগ নির্বাচন করা হচ্ছে...');
            const divisionElement = await waitForElementWithOptions('officeAddrDiv');
            if (!divisionElement) {
                throw new Error("Division dropdown not found or not populated with options");
            }
            console.log("Setting office address division to:", divisionValue);
            fillElementValue('officeAddrDiv', divisionValue);
            console.log("✅ Division selected: রাজশাহী");

            // Wait for the change event to be processed
            await new Promise(resolve => setTimeout(resolve, 500));

            // Step 3: Wait for District dropdown and select Bogura
            console.log("Waiting for office address district element...");
            this.updateProgressNotification('জেলা নির্বাচন করা হচ্ছে...');
            const districtElement = await waitForElementWithOptions('officeAddrDist');
            if (!districtElement) {
                throw new Error("District dropdown not found or not populated with options");
            }
            console.log("Setting office address district to:", districtValue);
            fillElementValue('officeAddrDist', districtValue);
            console.log("✅ District selected: বগুড়া");

            // Wait for the change event to be processed
            await new Promise(resolve => setTimeout(resolve, 500));

            // Step 4: Wait for Upazila dropdown and select Sonatala
            console.log("Waiting for office address upazila element...");
            this.updateProgressNotification('উপজেলা নির্বাচন করা হচ্ছে...');
            const upazilaElement = await waitForElementWithOptions('officeAddrCityCorpCantOrUpazila');
            if (!upazilaElement) {
                throw new Error("Upazila dropdown not found or not populated with options");
            }
            console.log("Setting office address upazila to:", upazilaValue);
            fillElementValue('officeAddrCityCorpCantOrUpazila', upazilaValue);
            console.log("✅ Upazila selected: সোনাতলা");

            // Wait for the change event to be processed
            await new Promise(resolve => setTimeout(resolve, 500));

            // Step 5: Wait for Union dropdown and select Balua
            console.log("Waiting for office address union element...");
            this.updateProgressNotification('ইউনিয়ন নির্বাচন করা হচ্ছে...');
            const unionElement = await waitForElementWithOptions('officeAddrPaurasavaOrUnion');
            if (!unionElement) {
                throw new Error("Union dropdown not found or not populated with options");
            }
            console.log("Setting office address union to:", unionValue);
            fillElementValue('officeAddrPaurasavaOrUnion', unionValue);
            console.log("✅ Union selected: বালুয়া");

            console.log("Death office autofill completed successfully!");
            showNotification('Death Office Autofill Completed!', 'success');
            return true;
        } catch (error) {
            console.error('Error in Death Office Autofill:', error);
            showNotification(`Error: ${error.message}`, 'error');
            throw error;
        }
    }

    fillCorrectionForm(data) {
        console.log('🔧 Starting correction form autofill...');
        this.showProgressNotification('সংশোধন BR ফর্ম পূরণ শুরু করা হচ্ছে...');

        this.executeCorrectionFormAutofill(data);
    }

    executeCorrectionFormAutofill(data) {
        // Create a script element to inject the correction form autofill script
        const script = document.createElement('script');
        script.src = chrome.runtime.getURL('correction-form-autofill.js');
        script.onload = () => {
            // Prepare custom values including ward value from selected village
            const customValues = {};
            if (data.selectedVillage) {
                customValues.wardValue = data.selectedVillage.wardValue;
                customValues.postOfficeBn = data.selectedVillage.postOffice;
                customValues.postOfficeEn = data.selectedVillage.postOfficeEn;
                customValues.villageBn = "ডাকঘরঃ";
                customValues.villageEn = "Post Office:";
                customValues.houseBn = `গ্রাম/মৌজাঃ ${data.selectedVillage.name},`;
                customValues.houseEn = `Village/Mouza: ${data.selectedVillage.en},`;
            }

            // Send message to the injected script with custom values
            window.postMessage({
                source: 'bdris-autofiller-content-script',
                action: 'runCorrectionFormAutofill',
                customValues: customValues
            }, '*');
        };
        document.head.appendChild(script);
    }

    runCorrectionSetup() {
        console.log('🔧 Starting correction setup...');
        this.showProgressNotification('সংশোধন সেটআপ শুরু করা হচ্ছে...');

        this.executeCorrectionSetupScript();
    }

    executeCorrectionSetupScript() {
        // Create a script element to inject the correction setup script
        const script = document.createElement('script');
        script.src = chrome.runtime.getURL('correction-setup-script.js');
        script.onload = () => {
            // Send message to the injected script
            window.postMessage({
                source: 'bdris-autofiller-content-script',
                action: 'runCorrectionSetup'
            }, '*');
        };
        document.head.appendChild(script);
    }

    runCorrectionAddress(data) {
        console.log('🔧 Starting correction address fill...');
        this.showProgressNotification('সংশোধন ঠিকানা পূরণ শুরু করা হচ্ছে...');

        this.executeCorrectionAddressScript(data);
    }

    executeCorrectionAddressScript(data) {
        // Create a script element to inject the correction address script
        const script = document.createElement('script');
        script.src = chrome.runtime.getURL('correction-address-script.js');
        script.onload = () => {
            // Prepare custom values including ward value from selected village
            const customValues = {};
            if (data.selectedVillage) {
                customValues.wardValue = data.selectedVillage.wardValue;
                customValues.postOfficeBn = data.selectedVillage.postOffice;
                customValues.postOfficeEn = data.selectedVillage.postOfficeEn;
                customValues.villageBn = "ডাকঘরঃ";
                customValues.villageEn = "Post Office:";
                customValues.houseBn = `গ্রাম/মৌজাঃ ${data.selectedVillage.name},`;
                customValues.houseEn = `Village/Mouza: ${data.selectedVillage.en},`;
            }

            // Send message to the injected script with custom values
            window.postMessage({
                source: 'bdris-autofiller-content-script',
                action: 'runCorrectionAddress',
                customValues: customValues
            }, '*');
        };
        document.head.appendChild(script);
    }

    async fillLocationCascade(fillField, waitUntilReady, selectedVillage) {
        try {
            // Division (বিভাগ)
            const divEl = await waitUntilReady('birthPlaceDiv');
            divEl.value = "6"; // রাজশাহী
            divEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ Division selected: রাজশাহী');

            // District (জেলা)
            const distEl = await waitUntilReady('birthPlaceDist');
            distEl.value = "52"; // বগুড়া
            distEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ District selected: বগুড়া');

            // Upazila (উপজেলা)
            const upaEl = await waitUntilReady('birthPlaceCityCorpCantOrUpazila');
            upaEl.value = "121"; // সোনাতলা
            upaEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ Upazila selected: সোনাতলা');

            // Union (ইউনিয়ন)
            const unionEl = await waitUntilReady('birthPlacePaurasavaOrUnion');
            unionEl.value = "1356";
            unionEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log('✅ Union selected');

            // Ward (ওয়ার্ড)
            const wardEl = await waitUntilReady('birthPlaceWardInPaurasavaOrUnion');
            wardEl.value = selectedVillage.wardValue;
            wardEl.dispatchEvent(new Event('change', { bubbles: true }));
            console.log(`✅ Ward selected: ${selectedVillage.wardValue}`);

            // Fill remaining address fields
            await fillField('birthPlacePostOfc', selectedVillage.postOffice, 500);
            await fillField('birthPlacePostOfcEn', selectedVillage.postOfficeEn, 600);
            await fillField('birthPlaceVilAreaTownBn', "ডাকঘরঃ", 700);
            await fillField('birthPlaceVilAreaTownEn', "Post Office:", 800);
            await fillField('birthPlaceHouseRoadBn', `গ্রাম/রাস্তাঃ ${selectedVillage.name},`, 900);
            await fillField('birthPlaceHouseRoadEn', `Village/Road: ${selectedVillage.en},`, 1000);

            // Check declaration
            setTimeout(() => {
                const declarationEl = document.getElementById('declaration');
                if (declarationEl) {
                    declarationEl.checked = true;
                    declarationEl.dispatchEvent(new Event('change', { bubbles: true }));
                    console.log('✅ Declaration checked');
                }
            }, 1100);

        } catch (error) {
            console.error('Location cascade error:', error);
            throw error;
        }
    }

    showProgressNotification(message) {
        this.removeExistingNotifications();

        const notification = document.createElement('div');
        notification.id = 'bdris-progress-notification';
        notification.innerHTML = `
            <div style="
                position: fixed;
                top: 50%;
                left: 50%;
                transform: translate(-50%, -50%);
                background: rgba(0, 0, 0, 0.9);
                color: white;
                padding: 20px 30px;
                border-radius: 10px;
                font-size: 16px;
                font-weight: 500;
                box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
                z-index: 10001;
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                display: flex;
                align-items: center;
                gap: 12px;
                min-width: 300px;
                text-align: center;
                animation: fadeIn 0.3s ease-out;
            ">
                <div style="
                    width: 20px;
                    height: 20px;
                    border: 2px solid #ffffff40;
                    border-top: 2px solid #ffffff;
                    border-radius: 50%;
                    animation: spin 1s linear infinite;
                "></div>
                <span id="progress-message">${message}</span>
            </div>
            <style>
                @keyframes fadeIn {
                    from { opacity: 0; transform: translate(-50%, -50%) scale(0.9); }
                    to { opacity: 1; transform: translate(-50%, -50%) scale(1); }
                }
                @keyframes spin {
                    0% { transform: rotate(0deg); }
                    100% { transform: rotate(360deg); }
                }
            </style>
        `;
        document.body.appendChild(notification);
    }

    updateProgressNotification(message) {
        const messageEl = document.getElementById('progress-message');
        if (messageEl) {
            messageEl.textContent = message;
        }
    }

    hideProgressNotification() {
        const notification = document.getElementById('bdris-progress-notification');
        if (notification) {
            notification.style.animation = 'fadeOut 0.3s ease-in forwards';
            setTimeout(() => notification.remove(), 300);
        }
    }

    showSuccessNotification(message) {
        this.removeExistingNotifications();

        const notification = document.createElement('div');
        notification.id = 'bdris-success-notification';
        notification.innerHTML = `
            <div style="
                position: fixed;
                top: 20px;
                right: 20px;
                background: linear-gradient(135deg, #28a745, #20c997);
                color: white;
                padding: 15px 20px;
                border-radius: 8px;
                font-size: 14px;
                font-weight: 500;
                box-shadow: 0 4px 15px rgba(40, 167, 69, 0.3);
                z-index: 10001;
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                animation: slideInRight 0.3s ease-out;
                max-width: 300px;
            ">
                ${message}
            </div>
            <style>
                @keyframes slideInRight {
                    from { transform: translateX(100%); opacity: 0; }
                    to { transform: translateX(0); opacity: 1; }
                }
            </style>
        `;
        document.body.appendChild(notification);

        setTimeout(() => {
            if (notification.parentNode) {
                notification.style.animation = 'slideOutRight 0.3s ease-in forwards';
                setTimeout(() => notification.remove(), 300);
            }
        }, 4000);
    }

    showErrorNotification(message) {
        this.removeExistingNotifications();

        const notification = document.createElement('div');
        notification.id = 'bdris-error-notification';
        notification.innerHTML = `
            <div style="
                position: fixed;
                top: 20px;
                right: 20px;
                background: linear-gradient(135deg, #dc3545, #c82333);
                color: white;
                padding: 15px 20px;
                border-radius: 8px;
                font-size: 14px;
                font-weight: 500;
                box-shadow: 0 4px 15px rgba(220, 53, 69, 0.3);
                z-index: 10001;
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                animation: slideInRight 0.3s ease-out;
                max-width: 300px;
            ">
                ⚠️ ${message}
            </div>
        `;
        document.body.appendChild(notification);

        setTimeout(() => {
            if (notification.parentNode) {
                notification.style.animation = 'slideOutRight 0.3s ease-in forwards';
                setTimeout(() => notification.remove(), 300);
            }
        }, 5000);
    }

    removeExistingNotifications() {
        const existingNotifications = [
            'bdris-progress-notification',
            'bdris-success-notification',
            'bdris-error-notification'
        ];

        existingNotifications.forEach(id => {
            const el = document.getElementById(id);
            if (el) el.remove();
        });
    }

    async fillLocationStep(data) {
        const { formType, step } = data;
        console.log(`🔍 Filling location step: ${step} for ${formType} form`);

        // Show progress notification
        this.showProgressNotification(`${this.getStepDisplayName(step)} পূরণ করা হচ্ছে...`);

        try {
            // Get the appropriate field ID based on form type and step
            const fieldId = this.getLocationFieldId(formType, step);
            if (!fieldId) {
                throw new Error(`Unknown step: ${step} for form type: ${formType}`);
            }

            // Get the value for this step
            const value = this.getLocationStepValue(step);
            if (!value) {
                throw new Error(`No value defined for step: ${step}`);
            }

            // Enhanced cascading dropdown handler
            const waitUntilReady = (id, timeout = 15000) => {
                return new Promise((resolve, reject) => {
                    const startTime = Date.now();
                    const interval = setInterval(() => {
                        const el = document.getElementById(id);
                        if (el && el.options && el.options.length > 1) {
                            clearInterval(interval);
                            resolve(el);
                        } else if (Date.now() - startTime > timeout) {
                            clearInterval(interval);
                            reject(new Error(`Timeout waiting for ${id}`));
                        }
                    }, 500);
                });
            };

            // Wait for the field to be ready and fill it
            const element = await waitUntilReady(fieldId);
            element.value = value;
            element.dispatchEvent(new Event('change', { bubbles: true }));
            element.dispatchEvent(new Event('input', { bubbles: true }));

            console.log(`✅ Successfully filled ${step}: ${fieldId} = ${value}`);

            // Hide progress and show success
            this.hideProgressNotification();
            this.showSuccessNotification(`${this.getStepDisplayName(step)} সফলভাবে পূরণ হয়েছে! ✅`);

            // Auto-hide success notification after 2 seconds
            setTimeout(() => {
                this.hideAllNotifications();
            }, 2000);

        } catch (error) {
            console.error(`Error filling location step ${step}:`, error);
            this.hideProgressNotification();
            this.showErrorNotification(`${this.getStepDisplayName(step)} পূরণে ত্রুটি: ${error.message}`);
            throw error;
        }
    }

    getLocationFieldId(formType, step) {
        const fieldMappings = {
            birth: {
                country: 'birthPlaceCountry',
                division: 'birthPlaceDiv',
                district: 'birthPlaceDist',
                upazila: 'birthPlaceCityCorpCantOrUpazila',
                union: 'birthPlacePaurasavaOrUnion',
                ward: 'birthPlaceWardInPaurasavaOrUnion'
            },
            death: {
                country: 'deathPlaceCountry',
                division: 'deathPlaceDiv',
                district: 'deathPlaceDist',
                upazila: 'deathPlaceCityCorpCantOrUpazila',
                union: 'deathPlacePaurasavaOrUnion',
                ward: 'deathPlaceWardInPaurasavaOrUnion'
            },
            correction: {
                country: 'birthPlaceCountry',
                division: 'birthPlaceDiv',
                district: 'birthPlaceDist',
                upazila: 'birthPlaceCityCorpCantOrUpazila',
                union: 'birthPlacePaurasavaOrUnion',
                ward: 'birthPlaceWardInPaurasavaOrUnion',
                others: 'birthPlacePostOfc' // For correction, 'others' fills post office field
            }
        };

        return fieldMappings[formType]?.[step];
    }

    getLocationStepValue(step) {
        const values = {
            country: '1', // Bangladesh
            division: '6', // Rajshahi Division
            district: '52', // Bogura District
            upazila: '121', // Sonatala Upazila
            union: '1356', // Balua Union
            ward: '30471', // Default ward value
            others: 'বালুয়াহাট-৫৮২৬' // Post office for correction
        };

        return values[step];
    }

    getStepDisplayName(step) {
        const displayNames = {
            country: 'বাংলাদেশ',
            division: 'রাজশাহী বিভাগ',
            district: 'বগুড়া জেলা',
            upazila: 'সোনাতলা উপজেলা',
            union: 'বালুয়া ইউনিয়ন',
            ward: 'ওয়ার্ড',
            others: 'অন্যান্য তথ্য'
        };

        return displayNames[step] || step;
    }
}

// Initialize content script
if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', () => {
        new BDRISContentScript();
    });
} else {
    new BDRISContentScript();
}
