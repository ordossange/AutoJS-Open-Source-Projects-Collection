chrome.commands.onCommand.addListener(async (command) => {
  if (command !== 'toggle-pick') return;
  const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });
  if (!tab?.id) return;
  ensureInjected(tab.id).then(() =>
    chrome.tabs.sendMessage(tab.id, { type: 'pinstick:pick' })
  );
});

async function ensureInjected(tabId) {
  try {
    const res = await chrome.tabs.sendMessage(tabId, { type: 'pinstick:ping' });
    if (res?.ok) return;
  } catch {}
  await chrome.scripting.executeScript({
    target: { tabId, allFrames: true },
    files: ['content.js'],
  });
}

chrome.runtime.onMessage.addListener((msg, sender, sendResponse) => {
  if (msg.type === 'pinstick:ensure') {
    ensureInjected(sender.tab.id).then(() => sendResponse({ ok: true }));
    return true;
  }
});
