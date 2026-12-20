// Runs automatically (after content.js) on pages of sites where you turned MoneyMe on.
// It asks the extension's own background worker for rates + settings; it makes no network
// requests and sends no page data anywhere.
(() => {
  if (window.__moneyMeAuto) return;
  window.__moneyMeAuto = true;

  const myPattern = `${location.protocol}//${location.hostname}/*`;

  async function run() {
    try {
      const data = await chrome.runtime.sendMessage({ type: 'moneyme:auto-data' });
      if (!data) return;
      const count = window.__moneyMe.start(data.rates, data.settings);
      chrome.runtime.sendMessage({ type: 'moneyme:count', count });
    } catch {
      /* extension reloaded or unavailable: leave the page alone */
    }
  }

  run();

  chrome.storage.onChanged.addListener((changes, area) => {
    if (area !== 'local') return;
    // Turned off for this site from the popup (in another tab, say): remove badges here too.
    if (changes.moneyme_sites) {
      const list = changes.moneyme_sites.newValue || [];
      if (!list.includes(myPattern)) {
        window.__moneyMe.stop();
        return;
      }
    }
    // Currency or markup changed: redo the conversion with the new settings.
    if (changes.settings && window.__moneyMe.active) run();
  });
})();
