// Background worker.
//  - Gives the auto-run script (auto.js) the cached rates + your settings.
//  - Shows the converted-price count on the toolbar icon.
//  - Keeps the per-site auto-convert registration in sync with granted permissions.
// It reads no page data. Its only network use is the rate download in rates.js.
import { getRates, getSettings } from './rates.js';
import { addSite, syncRegistration } from './sites.js';

chrome.runtime.onMessage.addListener((msg, sender, sendResponse) => {
  // Only accept messages from this extension's own scripts running in a tab.
  if (sender.id !== chrome.runtime.id || !sender.tab || typeof msg !== 'object' || !msg) return;

  if (msg.type === 'moneyme:auto-data') {
    Promise.all([getRates(), getSettings()])
      .then(([rates, settings]) => sendResponse({ rates, settings }))
      .catch(() => sendResponse(null));
    return true; // async response
  }

  if (msg.type === 'moneyme:count') {
    const n = Math.max(0, Math.floor(Number(msg.count) || 0));
    const tabId = sender.tab.id;
    chrome.action.setBadgeBackgroundColor({ tabId, color: '#2563eb' }).catch(() => {});
    chrome.action.setBadgeText({ tabId, text: n ? (n > 999 ? '999+' : String(n)) : '' }).catch(() => {});
  }
});

// The count belongs to the old page; auto.js sets it again on the new one if the site is on.
chrome.tabs.onUpdated.addListener((tabId, info) => {
  if (info.status === 'loading') chrome.action.setBadgeText({ tabId, text: '' }).catch(() => {});
});

chrome.runtime.onInstalled.addListener(() => syncRegistration().catch(() => {}));
chrome.runtime.onStartup.addListener(() => syncRegistration().catch(() => {}));
chrome.permissions.onRemoved.addListener(() => syncRegistration().catch(() => {}));

// You allowed site access from MoneyMe's Convert button. If the permission prompt closed the
// popup before it could finish, turn the site on here and convert the page you were on.
chrome.permissions.onAdded.addListener(async ({ origins = [] }) => {
  const { moneyme_pending: p } = await chrome.storage.local.get('moneyme_pending');
  if (!p || !origins.includes(p.pattern) || Date.now() - p.at > 5 * 60e3) return;
  await chrome.storage.local.remove('moneyme_pending');
  await addSite(p.pattern);
  try {
    const target = { tabId: p.tabId };
    const [{ result: on }] = await chrome.scripting.executeScript({
      target, func: () => !!(window.__moneyMe && window.__moneyMe.active),
    });
    if (!on) await chrome.scripting.executeScript({ target, files: ['content.js', 'auto.js'] });
  } catch {
    /* tab closed or navigated away: the next page load on this site will convert */
  }
});
