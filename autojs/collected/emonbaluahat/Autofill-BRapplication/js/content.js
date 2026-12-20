// Log when content script is loaded
console.log("BDRIS Autofiller content script loaded on:", window.location.href);
console.log("Content script timestamp:", new Date().toISOString());
console.log("Content script DOM ready state:", document.readyState);

// Test the availability of DOM APIs
try {
  const testElement = document.createElement('div');
  testElement.id = 'bdris-test-element';
  document.body.appendChild(testElement);
  document.body.removeChild(testElement);
  console.log("DOM manipulation test successful");
} catch (error) {
  console.error("DOM manipulation test failed:", error);
}

// Listen for messages from the popup
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  console.log("Content script received message:", message);

  // Ping to check if content script is loaded and active
  if (message.action === 'ping') {
    console.log("Ping received, sending pong");
    sendResponse({ pong: true });
    return true;
  }

  // Check for form elements on the page
  if (message.action === 'checkFormElements') {
    console.log("Checking form elements");
    const result = checkAllFormElements();
    sendResponse(result);
    return true;
  }

  if (message.action === 'runNewFormAutofill') {
    // Execute new form autofill with the provided options and custom values
    console.log("Starting new form autofill with options:", message.options);

    runNewFormAutofill(message.options, message.customValues)
      .then(() => {
        console.log("New form autofill completed successfully");
        sendResponse({ success: true });
      })
      .catch(error => {
        console.error("Error in new form autofill:", error);
        sendResponse({ success: false, error: error.message });
      });
    return true; // Indicate we want to send a response asynchronously
  } else if (message.action === 'runCorrectionFormAutofill') {
    // Execute correction form autofill with the provided options and custom values
    console.log("Starting correction form autofill with options:", message.options);

    runCorrectionFormAutofill(message.options, message.customValues)
      .then(() => {
        console.log("Correction form autofill completed successfully");
        sendResponse({ success: true });
      })
      .catch(error => {
        console.error("Error in correction form autofill:", error);
        sendResponse({ success: false, error: error.message });
      });
    return true; // Indicate we want to send a response asynchronously
  } else if (message.action === 'runDeathFormAutofill') {
    // Execute death form autofill with the provided custom values
    console.log("Starting death form autofill");

    runDeathFormAutofill(message.customValues)
      .then(() => {
        console.log("Death form autofill completed successfully");
        sendResponse({ success: true });
      })
      .catch(error => {
        console.error("Error in death form autofill:", error);
        sendResponse({ success: false, error: error.message });
      });
    return true; // Indicate we want to send a response asynchronously
  } else if (message.action === 'runDeathOfficeAutofill') {
    // Execute death office autofill with the provided custom values
    console.log("Starting death office autofill");

    runDeathOfficeAutofill(message.customValues)
      .then(() => {
        console.log("Death office autofill completed successfully");
        sendResponse({ success: true });
      })
      .catch(error => {
        console.error("Error in death office autofill:", error);
        sendResponse({ success: false, error: error.message });
      });
    return true; // Indicate we want to send a response asynchronously
  }

  // Return true to indicate that the response will be sent asynchronously
  return true;
});

// Function to check all possible form elements
function checkAllFormElements() {
  // Elements to check
  const elementIds = [
    'personFirstNameBn', 'personFirstNameEn',
    'fatherNationality', 'motherNationality',
    'birthPlaceCountry', 'birthPlaceDiv', 'birthPlaceDist',
    'birthPlaceCityCorpCantOrUpazila', 'birthPlacePaurasavaOrUnion',
    'birthPlacePostOfc', 'birthPlacePostOfcEn',
    'birthPlaceVilAreaTownBn', 'birthPlaceVilAreaTownEn',
    'birthPlaceHouseRoadBn', 'birthPlaceHouseRoadEn',
    'permAddrCountry', 'permAddrDiv', 'permAddrDist',
    'permAddrCityCorpCantOrUpazila', 'permAddrPaurasavaOrUnion',
    'prsntAddrCountry', 'prsntAddrDiv', 'prsntAddrDist',
    'prsntAddrCityCorpCantOrUpazila', 'prsntAddrPaurasavaOrUnion'
  ];

  const found = [];
  const missing = [];

  elementIds.forEach(id => {
    if (document.getElementById(id)) {
      found.push(id);
    } else {
      missing.push(id);
    }
  });

  const allFound = missing.length === 0;

  console.log("Form elements check:", allFound ? "All found" : "Some missing");
  console.log("Found elements:", found);
  console.log("Missing elements:", missing);

  return {
    success: allFound,
    elements: found,
    missing: missing
  };
}

// Function to run the new form autofill script
async function runNewFormAutofill(options, customValues) {
  // Let the user know the script is running
  showNotification('Running New Form Autofill...', 'info');

  try {
    console.log("Checking for elements on the page...");

    // Check if required elements exist
    const requiredElements = checkRequiredElements(options);
    if (!requiredElements.allFound) {
      const missingElements = requiredElements.missing.join(", ");
      const error = new Error(`Cannot find required elements: ${missingElements}. Make sure you're on the correct page.`);
      console.error(error);
      showNotification('Error: Missing form elements!', 'error');
      throw error;
    }

    if (options.fillName) {
      // Fill first name in Bengali and English
      console.log("Filling name fields...");
      fillElementValue('personFirstNameBn', customValues.firstNameBn || 'মোঃ');
      fillElementValue('personFirstNameEn', customValues.firstNameEn || 'MD');
      console.log("✅ First name fields filled!");
    }

    if (options.fillNationality) {
      // Set father's and mother's nationality
      console.log("Setting nationality fields...");
      fillElementValue('fatherNationality', '1');
      fillElementValue('motherNationality', '1');
      console.log("✅ Nationality fields set!");
    }

    if (options.fillAddress) {
      // Fill address fields
      console.log("Starting address fill...");
      await fillAddressAsync(customValues);
    }

    showNotification('New Form Autofill Completed!', 'success');
    return true;
  } catch (error) {
    console.error('Error in New Form Autofill:', error);
    showNotification(`Error: ${error.message}`, 'error');
    throw error;
  }
}

// Function to run the correction form autofill script
async function runCorrectionFormAutofill(options, customValues) {
  // Let the user know the script is running
  showNotification('Running Correction Form Autofill...', 'info');

  try {
    console.log("Checking for correction form elements...");

    // Check if required elements exist
    const requiredElements = checkRequiredElementsForCorrection(options);
    if (!requiredElements.allFound) {
      const missingElements = requiredElements.missing.join(", ");
      const error = new Error(`Cannot find required elements for correction: ${missingElements}. Make sure you're on the correct page.`);
      console.error(error);
      showNotification('Error: Missing correction form elements!', 'error');
      throw error;
    }

    if (options.fillBirth || options.fillPermanent || options.fillPresent) {
      // Set the country for selected address types
      console.log("Starting correction form country selection...");
      await setCountryToBangladeshAsync(options, customValues);
    }

    showNotification('Correction Form Autofill Completed!', 'success');
    return true;
  } catch (error) {
    console.error('Error in Correction Form Autofill:', error);
    showNotification(`Error: ${error.message}`, 'error');
    throw error;
  }
}

// Function to run the death form autofill script
async function runDeathFormAutofill(customValues) {
  // Let the user know the script is running
  showNotification('Running Death Form Autofill...', 'info');

  try {
    console.log("Starting death form autofill with custom values:", customValues);

    // Use custom values or fallback to defaults
    const divisionValue = customValues.division || '6'; // Rajshahi Division
    const districtValue = customValues.district || '52'; // Bogura District
    const upazilaValue = customValues.upazila || '121'; // Sonatala Upazila
    const unionValue = customValues.union || '1356'; // Balua Union
    const postOfficeBnValue = customValues.postOfficeBn || 'বালুয়াহাট-৫৮২৬';
    const postOfficeEnValue = customValues.postOfficeEn || 'Baluahat-5826';
    const villageBnValue = customValues.villageBn || 'ডাকঘরঃ';
    const villageEnValue = customValues.villageEn || 'Post Office:';
    const houseBnValue = customValues.houseBn || 'গ্রাম/মৌজাঃ';
    const houseEnValue = customValues.houseEn || 'Village/Mouza:';

    // Step 1: Wait for Division dropdown and select Rajshahi
    console.log("Waiting for death place division element...");
    const divisionElement = await waitForElementWithOptions('deathPlaceDiv');
    if (!divisionElement) {
      throw new Error("Division dropdown not found or not populated with options");
    }
    console.log("Setting death place division to:", divisionValue);
    fillElementValue('deathPlaceDiv', divisionValue);

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 2: Wait for District dropdown and select Bogura
    console.log("Waiting for death place district element...");
    const districtElement = await waitForElementWithOptions('deathPlaceDist');
    if (!districtElement) {
      throw new Error("District dropdown not found or not populated with options");
    }
    console.log("Setting death place district to:", districtValue);
    fillElementValue('deathPlaceDist', districtValue);

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 3: Wait for Upazila dropdown and select Sonatala
    console.log("Waiting for death place upazila element...");
    const upazilaElement = await waitForElementWithOptions('deathPlaceCityCorpCantOrUpazila');
    if (!upazilaElement) {
      throw new Error("Upazila dropdown not found or not populated with options");
    }
    console.log("Setting death place upazila to:", upazilaValue);
    fillElementValue('deathPlaceCityCorpCantOrUpazila', upazilaValue);

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 4: Wait for Union dropdown and select Balua
    console.log("Waiting for death place union element...");
    const unionElement = await waitForElementWithOptions('deathPlacePaurasavaOrUnion');
    if (!unionElement) {
      throw new Error("Union dropdown not found or not populated with options");
    }
    console.log("Setting death place union to:", unionValue);
    fillElementValue('deathPlacePaurasavaOrUnion', unionValue);

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 5: Fill in remaining address fields
    console.log("Filling remaining death address fields...");

    // Fill in post office fields (Bengali and English)
    fillElementValue('deathPlacePostOfc', postOfficeBnValue);
    fillElementValue('deathPlacePostOfcEn', postOfficeEnValue);

    // Fill in village/area/town fields
    fillElementValue('deathPlaceVilAreaTownBn', villageBnValue);
    fillElementValue('deathPlaceVilAreaTownEn', villageEnValue);

    // Fill in house/road fields
    fillElementValue('deathPlaceHouseRoadBn', houseBnValue);
    fillElementValue('deathPlaceHouseRoadEn', houseEnValue);

    console.log("Death form autofill completed successfully!");
    showNotification('Death Form Autofill Completed!', 'success');
    return true;
  } catch (error) {
    console.error('Error in Death Form Autofill:', error);
    showNotification(`Error: ${error.message}`, 'error');
    throw error;
  }
}

// Function to run the death office autofill script
async function runDeathOfficeAutofill(customValues) {
  // Let the user know the script is running
  showNotification('Running Death Office Autofill...', 'info');

  try {
    console.log("Starting death office autofill with custom values:", customValues);

    // Use custom values or fallback to defaults
    const divisionValue = customValues.division || '6'; // Rajshahi Division
    const districtValue = customValues.district || '52'; // Bogura District
    const upazilaValue = customValues.upazila || '121'; // Sonatala Upazila
    const unionValue = customValues.union || '1356'; // Balua Union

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
    const countryField = document.getElementById('officeAddrCountry');
    if (countryField) {
      countryField.value = "1";
      countryField.dispatchEvent(new Event('change', { bubbles: true }));
      console.log("🌍 Country selected: বাংলাদেশ");
    } else {
      throw new Error("Country field not found");
    }

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 2: Wait for Division dropdown and select Rajshahi
    console.log("Waiting for office address division element...");
    const divisionElement = await waitForElementWithOptions('officeAddrDiv');
    if (!divisionElement) {
      throw new Error("Division dropdown not found or not populated with options");
    }
    console.log("Setting office address division to:", divisionValue);
    fillElementValue('officeAddrDiv', divisionValue);
    console.log("✅ Division selected: রাজশাহী");

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 3: Wait for District dropdown and select Bogura
    console.log("Waiting for office address district element...");
    const districtElement = await waitForElementWithOptions('officeAddrDist');
    if (!districtElement) {
      throw new Error("District dropdown not found or not populated with options");
    }
    console.log("Setting office address district to:", districtValue);
    fillElementValue('officeAddrDist', districtValue);
    console.log("✅ District selected: বগুড়া");

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 4: Wait for Upazila dropdown and select Sonatala
    console.log("Waiting for office address upazila element...");
    const upazilaElement = await waitForElementWithOptions('officeAddrCityCorpCantOrUpazila');
    if (!upazilaElement) {
      throw new Error("Upazila dropdown not found or not populated with options");
    }
    console.log("Setting office address upazila to:", upazilaValue);
    fillElementValue('officeAddrCityCorpCantOrUpazila', upazilaValue);
    console.log("✅ Upazila selected: সোনাতলা");

    // Wait for the change event to be processed (reduced wait time)
    await new Promise(resolve => setTimeout(resolve, 500));

    // Step 5: Wait for Union dropdown and select Balua
    console.log("Waiting for office address union element...");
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

// Helper function to wait for an element to have options
async function waitForElementWithOptions(elementId, timeout = 5000) { // Reduced timeout
  console.log(`Waiting for element ${elementId} to have options...`);

  return new Promise((resolve, reject) => {
    const startTime = Date.now();

    const checkElement = () => {
      const element = document.getElementById(elementId);

      if (element && element.tagName === 'SELECT' && element.options.length > 1) {
        console.log(`Element ${elementId} has ${element.options.length} options`);
        return resolve(element);
      }

      if (Date.now() - startTime > timeout) {
        console.error(`Timeout waiting for element ${elementId} to have options`);
        return reject(new Error(`Timeout waiting for element ${elementId} to have options`));
      }

      setTimeout(checkElement, 50); // Reduced polling interval
    };

    checkElement();
  });
}

// Helper function to check if required elements exist for new form
function checkRequiredElements(options) {
  const missing = [];

  if (options.fillName) {
    if (!document.getElementById('personFirstNameBn')) missing.push('personFirstNameBn');
    if (!document.getElementById('personFirstNameEn')) missing.push('personFirstNameEn');
  }

  if (options.fillNationality) {
    if (!document.getElementById('fatherNationality')) missing.push('fatherNationality');
    if (!document.getElementById('motherNationality')) missing.push('motherNationality');
  }

  if (options.fillAddress) {
    if (!document.getElementById('birthPlaceCountry')) missing.push('birthPlaceCountry');
  }

  return {
    allFound: missing.length === 0,
    missing: missing
  };
}

// Helper function to check if required elements exist for correction form
function checkRequiredElementsForCorrection(options) {
  const missing = [];

  if (options.fillBirth) {
    if (!document.getElementById('birthPlaceCountry')) missing.push('birthPlaceCountry');
  }

  if (options.fillPermanent) {
    if (!document.getElementById('permAddrCountry')) missing.push('permAddrCountry');
  }

  if (options.fillPresent) {
    if (!document.getElementById('prsntAddrCountry')) missing.push('prsntAddrCountry');
  }

  return {
    allFound: missing.length === 0,
    missing: missing
  };
}

// Helper function to check if required elements exist for death form
function checkRequiredElementsForDeathForm() {
  const missing = [];

  // Only check for the division element initially, as the others will be populated dynamically
  if (!document.getElementById('deathPlaceDiv')) missing.push('deathPlaceDiv');

  return {
    allFound: missing.length === 0,
    missing: missing
  };
}

// Helper function to check if required elements exist for death office form
function checkRequiredElementsForDeathOfficeForm() {
  const missing = [];

  // Only check for the country element initially, as the others will be populated dynamically
  if (!document.getElementById('officeAddrCountry')) missing.push('officeAddrCountry');

  return {
    allFound: missing.length === 0,
    missing: missing
  };
}

// Function to fill address fields for new form - Async version
async function fillAddressAsync(customValues) {
  try {
    console.log("Starting address filling process...");

    // Select Bangladesh
    console.log("Setting country to Bangladesh...");
    const countryElement = document.getElementById('birthPlaceCountry');
    if (!countryElement) {
      throw new Error("Birth place country element not found");
    }

    fillElementValue('birthPlaceCountry', '1');
    console.log("✅ Country set to Bangladesh");

    // Use custom values or fallback to defaults
    const divisionValue = customValues.division || '6';
    const districtValue = customValues.district || '52';
    const upazilaValue = customValues.upazila || '121';
    const unionValue = customValues.union || '1356';
    const postOfficeBnValue = customValues.postOfficeBn || 'বালুয়াহাট-৫৮২৬';
    const postOfficeEnValue = customValues.postOfficeEn || 'Baluahat-5826';
    const villageBnValue = customValues.villageBn || 'ডাকঘরঃ';
    const villageEnValue = customValues.villageEn || 'Post Office:';
    const houseBnValue = customValues.houseBn || 'গ্রাম/মৌজাঃ';
    const houseEnValue = customValues.houseEn || 'Village/Mouza:';

    // Brief wait after country selection
    await new Promise(resolve => setTimeout(resolve, 300));

    // Wait for division dropdown to be populated
    console.log(`Waiting for division element to be ready with options...`);
    await waitForElementReadyPromise('birthPlaceDiv');
    console.log(`Setting division to ${divisionValue}...`);
    fillElementValue('birthPlaceDiv', divisionValue);
    console.log("✅ Division set successfully");

    // Brief wait to ensure the change event is processed
    await new Promise(resolve => setTimeout(resolve, 300));

    // Wait for district dropdown to be populated
    console.log(`Waiting for district element to be ready with options...`);
    await waitForElementReadyPromise('birthPlaceDist');
    console.log(`Setting district to ${districtValue}...`);
    fillElementValue('birthPlaceDist', districtValue);
    console.log("✅ District set successfully");

    // Brief wait to ensure the change event is processed
    await new Promise(resolve => setTimeout(resolve, 300));

    // Wait for upazila dropdown to be populated
    console.log(`Waiting for upazila element to be ready with options...`);
    await waitForElementReadyPromise('birthPlaceCityCorpCantOrUpazila');
    console.log(`Setting upazila to ${upazilaValue}...`);
    fillElementValue('birthPlaceCityCorpCantOrUpazila', upazilaValue);
    console.log("✅ Upazila set successfully");

    // Brief wait to ensure the change event is processed
    await new Promise(resolve => setTimeout(resolve, 300));

    // Wait for union dropdown to be populated
    console.log(`Waiting for union element to be ready with options...`);
    await waitForElementReadyPromise('birthPlacePaurasavaOrUnion');
    console.log(`Setting union to ${unionValue}...`);
    fillElementValue('birthPlacePaurasavaOrUnion', unionValue);
    console.log("✅ Union set successfully");

    // Fill in remaining text fields
    console.log("Filling post office fields...");
    fillElementValue('birthPlacePostOfc', postOfficeBnValue);
    fillElementValue('birthPlacePostOfcEn', postOfficeEnValue);

    console.log("Filling village/area fields...");
    fillElementValue('birthPlaceVilAreaTownBn', villageBnValue);
    fillElementValue('birthPlaceVilAreaTownEn', villageEnValue);

    console.log("Filling house/road fields...");
    fillElementValue('birthPlaceHouseRoadBn', houseBnValue);
    fillElementValue('birthPlaceHouseRoadEn', houseEnValue);

    console.log("✅ All address fields filled successfully!");
  } catch (error) {
    console.error("Error in fillAddressAsync:", error);
    showNotification(`Address fill failed: ${error.message}`, 'error');
    throw new Error(`Address fill failed: ${error.message}`);
  }
}

// Function to set country to Bangladesh for correction form - Async version
async function setCountryToBangladeshAsync(options, customValues) {
  try {
    console.log("Starting country selection...");

    // Track selected country elements for verification
    const countrySelections = [];

    // Process birth place country selection
    if (options.fillBirth) {
      console.log("Processing birth place country selection");
      const birthCountry = document.getElementById('birthPlaceCountry');
      if (!birthCountry) {
        throw new Error("Birth place country element not found");
      }
      birthCountry.value = "1"; // Bangladesh
      birthCountry.dispatchEvent(new Event('change', { bubbles: true }));
      console.log("Birth place country set to Bangladesh (1)");
      countrySelections.push('birthPlaceCountry');
    }

    // Process permanent address country selection
    if (options.fillPermanent) {
      console.log("Processing permanent address country selection");
      const permCountry = document.getElementById('permAddrCountry');
      if (!permCountry) {
        throw new Error("Permanent address country element not found");
      }
      permCountry.value = "1"; // Bangladesh
      permCountry.dispatchEvent(new Event('change', { bubbles: true }));
      console.log("Permanent address country set to Bangladesh (1)");
      countrySelections.push('permAddrCountry');
    }

    // Process present address country selection
    if (options.fillPresent) {
      console.log("Processing present address country selection");
      const prsntCountry = document.getElementById('prsntAddrCountry');
      if (!prsntCountry) {
        throw new Error("Present address country element not found");
      }
      prsntCountry.value = "1"; // Bangladesh
      prsntCountry.dispatchEvent(new Event('change', { bubbles: true }));
      console.log("Present address country set to Bangladesh (1)");
      countrySelections.push('prsntAddrCountry');
    }

    // Verify that we made the expected selections
    if (countrySelections.length === 0) {
      throw new Error("No country elements were selected. Check your options.");
    }

    console.log(`✅ Countries set successfully: ${countrySelections.join(', ')}`);

    // Quick wait to ensure the change event is processed
    console.log("Brief wait before proceeding to division step...");
    await new Promise(resolve => setTimeout(resolve, 300));
    await setDivisionToRajshahiAsync(options, customValues);
  } catch (error) {
    console.error("Error in setCountryToBangladeshAsync:", error);
    throw new Error(`Country selection failed: ${error.message}`);
  }
}

// Helper function to wait for an element - Promise version
function waitForElementPromise(selector, timeout = 15000) {
  return new Promise((resolve, reject) => {
    if (document.querySelector(selector)) {
      console.log(`Element ${selector} already exists`);
      return resolve(document.querySelector(selector));
    }

    console.log(`Waiting for element ${selector} to appear (timeout: ${timeout}ms)...`);

    const observer = new MutationObserver(() => {
      if (document.querySelector(selector)) {
        console.log(`Element ${selector} has appeared`);
        observer.disconnect();
        resolve(document.querySelector(selector));
      }
    });

    observer.observe(document.body, {
      childList: true,
      subtree: true
    });

    setTimeout(() => {
      observer.disconnect();
      console.error(`⚠️ Timeout waiting for element: ${selector}`);
      reject(new Error(`Timeout waiting for element: ${selector}`));
    }, timeout);
  });
}

// Helper function to wait for an element by ID - Promise version
function waitForElementReadyPromise(elementId, timeout = 10000) {
  return new Promise((resolve, reject) => {
    // First check if element already exists and has options
    const checkElement = () => {
      const element = document.getElementById(elementId);
      if (element && element.tagName === 'SELECT' && element.options && element.options.length > 1) {
        return element;
      }
      return null;
    };

    // Check immediately
    const element = checkElement();
    if (element) {
      console.log(`Element ${elementId} already populated with ${element.options.length} options`);
      return resolve(element);
    }

    console.log(`Waiting for element ${elementId} to be ready with options...`);

    // Set up observer for DOM changes
    const observer = new MutationObserver(() => {
      const element = checkElement();
      if (element) {
        console.log(`Element ${elementId} now has ${element.options.length} options`);
        observer.disconnect();
        clearInterval(pollingInterval);
        clearTimeout(timeoutId);
        resolve(element);
      }
    });

    observer.observe(document.body, {
      childList: true,
      subtree: true,
      attributes: true
    });

    // Also set up polling for faster detection (every 50ms)
    const pollingInterval = setInterval(() => {
      const element = checkElement();
      if (element) {
        console.log(`Element ${elementId} found via polling with ${element.options.length} options`);
        observer.disconnect();
        clearInterval(pollingInterval);
        clearTimeout(timeoutId);
        resolve(element);
      }
    }, 50);

    // Set timeout
    const timeoutId = setTimeout(() => {
      observer.disconnect();
      clearInterval(pollingInterval);

      // Last chance check
      const element = checkElement();
      if (element) {
        console.log(`Element ${elementId} found at last chance check with ${element.options.length} options`);
        resolve(element);
        return;
      }

      // Element not found or not ready
      const existingElement = document.getElementById(elementId);
      if (existingElement) {
        console.warn(`⚠️ Timeout waiting for ${elementId} options. Element exists but has ${existingElement.options ? existingElement.options.length : 0} options.`);
      } else {
        console.error(`⚠️ Timeout waiting for element ${elementId}. Element does not exist.`);
      }
      reject(new Error(`Timeout waiting for element to be ready: ${elementId}`));
    }, timeout);
  });
}

// Keep existing function for backward compatibility
function waitForElement(selector, callback, timeout = 15000) {
  const checkElement = () => {
    const element = document.querySelector(selector);
    if (element) {
      console.log(`Element ${selector} found - calling callback`);
      callback(element);
      return;
    }

    console.log(`Setting up observer for ${selector} with ${timeout}ms timeout`);

    // Set up a mutation observer to wait for the element
    const observer = new MutationObserver(() => {
      const element = document.querySelector(selector);
      if (element) {
        console.log(`Element ${selector} found via observer - calling callback`);
        observer.disconnect();
        callback(element);
      }
    });

    observer.observe(document.body, {
      childList: true,
      subtree: true
    });

    // Set a timeout to prevent infinite waiting
    setTimeout(() => {
      observer.disconnect();
      console.warn(`⚠️ Timeout waiting for element: ${selector}`);
      callback(null); // Call callback with null to indicate timeout
    }, timeout);
  };

  checkElement();
}

// Keep existing function for backward compatibility
function waitForElementReady(elementId, callback, timeout = 15000) {
  const checkElement = () => {
    const element = document.getElementById(elementId);
    if (element && element.options && element.options.length > 1) {
      console.log(`Element ${elementId} ready with ${element.options.length} options - calling callback`);
      callback(element);
      return;
    }

    console.log(`Setting up observer for ${elementId} to be ready with options (${timeout}ms timeout)`);

    // Set up a mutation observer to wait for the element to be ready
    const observer = new MutationObserver(() => {
      const element = document.getElementById(elementId);
      if (element && element.options && element.options.length > 1) {
        console.log(`Element ${elementId} now ready with ${element.options.length} options - calling callback`);
        observer.disconnect();
        callback(element);
      }
    });

    observer.observe(document.body, {
      childList: true,
      subtree: true,
      attributes: true
    });

    // Set a timeout to prevent infinite waiting
    setTimeout(() => {
      observer.disconnect();
      const element = document.getElementById(elementId);
      console.warn(`⚠️ Timeout waiting for element ${elementId} to be ready. ` +
                  (element ? `Element exists but has ${element.options ? element.options.length : 0} options.` : 'Element does not exist.'));
      callback(null); // Call callback with null to indicate timeout
    }, timeout);
  };

  checkElement();
}

// Function to fill form element by ID
function fillElementValue(elementId, value) {
  const element = document.getElementById(elementId);
  if (!element) {
    console.error(`⚠️ Element not found: ${elementId}`);
    return false;
  }

  try {
    // Store the previous value for comparison
    const previousValue = element.value;

    // Set the new value
    element.value = value;

    // For select elements, get the text of the selected option for better logging
    let selectedText = '';
    if (element.tagName === 'SELECT' && element.selectedIndex >= 0) {
      selectedText = element.options[element.selectedIndex].text;
    }

    // Dispatch the change event
    element.dispatchEvent(new Event('change', { bubbles: true }));

    // Log with better information
    if (element.tagName === 'SELECT') {
      console.log(`Set ${elementId} to value "${value}" (${selectedText})`);
    } else {
      console.log(`Set ${elementId} to "${value}"`);
    }

    // For select elements, verify selection was successful
    if (element.tagName === 'SELECT') {
      if (element.value !== value) {
        console.warn(`⚠️ Failed to set ${elementId} to "${value}". Value remains "${element.value}".`);

        // Check if the option exists and log available options
        let optionExists = false;
        let availableOptions = [];

        for (let i = 0; i < element.options.length; i++) {
          availableOptions.push({
            value: element.options[i].value,
            text: element.options[i].text
          });

          if (element.options[i].value === value) {
            optionExists = true;
          }
        }

        if (!optionExists) {
          console.error(`⚠️ Option with value "${value}" does not exist in ${elementId} select element.`);
          console.log(`Available options:`, availableOptions);
        }

        return false;
      }
    }

    // Verify value change was successful
    if (element.value === previousValue && previousValue !== value) {
      console.warn(`⚠️ Value for ${elementId} did not change from "${previousValue}" to "${value}".`);
      return false;
    }

    return true;
  } catch (error) {
    console.error(`⚠️ Error setting value for ${elementId}:`, error);
    return false;
  }
}

// Function to fill textarea element by ID
function fillTextareaValue(elementId, value) {
  const element = document.getElementById(elementId);
  if (element) {
    element.value = value;
    element.textContent = value;

    // Dispatch multiple events for textarea elements
    ['input', 'change', 'blur', 'keyup'].forEach(eventType => {
      element.dispatchEvent(new Event(eventType, { bubbles: true }));
    });

    return true;
  }
  console.warn(`⚠️ Textarea not found: ${elementId}`);
  return false;
}

// Function to show a notification on the page
function showNotification(message, type = 'info') {
  // Create notification element if it doesn't exist
  let notification = document.getElementById('bdris-notification');

  if (!notification) {
    notification = document.createElement('div');
    notification.id = 'bdris-notification';
    notification.style.position = 'fixed';
    notification.style.top = '50px';
    notification.style.left = '50%';
    notification.style.transform = 'translateX(-50%)';
    notification.style.padding = '15px 25px';
    notification.style.borderRadius = '8px';
    notification.style.color = 'white';
    notification.style.fontSize = '16px';
    notification.style.fontWeight = '500';
    notification.style.zIndex = '100000';
    notification.style.boxShadow = '0 6px 12px rgba(0, 0, 0, 0.2)';
    notification.style.transition = 'opacity 0.3s ease';
    notification.style.textAlign = 'center';
    notification.style.maxWidth = '80%';
    document.body.appendChild(notification);
  }

  // Set styles based on notification type
  if (type === 'info') {
    notification.style.backgroundColor = '#0f52ba';
    notification.style.borderLeft = '5px solid #053a88';
  } else if (type === 'success') {
    notification.style.backgroundColor = '#5cb85c';
    notification.style.borderLeft = '5px solid #3d8b3d';
  } else if (type === 'error') {
    notification.style.backgroundColor = '#d9534f';
    notification.style.borderLeft = '5px solid #b52b27';
  }

  // Set message
  notification.textContent = message;
  notification.style.opacity = '1';

  // Clear previous timeout
  if (notification.timeout) {
    clearTimeout(notification.timeout);
  }

  // For errors, stay longer (10 seconds) and add close button
  const displayTime = type === 'error' ? 10000 : 5000;

  if (type === 'error') {
    // Add close button
    const closeBtn = document.createElement('span');
    closeBtn.textContent = '✕';
    closeBtn.style.position = 'absolute';
    closeBtn.style.top = '5px';
    closeBtn.style.right = '10px';
    closeBtn.style.cursor = 'pointer';
    closeBtn.style.fontSize = '16px';
    closeBtn.onclick = function() {
      notification.style.opacity = '0';
      setTimeout(() => {
        if (notification.parentNode) {
          notification.parentNode.removeChild(notification);
        }
      }, 300);
    };
    notification.appendChild(closeBtn);
  }

  // Hide after specified time
  notification.timeout = setTimeout(() => {
    notification.style.opacity = '0';
    setTimeout(() => {
      if (notification.parentNode) {
        notification.parentNode.removeChild(notification);
      }
    }, 300);
  }, displayTime);
}

// Helper function to set division for correction form - Async version
async function setDivisionToRajshahiAsync(options, customValues) {
  try {
    const divisionValue = customValues.division || '6';

    // Set division value for each selected address type
    if (options.fillBirth) {
      await waitForElementReadyPromise('birthPlaceDiv');
      fillElementValue('birthPlaceDiv', divisionValue);
    }

    if (options.fillPermanent) {
      await waitForElementReadyPromise('permAddrDiv');
      fillElementValue('permAddrDiv', divisionValue);
    }

    if (options.fillPresent) {
      await waitForElementReadyPromise('prsntAddrDiv');
      fillElementValue('prsntAddrDiv', divisionValue);
    }

    console.log("✅ Divisions set successfully!");

    // Quick wait to ensure the change event is processed
    console.log("Brief wait before proceeding to district step...");
    await new Promise(resolve => setTimeout(resolve, 300));
    await setDistrictToBoguraAsync(options, customValues);
  } catch (error) {
    console.error("Error in setDivisionToRajshahiAsync:", error);
    throw new Error(`Division selection failed: ${error.message}`);
  }
}

// Helper function to set district for correction form - Async version
async function setDistrictToBoguraAsync(options, customValues) {
  try {
    const districtValue = customValues.district || '52';

    // Set district value for each selected address type
    if (options.fillBirth) {
      await waitForElementReadyPromise('birthPlaceDist');
      fillElementValue('birthPlaceDist', districtValue);
    }

    if (options.fillPermanent) {
      await waitForElementReadyPromise('permAddrDist');
      fillElementValue('permAddrDist', districtValue);
    }

    if (options.fillPresent) {
      await waitForElementReadyPromise('prsntAddrDist');
      fillElementValue('prsntAddrDist', districtValue);
    }

    console.log("✅ Districts set successfully!");

    // Quick wait to ensure the change event is processed
    console.log("Brief wait before proceeding to upazila step...");
    await new Promise(resolve => setTimeout(resolve, 300));
    await setUpazilaToSonatolaAsync(options, customValues);
  } catch (error) {
    console.error("Error in setDistrictToBoguraAsync:", error);
    throw new Error(`District selection failed: ${error.message}`);
  }
}

// Helper function to set upazila for correction form - Async version
async function setUpazilaToSonatolaAsync(options, customValues) {
  try {
    const upazilaValue = customValues.upazila || '121';

    // Set upazila value for each selected address type
    if (options.fillBirth) {
      await waitForElementReadyPromise('birthPlaceCityCorpCantOrUpazila');
      fillElementValue('birthPlaceCityCorpCantOrUpazila', upazilaValue);
    }

    if (options.fillPermanent) {
      await waitForElementReadyPromise('permAddrCityCorpCantOrUpazila');
      fillElementValue('permAddrCityCorpCantOrUpazila', upazilaValue);
    }

    if (options.fillPresent) {
      await waitForElementReadyPromise('prsntAddrCityCorpCantOrUpazila');
      fillElementValue('prsntAddrCityCorpCantOrUpazila', upazilaValue);
    }

    console.log("✅ Upazilas set successfully!");

    // Quick wait to ensure the change event is processed
    console.log("Brief wait before proceeding to union step...");
    await new Promise(resolve => setTimeout(resolve, 300));
    await setUnionToBaluaAsync(options, customValues);
  } catch (error) {
    console.error("Error in setUpazilaToSonatolaAsync:", error);
    throw new Error(`Upazila selection failed: ${error.message}`);
  }
}

// Helper function to set union for correction form - Async version
async function setUnionToBaluaAsync(options, customValues) {
  try {
    const unionValue = customValues.union || '1356';

    // Set union value for each selected address type
    if (options.fillBirth) {
      await waitForElementReadyPromise('birthPlacePaurasavaOrUnion');
      fillElementValue('birthPlacePaurasavaOrUnion', unionValue);
    }

    if (options.fillPermanent) {
      await waitForElementReadyPromise('permAddrPaurasavaOrUnion');
      fillElementValue('permAddrPaurasavaOrUnion', unionValue);
    }

    if (options.fillPresent) {
      await waitForElementReadyPromise('prsntAddrPaurasavaOrUnion');
      fillElementValue('prsntAddrPaurasavaOrUnion', unionValue);
    }

    console.log("✅ Unions set successfully!");

    // Fill remaining fields like postoffice, village, etc.
    await fillRemainingAddressFieldsAsync(options, customValues);
  } catch (error) {
    console.error("Error in setUnionToBaluaAsync:", error);
    throw new Error(`Union selection failed: ${error.message}`);
  }
}

// Helper function to fill remaining address fields - Async version
async function fillRemainingAddressFieldsAsync(options, customValues) {
  // Use custom values or fallback to defaults
  const postOfficeBnValue = customValues.postOfficeBn || 'বালুয়াহাট-৫৮২৬';
  const postOfficeEnValue = customValues.postOfficeEn || 'Baluahat-5826';
  const villageBnValue = customValues.villageBn || 'ডাকঘরঃ';
  const villageEnValue = customValues.villageEn || 'Post Office:';
  const houseBnValue = customValues.houseBn || 'গ্রাম/মৌজাঃ';
  const houseEnValue = customValues.houseEn || 'Village/Mouza:';

  // Fill birth place fields if selected
  if (options.fillBirth) {
    fillElementValue('birthPlacePostOfc', postOfficeBnValue);
    fillElementValue('birthPlacePostOfcEn', postOfficeEnValue);
    fillElementValue('birthPlaceVilAreaTownBn', villageBnValue);
    fillElementValue('birthPlaceVilAreaTownEn', villageEnValue);
    fillElementValue('birthPlaceHouseRoadBn', houseBnValue);
    fillElementValue('birthPlaceHouseRoadEn', houseEnValue);
  }

  // Fill permanent address fields if selected
  if (options.fillPermanent) {
    fillElementValue('permAddrPostOfc', postOfficeBnValue);
    fillElementValue('permAddrPostOfcEn', postOfficeEnValue);
    fillElementValue('permAddrVilAreaTownBn', villageBnValue);
    fillElementValue('permAddrVilAreaTownEn', villageEnValue);
    fillElementValue('permAddrHouseRoadBn', houseBnValue);
    fillElementValue('permAddrHouseRoadEn', houseEnValue);
  }

  // Fill present address fields if selected
  if (options.fillPresent) {
    fillElementValue('prsntAddrPostOfc', postOfficeBnValue);
    fillElementValue('prsntAddrPostOfcEn', postOfficeEnValue);
    fillElementValue('prsntAddrVilAreaTownBn', villageBnValue);
    fillElementValue('prsntAddrVilAreaTownEn', villageEnValue);
    fillElementValue('prsntAddrHouseRoadBn', houseBnValue);
    fillElementValue('prsntAddrHouseRoadEn', houseEnValue);
  }

  console.log("✅ All address fields filled successfully!");
}

// Function to fill address fields for new form (keeping for backward compatibility)
function fillAddress(customValues) {
  // This now calls the async version
  fillAddressAsync(customValues).catch(error => {
    console.error("Error in fillAddress:", error);
    showNotification('Error filling address!', 'error');
  });
}

// Function to set country to Bangladesh for correction form (keeping for backward compatibility)
function setCountryToBangladesh(options, customValues) {
  // This now calls the async version
  setCountryToBangladeshAsync(options, customValues).catch(error => {
    console.error("Error in setCountryToBangladesh:", error);
    showNotification('Error setting country!', 'error');
  });
}