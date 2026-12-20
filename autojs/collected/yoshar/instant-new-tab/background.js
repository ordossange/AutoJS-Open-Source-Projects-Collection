// Open the setup page right after the extension is first installed.
chrome.runtime.onInstalled.addListener(function (details) {
  if (details.reason === 'install') chrome.tabs.create({ url: 'setup.html' });
});
