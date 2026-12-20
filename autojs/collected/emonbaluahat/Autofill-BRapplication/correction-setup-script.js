/**
 * BDRIS Autofiller - Correction Setup Script
 * This script handles the setup part of correction form filling
 */

// Listen for messages from content script
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  if (message.action === 'runCorrectionSetup') {
    runCorrectionSetup();
    sendResponse({ success: true });
  }
  return true;
});

// Also listen for window messages (from the content script)
window.addEventListener('message', function(event) {
  if (event.data && event.data.source === 'bdris-autofiller-content-script') {
    if (event.data.action === 'runCorrectionSetup') {
      console.log('Correction setup script received window message:', event.data);
      runCorrectionSetup();
    }
  }
});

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

// Main correction setup function
function runCorrectionSetup() {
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
            console.warn('⚠️ Add button not found!');
            alert('সংশোধন ফর্মের "Add More Correction Info" বাটন পাওয়া যায়নি।');
            return;
        }

        // 2. Wait to ensure the new fields are rendered
        setTimeout(() => {
            fillDropdownValues();
            checkRequiredCheckboxes();
            setCauseDropdowns();
        }, 1500); // Adjust this if the DOM is slow to render

    } catch (error) {
        console.error("❌ Error in correction setup:", error);
        alert(`সেটআপে ত্রুটি: ${error.message}`);
    }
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
        
        // Show completion message
        setTimeout(() => {
            console.log('✅ Correction setup completed successfully!');
            alert('✅ সেটআপ সম্পূর্ণ হয়েছে!\n\nএখন "ঠিকানা পূরণ করুন" বাটনে ক্লিক করুন।');
        }, 500);
        
    }, 500); // Short delay to ensure cause fields exist
}
