/**
 * BDRIS Autofiller - New Form
 * This script automates filling up address fields in the new registration form.
 */

// Default values (used if custom values aren't provided)
const DEFAULT_VALUES = {
  firstNameBn: 'মোঃ',
  firstNameEn: 'MD',
  nationality: '1', // Bangladesh
  division: '6', // Rajshahi Division
  district: '52', // Bogura District
  upazila: '121', // Sonatala Upazila
  union: '1356', // Balua Union
  postOfficeBn: 'বালুয়াহাট-৫৮২৬',
  postOfficeEn: 'Baluahat-5826',
  villageBn: 'ডাকঘরঃ',
  villageEn: 'Post Office:',
  houseBn: 'গ্রাম/মৌজাঃ',
  houseEn: 'Village/Mouza:'
};

// Global variable to store custom values
let customValues = {};

// Listen for messages from content script
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  if (message.action === 'runNewFormAutofill') {
    // Store custom values
    customValues = message.customValues || {};
    
    // Run the autofill with the provided options
    runAutofill(message.options);
    sendResponse({ success: true });
  }
  return true;
});

// Main function to run the autofill process
function runAutofill(options) {
  try {
    if (options.fillName) {
      // Fill person's first name in Bengali and English
      fillField('personFirstNameBn', getValueOrDefault('firstNameBn'));
      fillField('personFirstNameEn', getValueOrDefault('firstNameEn'));
      console.log("✅ First name in Bengali and English filled!");
    }

    if (options.fillNationality) {
      // Set father's and mother's nationality to বাংলাদেশী
      fillField('fatherNationality', DEFAULT_VALUES.nationality);
      fillField('motherNationality', DEFAULT_VALUES.nationality);
      console.log("✅ Father's and mother's nationality set!");
    }

    if (options.fillAddress) {
      // Select Bangladesh
      fillField('birthPlaceCountry', DEFAULT_VALUES.nationality);
      console.log("✅ Country selected!");

      // Start the cascading address field selection process
      selectDivision();
    }
  } catch (error) {
    console.error("❌ Error in new form autofill:", error);
  }
}

// Function to get value from custom values or use default
function getValueOrDefault(key) {
  return customValues[key] && customValues[key].trim() !== '' 
    ? customValues[key] 
    : DEFAULT_VALUES[key];
}

// Fill a form field and dispatch events
function fillField(elementId, value) {
  const element = document.getElementById(elementId);
  if (element) {
    element.value = value;
    element.dispatchEvent(new Event('change', { bubbles: true }));
    return true;
  }
  console.warn(`⚠️ Element '${elementId}' not found!`);
  return false;
}

// Step 1: Select Rajshahi Division
function selectDivision() {
  const waitForDivision = setInterval(() => {
    const divisionSelect = document.getElementById('birthPlaceDiv');
    if (divisionSelect && divisionSelect.options.length > 1) {
      divisionSelect.value = getValueOrDefault('division'); // Select Division
      divisionSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForDivision);
      console.log("✅ Division selected!");
      
      // Move to the next step
      selectDistrict();
    }
  }, 500);
}

// Step 2: Select District
function selectDistrict() {
  const waitForDistrict = setInterval(() => {
    const districtSelect = document.getElementById('birthPlaceDist');
    if (districtSelect && districtSelect.options.length > 1) {
      districtSelect.value = getValueOrDefault('district'); // Select District
      districtSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForDistrict);
      console.log("✅ District selected!");
      
      // Move to the next step
      selectUpazila();
    }
  }, 500);
}

// Step 3: Select Upazila
function selectUpazila() {
  const waitForUpazila = setInterval(() => {
    const upazilaSelect = document.getElementById('birthPlaceCityCorpCantOrUpazila');
    if (upazilaSelect && upazilaSelect.options.length > 1) {
      upazilaSelect.value = getValueOrDefault('upazila'); // Select Upazila
      upazilaSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForUpazila);
      console.log("✅ Upazila selected!");
      
      // Move to the next step
      selectUnion();
    }
  }, 500);
}

// Step 4: Select Union
function selectUnion() {
  const waitForUnion = setInterval(() => {
    const unionSelect = document.getElementById('birthPlacePaurasavaOrUnion');
    if (unionSelect && unionSelect.options.length > 1) {
      unionSelect.value = getValueOrDefault('union'); // Select Union
      unionSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForUnion);
      console.log("✅ Union selected!");
      
      // Fill the remaining address fields
      fillRemainingAddressFields();
    }
  }, 500);
}

// Step 5: Fill in remaining address fields
function fillRemainingAddressFields() {
  // Fill in post office fields (Bengali and English)
  fillField('birthPlacePostOfc', getValueOrDefault('postOfficeBn'));
  fillField('birthPlacePostOfcEn', getValueOrDefault('postOfficeEn'));
  
  // Fill in village/area/town fields
  fillField('birthPlaceVilAreaTownBn', getValueOrDefault('villageBn'));
  fillField('birthPlaceVilAreaTownEn', getValueOrDefault('villageEn'));
  
  // Fill in house/road fields
  fillField('birthPlaceHouseRoadBn', getValueOrDefault('houseBn'));
  fillField('birthPlaceHouseRoadEn', getValueOrDefault('houseEn'));
  
  console.log("✅ Remaining address fields filled!");
  console.log("✅ Address filled successfully!");
}

// Run the autofill when the script is loaded directly in a page
// This will be triggered if the script is injected via executeScript
console.log("🚀 BDRIS Autofiller - New Form script loaded!"); 