/**
 * YouTube Subscription Cleaner - Full Auto Mode
 * Continuously detects subscriptions, confirms dialogs, and auto-scrolls.
 */
(() => {
  if (window.unsubTimer) clearInterval(window.unsubTimer);

  let unsubCount = 0;
  let currentChannel = null;
  let stuckCount = 0;

  // Strict visibility check to ignore cached/hidden Polymer DOM nodes
  function isVisible(el) {
    if (!el) return false;
    const rect = el.getBoundingClientRect();
    const style = window.getComputedStyle(el);
    return rect.width > 0 && rect.height > 0 && style.display !== 'none' && style.visibility !== 'hidden';
  }

  console.log("🚀 [Full-Auto] Unsubscribe engine started!");
  console.log("💡 To stop execution at any time, run: clearInterval(window.unsubTimer)");

  window.unsubTimer = setInterval(() => {
    // 1. Confirm dialog handler (Step 2 of unsubscription)
    const confirmDialog = document.querySelector('yt-confirm-dialog-renderer');
    if (isVisible(confirmDialog)) {
      const confirmBtn = confirmDialog.querySelector('#confirm-button button') || 
                         confirmDialog.querySelector('#confirm-button') ||
                         confirmDialog.querySelectorAll('button')[1];
      if (confirmBtn) {
        confirmBtn.click();
        unsubCount++;
        console.log(`✅ [${unsubCount}] Successfully unsubscribed!`);
        if (currentChannel) {
          currentChannel.setAttribute('data-unsub', 'done');
          currentChannel.style.opacity = '0.25'; // Dim processed element
          currentChannel = null;
        }
      }
      stuckCount = 0;
      return;
    }

    // 2. Dropdown menu handler (Step 1 of unsubscription)
    const menuItems = Array.from(document.querySelectorAll('ytd-menu-service-item-renderer, tp-yt-paper-item'));
    const unsubMenuItem = menuItems.find(el => {
      const txt = (el.innerText || el.textContent || '').trim();
      return isVisible(el) && (txt.includes('Unsubscribe') || txt.includes('取消訂閱'));
    });

    if (unsubMenuItem) {
      unsubMenuItem.click();
      stuckCount = 0;
      return;
    }

    // Anti-lock watchdog: auto-skip if an item stalls for >4 seconds
    if (currentChannel) {
      stuckCount++;
      if (stuckCount > 4) {
        console.warn("⚠️ Operation timed out on current channel, skipping to next...");
        currentChannel.setAttribute('data-unsub', 'done');
        currentChannel = null;
        stuckCount = 0;
      }
      return;
    }

    // 3. Find next available subscribed channel
    const channels = Array.from(document.querySelectorAll('ytd-channel-renderer'));
    const nextChannel = channels.find(c => {
      if (c.getAttribute('data-unsub') === 'done') return false;
      const btn = c.querySelector('ytd-subscribe-button-renderer button');
      if (!btn) return false;
      const txt = (btn.innerText || btn.textContent || '').trim();
      const label = btn.getAttribute('aria-label') || '';
      return txt.includes('Subscribed') || txt.includes('已訂閱') ||
             label.includes('Subscribed') || label.includes('已訂閱');
    });

    if (nextChannel) {
      currentChannel = nextChannel;
      stuckCount = 0;
      nextChannel.scrollIntoView({ behavior: 'smooth', block: 'center' });
      const btn = nextChannel.querySelector('ytd-subscribe-button-renderer button');
      if (btn) btn.click();
    } else {
      console.log("⏳ Reached end of rendered list. Scrolling down to load more...");
      window.scrollTo(0, document.documentElement.scrollHeight);
    }
  }, 900);
})();