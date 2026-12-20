# MoneyMe: currency converter for any web page

A Chrome extension that detects the prices on the page you're viewing and converts them to the currency you choose: taka, ruble, euro, anything.

`$19.99` becomes `$19.99 ≈ ৳2,488` (or `≈ 1 863 ₽`, `≈ €17.79`, …)

## Install (developer mode, about 1 minute)

1. Open `chrome://extensions` in Chrome.
2. Turn on **Developer mode** (top-right switch).
3. Click **Load unpacked** and choose this `moneyMe` folder.
4. Pin the extension: click the puzzle-piece icon in the toolbar, then the pin next to **MoneyMe**.

## Use

1. On any page with prices, click the **MoneyMe** icon or press **Alt+Shift+M**.
2. The panel shows the currency it **detected** on the page (e.g. `USD`) → the currency to **convert to**. Click the right-hand box to choose a different one. Your choice is remembered, so you only pick it once.
3. Press **Convert prices**. The first time on a site, Chrome asks you to allow MoneyMe on **that one site**. Allow it, and a badge with the converted amount appears next to each price. The toolbar icon shows how many were converted.
4. **It stays on for that site.** Every other page you open on it (other products, search results, the cart) converts automatically, with no clicking, even after restarting Chrome.
5. To stop, open the panel and press **Turn off for ‹site›**. The badges disappear and MoneyMe gives the site access back.

If you deny Chrome's prompt, MoneyMe still converts the current page, just not the next ones.

If the panel can't find anything to convert, it says so:
- **No prices found on this page**: you may not be on a shopping page, or prices are still loading. Use **Scan again**.
- **Can't read this page**: Chrome blocks extensions on `chrome://` pages, the Web Store and the new-tab page.

Extra options in the panel:
- **"$" here means**: appears when a page uses a bare `$`, so you can say whether it's USD, CAD, AUD, etc.
- **Bank markup %**: add your card's foreign-exchange fee so the result matches what you'll actually pay.

## Privacy & security

MoneyMe collects **nothing**.

| | |
|---|---|
| **Network** | The only request is a plain download of the public USD rate table from `open.er-api.com` (fallback: `cdn.jsdelivr.net`). It's sent with no cookies, no referrer and no page data. Prices, URLs, page content and settings never leave your computer. The content script makes no network requests at all. |
| **Storage** | Your settings (target currency, markup, "$" choice) and the cached rate table live in `chrome.storage.local`, on this device only. Nothing goes to Chrome Sync or any server. |
| **Permissions** | `activeTab` (the extension can only see a tab after you click its icon there), `scripting` (to run the price finder) and `storage`. Nothing is granted at install. Site access is requested **one site at a time**, only when you press Convert there, through Chrome's own prompt. It's handed back when you turn the site off. You can also review or revoke sites at any time in `chrome://extensions` → MoneyMe → Details → Site access. There's no access to history, tabs, cookies or downloads. |
| **Lock-down** | A strict Content Security Policy: extension pages can only load their own files and can only connect to the two rate hosts. No remote code, no `eval`, no `innerHTML`, no analytics. |
| **Untrusted input** | Page text is read as plain text only. Downloaded rates are validated (3-letter codes, positive numbers) before use. Stored settings are re-validated on every read. |
| **Hidden from websites** | Converted amounts are drawn inside a *closed* shadow DOM, so the website's own scripts can't read them or learn which currency you use. |

## How it works

| File | Job |
|---|---|
| `manifest.json` | Manifest V3 with minimal permissions and a strict CSP. |
| `popup.html/css/js` | The panel: detect → choose currency → convert / revert, and error states. |
| `content.js` | The price finder. `detect()` reports the prices it finds without changing anything; `start()` adds badges; `stop()` removes them. |
| `auto.js` | Runs with `content.js` on every page of sites you turned on, and converts automatically using your saved settings. |
| `sites.js` | The list of sites you turned on. It keeps Chrome's registered content script matched to exactly those sites (and only ones still permitted). |
| `rates.js` | Fetches and validates rates, caches them for 6 hours (works offline with the last saved rates), and stores settings. |
| `background.js` | Hands rates and settings to `auto.js`, shows the toolbar count, and keeps the site list in sync if you revoke access in Chrome. |
| `icons/` | `logo.svg` and `logo-small.svg` (price tag with exchange arrows), rendered to PNGs. |

**Currency detection order:** explicit codes and symbols (`US$`, `C$`, `EUR`, `€`, `£`, `₹`, `₽`, `৳` …) → the shop's own product data (`priceCurrency`, `og:price:currency`) → the site's domain (`.ca` = CAD, `.com.au` = AUD …) → USD.
It handles `1,234.56` and `1.234,56` number styles, split prices like Amazon's `$` `45` `.99`, and superscript cents.

## Testing

```bash
python -m http.server 8765
```

- `http://127.0.0.1:8765/test/popup-harness.html`: the real popup next to a test page, using a stand-in for the `chrome` APIs (it throws if anything tries to use Chrome Sync). Switch between the demo shop, a page with no prices and a restricted page.
- `http://127.0.0.1:8765/test/demo.html?selftest`: runs the price finder directly on the demo shop.

## Known limits

- Prices drawn inside images, canvas or cross-site iframes can't be read.
- When several prices share one line of text, they share one badge (`≈ ৳3,734 / ৳2,489`).
- Rates are mid-market. Use the markup setting to match your bank.
