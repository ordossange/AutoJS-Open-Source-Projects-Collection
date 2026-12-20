/**
 * BDRIS Autofiller - Correction Address Script
 * This script handles the address filling part of correction form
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
  if (message.action === 'runCorrectionAddress') {
    // Store custom values
    customValues = message.customValues || {};
    runCorrectionAddress();
    sendResponse({ success: true });
  }
  return true;
});

// Also listen for window messages (from the content script)
window.addEventListener('message', function(event) {
  if (event.data && event.data.source === 'bdris-autofiller-content-script') {
    if (event.data.action === 'runCorrectionAddress') {
      console.log('Correction address script received window message:', event.data);
      // Store custom values
      customValues = event.data.customValues || {};
      runCorrectionAddress();
    }
  }
});

// Main correction address function
function runCorrectionAddress() {
    try {
        console.log('🔧 Starting Correction Address Fill...');
        
        // Start the address filling process
        setCountryToBangladesh();
        
    } catch (error) {
        console.error("❌ Error in correction address fill:", error);
        alert(`ঠিকানা পূরণে ত্রুটি: ${error.message}`);
    }
}

// Function to get value from custom values or use default
function getValueOrDefault(key) {
  return customValues[key] && customValues[key].trim() !== ''
    ? customValues[key]
    : DEFAULT_VALUES[key];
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
        alert("❌ জন্মস্থানের দেশ ফিল্ড পাওয়া যায়নি!");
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
        alert("❌ জন্মস্থানের বিভাগ ফিল্ড পাওয়া যায়নি!");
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
        alert("❌ জন্মস্থানের জেলা ফিল্ড পাওয়া যায়নি!");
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
        alert("❌ জন্মস্থানের উপজেলা ফিল্ড পাওয়া যায়নি!");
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
        alert("❌ জন্মস্থানের ইউনিয়ন ফিল্ড পাওয়া যায়নি!");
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
        
        // Set copy checkboxes after a delay
        setTimeout(setCopyCheckboxes, 1000);
        
    } else {
        console.log("❌ One or more birthplace fields not found!");
        alert("❌ জন্মস্থানের কিছু ফিল্ড পাওয়া যায়নি!");
    }
}

// Check copy checkboxes
function setCopyCheckboxes() {
    console.log('🔧 Setting copy checkboxes...');
    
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
    
    // Show completion message
    setTimeout(() => {
        console.log('✅ Correction address fill completed successfully!');
        alert('✅ ঠিকানা পূরণ সম্পূর্ণ হয়েছে!\n\nসংশোধন ফর্ম সফলভাবে পূরণ করা হয়েছে।');
    }, 500);
}
