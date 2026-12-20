/* Живой захват партии со страницы chess.com. Разметка сайта меняется, поэтому
 * используется несколько запасных селекторов; всё обёрнуто в try/catch. */
(() => {
  'use strict';
  if (window.__chessRecorderLoaded) return;
  window.__chessRecorderLoaded = true;

  const L = self.ChessLib;
  const SCAN_DELAY = 1000;

  const GAME_PATH_RE = /^\/(?:game\/(?:live\/|daily\/)?\d+|live\/game\/\d+|analysis\/game\/(?:live\/|daily\/)?\d+|play\/online)/;
  const LIST_SELECTORS = [
    'wc-simple-move-list', 'wc-vertical-move-list', 'wc-move-list', '.move-list-wrapper-component',
    '.vertical-move-list', '.move-list', '.move-list-component', '.play-controller-moves-container',
  ];
  const NODE_SELECTOR = '[data-ply], .main-line-ply, .node, .white.node, .black.node';
  const NAME_SELECTORS = [
    '[data-test-element="user-tagline-username"]', '.user-username-component', '.cc-user-username-component',
    '.user-tagline-username',
  ];
  const TOP_SELECTORS = ['#board-layout-player-top', '.board-layout-top', '.player-component.player-top', '.player-top'];
  const BOTTOM_SELECTORS = ['#board-layout-player-bottom', '.board-layout-bottom', '.player-component.player-bottom', '.player-bottom'];
  const RESULT_SELECTORS = [
    '.game-over-header-component', '[data-cy="game-over-header"]', '.game-over-modal-container',
    '.board-modal-header-title', '.game-over-modal-content', '.game-over-header-header',
  ];
  const TITLES = /^(?:GM|IM|FM|NM|CM|WGM|WIM|WFM|WCM|WNM)$/i;

  let curId = null;
  let tempKey = newTemp();
  let lastHref = '';
  let lastSig = '';
  let lastMoveCount = 0;
  let timer = null;
  let myName = '';

  function newTemp() { return 'live-' + Date.now(); }

  try {
    chrome.storage.local.get('settings', (r) => { myName = ((r && r.settings && r.settings.username) || '').trim().toLowerCase(); });
    chrome.storage.onChanged.addListener((ch) => {
      if (ch.settings) myName = ((ch.settings.newValue && ch.settings.newValue.username) || '').trim().toLowerCase();
    });
  } catch (_) { /* расширение перезагружено */ }

  const isGamePage = () => GAME_PATH_RE.test(location.pathname);

  // ----- ходы -----
  function findRoot() {
    for (const sel of LIST_SELECTORS) {
      const el = document.querySelector(sel);
      if (el && el.querySelector(NODE_SELECTOR)) return el;
    }
    return document;
  }

  function nodeSan(node) {
    let s = '';
    (function walk(n) {
      for (const c of n.childNodes) {
        if (c.nodeType === 3) s += c.nodeValue;
        else if (c.nodeType === 1) {
          const fig = c.getAttribute && c.getAttribute('data-figurine');
          if (fig) { s += String(fig).toUpperCase(); continue; }
          const cls = typeof c.className === 'string' ? c.className : '';
          if (/time|clock|eval|annotation|comment/i.test(cls)) continue;
          walk(c);
        }
      }
    })(node);
    s = s.replace(/[\s\u00a0\u2026]/g, '').replace(/^\d+\.+/, '').replace(/\./g, '');
    return L.normalizeSan(s);
  }

  function readMoves() {
    const root = findRoot();
    let nodes = Array.from(root.querySelectorAll(NODE_SELECTOR));
    // только «листовые» узлы, не из вариантов анализа
    nodes = nodes.filter((n) => !n.querySelector(NODE_SELECTOR) && !n.closest('.variation, .variations, .variation-ply, .analysis-lines'));
    if (!nodes.length) return [];
    const withPly = nodes.filter((n) => n.hasAttribute('data-ply'));
    if (withPly.length) {
      const byPly = new Map();
      for (const n of withPly) {
        const ply = parseInt(n.getAttribute('data-ply'), 10);
        const san = nodeSan(n);
        if (san && ply > 0 && !byPly.has(ply)) byPly.set(ply, san);
      }
      const plies = Array.from(byPly.keys()).sort((a, b) => a - b);
      // берём непрерывную последовательность с 1-го полухода
      const out = [];
      for (let i = 0; i < plies.length; i++) {
        if (plies[i] !== i + 1) break;
        out.push(byPly.get(plies[i]));
      }
      if (out.length) return out;
    }
    const out = [];
    for (const n of nodes) {
      const san = nodeSan(n);
      if (san) out.push(san);
    }
    return out;
  }

  // ----- игроки, цвет, результат -----
  function cleanName(text) {
    const toks = String(text || '').replace(/\(\s*\d+\s*\)/g, ' ').trim().split(/\s+/).filter((t) => t && !TITLES.test(t));
    return toks[0] || '';
  }
  function nameIn(container) {
    if (!container) return '';
    for (const sel of NAME_SELECTORS) {
      const el = container.querySelector(sel);
      if (el && el.textContent.trim()) return cleanName(el.textContent);
    }
    return '';
  }
  function firstEl(sels) {
    for (const s of sels) { const e = document.querySelector(s); if (e) return e; }
    return null;
  }

  function readPlayers() {
    const board = document.querySelector('wc-chess-board, chess-board, .board');
    const flipped = !!document.querySelector('wc-chess-board.flipped, chess-board.flipped, .board.flipped') ||
      !!(board && board.classList.contains('flipped'));
    const bottomColor = flipped ? 'black' : 'white';
    let top = nameIn(firstEl(TOP_SELECTORS));
    let bottom = nameIn(firstEl(BOTTOM_SELECTORS));
    if (!top || !bottom) {
      const names = [];
      for (const sel of NAME_SELECTORS) {
        document.querySelectorAll(sel).forEach((el) => { const n = cleanName(el.textContent); if (n && !names.includes(n)) names.push(n); });
        if (names.length >= 2) break;
      }
      top = top || names[0] || '';
      bottom = bottom || names[1] || '';
    }
    const white = bottomColor === 'white' ? bottom : top;
    const black = bottomColor === 'white' ? top : bottom;
    let userColor = '';
    if (myName && (white || black)) {
      if (white.toLowerCase() === myName) userColor = 'white';
      else if (black.toLowerCase() === myName) userColor = 'black';
    } else if (!myName && board) {
      userColor = bottomColor; // догадка: свой цвет внизу доски
    }
    return { white, black, userColor };
  }

  function parseResultText(text, userColor) {
    const t = String(text || '').toLowerCase();
    if (/white won|белые победили|победа белых|белые выиграли/.test(t)) return '1-0';
    if (/black won|чёрные победили|черные победили|победа чёрных|победа черных|чёрные выиграли|черные выиграли/.test(t)) return '0-1';
    if (/draw|ничья|ничью/.test(t)) return '1/2-1/2';
    const win = /you won|вы победили|вы выиграли/.test(t);
    const loss = /you lost|вы проиграли/.test(t);
    if ((win || loss) && userColor) return win === (userColor === 'white') ? '1-0' : '0-1';
    return '';
  }

  function readResult(userColor) {
    for (const sel of RESULT_SELECTORS) {
      const el = document.querySelector(sel);
      if (!el) continue;
      const text = (el.innerText || el.textContent || '').trim().slice(0, 200);
      const r = parseResultText(text, userColor);
      if (r) return { result: r, resultText: text.replace(/\s+/g, ' ') };
    }
    for (const el of document.querySelectorAll('.game-result, [class*="game-result"]')) {
      const t = (el.textContent || '').trim();
      if (/^(1-0|0-1|1\/2-1\/2)$/.test(t)) return { result: t, resultText: t };
    }
    return { result: '', resultText: '' };
  }

  // ----- основной цикл -----
  function cleanUrl() { return location.origin + location.pathname; }

  function scan() {
    timer = null;
    try {
      if (!isGamePage()) return;
      const moves = readMoves();
      if (!moves.length) return;
      if (!curId && moves.length < lastMoveCount) tempKey = newTemp(); // новая партия на /play/online
      lastMoveCount = moves.length;
      const p = readPlayers();
      const r = readResult(p.userColor);
      const payload = {
        type: 'live', gameId: curId, tempKey, url: cleanUrl(), moves,
        white: p.white, black: p.black, userColor: p.userColor,
        result: r.result, resultText: r.resultText, updatedAt: Date.now(),
      };
      const sig = JSON.stringify([curId, tempKey, moves, p.white, p.black, p.userColor, r.result]);
      if (sig === lastSig) return;
      lastSig = sig;
      chrome.runtime.sendMessage(payload, () => { void chrome.runtime.lastError; });
    } catch (_) { /* расширение перезагружено или разметка неожиданная */ }
  }

  function schedule() {
    if (timer == null) timer = setTimeout(scan, SCAN_DELAY); // throttle: часы на странице тикают постоянно
  }

  function onUrlChange() {
    const id = L.gameIdFromUrl(location.href);
    if ((id && curId && id !== curId) || (!id && curId)) {
      tempKey = newTemp(); lastMoveCount = 0;
    }
    curId = id;
    lastSig = '';
    schedule();
  }

  function init() {
    lastHref = location.href;
    onUrlChange();
    new MutationObserver(() => { if (isGamePage()) schedule(); })
      .observe(document.documentElement, { childList: true, subtree: true, characterData: true });
    setInterval(() => {
      if (location.href !== lastHref) { lastHref = location.href; onUrlChange(); }
    }, 1000);
    // история SPA
    for (const m of ['pushState', 'replaceState']) {
      const orig = history[m];
      history[m] = function () { const r = orig.apply(this, arguments); setTimeout(() => { if (location.href !== lastHref) { lastHref = location.href; onUrlChange(); } }, 0); return r; };
    }
    window.addEventListener('popstate', () => { lastHref = location.href; onUrlChange(); });
  }

  init();
})();
