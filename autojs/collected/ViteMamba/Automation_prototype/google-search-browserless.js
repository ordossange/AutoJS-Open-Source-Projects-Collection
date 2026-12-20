import playwright from "playwright-core";
import "dotenv/config";

// ============================================================
// Google Search via Browserless (auto-solves captchas)
// ------------------------------------------------------------
// Usage:
//   node google-search-browserless.js
//   SET SEARCH_QUERY="who is the president of Bangladesh" && node google-search-browserless.js
//
// The browser runs in the cloud (Browserless) with solveCaptchas=true,
// so if Google shows a captcha / "unusual traffic" page, it gets
// solved automatically and the search continues.
// ============================================================

const token = process.env.BROWSERLESS_TOKEN || process.env.Browser_less_key;
if (!token) {
  console.error("Error: BROWSERLESS_TOKEN not found in .env file");
  process.exit(1);
}

const pwEndpoint =
  `wss://production-sfo.browserless.io/stealth?token=${token}&proxy=residential&proxyCountry=us&solveCaptchas=true&timeout=60000`;

const SEARCH_QUERY = process.env.SEARCH_QUERY || "who is the president of Bangladesh";

try {
  // 1. Connect to the cloud browser with captcha auto-solving enabled
  const browser = await playwright.chromium.connectOverCDP(pwEndpoint);
  const context = browser.contexts()[0];
  const page = context.pages()[0];
  const cdp = await page.context().newCDPSession(page);
  console.log("Connected to Browserless (auto-solve captchas enabled)");

  // 2. Listen for the auto-solved captcha event (non-blocking)
  let captchaWasSolved = false;
  cdp.on("Browserless.captchaAutoSolved", (data) => {
    captchaWasSolved = true;
    console.log("[Captcha] Auto-solved by Browserless:", JSON.stringify(data));
  });

  // 3. Go to Google
  console.log("Navigating to https://www.google.com ...");
  await page.goto("https://www.google.com", { waitUntil: "load", timeout: 60000 });

  // 4. Handle the Google consent page if it appears (different regions/locales)
  if (page.url().includes("consent.google.com")) {
    console.log("Consent page detected - accepting...");
    await page
      .getByRole("button", { name: /accept all|i agree|agree/i })
      .first()
      .click({ timeout: 10000 })
      .catch(() => console.log("Could not find consent button, continuing..."));
    await page.waitForLoadState("load").catch(() => {});
  }
  console.log("Google loaded:", page.url());

  // 5. Type the search query and press Enter
  console.log(`Searching for: "${SEARCH_QUERY}"`);
  await page.fill("textarea[name='q'], input[name='q']", SEARCH_QUERY);
  await page.keyboard.press("Enter");

  // 6. Wait for results - or detect that Google threw a captcha at us
  try {
    await page.waitForSelector("h3", { timeout: 30000 });
    console.log("Search results loaded!");
  } catch {
    const bodyText = await page.evaluate(() => document.body.innerText);
    if (/unusual traffic|recaptcha|not a robot|captcha/i.test(bodyText)) {
      console.log(
        "[Captcha] Google showed a captcha - waiting for Browserless to auto-solve it..."
      );
      await page.waitForSelector("h3", { timeout: 120000 });
      console.log("Captcha solved - search results loaded!");
    } else {
      throw new Error(
        "Search results did not load. Page text: " + bodyText.slice(0, 300)
      );
    }
  }

  // 7. Extract the top results (title + link + snippet)
  const results = await page.evaluate(() =>
    [...document.querySelectorAll("#search h3")]
      .slice(0, 5)
      .map((h3) => {
        const link = h3.closest("a");
        return {
          title: h3.innerText,
          url: link ? link.href : null,
          snippet: link?.parentElement?.innerText?.slice(0, 200) || null,
        };
      })
  );

  console.log("\n=== Top search results ===");
  results.forEach((r, i) => {
    console.log(`${i + 1}. ${r.title}`);
    console.log(`   ${r.url}`);
    if (r.snippet) console.log(`   ${r.snippet}`);
  });
  if (captchaWasSolved) {
    console.log("\nNote: a captcha was auto-solved by Browserless during this search.");
  }

  // 8. Screenshot proof
  await page.screenshot({ path: "./screenshots/google-search-browserless.png" });
  console.log("\nScreenshot saved to ./screenshots/google-search-browserless.png");

  await browser.close();
  console.log("Done!");
} catch (e) {
  console.error(e);
  process.exit(1);
}
