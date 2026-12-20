// Background script for BDRIS Autofiller
console.log("Background script loaded");

// Keep track of the active tab ID for debugging
let activeTabId = null;

// Listen for tab activation and update our active tab ID
chrome.tabs.onActivated.addListener((activeInfo) => {
  activeTabId = activeInfo.tabId;
  console.log(`Active tab changed to: ${activeTabId}`);
});

// Helper function to inject content script into a tab
function injectContentScript(tabId) {
  return new Promise((resolve, reject) => {
    chrome.scripting.executeScript({
      target: { tabId: tabId },
      files: ['js/content.js']
    })
    .then(() => {
      console.log(`Content script injected into tab ${tabId}`);
      resolve(true);
    })
    .catch((error) => {
      console.error(`Failed to inject content script into tab ${tabId}:`, error);
      reject(error);
    });
  });
}

// Listener for messages from popup or content scripts
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  console.log("Background script received message:", message);

  // Log the sender information
  if (sender.tab) {
    console.log(`Message from tab: ${sender.tab.id}`);
  } else {
    console.log("Message from the extension");
  }

  // Add specific handling for messages that can help with debugging
  if (message.action === "runNewFormAutofill" ||
      message.action === "runCorrectionFormAutofill" ||
      message.action === "runDeathFormAutofill" ||
      message.action === "runDeathOfficeAutofill") {
    console.log(`Attempting to run ${message.action} on tab: ${activeTabId}`);

    // Get current active tab if not already known
    chrome.tabs.query({active: true, currentWindow: true}, async function(tabs) {
      const currentTabId = tabs[0].id;
      console.log(`Current active tab: ${currentTabId}`);

      try {
        // Try to inject content script first if it's not already there
        await injectContentScript(currentTabId);

        // Forward the message to the tab's content script
        chrome.tabs.sendMessage(currentTabId, message, (response) => {
          if (chrome.runtime.lastError) {
            console.error("Error sending message to content script:", chrome.runtime.lastError);
            sendResponse({
              success: false,
              error: `Failed to communicate with content script: ${chrome.runtime.lastError.message}`
            });
          } else {
            console.log("Response from content script:", response);
            sendResponse(response);
          }
        });
      } catch (error) {
        console.error("Error in background script:", error);
        sendResponse({
          success: false,
          error: `Background script error: ${error.message}`
        });
      }
    });

    // Indicate we want to send a response asynchronously
    return true;
  }

  // Handle direct injection request
  if (message.action === "injectContentScript") {
    chrome.tabs.query({active: true, currentWindow: true}, function(tabs) {
      const currentTabId = tabs[0].id;

      injectContentScript(currentTabId)
        .then(() => {
          sendResponse({ success: true });
        })
        .catch((error) => {
          sendResponse({
            success: false,
            error: error.message
          });
        });
    });

    // Indicate we want to send a response asynchronously
    return true;
  }
});