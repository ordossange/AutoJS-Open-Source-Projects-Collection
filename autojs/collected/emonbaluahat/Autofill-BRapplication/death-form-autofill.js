/**
 * BDRIS Autofiller - Death Form
 * This script automates filling up address fields in the death registration form.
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
  houseBn: 'গ্রাম/মৌজাঃ',
  houseEn: 'Village/Mouza:'
};

// Global variable to store custom values
let customValues = {};

// Listen for messages from content script
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  if (message.action === 'runDeathFormAutofill') {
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
    if (event.data.action === 'runDeathFormAutofill') {
      console.log('Death form autofill script received window message:', event.data);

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
    // Start the cascading address field selection process
    selectDivision();
  } catch (error) {
    console.error("❌ Error in death form autofill:", error);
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

// Step 1: Select Division
function selectDivision() {
  const waitForDivision = setInterval(() => {
    const divisionSelect = document.getElementById('deathPlaceDiv');
    if (divisionSelect && divisionSelect.options.length > 1) {
      divisionSelect.value = getValueOrDefault('division');
      divisionSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForDivision);
      console.log("✅ Death Division selected!");

      // Move to the next step
      selectDistrict();
    }
  }, 500);
}

// Step 2: Select District
function selectDistrict() {
  const waitForDistrict = setInterval(() => {
    const districtSelect = document.getElementById('deathPlaceDist');
    if (districtSelect && districtSelect.options.length > 1) {
      districtSelect.value = getValueOrDefault('district');
      districtSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForDistrict);
      console.log("✅ Death District selected!");

      // Move to the next step
      selectUpazila();
    }
  }, 500);
}

// Step 3: Select Upazila
function selectUpazila() {
  const waitForUpazila = setInterval(() => {
    const upazilaSelect = document.getElementById('deathPlaceCityCorpCantOrUpazila');
    if (upazilaSelect && upazilaSelect.options.length > 1) {
      upazilaSelect.value = getValueOrDefault('upazila');
      upazilaSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForUpazila);
      console.log("✅ Death Upazila selected!");

      // Move to the next step
      selectUnion();
    }
  }, 500);
}

// Step 4: Select Union
function selectUnion() {
  const waitForUnion = setInterval(() => {
    const unionSelect = document.getElementById('deathPlacePaurasavaOrUnion');
    if (unionSelect && unionSelect.options.length > 1) {
      unionSelect.value = getValueOrDefault('union');
      unionSelect.dispatchEvent(new Event('change', { bubbles: true }));
      clearInterval(waitForUnion);
      console.log("✅ Death Union selected!");

      // Move to ward selection
      selectWard();
    }
  }, 500);
}

// Step 5: Select Ward
function selectWard() {
  const waitForWard = setInterval(() => {
    const wardSelect = document.getElementById('deathPlaceWardInPaurasavaOrUnion');
    if (wardSelect && wardSelect.options.length > 1) {
      // Use ward value from selected village if available
      const wardValue = customValues.wardValue || getValueOrDefault('wardValue');
      if (wardValue) {
        wardSelect.value = wardValue;
        wardSelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log(`✅ Death Ward selected: ${wardValue}`);
      }
      clearInterval(waitForWard);

      // Fill the remaining address fields
      fillRemainingAddressFields();
    }
  }, 500);
}

// Step 5: Fill in remaining address fields
function fillRemainingAddressFields() {
  // Fill in post office fields (Bengali and English)
  fillField('deathPlacePostOfc', getValueOrDefault('postOfficeBn'));
  fillField('deathPlacePostOfcEn', getValueOrDefault('postOfficeEn'));

  // Fill in village/area/town fields
  fillField('deathPlaceVilAreaTownBn', getValueOrDefault('villageBn'));
  fillField('deathPlaceVilAreaTownEn', getValueOrDefault('villageEn'));

  // Fill in house/road fields
  fillField('deathPlaceHouseRoadBn', getValueOrDefault('houseBn'));
  fillField('deathPlaceHouseRoadEn', getValueOrDefault('houseEn'));

  console.log("✅ Remaining death address fields filled!");
  console.log("✅ Death address filled successfully!");
}

// Run the autofill when the script is loaded directly in a page
console.log("🚀 BDRIS Autofiller - Death Form script loaded!");
