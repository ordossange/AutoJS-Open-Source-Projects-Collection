// MoneyMe content script.
//   detect(rates, settings) -> reports which currencies/prices are on the page (changes nothing)
//   start(rates, settings)  -> adds a converted-amount badge next to each price
//   stop()                  -> removes all badges
// It never rewrites the page's own text, only inserts small badges, so turning it off is clean
// and frameworks like React keep working.
// Privacy: this script makes NO network requests and sends nothing anywhere. Its only output is
// the summary returned to the extension's own popup.
(() => {
  if (window.__moneyMe) return;

  // ---------- Currency tokens ----------
  // '$' and '¥' are ambiguous and get resolved per page.
  const SYMBOLS = {
    'US$': 'USD', 'U$S': 'USD', 'C$': 'CAD', 'CA$': 'CAD', 'CAN$': 'CAD', 'A$': 'AUD', 'AU$': 'AUD',
    'NZ$': 'NZD', 'S$': 'SGD', 'SG$': 'SGD', 'HK$': 'HKD', 'MX$': 'MXN', 'NT$': 'TWD', 'R$': 'BRL',
    '$': '$', '¥': '¥', '￥': '¥', '€': 'EUR', '£': 'GBP', '₹': 'INR', '円': 'JPY', '₩': 'KRW',
    '₱': 'PHP', '₺': 'TRY', '₽': 'RUB', '₫': 'VND', '฿': 'THB', '₦': 'NGN', '₪': 'ILS', '৳': 'BDT',
    'zł': 'PLN', 'RM': 'MYR', 'Rp': 'IDR', 'Tk': 'BDT',
  };
  const CODES = ['USD', 'EUR', 'GBP', 'INR', 'CAD', 'AUD', 'NZD', 'SGD', 'HKD', 'JPY', 'CNY', 'AED',
    'SAR', 'QAR', 'KWD', 'OMR', 'BHD', 'MYR', 'THB', 'IDR', 'PHP', 'KRW', 'CHF', 'SEK', 'NOK', 'DKK',
    'PLN', 'TRY', 'ZAR', 'BRL', 'MXN', 'PKR', 'LKR', 'NPR', 'RUB', 'TWD', 'VND', 'EGP', 'NGN', 'ILS',
    'CZK', 'HUF', 'BDT', 'UAH', 'KZT', 'RON', 'ARS', 'CLP', 'COP', 'PEN'];
  // Tokens that commonly come AFTER the number with a space ("19,99 €", "100 USD").
  // Others (like $) only count as a suffix when glued to the number ("19.99$"), so
  // "Qty 2 $19.99" isn't read as "2 dollars".
  const SPACED_SUFFIX = [...CODES, '€', 'zł', '円', '₫', '₽', '₺', '৳'];

  const TLD_DOLLAR = [['.ca', 'CAD'], ['.au', 'AUD'], ['.nz', 'NZD'], ['.sg', 'SGD'], ['.hk', 'HKD'],
    ['.mx', 'MXN'], ['.tw', 'TWD']];
  const DOLLAR_CCYS = new Set(['USD', 'CAD', 'AUD', 'NZD', 'SGD', 'HKD', 'MXN', 'TWD']);

  const esc = (s) => s.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
  const alt = (list) => [...list].sort((a, b) => b.length - a.length).map(esc).join('|');
  const TOK = alt([...Object.keys(SYMBOLS), ...CODES]);
  const SUF = alt(SPACED_SUFFIX);
  const NUM = '\\d{1,3}(?:[,.\\u00a0\\u202f\\u2009]\\d{3})+(?:[.,]\\d{1,2})?|\\d+(?:[.,]\\d{1,2})?';
  const SP = '[\\s\\u00a0\\u202f]?';
  // groups: 1 prefix token, 2 prefix number | 3 suffix number, 4 spaced suffix token, 5 glued suffix token
  const PRICE = `(?<![\\p{L}\\d])(${TOK})${SP}(${NUM})(?!\\d)` +
    `|(?<![\\d.,])(${NUM})(?:${SP}(${SUF})|(${TOK}))(?![\\p{L}])`;
  const PRICE_G = new RegExp(PRICE, 'gu');
  const PRICE_FULL = new RegExp(`^(?:${PRICE})$`, 'u');

  const SKIP_TAGS = new Set(['SCRIPT', 'STYLE', 'NOSCRIPT', 'TEXTAREA', 'INPUT', 'SELECT', 'OPTION',
    'TITLE', 'CODE', 'PRE', 'KBD', 'SAMP', 'IFRAME', 'CANVAS']);
  const HIDDEN_SEL = '.a-offscreen,.sr-only,.visually-hidden,.screen-reader-text,.visuallyhidden,[hidden]';

  // ---------- State ----------
  let state = null;      // { rates, target, markup, dollarCcy, yenCcy, page }
  let active = false;
  let summary = null;    // last detect() result, kept while converted
  const textBadges = new Map(); // text node -> { text, badge }
  const elBadges = new Map();   // element    -> { text, badge }
  let observer = null;
  let timer = null;

  // ---------- Parsing ----------
  function parseNumber(raw) {
    let s = raw.replace(/[\s   ]/g, '');
    const dot = s.lastIndexOf('.');
    const comma = s.lastIndexOf(',');
    if (dot > -1 && comma > -1) {
      const dec = dot > comma ? '.' : ',';
      const thou = dec === '.' ? ',' : '.';
      s = s.split(thou).join('').replace(dec, '.');
    } else if (dot > -1 || comma > -1) {
      const parts = s.split(dot > -1 ? '.' : ',');
      // "1,299" / "1.299" / "1,299,000" -> thousands; "19.99" / "19,99" -> decimal
      s = parts.length > 2 || parts[parts.length - 1].length === 3 ? parts.join('') : parts.join('.');
    }
    return parseFloat(s);
  }

  function resolveCurrency(token) {
    const c = SYMBOLS[token] || token;
    if (c === '$') return state.dollarCcy;
    if (c === '¥') return state.yenCcy;
    return c;
  }

  // Returns null if this isn't a usable price; `same` is true when it's already in the target currency.
  function toConversion(m) {
    const token = m[1] || m[4] || m[5];
    const amount = parseNumber(m[2] || m[3]);
    const src = resolveCurrency(token);
    const { rates, target, markup } = state;
    if (!src || !rates[src] || !rates[target] || !isFinite(amount) || amount <= 0) return null;
    const rate = (rates[target] / rates[src]) * (1 + markup / 100);
    return { raw: m[0].trim(), token, src, amount, rate, value: amount * rate, same: src === target };
  }

  function findPrices(text) {
    const out = [];
    for (const m of text.matchAll(PRICE_G)) {
      const c = toConversion(m);
      if (c) out.push(c);
    }
    return out;
  }

  // ---------- Page currency detection ----------
  function detectPageCurrency() {
    const counts = {};
    const add = (c) => {
      c = (c || '').trim().toUpperCase();
      if (/^[A-Z]{3}$/.test(c)) counts[c] = (counts[c] || 0) + 1;
    };
    document.querySelectorAll('meta[property$="price:currency"],meta[itemprop="priceCurrency"],[itemprop="priceCurrency"]')
      .forEach((m) => add(m.getAttribute('content') || m.textContent));
    document.querySelectorAll('script[type="application/ld+json"]').forEach((s) => {
      for (const m of s.textContent.matchAll(/"priceCurrency"\s*:\s*"([A-Za-z]{3})"/g)) add(m[1]);
    });
    let best = null;
    for (const c in counts) if (!best || counts[c] > counts[best]) best = c;
    return best;
  }

  function configure(rateData, settings) {
    const page = detectPageCurrency();
    const host = location.hostname;
    let dollarCcy = 'USD';
    if (settings.dollar && settings.dollar !== 'auto') dollarCcy = settings.dollar;
    else if (page && DOLLAR_CCYS.has(page)) dollarCcy = page;
    else {
      const hit = TLD_DOLLAR.find(([tld]) => host.endsWith(tld));
      if (hit) dollarCcy = hit[1];
    }
    const yenCcy = page === 'CNY' || page === 'JPY' ? page : host.endsWith('.cn') ? 'CNY' : 'JPY';
    state = {
      rates: { ...rateData.rates, [rateData.base || 'USD']: 1 },
      target: settings.target,
      markup: Number(settings.markup) || 0,
      dollarCcy, yenCcy, page,
    };
  }

  // ---------- Output ----------
  function fmt(value, cur) {
    const digits = value >= 100 ? 0 : 2;
    const opts = { minimumFractionDigits: digits, maximumFractionDigits: digits };
    try {
      return new Intl.NumberFormat(undefined, { ...opts, style: 'currency', currency: cur, currencyDisplay: 'narrowSymbol' }).format(value);
    } catch {
      return value.toFixed(digits) + ' ' + cur;
    }
  }

  const BADGE_CSS = `:host{all:initial;display:inline-block;margin-left:.35em;vertical-align:baseline}
    span{display:inline-block;padding:0 .4em;border-radius:.6em;background:#e6f0ff;color:#1652c4;
      font:600 12px/1.5 system-ui,-apple-system,"Segoe UI","Nirmala UI","Noto Sans",sans-serif;white-space:nowrap;cursor:help}
    @media (prefers-color-scheme:dark){span{background:#13305f;color:#a9c8ff}}`;

  // Privacy: the converted amount lives inside a CLOSED shadow root, so the website's own scripts
  // can't read it (and so can't learn which currency you use). Styles are sealed off too.
  function makeBadge(convs) {
    const host = document.createElement('span');
    host.className = 'moneyme-badge';
    const root = host.attachShadow({ mode: 'closed' });
    const style = document.createElement('style');
    style.textContent = BADGE_CSS;
    const b = document.createElement('span');
    b.textContent = '≈ ' + convs.map((c) => fmt(c.value, state.target)).join(' / ');
    const mk = state.markup ? ` incl. ${state.markup}% markup` : '';
    b.title = convs.map((c) =>
      `${c.raw} (${c.src}) → ${fmt(c.value, state.target)} ${state.target}\n1 ${c.src} = ${c.rate.toFixed(4)} ${state.target}${mk}`
    ).join('\n\n');
    root.append(style, b);
    return host;
  }

  const isHidden = (el) => !!el.closest(HIDDEN_SEL) || el.getClientRects().length === 0;
  const normalize = (s) => s.replace(/[\s   ]/g, '');

  // Text of an element with "45<sup>99</sup>" read as "45.99" (common on US shops).
  function elementPriceText(el) {
    let out = '';
    const walker = document.createTreeWalker(el, NodeFilter.SHOW_TEXT);
    for (let n = walker.nextNode(); n; n = walker.nextNode()) {
      const t = normalize(n.nodeValue);
      if (n.parentElement.tagName === 'SUP' && /^\d{2}$/.test(t) && /\d$/.test(out)) out += '.';
      out += t;
    }
    return out;
  }

  function hasWholePriceTextNode(el) {
    const walker = document.createTreeWalker(el, NodeFilter.SHOW_TEXT);
    for (let n = walker.nextNode(); n; n = walker.nextNode()) {
      PRICE_G.lastIndex = 0;
      if (PRICE_G.test(n.nodeValue)) return true;
    }
    return false;
  }

  // ---------- Collecting (read-only) ----------
  // Prices split across several elements, e.g. <span>$</span><span>19</span><span>.99</span>
  function collectSplitPrices() {
    const jobs = [];
    for (const el of document.body.querySelectorAll('*')) {
      const n = el.childElementCount;
      if (n < 1 || n > 8 || SKIP_TAGS.has(el.tagName) || el.dataset.moneymeDone) continue;
      const raw = el.textContent;
      if (raw.length > 40 || !/\d/.test(raw)) continue;
      const text = elementPriceText(el);
      if (!PRICE_FULL.test(text)) continue;
      // Let the innermost matching element (or the text pass) handle it.
      if ([...el.children].some((c) => PRICE_FULL.test(elementPriceText(c)))) continue;
      if ([...el.querySelectorAll('*')].some((d) => d.dataset.moneymeDone)) continue;
      if (el.closest('[data-moneyme-done],.moneyme-badge,svg,[contenteditable="true"]') || isHidden(el)) continue;
      if (hasWholePriceTextNode(el)) continue;
      const conv = toConversion(text.match(PRICE_FULL));
      if (conv) jobs.push({ el, convs: [conv], raw });
    }
    return jobs;
  }

  function collectTextPrices() {
    const jobs = [];
    const walker = document.createTreeWalker(document.body, NodeFilter.SHOW_TEXT, {
      acceptNode(n) {
        if (textBadges.has(n)) return NodeFilter.FILTER_REJECT;
        const v = n.nodeValue;
        if (!v || v.length > 1000 || !/\d/.test(v)) return NodeFilter.FILTER_REJECT;
        const p = n.parentElement;
        if (!p || SKIP_TAGS.has(p.tagName) || p.isContentEditable) return NodeFilter.FILTER_REJECT;
        if (p.closest('.moneyme-badge,[data-moneyme-done],svg')) return NodeFilter.FILTER_REJECT;
        return NodeFilter.FILTER_ACCEPT;
      },
    });
    for (let n = walker.nextNode(); n; n = walker.nextNode()) {
      const convs = findPrices(n.nodeValue);
      if (convs.length && !isHidden(n.parentElement)) jobs.push({ node: n, convs });
    }
    return jobs;
  }

  // ---------- Writing ----------
  function cleanupStale() {
    for (const [node, rec] of textBadges) {
      if (!node.isConnected || node.nodeValue !== rec.text || !rec.badge.isConnected) {
        rec.badge.remove();
        textBadges.delete(node);
      }
    }
    for (const [el, rec] of elBadges) {
      if (!el.isConnected || el.textContent !== rec.text || !rec.badge.isConnected) {
        rec.badge.remove();
        delete el.dataset.moneymeDone;
        elBadges.delete(el);
      }
    }
  }

  function scanAndWrite() {
    if (observer) observer.disconnect(); // don't react to our own changes
    try {
      cleanupStale();
      for (const { el, convs, raw } of collectSplitPrices()) {
        if (convs[0].same) continue;
        const badge = makeBadge(convs);
        el.after(badge);
        el.dataset.moneymeDone = '1';
        elBadges.set(el, { text: raw, badge });
      }
      for (const { node, convs } of collectTextPrices()) {
        const todo = convs.filter((c) => !c.same);
        if (!todo.length) continue;
        const badge = makeBadge(todo);
        node.after(badge);
        textBadges.set(node, { text: node.nodeValue, badge });
      }
    } finally {
      if (observer && active) {
        observer.observe(document.body, { childList: true, subtree: true, characterData: true });
      }
    }
  }

  // ---------- Public API ----------
  window.__moneyMe = {
    get active() { return active; },

    // Look only. Returns a summary for the popup.
    detect(rateData, settings) {
      configure(rateData, settings);
      const all = [
        ...collectSplitPrices().flatMap((j) => j.convs),
        ...collectTextPrices().flatMap((j) => j.convs),
      ];
      const byCcy = {};
      for (const c of all) {
        const e = (byCcy[c.src] ||= { code: c.src, count: 0, sample: c.raw, sampleValue: c.value });
        e.count++;
      }
      const currencies = Object.values(byCcy).sort((a, b) => b.count - a.count);
      return {
        total: all.length,
        convertible: all.filter((c) => !c.same).length,
        currencies,
        usesBareDollar: all.some((c) => c.token === '$'),
        dollarCcy: state.dollarCcy,
        pageCurrency: state.page,
      };
    },

    start(rateData, settings) {
      if (active) this.stop();
      summary = this.detect(rateData, settings); // remembered so the popup can show it later
      active = true;
      observer = new MutationObserver(() => {
        clearTimeout(timer);
        timer = setTimeout(scanAndWrite, 400); // catch prices loaded later (scrolling, filters)
      });
      scanAndWrite();
      return textBadges.size + elBadges.size;
    },

    stop() {
      active = false;
      clearTimeout(timer);
      if (observer) observer.disconnect();
      observer = null;
      document.querySelectorAll('.moneyme-badge').forEach((b) => b.remove());
      document.querySelectorAll('[data-moneyme-done]').forEach((el) => delete el.dataset.moneymeDone);
      textBadges.clear();
      elBadges.clear();
    },

    info() {
      return active ? { count: textBadges.size + elBadges.size, target: state.target, summary } : null;
    },
  };
})();
