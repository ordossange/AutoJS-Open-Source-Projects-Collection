// dsh-web-layout-fix — client half.
//
// Injects a layout stylesheet and marks key host DOM nodes with stable data
// attributes so the CSS never depends on CSS-module hash class names. Fixes:
//
//   1. Settings dialog (role=dialog): the fixed 800px two-column panel
//      (188px nav + content) is squeezed to ~154px content on phones, which
//      stacks every Chinese character vertically. Switched to a full-screen
//      single column: nav becomes a horizontal scrollable bar on top.
//   2. Left rail on phones: the 56px collapsed rail is hidden entirely and
//      replaced by a hamburger button in the top-left corner. Tapping it
//      repositions the host's own rail content as a 260px drawer overlay
//      (same buttons, same events — the DOM is never moved or cloned).
//   3. Composer bottom row: 5 buttons (command / access / model / context /
//      send) overflow a ~267px card on phones — the model button overlaps
//      the command button and the send button clips off the right edge.
//      Allows the row to wrap and lets the model button shrink.
//   4. Chat header title row: the host puts the session title (crumbs),
//      the mode name (agent preset) and the job count in ONE flex line —
//      the title shrinks to a stub on phones. The title now owns the full
//      first line; mode name + job count and the utility buttons each
//      fall onto their own line below.
//   5. Desktop: task widget / composer card / per-session stats line stay
//      centered (host default); formerly left-aligned, reverted per user.
//      The stats line also drops the host's 748px cap there: its nowrap +
//      ellipsis truncates long lines ("… 输出 234K t…"), and since the chat
//      column is uncapped (see 5/chat-column), the stats line spans the
//      same width and the full line fits.
//   7. Mobile enter key: on touch devices the host's Enter-sends / Shift+
//      Enter-newline is unusable (no shift key). Enter inserts a newline
//      instead; sending goes through the send button. Detected by UA, NOT
//      media queries — the AutoJS6 WebView layout viewport is ~980px, which
//      matches the desktop branch.
//   8. Settings → plugin manager: each installed row is ONE nowrap flex
//      line — the trailing cluster (enable switch + 使用说明 + 已是最新 +
//      卸载, ~180px) squeezes the description to a ~64px column (aegis:
//      12 wrapped lines). Rows wrap: text block owns the first line,
//      controls flow onto a second line below. The market header row
//      (subtitle + 导出日志 button) wraps the same way.
//   9. Composer stats line ("N 轮 · M 步 | LLM … | 缓存 … | 输入 …") and
//      the per-message footer meta ("HH:MM · 用时 … · 首 token …") are
//      long nowrap strings — phones clip them mid-way. On phones the
//      stats line shows ONE ellipsized line (the host natively opens
//      its own stats panel when it is tapped — do NOT add a custom
//      popup there, it stacks on the native one); the message meta
//      becomes a truncated chip in the action row (never wraps) and
//      tapping it opens a small dark popup listing the segments.
//      Desktop shows the full text as before.
//
// Hand-written in the lazy-CJS bundle protocol (window.__ModuleLoader__.load
// with a factory returning cordis-plugin exports), so no build step and no
// imports from dsh client packages.
window.__ModuleLoader__.load({
  id: 'dsh-web-layout-fix',
  factory: () => {
    var module = { exports: {} }
    var exports = module.exports

    var CSS = `
/* ============ dsh-web-layout-fix: layout adaptations ============ */
/* ALL scrollbars hidden app-wide (scroll itself stays everywhere): the
   window bar AND inner scrollers (message list etc.) were stealing layout
   width and squeezing the composer input card. Chat auto-scrolls anyway. */
* {
  scrollbar-width: none !important; /* Firefox */
}
*::-webkit-scrollbar {
  width: 0 !important;
  height: 0 !important;
  display: none !important; /* Chrome/Edge/webview */
}
/* Home hero HEADLINE only ("探索未至之境 · 预览版") hidden — the hero
   itself also carries the home composer (input box), so it must stay. */
[class*="_composerHero"] [class*="_headline"] {
  display: none !important;
}
@media (max-width: 767px) {
  /* 1. Rail on phones: collapsed state hides the rail and frees its grid
        track; the hamburger expands the host's REAL sidebar, and while the
        sidebar is expanded it takes the whole viewport (no squeezed center
        column peeking on the right). */
  [data-mobile-rail-frame] {
    grid-template-columns: 0px minmax(0, 1fr) 0px !important;
  }
  [data-mobile-rail] {
    display: none !important;
  }
  [data-mobile-sidebar-open] {
    grid-template-columns: 100vw 0px 0px !important;
  }
  [data-mobile-sidebar-open] > div:nth-child(2) {
    display: none !important;
  }
  /* The host sidebar component fixes itself at 280px; stretch it to the
     full viewport so no dead gap remains on the right. */
  [data-mobile-sidebar-open] [data-slot="sidebar"] > div {
    width: 100% !important;
  }
  /* Hide the hamburger while the sidebar is open (the sidebar has its own
     collapse control; the two would overlap over the logo). */
  body:has([data-mobile-sidebar-open]) #dsh-mobile-burger {
    display: none !important;
  }

  /* Chat header: leave room for the hamburger on the left. */
  [data-mobile-header] {
    padding-left: 48px !important;
  }
  /* Title row: the session title (crumbs) owns the FULL first line; the
     mode name + job count (header actions) are absolutely pinned under
     the title (left), while the utility buttons (Session log etc.) flow
     onto the row below, right-aligned — so actions and utilities share
     one visual line. */
  [data-mobile-header] > :first-child {
    flex-wrap: wrap !important;
    row-gap: 2px !important;
  }
  [data-mobile-header] > :first-child > :first-child {
    flex-basis: 100% !important;
    min-width: 0 !important;
    position: relative !important;
  }
  [data-mobile-header] > :first-child > :first-child > :first-child {
    flex-basis: 100% !important;
    min-width: 0 !important;
  }
  [data-mobile-header] > :first-child > :first-child > :last-child {
    position: absolute !important;
    top: calc(100% + 2px) !important;
    left: 0 !important;
    z-index: 1 !important;
  }
  [data-mobile-header] > :first-child > :last-child {
    flex: none !important;
    margin-left: auto !important;
  }
  /* The host caps each crumb at 220px — a long session title still gets
     cut on its dedicated line. Let it use the viewport width instead. */
  [data-mobile-header] > :first-child > :first-child > :first-child button {
    max-width: min(70vw, 100%) !important;
  }

  /* 2. Settings dialog: two-column 800px panel -> full-screen single column. */
  [data-mobile-settings] {
    flex-direction: column !important;
    width: 100vw !important;
    max-width: 100vw !important;
    height: 100dvh !important;
    max-height: 100dvh !important;
    border-radius: 0 !important;
  }
  /* Nav rail becomes a top horizontal bar: title + scrollable cells. */
  [data-mobile-settings] > nav {
    flex: none !important;
    width: 100% !important;
    flex-direction: row !important;
    align-items: center !important;
    gap: 8px !important;
    padding: 8px 12px !important;
    border-bottom: 1px solid var(--dsw-alias-border-l1, rgba(128,128,128,.25)) !important;
  }
  [data-mobile-settings] > nav > :last-child {
    flex: 1 !important;
    min-width: 0 !important;
    flex-direction: row !important;
    align-items: center !important;
    gap: 6px !important;
    overflow-x: auto !important;
    padding: 2px 0 !important;
    scrollbar-width: none !important;
  }
  [data-mobile-settings] > nav > :last-child > button {
    flex: none !important;
    height: 36px !important;
    padding: 0 12px !important;
  }
  /* Content column takes the remaining full width. */
  [data-mobile-settings] > div:last-child {
    flex: 1 !important;
    min-height: 0 !important;
  }
  [data-mobile-settings] > div:last-child > div:last-child {
    padding: 0 16px 16px !important;
  }

  /* 8. Plugin manager inside settings (installed list rows + market
         header): one nowrap flex line puts the description beside the
         trailing switch / 使用说明 / 已是最新 / 卸载 cluster (~180px),
         squeezing it to a ~64px column. Let the row wrap — the text
         block takes the full first line, controls flow onto a second
         line below (right-aligned by the host's own grow spacer). The
         market header (subtitle + 导出日志) wraps the same way. */
  [data-mobile-plugin-row] {
    flex-wrap: wrap !important;
  }
  [data-mobile-plugin-row] > :first-child {
    flex: 0 0 100% !important;
    min-width: 0 !important;
  }
  [data-mobile-plugin-subhead] {
    flex-wrap: wrap !important;
  }
  [data-mobile-plugin-subhead] > :first-child {
    flex: 0 0 100% !important;
    min-width: 0 !important;
  }

  /* 9a. Composer stats line: nowrap + overflow:hidden clipped it after
         "N 轮 · M 步 | LLM …". Phones: ONE ellipsized line ("|" separators
         stay visible so the preview reads naturally). Tapping it opens
         the HOST's own stats panel (native) — no custom popup here. */
  [data-mobile-stats] {
    white-space: nowrap !important;
    overflow: hidden !important;
    text-overflow: ellipsis !important;
    cursor: pointer !important;
    padding-left: 12px !important;
    padding-right: 12px !important;
    font-size: 11px !important;
    line-height: 1.5 !important;
  }
  /* 9b. Per-message footer meta ("HH:MM · 用时 … · 首 token … · N tok/s"):
         a truncated chip inside the action row — never wraps, ellipsizes,
         grows into the leftover row width. Tap opens the info popup. */
  [data-mobile-chat-column] [class$="_timeEnd"] {
    flex: 1 1 auto !important;
    min-width: 0 !important;
    white-space: nowrap !important;
    overflow: hidden !important;
    text-overflow: ellipsis !important;
    cursor: pointer !important;
    font-size: 12px !important;
    padding: 2px 8px !important;
    border-radius: 6px !important;
    background: rgba(128, 128, 128, 0.12) !important;
  }

  /* 4. Composer bottom row: single compact line on phones (no wrap — the
        wrap used to scatter the paperclip / command / permission / model /
        usage / send buttons across two rows with a big dead gap in the
        middle). Sub-containers and long buttons shrink with ellipsis. */
  [data-mobile-composer] > :last-child {
    flex-wrap: nowrap !important;
    gap: 4px !important;
  }
  [data-mobile-composer] > :last-child > div {
    flex-shrink: 1 !important;
    min-width: 0 !important;
  }
  [data-mobile-composer] [aria-label^="选择模型"] {
    flex: 0 1 auto !important;
    min-width: 0 !important;
    max-width: 120px !important;
    white-space: nowrap !important;
    overflow: hidden !important;
    text-overflow: ellipsis !important;
  }
  [data-mobile-composer] [aria-label^="访问模式"] {
    max-width: 56px !important;
    min-width: 0 !important;
    white-space: nowrap !important;
    overflow: hidden !important;
    text-overflow: ellipsis !important;
  }

  /* 5. Chat content column: the host pads it 32px each side on phones and
        caps the column at 748px on desktop — both leave too much dead space.
        Phones: slim the side padding. Desktop: widen the cap (not full
        width, just less waste). */
  [data-mobile-chat-scroll] {
    padding-left: 12px !important;
    padding-right: 12px !important;
  }
}
@media (min-width: 768px) {
  [data-mobile-chat-column] {
    /* Desktop: drop the host's 748px cap entirely — the content column
       fills the scroll area, which keeps its own side padding (32px) so a
       little breathing room remains on wide screens. */
    max-width: none !important;
  }

  /* 6. Task widget above the composer: centered (restore the host's
        centered look — margin auto). */
  [data-mobile-task] {
    margin-left: auto !important;
    margin-right: auto !important;
  }
  /* Composer card: centered — the host's composer root is a column flex
     with align-items: center; keep the card centered on desktop too. */
  [data-mobile-composer] {
    align-self: center !important;
  }
  /* Per-session stats line under the composer: centered again (text
     center + auto margins) AND uncapped — the host clamps it to
     --dsh-chat-content-width (748px) with nowrap+ellipsis, so a long
     session line ends in "… 输出 234K t…". The chat column itself is
     uncapped just above, so the stats line drops the cap too and spans
     the same width; the full line now fits. */
  [data-mobile-stats] {
    margin-left: auto !important;
    margin-right: auto !important;
    text-align: center !important;
    max-width: none !important;
  }
}

/* Hamburger + overlay: only visible on phones (media query above scopes the
   rail; these are always present but hidden on desktop). */
#dsh-mobile-burger {
  position: fixed !important;
  top: 8px !important;
  left: 8px !important;
  width: 36px !important;
  height: 36px !important;
  z-index: 900 !important;
  display: none !important;
  align-items: center !important;
  justify-content: center !important;
  border: none !important;
  border-radius: 10px !important;
  background: transparent !important;
  color: var(--dsw-alias-label-primary, #e8e8ea) !important;
  cursor: pointer !important;
  padding: 0 !important;
}
@media (max-width: 767px) {
  #dsh-mobile-burger {
    display: flex !important;
  }
}

/* Info popup (phones): opened by tapping a message meta chip. Visuals
   imitate the host's native ContextMeter popover (JObwrW_panel): medium
   gray surface rgb(53,54,56), hairline white border, 12px radius —
   NOT a near-black card. Width is explicit (content-hugging made it
   look narrow). Backdrop/card click closes it. */
#dsh-info-popup {
  position: fixed !important;
  inset: 0 !important;
  z-index: 9999 !important;
  display: none !important;
  align-items: center !important;
  justify-content: center !important;
  background: rgba(0, 0, 0, 0.35) !important;
}
#dsh-info-popup[data-open] {
  display: flex !important;
}
#dsh-info-popup > div {
  width: min(88vw, 360px) !important;
  box-sizing: border-box !important;
  background: rgb(53, 54, 56) !important;
  border: 1px solid rgba(255, 255, 255, 0.06) !important;
  border-radius: 12px !important;
  padding: 14px 16px !important;
  color: rgb(207, 211, 214) !important;
  font-size: 12px !important;
  line-height: 1.9 !important;
  box-shadow: 0 0 1px rgba(0, 0, 0, 0.2), 0 8px 24px rgba(0, 0, 0, 0.12) !important;
}
`

    // ---- DOM marking: stable selectors without hash class names ----

    var STYLE_ID = 'dsh-web-layout-fix-style'
    var BURGER_ID = 'dsh-mobile-burger'
    var OVERLAY_ID = 'dsh-mobile-overlay'
    var INFO_POPUP_ID = 'dsh-info-popup'

    function injectStyle() {
      if (document.getElementById(STYLE_ID)) return
      var style = document.createElement('style')
      style.id = STYLE_ID
      style.textContent = CSS
      ;(document.head || document.documentElement).appendChild(style)
    }

    function mark() {
      // Composer: textarea -> grow -> scroll -> card (four levels; the card
      // is the row container whose last child is the button row).
      var ta = document.querySelector('textarea')
      var grow = ta && ta.parentElement
      var scroll = grow && grow.parentElement
      var card = scroll && scroll.parentElement
      if (card && card !== document.body && card !== document.documentElement) {
        setMark(card, 'data-mobile-composer')
      }
      // Task widget above the composer (the host's todo tracker): a
      // <section> rendered inside the composer stack (wrapped in one
      // anonymous div), above the composer card. Conditional mount — the
      // observer re-marks when it appears/disappears.
      var stack = card && card.parentElement && card.parentElement.parentElement && card.parentElement.parentElement.parentElement
      var taskEl = stack && stack.querySelector('section')
      if (taskEl) setMark(taskEl, 'data-mobile-task')
      // Per-session stats line under the composer card: the host renders it
      // inside the composer root, centered with text-align:center (its
      // margin:0 auto computes to 0px at width:100%, so key on text-align).
      var rootEl = card && card.parentElement
      var statsEl = null
      if (rootEl) {
        var divs = rootEl.querySelectorAll('div')
        for (var i = 0; i < divs.length; i++) {
          var st = getComputedStyle(divs[i])
          if (st.textAlign === 'center' &&
              divs[i] !== card && (divs[i].innerText || '').trim().length > 10) {
            statsEl = divs[i]
            break
          }
        }
      }
      if (statsEl) {
        // Truncation CSS only — NO custom popup here: the host natively
        // opens its own stats panel when the line is tapped (verified on
        // a real device; it binds touch/pointer events, so a synthetic
        // el.click() in a desktop browser never triggers it).
        setMark(statsEl, 'data-mobile-stats')
      }
      // Settings dialog (conditional mount; observer re-marks on open).
      // The host's settings shell is the ONLY dialog containing a <nav>;
      // other dialogs (e.g. the composer's ContextMeter usage panel is also
      // role="dialog") must never take the settings mark — marking it would
      // apply the fullscreen settings CSS to a 264px popover.
      var settingsEl = document.querySelector('[data-mobile-settings]')
      var dlg = document.querySelector('[role="dialog"]')
      var realDlg = dlg !== null && dlg.querySelector('nav') !== null ? dlg : null
      if (realDlg) setMark(realDlg, 'data-mobile-settings')
      else if (settingsEl) settingsEl.removeAttribute('data-mobile-settings')
      // Plugin manager rows / market header (inside the settings dialog).
      // The host hashes the component's classes per build, but the semantic
      // suffixes are stable — same trick as the sidebar's sessionRow:
      //   _irow = one installed-plugin row (text block + switch + actions)
      //   _sub  = market header row (subtitle + 导出日志 button)
      // Rows mount with the panel and die with it, so their marks never go
      // stale; the observer re-runs this on every panel re-render.
      var pluginPanel = document.querySelector('[data-mobile-settings]')
      if (pluginPanel) {
        var classed = pluginPanel.querySelectorAll('[class]')
        for (var ci = 0; ci < classed.length; ci++) {
          var tokens = (classed[ci].getAttribute('class') || '').split(/\s+/)
          for (var ti = 0; ti < tokens.length; ti++) {
            if (/_irow$/.test(tokens[ti])) {
              setMark(classed[ci], 'data-mobile-plugin-row')
              break
            }
            if (/_sub$/.test(tokens[ti])) {
              setMark(classed[ci], 'data-mobile-plugin-subhead')
              break
            }
          }
        }
      }
      // Header (persistent).
      var header = document.querySelector('header')
      if (header) setMark(header, 'data-mobile-header')
      // Rail/sidebar: track the host sidebar state on the frame.
      //   collapsed ([data-sidebar-collapsed]) -> rail hidden, grid track 0
      //   expanded  (attribute removed by host) -> fullscreen sidebar
      // The host toggles [data-sidebar-collapsed] itself; the observer's
      // attribute filter picks that up and re-runs mark().
      var collapsed = document.querySelector('[data-sidebar-collapsed]')
      var frame = collapsed || document.querySelector('[data-slot="root"] > div[style*="grid-template-columns"]')
      var frameEl = document.querySelector('[data-mobile-rail-frame]')
      var railed = document.querySelector('[data-mobile-rail]')
      var opened = document.querySelector('[data-mobile-sidebar-open]')
      // Idempotent state sync: only touch an attribute when the target state
      // differs from the current one (setMark checks hasAttribute). Steady
      // state produces zero DOM mutations, so the MutationObserver callback
      // stops firing — no self-feeding loop, page never spins forever.
      if (!frame) {
        if (frameEl) frameEl.removeAttribute('data-mobile-rail-frame')
        if (railed) railed.removeAttribute('data-mobile-rail')
        if (opened) opened.removeAttribute('data-mobile-sidebar-open')
        return
      }
      if (collapsed) {
        if (!frameEl) frame.setAttribute('data-mobile-rail-frame', '')
        var slot = collapsed.querySelector('[data-slot="sidebar"]')
        var railContent = slot && slot.firstElementChild
        if (railContent && !railed) railContent.setAttribute('data-mobile-rail', '')
        if (opened) opened.removeAttribute('data-mobile-sidebar-open')
      } else {
        if (!opened) frame.setAttribute('data-mobile-sidebar-open', '')
        if (frameEl) frameEl.removeAttribute('data-mobile-rail-frame')
        if (railed) railed.removeAttribute('data-mobile-rail')
      }
      // Chat content area: the host's column caps at 748px (desktop) and its
      // scroll wrapper pads 32px each side. Cached lookup — the elements are
      // persistent once the conversation mounts.
      if (chatColumnEl === null || !chatColumnEl.isConnected) {
        chatColumnEl = null
        chatScrollEl = null
        var all = document.querySelectorAll('div')
        for (var i = 0; i < all.length; i++) {
          if (getComputedStyle(all[i]).maxWidth === '748px') {
            chatColumnEl = all[i]
            chatScrollEl = all[i].parentElement
            break
          }
        }
      }
      if (chatColumnEl) setMark(chatColumnEl, 'data-mobile-chat-column')
      if (chatScrollEl) setMark(chatScrollEl, 'data-mobile-chat-scroll')

      // Message footer meta lines ("HH:MM · 用时 … · N tok/s"): truncated
      // chips on phones; tap opens the popup (segments split on "·").
      var metas = document.querySelectorAll('[class$="_timeEnd"]')
      for (var mi = 0; mi < metas.length; mi++) {
        ;(function (el) {
          bindInfoTap(el, function () {
            var parts = (el.innerText || '').split('·')
            var out = []
            for (var pi = 0; pi < parts.length; pi++) {
              var t = parts[pi].trim()
              if (t) out.push(t)
            }
            return out
          })
        })(metas[mi])
      }

      // Mobile enter-key fix: the composer textarea may be rebuilt by the
      // host across drafts/sessions, so (re)bind on every mark pass.
      setupEnterFix(ta)
    }

    /** Idempotent attribute set: no-op when the attribute is already present
     *  (setting the same value would NOT mutate, but this also guards against
     *  a stale element reference being re-marked repeatedly). */
    function setMark(el, attr) {
      if (!el.hasAttribute(attr)) el.setAttribute(attr, '')
    }

    // ---- Info tap popup (phones): truncated message meta opens a popup ----
    //
    // The per-message footer meta is a long nowrap string; on phones the
    // CSS truncates it into a chip (see 9b) and a tap opens this popup
    // with every segment on its own row. The composer stats line is NOT
    // wired here — the host natively opens its own stats panel for it.
    // Desktop shows the full text inline, so the click handler is gated
    // by the same media query the truncation lives in.

    var infoTapBound = new WeakSet()

    function ensureInfoPopup() {
      if (document.getElementById(INFO_POPUP_ID)) return
      var ov = document.createElement('div')
      ov.id = INFO_POPUP_ID
      ov.appendChild(document.createElement('div'))
      ov.addEventListener('click', function () {
        ov.removeAttribute('data-open')
      })
      ;(document.body || document.documentElement).appendChild(ov)
    }

    function showInfoPopup(lines) {
      ensureInfoPopup()
      var ov = document.getElementById(INFO_POPUP_ID)
      var card = ov.firstElementChild
      while (card.firstChild) card.removeChild(card.firstChild)
      for (var i = 0; i < lines.length; i++) {
        var row = document.createElement('div')
        row.textContent = lines[i]
        card.appendChild(row)
      }
      ov.setAttribute('data-open', '')
    }

    /** Bind once per element (WeakSet guard — the host rebuilds both the
     *  stats line and message rows, so mark() re-runs this constantly). */
    function bindInfoTap(el, getLines) {
      if (!el || infoTapBound.has(el)) return
      infoTapBound.add(el)
      el.addEventListener('click', function () {
        // Phones only: desktop keeps the full inline text.
        if (!window.matchMedia('(max-width: 767px)').matches) return
        var lines = getLines()
        if (lines.length) showInfoPopup(lines)
      })
    }

    // ---- Mobile enter key: Enter = newline, send via button ----
    //
    // Desktop dsh web: Enter sends, Shift+Enter newlines. Phones have no
    // shift key, so Enter must insert a newline instead; sending goes
    // through the send button.
    //
    // Detection: UA alone is NOT enough — a phone browser in "desktop
    // site" mode swaps the UA string for a desktop one (the AutoJS6
    // WebView / mobile browser reports e.g. "X11; Linux x86_64 ... Edg").
    // Touch capability survives the UA swap, so we combine: mobile UA
    // string OR (touch points > 0 AND coarse pointer). A real desktop has
    // maxTouchPoints = 0, so it never matches the touch branch.
    var IS_MOBILE = /(Android|iPhone|iPad|iPod|Mobile|webOS|BlackBerry|IEMobile|Opera Mini)/i.test(navigator.userAgent) ||
      (navigator.maxTouchPoints > 0 && window.matchMedia('(pointer: coarse)').matches)

    // Bound-textarea guard: the host rebuilds the textarea node, so mark()
    // re-runs setupEnterFix; WeakSet prevents double-binding the same node.
    var enterBound = new WeakSet()

    function setupEnterFix(ta) {
      if (!IS_MOBILE || !ta || enterBound.has(ta)) return
      enterBound.add(ta)
      // Ask the soft keyboard for a plain "enter" key instead of a "send"
      // key (enterkeyhint is a hint; not all IMEs honor it).
      ta.setAttribute('enterkeyhint', 'enter')
      // Capture phase: run BEFORE the host's React onKeyDown (attached at
      // the React root, bubble phase) so we can veto the Enter-send.
      ta.addEventListener('keydown', onEnterKeyDown, true)
    }

    function onEnterKeyDown(e) {
      if (e.key !== 'Enter' || e.shiftKey) return
      // IME composition (Chinese input): Enter confirms the candidate —
      // never hijack it.
      if (e.isComposing || e.keyCode === 229) return
      // Ctrl/Cmd+Enter still sends (desktop habit carried over; the host
      // treats it as the accelerated submit too).
      if (e.ctrlKey || e.metaKey) return
      // Workspace-trigger mode (the textarea acts as a workspace button):
      // Enter opens the workspace picker — leave host behavior alone.
      var ta = e.currentTarget
      if (ta.getAttribute('aria-haspopup') === 'menu') return

      e.preventDefault()
      e.stopPropagation()

      // Insert a newline at the caret, then let the host's onChange see it:
      // React 18+ controlled textarea needs the native value setter + an
      // 'input' event, otherwise the host draft state never updates.
      var start = ta.selectionStart ?? ta.value.length
      var end = ta.selectionEnd ?? start
      var next = ta.value.slice(0, start) + '\n' + ta.value.slice(end)
      var setter = Object.getOwnPropertyDescriptor(window.HTMLTextAreaElement.prototype, 'value').set
      setter.call(ta, next)
      ta.setSelectionRange(start + 1, start + 1)
      ta.dispatchEvent(new Event('input', { bubbles: true }))
    }

    // Cached chat-area references (see mark()).
    var chatColumnEl = null
    var chatScrollEl = null

    // ---- Hamburger (phones only): expands/collapses the HOST sidebar ----

    function setupDrawer() {
      if (document.getElementById(BURGER_ID)) return
      var burger = document.createElement('button')
      burger.id = BURGER_ID
      burger.setAttribute('aria-label', '菜单')
      burger.setAttribute('type', 'button')
      burger.innerHTML = '<svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" aria-hidden="true"><path d="M3 6h18M3 12h18M3 18h18"/></svg>'
      function toggle() {
        // Expanded? collapse first (aria-label of the host toggle differs by
        // state; probe both), otherwise expand.
        var closeBtn = document.querySelector('button[aria-label="收起侧边栏"], button[aria-label="关闭侧边栏"]')
        if (closeBtn) { closeBtn.click(); return }
        var openBtn = document.querySelector('button[aria-label="打开侧边栏"]')
        if (openBtn) openBtn.click()
      }
      // While the sidebar is open, tapping a conversation item should
      // collapse it (mobile convention). Control buttons (new/search/
      // collapse/workspace menus) keep the sidebar open.
      document.addEventListener('click', function (e) {
        // Clicking any composer control (perm/model/usage/command) opens a
        // popover that may mount late or toggle an always-mounted panel;
        // schedule a clamp scan shortly after the click.
        var btn = e.target.closest('button')
        if (btn) scheduleScan()
        var opened = document.querySelector('[data-mobile-sidebar-open]')
        if (!opened) return
        var slot = opened.querySelector('[data-slot="sidebar"]')
        if (!slot || !slot.contains(e.target)) return
        var label = btn ? (btn.getAttribute('aria-label') || '') : ''
        // "新建会话"（及品牌 logo，共用同一个 aria-label）：host 的
        // startSession 会创建并导航到新会话，但全屏侧边栏不收起的话
        // 用户根本看不到新对话页面 —— 看起来就像点了没反应。点击后
        // 立刻收起侧边栏，直接进入新对话页面。React 的 onClick 挂在
        // root（先于 document 冒泡），所以收起时新会话已在创建中。
        if (/新建会话|New session/.test(label)) {
          var closeBtn = document.querySelector('button[aria-label="收起侧边栏"], button[aria-label="关闭侧边栏"]')
          if (closeBtn) closeBtn.click()
          return
        }
        if (/收起侧边栏|关闭侧边栏|搜索会话|视图选项|添加工作区|的操作/.test(label)) return
        // Only a conversation row collapses the sidebar; clicking a group
        // (project) header keeps it open. The host's tree marks groups with
        // a `projectRow` class and conversations with `sessionRow` (stable
        // semantic suffixes of CSS-module hashes).
        var item = e.target.closest('[role="treeitem"]')
        var isSession = item !== null && /sessionRow/.test(item.className || '')
        if (!isSession) return
        var closeBtn = document.querySelector('button[aria-label="收起侧边栏"]')
        if (closeBtn) closeBtn.click()
      })
      burger.addEventListener('click', toggle)
      var host = document.body || document.documentElement
      host.appendChild(burger)
    }

    // Clamp a popover (permission / model / usage menus) back inside the
    // viewport on phones. Host popovers are anchored to the composer buttons
    // and can be either fixed or absolute; on narrow screens they stick out
    // of the left/right (or bottom) edge. Runs on newly-added nodes (the
    // popover mounts when opened); inline styles survive host re-renders.
    function clampNode(el) {
      if (!el || el.nodeType !== 1) return
      var cs = getComputedStyle(el)
      if (cs.position !== 'fixed' && cs.position !== 'absolute') return
      var r = el.getBoundingClientRect()
      if (r.width < 40 || r.height < 20) return
      var vw = window.innerWidth
      var vh = window.innerHeight
      var overRight = r.right > vw + 4
      var overLeft = r.left < -4
      var overBottom = r.bottom > vh + 4
      if (!overRight && !overLeft && !overBottom) return
      setCss(el, 'maxWidth', (vw - 16) + 'px')
      if (cs.position === 'fixed') {
        if (overRight) { setCss(el, 'left', 'auto'); setCss(el, 'right', '8px') }
        else if (overLeft) { setCss(el, 'right', 'auto'); setCss(el, 'left', '8px') }
        // Re-measure: a wide fixed panel (e.g. the usage panel — ~viewport
        // wide but anchored off-screen) pulled to right:8px can stick out of
        // the LEFT side; shrink its max-width to what actually fits.
        var rf = el.getBoundingClientRect()
        if (rf.right > vw + 1) {
          setCss(el, 'maxWidth', Math.max(120, (vw - 18 - rf.left)) + 'px')
        } else if (rf.left < -1) {
          setCss(el, 'maxWidth', Math.max(120, (rf.right - 18)) + 'px')
        }
      } else {
        // absolute (relative to a composer-rooted wrapper): nudge back in,
        // then re-measure — a wide popover pulled in from one side can still
        // stick out of the other, so shrink its max-width to what fits.
        if (overLeft) { setCss(el, 'left', '8px'); setCss(el, 'right', 'auto') }
        else if (overRight && r.left >= 0) { setCss(el, 'right', '8px'); setCss(el, 'left', 'auto') }
        var r2 = el.getBoundingClientRect()
        if (r2.right > vw + 1) {
          setCss(el, 'maxWidth', Math.max(120, (vw - 18 - r2.left)) + 'px')
        } else if (r2.left < -1) {
          setCss(el, 'maxWidth', Math.max(120, (r2.right - 18)) + 'px')
        }
      }
      if (overBottom) setCss(el, 'maxHeight', (vh - 16) + 'px')
    }

    /** Idempotent inline-style set: no-op when the value already matches, so
     *  repeated scans never rewrite the style attribute (no mutation churn). */
    function setCss(el, prop, value) {
      if (el.style[prop] !== value) el.style[prop] = value
    }

    function clampMutations(mutations) {
      for (var m = 0; m < mutations.length; m++) {
        var added = mutations[m].addedNodes
        for (var i = 0; i < added.length; i++) {
          var node = added[i]
          if (!node || node.nodeType !== 1) continue
          clampNode(node)
          if (node.querySelectorAll) {
            var subs = node.querySelectorAll('div')
            for (var j = 0; j < subs.length; j++) clampNode(subs[j])
          }
        }
      }
    }

    // Some popovers (the usage panel) stay mounted and only toggle display /
    // class — no addedNodes, so a throttled full scan catches them. setTimeout
    // (not rAF) so it still fires on backgrounded tabs, just later.
    var scanTimer = null
    function scheduleScan() {
      if (scanTimer !== null) return
      scanTimer = setTimeout(function () {
        scanTimer = null
        var all = document.querySelectorAll('div')
        for (var i = 0; i < all.length; i++) clampNode(all[i])
      }, 120)
    }

    function apply(ctx) {
      injectStyle()
      setupDrawer()
      mark()
      var observer = new MutationObserver(function (mutations) {
        mark()
        clampMutations(mutations)
        scheduleScan()
      })
      // Narrow attribute observation: only the host's own sidebar-collapse
      // attribute. NOT all attributes and NOT style — our own mark()/clamp()
      // writes must never re-trigger the observer (that was the infinite
      // "Loading plugins..." loop). The usage/perm/model popovers are caught
      // by the click-triggered scan in setupDrawer, not by attribute watchers.
      observer.observe(document.documentElement, {
        childList: true,
        subtree: true,
        attributes: true,
        attributeFilter: ['data-sidebar-collapsed'],
      })
      if (typeof ctx.effect === 'function') {
        ctx.effect(
          () => () => {
            observer.disconnect()
            var style = document.getElementById(STYLE_ID)
            if (style) style.remove()
            var burger = document.getElementById(BURGER_ID)
            if (burger) burger.remove()
            var popup = document.getElementById(INFO_POPUP_ID)
            if (popup) popup.remove()
          },
          'dsh-web-layout-fix: style + DOM marking + hamburger',
        )
      }
    }

    exports.apply = apply
    exports.inject = []
    return module.exports
  },
})
