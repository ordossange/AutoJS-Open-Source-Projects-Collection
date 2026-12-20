// After the page is showing, quietly check the site for edits (at most every 5 minutes).
// Changes are saved and appear on the next new tab, so this tab never jumps under your cursor.
(function () {
  if (!NTP.getUrl()) return;
  function run() { if (NTP.autoRefreshDue()) NTP.refresh().catch(function () {}); }
  if ('requestIdleCallback' in window) requestIdleCallback(run, { timeout: 2000 });
  else setTimeout(run, 300);
})();
