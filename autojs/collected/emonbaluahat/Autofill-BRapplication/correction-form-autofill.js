/**
 * BDRIS Autofiller - Correction BR Form
 * This script automates filling up correction BR form based on the provided script.
 */

// Default values (used if custom values aren't provided)
const DEFAULT_VALUES = {
  nationality: '1', // Bangladesh
  division: '6', // Rajshahi Division
  district: '52', // Bogura District
  upazila: '121', // Sonatala Upazila
  union: '1356', // Balua Union
  wardValue: '30471', // Default ward value
  postOfficeBn: 'বালুয়াহাট-৫৮২৬',
  postOfficeEn: 'Baluahat-5826',
  villageBn: 'ডাকঘরঃ',
  villageEn: 'Post Office:',
  houseBn: 'গ্রাম/মৌজাঃ ,',
  houseEn: 'Village/Mouza: ,'
};

// Global variable to store custom values
let customValues = {};

// Listen for messages from content script
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  if (message.action === 'runCorrectionFormAutofill') {
    // Store custom values
    customValues = message.customValues || {};

    // Run the autofill
    runAutofill();
    sendResponse({ success: true });
  }
  return true;
});

// Also listen for window messages (from the content script)
window.addEventListener('message', function(event) {
  // Make sure the message is from our content script
  if (event.data && event.data.source === 'bdris-autofiller-content-script') {
    if (event.data.action === 'runCorrectionFormAutofill') {
      console.log('Correction form autofill script received window message:', event.data);

      // Store custom values
      customValues = event.data.customValues || {};

      // Run the autofill
      runAutofill();
    }
  }
});

// Main function to run the autofill process
function runAutofill() {
  try {
    console.log('🔧 Starting Correction BR autofill...');

    // Start the correction form filling process
    fillCorrectionForm();
  } catch (error) {
    console.error("❌ Error in correction form autofill:", error);
  }
}

// Function to verify if we're on a correction form page
function verifyCorrectionFormPage() {
    const requiredElements = [
        { id: 'add-more-correction-info-btn', name: 'Add More Correction Info Button' },
        { id: 'birthPlaceCorrectionCheckbox', name: 'Birth Place Correction Checkbox' },
        { id: 'permAddrCorrectionCheckbox', name: 'Permanent Address Correction Checkbox' },
        { id: 'prsntAddrCorrectionCheckbox', name: 'Present Address Correction Checkbox' }
    ];

    const missingElements = [];
    const foundElements = [];

    requiredElements.forEach(element => {
        const el = document.getElementById(element.id);
        if (el) {
            foundElements.push(element.name);
        } else {
            missingElements.push(element.name);
        }
    });

    // Check if we're on BDRIS website
    const isBdrisWebsite = window.location.href.includes('bdris.gov.bd') ||
                          document.title.toLowerCase().includes('bdris');

    if (!isBdrisWebsite) {
        return {
            isValid: false,
            message: 'আপনি BDRIS ওয়েবসাইটে নেই। অনুগ্রহ করে BDRIS সংশোধন পৃষ্ঠায় যান।',
            foundElements,
            missingElements
        };
    }

    if (missingElements.length > 2) {
        return {
            isValid: false,
            message: `সংশোধন ফর্মের প্রয়োজনীয় এলিমেন্ট পাওয়া যায়নি। অনুপস্থিত: ${missingElements.join(', ')}`,
            foundElements,
            missingElements
        };
    }

    return {
        isValid: true,
        message: 'সংশোধন ফর্ম সফলভাবে সনাক্ত হয়েছে।',
        foundElements,
        missingElements
    };
}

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

// Main correction form filling function
function fillCorrectionForm() {
    console.log('🔧 Starting correction form filling...');

    // First, verify we're on a correction form page
    const pageVerification = verifyCorrectionFormPage();
    if (!pageVerification.isValid) {
        console.error('❌ Correction form verification failed:', pageVerification.message);
        alert(`সংশোধন ফর্ম পাওয়া যায়নি: ${pageVerification.message}`);
        return;
    }

    console.log('✅ Correction form page verified successfully');

    // 1. Click the "Add More Correction Info" button 8 times
    const addButton = document.getElementById('add-more-correction-info-btn');
    if (addButton) {
        console.log('✅ Found add-more-correction-info-btn, clicking 8 times...');
        for (let i = 0; i < 7; i++) {
            simulateRealClick(addButton);
        }
    } else {
        console.warn('⚠️ Add button not found!');
        alert('সংশোধন ফর্মের "Add More Correction Info" বাটন পাওয়া যায়নি।');
        return;
    }

    // 2. Wait to ensure the new fields are rendered
    setTimeout(() => {
        fillDropdownValues();
        checkRequiredCheckboxes();
        setCauseDropdowns();
        fillBirthPlaceFields();
        checkCopyCheckboxes();
    }, 1500); // Adjust this if the DOM is slow to render
}

// Fill dropdown values in the given order
function fillDropdownValues() {
    console.log('🔧 Filling dropdown values...');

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
            console.log(`✅ Set dropdown ${index} to ${dropdownValues[index]}`);
        }
    });
}

// Check all required checkboxes using realistic click
function checkRequiredCheckboxes() {
    console.log('🔧 Checking required checkboxes...');

    const checkboxIds = [
        'birthPlaceCorrectionCheckbox',
        'permAddrCorrectionCheckbox',
        'prsntAddrCorrectionCheckbox',
        'self' // Self checkbox will now be clicked realistically too
    ];

    checkboxIds.forEach(id => {
        const checkbox = document.getElementById(id);
        if (checkbox && !checkbox.checked) {
            simulateRealClick(checkbox); // Realistic checkbox click
            console.log(`✅ Checked checkbox: ${id}`);
        } else if (!checkbox) {
            console.warn(`⚠️ Checkbox not found: ${id}`);
        }
    });
}

// Set all *_cause dropdowns to "ভুল লিপিবদ্ধ করা হয়েছিল" (value = 2)
function setCauseDropdowns() {
    setTimeout(() => {
        console.log('🔧 Setting cause dropdowns...');

        const causeDropdowns = document.querySelectorAll('select[id$="_cause"]');
        console.log(`✅ Found ${causeDropdowns.length} cause dropdowns`);

        causeDropdowns.forEach(dropdown => {
            dropdown.value = "2";
            dropdown.dispatchEvent(new Event('change', { bubbles: true }));
            console.log(`✅ Set cause dropdown ${dropdown.id} to value 2`);
        });
    }, 500); // Short delay to ensure cause fields exist
}

// Function to get value from custom values or use default
function getValueOrDefault(key) {
  return customValues[key] && customValues[key].trim() !== ''
    ? customValues[key]
    : DEFAULT_VALUES[key];
}

// Fill birth place fields with village data
function fillBirthPlaceFields() {
    console.log('🔧 Filling birth place fields...');

    setTimeout(() => {
        setCountryToBangladesh();
    }, 1000);
}

// Function to set the country and trigger change event for birth place
function setCountryToBangladesh() {
    const birthCountrySelect = document.getElementById('birthPlaceCountry');

    if (birthCountrySelect) {
        birthCountrySelect.value = "1"; // Bangladesh
        birthCountrySelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log("✅ Birthplace country set to বাংলাদেশ successfully!");
        setTimeout(setDivisionToRajshahi, 500);
    } else {
        console.log("❌ Birthplace country select element not found!");
    }
}

// Function to set division to Rajshahi
function setDivisionToRajshahi() {
    const birthDivSelect = document.getElementById('birthPlaceDiv');

    if (birthDivSelect) {
        birthDivSelect.value = getValueOrDefault('division');
        birthDivSelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log("✅ Birthplace division set to রাজশাহী বিভাগ successfully!");
        setTimeout(setDistrictToBogura, 500);
    } else {
        console.log("❌ Birthplace division select element not found!");
    }
}

// Function to set district to Bogura
function setDistrictToBogura() {
    const birthDistSelect = document.getElementById('birthPlaceDist');

    if (birthDistSelect) {
        birthDistSelect.value = getValueOrDefault('district');
        birthDistSelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log("✅ Birthplace district set to বগুড়া successfully!");
        setTimeout(setUpazilaToSonatola, 500);
    } else {
        console.log("❌ Birthplace district select element not found!");
    }
}

// Function to set upazila to Sonatola
function setUpazilaToSonatola() {
    const birthUpazilaSelect = document.getElementById('birthPlaceCityCorpCantOrUpazila');

    if (birthUpazilaSelect) {
        birthUpazilaSelect.value = getValueOrDefault('upazila');
        birthUpazilaSelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log("✅ Birthplace upazila set to সোনাতলা successfully!");
        setTimeout(setUnionToBalua, 500);
    } else {
        console.log("❌ Birthplace upazila select element not found!");
    }
}

// Function to set union to Balua
function setUnionToBalua() {
    const birthUnionSelect = document.getElementById('birthPlacePaurasavaOrUnion');

    if (birthUnionSelect) {
        birthUnionSelect.value = getValueOrDefault('union');
        birthUnionSelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log("✅ Birthplace union set to বালুয়া successfully!");
        setTimeout(setPostOffices, 500);
    } else {
        console.log("❌ Birthplace union select element not found!");
    }
}

// Function to set post office and other birth fields
function setPostOffices() {
    const birthPostOffice = document.getElementById('birthPlacePostOfc');
    const birthPostOfficeEn = document.getElementById('birthPlacePostOfcEn');
    const birthVilAreaTownBn = document.getElementById('birthPlaceVilAreaTownBn');
    const birthVilAreaTownEn = document.getElementById('birthPlaceVilAreaTownEn');
    const birthHouseRoadBn = document.getElementById('birthPlaceHouseRoadBn');
    const birthHouseRoadEn = document.getElementById('birthPlaceHouseRoadEn');

    if (birthPostOffice && birthPostOfficeEn && birthVilAreaTownBn && birthVilAreaTownEn && birthHouseRoadBn && birthHouseRoadEn) {
        birthPostOffice.value = getValueOrDefault('postOfficeBn');
        birthPostOfficeEn.value = getValueOrDefault('postOfficeEn');

        birthVilAreaTownBn.value = getValueOrDefault('villageBn');
        birthVilAreaTownBn.textContent = getValueOrDefault('villageBn');

        birthVilAreaTownEn.value = getValueOrDefault('villageEn');
        birthVilAreaTownEn.textContent = getValueOrDefault('villageEn');

        birthHouseRoadBn.value = getValueOrDefault('houseBn');
        birthHouseRoadBn.textContent = getValueOrDefault('houseBn');

        birthHouseRoadEn.value = getValueOrDefault('houseEn');
        birthHouseRoadEn.textContent = getValueOrDefault('houseEn');

        // Dispatch input events
        [birthPostOffice, birthPostOfficeEn, birthVilAreaTownBn, birthVilAreaTownEn, birthHouseRoadBn, birthHouseRoadEn].forEach(field => {
            ['input', 'change', 'blur', 'keyup'].forEach(eventType => {
                field.dispatchEvent(new Event(eventType, { bubbles: true }));
            });
        });

        console.log("✅ All birthplace fields set successfully!");
    } else {
        console.log("❌ One or more birthplace fields not found!");
    }
}

// Check copy checkboxes
function checkCopyCheckboxes() {
    setTimeout(() => {
        console.log('🔧 Checking copy checkboxes...');

        // Check and trigger change for the first checkbox
        const checkbox1 = document.getElementById('copyBirthPlaceToPermAddr');
        if (checkbox1) {
            checkbox1.checked = true;
            checkbox1.dispatchEvent(new Event('change'));
            console.log("✅ Checked copyBirthPlaceToPermAddr");
        }

        // Check and trigger change for the second checkbox
        const checkbox2 = document.getElementById('copyPermAddrToPrsntAddr');
        if (checkbox2) {
            checkbox2.checked = true;
            checkbox2.dispatchEvent(new Event('change'));
            console.log("✅ Checked copyPermAddrToPrsntAddr");
        }
    }, 2000);
}
