/**
 * YouTube Subscription Cleaner - Targeted Filter Mode
 * Clean based on whitelist or blacklist with keyword matching.
 */
(() => {
  // ==================== CONFIGURATION ====================
  // Mode:
  // 'WHITELIST' : Keep listed channels, unsubscribe everything else.
  // 'BLACKLIST' : Unsubscribe listed channels, keep everything else.
  const FILTER_MODE = 'WHITELIST'; 

  // Target channel keywords (case-insensitive substring match)
  const TARGET_CHANNELS = [
    "Veritasium",
    "TED",
    "BBC",
    "志祺七七"
  ];
  // =======================================================

  if (window.unsubTimer) clearInterval(window.unsubTimer);

  let unsubCount = 0;
  let currentChannel = null;
  let stuckCount = 0;

  function isVisible(el) {
    if (!el) return false;
    const rect = el.getBoundingClientRect();
    const style = window.getComputedStyle(el);
    return rect.width > 0 && rect.height > 0 && style.display !== 'none' && style.visibility !== 'hidden';
  }

  function getChannelTitle(channelNode) {
    const titleEl = channelNode.querySelector('#channel-title #text, #text.ytd-channel-name, #channel-title');
    return titleEl ? (titleEl.innerText || titleEl.textContent || '').trim() : '';
  }

  console.log(`🚀 [Filter Mode] Engine started in ${FILTER_MODE} mode.`);

  window.unsubTimer = setInterval(() => {
    const confirmDialog = document.querySelector('yt-confirm-dialog-renderer');
    if (isVisible(confirmDialog)) {
      const confirmBtn = confirmDialog.querySelector('#confirm-button button') || 
                         confirmDialog.querySelector('#confirm-button') ||
                         confirmDialog.querySelectorAll('button')[1];
      if (confirmBtn) {
        confirmBtn.click();
        unsubCount++;
        console.log(`✅ [${unsubCount}] Unsubscribed!`);
        if (currentChannel) {
          currentChannel.setAttribute('data-unsub', 'done');
          currentChannel.style.opacity = '0.25';
          currentChannel = null;
        }
      }
      stuckCount = 0;
      return;
    }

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

    if (currentChannel) {
      stuckCount++;
      if (stuckCount > 4) {
        console.warn("⚠️ Operation timed out, skipping to next...");
        currentChannel.setAttribute('data-unsub', 'done');
        currentChannel = null;
        stuckCount = 0;
      }
      return;
    }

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
      const title = getChannelTitle(nextChannel);
      const isMatched = TARGET_CHANNELS.some(keyword => 
        title.toLowerCase().includes(keyword.toLowerCase())
      );

      const shouldUnsubscribe = FILTER_MODE === 'WHITELIST' ? !isMatched : isMatched;

      if (!shouldUnsubscribe) {
        console.log(`🛡️ [Preserved] Skipping channel: ${title}`);
        nextChannel.setAttribute('data-unsub', 'done');
        nextChannel.style.borderLeft = '5px solid #2ba640'; // Green indicator for kept
        return;
      }

      console.log(`🎯 [Targeted for purge]: ${title}`);
      currentChannel = nextChannel;
      stuckCount = 0;
      nextChannel.scrollIntoView({ behavior: 'smooth', block: 'center' });
      const btn = nextChannel.querySelector('ytd-subscribe-button-renderer button');
      if (btn) btn.click();
    } else {
      console.log("⏳ Scrolling down to load more channels...");
      window.scrollTo(0, document.documentElement.scrollHeight);
    }
  }, 900);
})();