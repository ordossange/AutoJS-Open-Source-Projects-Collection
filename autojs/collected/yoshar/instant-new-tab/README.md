# Instant New Tab

A tiny Chromium extension (Edge, Chrome, Brave, Vivaldi, ...) that shows any web page you
choose on every new tab, **instantly**.

Most "custom new tab URL" extensions open a blank tab and then redirect to your page, so
you see a flash and wait for the network. This one keeps a saved copy of your page inside
the extension and draws it before the first paint: no redirect, no network wait.

## Features

- **Instant**: the new tab is drawn from a local copy (about 40 ms in testing).
- **Stays up to date**: after the page is shown, it quietly checks your site for changes
  (at most every 5 minutes). Edits appear on your next new tab.
- **Any link**: a setup page opens on install. Change the link anytime from the toolbar popup.
- **Refresh now** button in the popup to pull the latest version on demand.
- **Works offline**: if the site can't be reached, the last saved copy is shown.
- No tracking, no analytics, no remote code. It only contacts the site you choose.

## Install (developer mode)

1. Download or clone this repository.
2. Open `edge://extensions` (or `chrome://extensions`) and turn on **Developer mode**.
3. Click **Load unpacked** and select the repository folder.
4. The setup page opens. Enter your page's link and allow access when the browser asks.
5. Open a new tab. Edge may ask once whether to keep the new tab change: choose **Keep**.

To update, pull the latest changes and click the reload button on the extension's card.

## How it works

| File | Role |
| --- | --- |
| `newtab.html` | The new tab override. `head.js` and `body.js` draw the saved copy before first paint. |
| `auto.js` | Background check for changes after the page is visible. |
| `lib.js` | Downloads the page and its stylesheets, makes relative links absolute, strips scripts, saves to `localStorage`. |
| `setup.html` / `settings.html` | First-run landing page and toolbar popup (shared logic in `ui.js`). |
| `background.js` | Opens the setup page on first install. |

Access to a site is requested only for the link you enter (optional host permissions).

## Limits

- Best for static pages (HTML and CSS). The page's own JavaScript does not run, because
  extensions are not allowed to run scripts downloaded from websites.
- Images, links and web fonts still load from their original sites.
- Only `http://` and `https://` links.

## License

[MIT](LICENSE)
