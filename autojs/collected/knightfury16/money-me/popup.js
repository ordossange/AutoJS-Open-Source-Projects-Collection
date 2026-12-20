import { getRates, getSettings, saveSettings } from './rates.js';
import { sitePattern, siteName, isSiteOn, addSite, removeSite } from './sites.js';

const $ = (id) => document.getElementById(id);
const POPULAR = ['USD', 'EUR', 'GBP', 'BDT', 'INR', 'PKR', 'RUB', 'CNY', 'JPY', 'AED', 'SAR', 'CAD', 'AUD',
  'SGD', 'MYR', 'TRY', 'KRW', 'BRL', 'MXN', 'CHF'];
const DOLLARS = ['USD', 'CAD', 'AUD', 'NZD', 'SGD', 'HKD', 'MXN', 'TWD'];

let names = null;
try { names = new Intl.DisplayNames(['en'], { type: 'currency' }); } catch { /* old browser */ }
const nameOf = (c) => { try { return names?.of(c) || c; } catch { return c; } };

let tab = null;
let rates = null;
let settings = null;
let summary = null;
let active = false;
let pattern = null;   // this site, e.g. "https://www.shop.com/*"
let siteOn = false;   // auto-convert is on for this site

// ---------- helpers ----------
async function inPage(func, args = []) {
  const [res] = await chrome.scripting.executeScript({ target: { tabId: tab.id }, func, args });
  return res?.result;
}

function fmt(value, cur) {
  const digits = value >= 100 ? 0 : 2;
  try {
    return new Intl.NumberFormat(undefined, {
      style: 'currency', currency: cur, currencyDisplay: 'narrowSymbol',
      minimumFractionDigits: digits, maximumFractionDigits: digits,
    }).format(value);
  } catch {
    return value.toFixed(digits) + ' ' + cur;
  }
}

function ago(ts) {
  const h = Math.round((Date.now() - ts) / 3600e3);
  if (h < 1) return 'just now';
  if (h < 48) return `${h}h ago`;
  return `${Math.round(h / 24)} days ago`;
}

function show(which) {
  for (const id of ['loading', 'error', 'ready']) $(id).hidden = id !== which;
}

function showError(title, text, actionLabel = 'Scan again', action = scan) {
  $('errTitle').textContent = title;
  $('errText').textContent = text;
  $('errAction').textContent = actionLabel;
  $('errAction').onclick = action;
  $('errAction').hidden = !actionLabel;
  show('error');
}

function rateFooter() {
  if (!rates) return;
  $('rateInfo').textContent = `Rates: ${rates.source} · updated ${ago(rates.updated)}` +
    (rates.stale ? ' (offline)' : '');
}

// ---------- setup ----------
// Security: all UI is built with DOM APIs + textContent; nothing is ever parsed as HTML.
const option = (value, text) => Object.assign(document.createElement('option'), { value, textContent: text });
function group(label, codes) {
  const g = Object.assign(document.createElement('optgroup'), { label });
  g.append(...codes.map((c) => option(c, `${c} · ${nameOf(c)}`)));
  return g;
}

function fillTargets() {
  const codes = Object.keys(rates.rates).filter((c) => /^[A-Z]{3}$/.test(c)).sort();
  const popular = POPULAR.filter((c) => codes.includes(c));
  const rest = codes.filter((c) => !POPULAR.includes(c));
  $('target').replaceChildren(group('Popular', popular), group('All currencies', rest));
  $('target').value = settings.target;
  showTarget();
}

function showTarget() {
  $('tgtCode').textContent = settings.target;
  $('tgtName').textContent = nameOf(settings.target);
}

function fillDollar() {
  const auto = /^[A-Z]{3}$/.test(summary.dollarCcy) ? summary.dollarCcy : 'USD';
  $('dollar').replaceChildren(
    option('auto', `Auto (${auto})`),
    ...DOLLARS.map((c) => option(c, `${c} · ${nameOf(c)}`)),
  );
  $('dollar').value = settings.dollar;
}

// ---------- main flow ----------
async function scan() {
  show('loading');
  try {
    await chrome.scripting.executeScript({ target: { tabId: tab.id }, files: ['content.js'] });
  } catch {
    showError(
      "Can't read this page",
      'Chrome doesn\'t let extensions run on browser pages (chrome://, the Web Store, the new-tab page) ' +
      'or local files. Open a shopping or product page and try again.',
      null,
    );
    return;
  }

  active = await inPage(() => window.__moneyMe.active);
  summary = active
    ? await inPage(() => window.__moneyMe.info().summary)
    : await inPage((r, s) => window.__moneyMe.detect(r, s), [rates, settings]);
  render();
}

function render() {
  if (!summary || summary.total === 0) {
    showError(
      'No prices found on this page',
      "MoneyMe couldn't find any prices here. You may not be on a product or shopping page, " +
      'or the prices may still be loading. Open a page with prices and scan again.',
    );
    return;
  }

  const [main, ...others] = summary.currencies;
  $('srcCode').textContent = main.code;
  $('srcName').textContent = nameOf(main.code);

  const plural = (n) => `${n} price${n === 1 ? '' : 's'}`;
  let found = `${plural(summary.total)} found`;
  if (others.length) found += ' · also ' + others.map((o) => `${o.code} (${o.count})`).join(', ');
  $('found').textContent = found;

  const r = (rates.rates[settings.target] / rates.rates[main.code]) * (1 + (Number(settings.markup) || 0) / 100);
  $('example').replaceChildren(
    `${main.sample} → `,
    Object.assign(document.createElement('b'), { textContent: fmt(main.sampleValue, settings.target) }),
    document.createElement('br'),
    Object.assign(document.createElement('small'), {
      textContent: `1 ${main.code} = ${r.toFixed(r < 1 ? 4 : 2)} ${settings.target}` +
        (settings.markup ? ` (incl. ${settings.markup}% markup)` : ''),
    }),
  );

  $('dollarRow').hidden = !summary.usesBareDollar;
  if (summary.usesBareDollar) fillDollar();

  const nothingToDo = summary.convertible === 0;
  $('notice').hidden = !nothingToDo;
  $('notice').textContent = nothingToDo ? `All prices on this page are already in ${settings.target}.` : '';

  $('done').hidden = !active;
  const btn = $('convert');
  const site = pattern ? siteName(pattern) : null;
  if (active) {
    $('done').textContent = siteOn
      ? `✓ On for ${site}. Every page you open there is converted to ${settings.target}.`
      : `✓ This page is shown in ${settings.target} (this page only, since site access wasn't allowed).`;
    btn.textContent = siteOn ? `Turn off for ${site}` : 'Revert to original prices';
    btn.classList.add('revert');
    btn.disabled = false;
  } else {
    btn.textContent = `Convert prices to ${settings.target}`;
    btn.classList.remove('revert');
    btn.disabled = nothingToDo;
  }
  $('siteHint').hidden = active || !site || nothingToDo;
  $('siteHint').textContent = site
    ? `MoneyMe will keep converting on ${site} until you turn it off. Chrome will ask once to allow access to this site only.`
    : '';
  $('markup').value = settings.markup;
  show('ready');
}

// Called straight from the button click, so Chrome's permission prompt is allowed to appear.
async function turnOn() {
  if (pattern && !siteOn) {
    // Chrome's permission prompt can close this popup. Leave a note so the background worker
    // can finish turning the site on if that happens. (Not awaited: the prompt must open
    // straight from the click.)
    chrome.storage.local.set({ moneyme_pending: { pattern, tabId: tab.id, at: Date.now() } });
    let granted = false;
    try { granted = await chrome.permissions.request({ origins: [pattern] }); } catch { /* denied */ }
    if (granted) {
      await addSite(pattern);
      siteOn = true;
    }
  }
  await convert();
}

async function convert() {
  const n = await inPage((r, s) => window.__moneyMe.start(r, s), [rates, settings]);
  active = true;
  summary = await inPage(() => window.__moneyMe.info().summary);
  await chrome.action.setBadgeBackgroundColor({ tabId: tab.id, color: '#2563eb' });
  await chrome.action.setBadgeText({ tabId: tab.id, text: n > 999 ? '999+' : String(n) });
  render();
}

async function revert() {
  if (siteOn) {
    await removeSite(pattern); // stops auto-convert and gives the site access back
    siteOn = false;
  }
  await inPage(() => window.__moneyMe.stop());
  active = false;
  await chrome.action.setBadgeText({ tabId: tab.id, text: '' });
  summary = await inPage((r, s) => window.__moneyMe.detect(r, s), [rates, settings]);
  render();
}

// A setting changed: remember it, then refresh the preview (and the page, if already converted).
async function applySettings(patch) {
  settings = await saveSettings(patch);
  showTarget();
  if (active) await convert();
  else {
    summary = await inPage((r, s) => window.__moneyMe.detect(r, s), [rates, settings]);
    render();
  }
}

async function loadRates(force = false) {
  try {
    rates = await getRates({ force });
    rateFooter();
    return true;
  } catch {
    $('rateInfo').textContent = 'Rates unavailable';
    showError(
      "Couldn't load exchange rates",
      'Check your internet connection and try again.',
      'Try again',
      init,
    );
    return false;
  }
}

async function init() {
  show('loading');
  [tab] = await chrome.tabs.query({ active: true, currentWindow: true });
  pattern = sitePattern(tab.url || '');
  siteOn = await isSiteOn(pattern);
  settings = await getSettings();
  await saveSettings({}); // remember the first-run guess so it stays put
  if (!(await loadRates())) return;
  fillTargets();
  await scan();
}

$('convert').addEventListener('click', () => (active ? revert() : turnOn()));
$('target').addEventListener('change', (e) => applySettings({ target: e.target.value }));
$('dollar').addEventListener('change', (e) => applySettings({ dollar: e.target.value }));
$('markup').addEventListener('change', (e) =>
  applySettings({ markup: Math.min(50, Math.max(0, Number(e.target.value) || 0)) }));
$('refresh').addEventListener('click', async () => {
  if (await loadRates(true)) await (active ? convert() : scan());
});

init();
