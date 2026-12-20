/**
 * BDRIS Autofiller - Correction Form
 * This script automates filling up address fields in the correction form.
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
    
    // Run the autofill with the provided options
    runAutofill(message.options);
    sendResponse({ success: true });
  }
  return true;
});

// Main function to run the autofill process
function runAutofill(options) {
  try {
    // Begin the sequential filling process starting with countries
    setCountryToBangladesh(options);
  } catch (error) {
    console.error("❌ Error in correction form autofill:", error);
  }
}

// Function to get value from custom values or use default
function getValueOrDefault(key) {
  return customValues[key] && customValues[key].trim() !== '' 
    ? customValues[key] 
    : DEFAULT_VALUES[key];
}

// Step 1: Set the country to Bangladesh for all selected address types
function setCountryToBangladesh(options) {
  // Get all country select elements based on options
  const elements = [];
  
  if (options.fillBirth) {
    elements.push('birthPlaceCountry');
  }
  
  if (options.fillPermanent) {
    elements.push('permAddrCountry');
  }
  
  if (options.fillPresent) {
    elements.push('prsntAddrCountry');
  }
  
  // Set value to 1 (Bangladesh) for all selected
  let allFilled = true;
  elements.forEach(elementId => {
    if (!fillField(elementId, DEFAULT_VALUES.nationality)) {
      allFilled = false;
    }
  });
  
  if (allFilled && elements.length > 0) {
    console.log("✅ Countries set to বাংলাদেশ successfully!");
    
    // Move to the next step after a short delay
    setTimeout(() => setDivisionToRajshahi(options), 500);
  } else {
    console.warn("⚠️ Some country elements were not found!");
  }
}

// Step 2: Set division to Rajshahi for all selected address types
function setDivisionToRajshahi(options) {
  // Get all division select elements based on options
  const elements = [];
  
  if (options.fillBirth) {
    elements.push('birthPlaceDiv');
  }
  
  if (options.fillPermanent) {
    elements.push('permAddrDiv');
  }
  
  if (options.fillPresent) {
    elements.push('prsntAddrDiv');
  }
  
  // Check if all elements exist and are populated
  const allElementsReady = checkElementsReady(elements);
  
  if (allElementsReady) {
    // Set division value for all selected
    const divisionValue = getValueOrDefault('division');
    elements.forEach(elementId => {
      fillField(elementId, divisionValue);
    });
    
    console.log("✅ Divisions set successfully!");
    
    // Move to the next step after a short delay
    setTimeout(() => setDistrictToBogura(options), 500);
  } else {
    // Try again after a short delay
    setTimeout(() => setDivisionToRajshahi(options), 500);
  }
}

// Step 3: Set district to Bogura for all selected address types
function setDistrictToBogura(options) {
  // Get all district select elements based on options
  const elements = [];
  
  if (options.fillBirth) {
    elements.push('birthPlaceDist');
  }
  
  if (options.fillPermanent) {
    elements.push('permAddrDist');
  }
  
  if (options.fillPresent) {
    elements.push('prsntAddrDist');
  }
  
  // Check if all elements exist and are populated
  const allElementsReady = checkElementsReady(elements);
  
  if (allElementsReady) {
    // Set district value for all selected
    const districtValue = getValueOrDefault('district');
    elements.forEach(elementId => {
      fillField(elementId, districtValue);
    });
    
    console.log("✅ Districts set successfully!");
    
    // Move to the next step after a short delay
    setTimeout(() => setUpazilaToSonatola(options), 500);
  } else {
    // Try again after a short delay
    setTimeout(() => setDistrictToBogura(options), 500);
  }
}

// Step 4: Set upazila to Sonatola for all selected address types
function setUpazilaToSonatola(options) {
  // Get all upazila select elements based on options
  const elements = [];
  
  if (options.fillBirth) {
    elements.push('birthPlaceCityCorpCantOrUpazila');
  }
  
  if (options.fillPermanent) {
    elements.push('permAddrCityCorpCantOrUpazila');
  }
  
  if (options.fillPresent) {
    elements.push('prsntAddrCityCorpCantOrUpazila');
  }
  
  // Check if all elements exist and are populated
  const allElementsReady = checkElementsReady(elements);
  
  if (allElementsReady) {
    // Set upazila value for all selected
    const upazilaValue = getValueOrDefault('upazila');
    elements.forEach(elementId => {
      fillField(elementId, upazilaValue);
    });
    
    console.log("✅ Upazilas set successfully!");
    
    // Move to the next step after a short delay
    setTimeout(() => setUnionToBalua(options), 500);
  } else {
    // Try again after a short delay
    setTimeout(() => setUpazilaToSonatola(options), 500);
  }
}

// Step 5: Set union to Balua for all selected address types
function setUnionToBalua(options) {
  // Get all union select elements based on options
  const elements = [];
  
  if (options.fillBirth) {
    elements.push('birthPlacePaurasavaOrUnion');
  }
  
  if (options.fillPermanent) {
    elements.push('permAddrPaurasavaOrUnion');
  }
  
  if (options.fillPresent) {
    elements.push('prsntAddrPaurasavaOrUnion');
  }
  
  // Check if all elements exist and are populated
  const allElementsReady = checkElementsReady(elements);
  
  if (allElementsReady) {
    // Set union value for all selected
    const unionValue = getValueOrDefault('union');
    elements.forEach(elementId => {
      fillField(elementId, unionValue);
    });
    
    console.log("✅ Unions set successfully!");
    
    // Move to the next step after a short delay
    setTimeout(() => setPostOffices(options), 500);
  } else {
    // Try again after a short delay
    setTimeout(() => setUnionToBalua(options), 500);
  }
}

// Step 6: Set post offices and text fields for all selected address types
function setPostOffices(options) {
  // Create arrays for each field type
  const postOfficeBnFields = [];
  const postOfficeEnFields = [];
  const vilAreaTownBnFields = [];
  const vilAreaTownEnFields = [];
  const houseRoadBnFields = [];
  const houseRoadEnFields = [];
  
  // Add field IDs based on options
  if (options.fillBirth) {
    postOfficeBnFields.push('birthPlacePostOfc');
    postOfficeEnFields.push('birthPlacePostOfcEn');
    vilAreaTownBnFields.push('birthPlaceVilAreaTownBn');
    vilAreaTownEnFields.push('birthPlaceVilAreaTownEn');
    houseRoadBnFields.push('birthPlaceHouseRoadBn');
    houseRoadEnFields.push('birthPlaceHouseRoadEn');
  }
  
  if (options.fillPermanent) {
    postOfficeBnFields.push('permAddrPostOfc');
    postOfficeEnFields.push('permAddrPostOfcEn');
    vilAreaTownBnFields.push('permAddrVilAreaTownBn');
    vilAreaTownEnFields.push('permAddrVilAreaTownEn');
    houseRoadBnFields.push('permAddrHouseRoadBn');
    houseRoadEnFields.push('permAddrHouseRoadEn');
  }
  
  if (options.fillPresent) {
    postOfficeBnFields.push('prsntAddrPostOfc');
    postOfficeEnFields.push('prsntAddrPostOfcEn');
    vilAreaTownBnFields.push('prsntAddrVilAreaTownBn');
    vilAreaTownEnFields.push('prsntAddrVilAreaTownEn');
    houseRoadBnFields.push('prsntAddrHouseRoadBn');
    houseRoadEnFields.push('prsntAddrHouseRoadEn');
  }
  
  // Get custom values
  const postOfficeBnValue = getValueOrDefault('postOfficeBn');
  const postOfficeEnValue = getValueOrDefault('postOfficeEn');
  const villageBnValue = getValueOrDefault('villageBn');
  const villageEnValue = getValueOrDefault('villageEn');
  const houseBnValue = getValueOrDefault('houseBn');
  const houseEnValue = getValueOrDefault('houseEn');
  
  // Fill all post office fields in Bengali
  postOfficeBnFields.forEach(fieldId => {
    fillField(fieldId, postOfficeBnValue);
  });
  
  // Fill all post office fields in English
  postOfficeEnFields.forEach(fieldId => {
    fillField(fieldId, postOfficeEnValue);
  });
  
  // Fill all village/area/town fields in Bengali
  vilAreaTownBnFields.forEach(fieldId => {
    fillTextAreaField(fieldId, villageBnValue);
  });
  
  // Fill all village/area/town fields in English
  vilAreaTownEnFields.forEach(fieldId => {
    fillTextAreaField(fieldId, villageEnValue);
  });
  
  // Fill all house/road fields in Bengali
  houseRoadBnFields.forEach(fieldId => {
    fillTextAreaField(fieldId, houseBnValue);
  });
  
  // Fill all house/road fields in English
  houseRoadEnFields.forEach(fieldId => {
    fillTextAreaField(fieldId, houseEnValue);
  });
  
  console.log("✅ Post Office and text fields filled successfully!");
  console.log("✅ Correction form autofill completed!");
}

// Helper function to fill a regular form field and dispatch change event
function fillField(elementId, value) {
  const element = document.getElementById(elementId);
  if (element) {
    element.value = value;
    element.dispatchEvent(new Event('change', { bubbles: true }));
    return true;
  }
  return false;
}

// Helper function to fill a textarea field and dispatch multiple events
function fillTextAreaField(elementId, value) {
  const element = document.getElementById(elementId);
  if (element) {
    element.value = value;
    element.textContent = value;
    
    // Dispatch multiple events for textarea fields
    ['input', 'change', 'blur', 'keyup'].forEach(eventType => {
      element.dispatchEvent(new Event(eventType, { bubbles: true }));
    });
    
    return true;
  }
  return false;
}

// Helper function to check if all elements exist and have options loaded
function checkElementsReady(elementIds) {
  let allReady = true;
  
  elementIds.forEach(elementId => {
    const element = document.getElementById(elementId);
    if (!element || (element.tagName === 'SELECT' && element.options.length <= 1)) {
      allReady = false;
    }
  });
  
  return allReady;
}

// Run the autofill when the script is loaded directly in a page
// This will be triggered if the script is injected via executeScript
console.log("🚀 BDRIS Autofiller - Correction Form script loaded!"); 