import playwright from "playwright-core";
import "dotenv/config";

const token = process.env.BROWSERLESS_TOKEN || process.env.Browser_less_key;
if (!token) {
  console.error("Error: BROWSERLESS_TOKEN not found in .env file");
  process.exit(1);
}

const pwEndpoint =
  `wss://production-sfo.browserless.io/stealth?token=${token}&proxy=residential&proxyCountry=us&solveCaptchas=true&timeout=60000`;

try {
  const browser = await playwright.chromium.connectOverCDP(pwEndpoint);
  const context = browser.contexts()[0];
  const page = context.pages()[0];
  const cdp = await page.context().newCDPSession(page);
  console.log("Page and CDP session created!");

  // Auto-solve: just wait for the auto-solved event
  const captchaSolved = new Promise((resolve) => {
    cdp.on("Browserless.captchaAutoSolved", (data) => {
      console.log("Captcha auto-solved!");
      resolve(data);
    });
  });
  console.log("Set up the auto-solve Captcha listener.");

  // Navigate to Google's own reCAPTCHA demo
  await page.goto("https://accounts.hcaptcha.com/demo", {
    waitUntil: "load",
    timeout: 60000,
  });
  console.log("Navigation to Google reCAPTCHA demo page completed...");

  const result = await captchaSolved;
  console.log("Auto-solve result:", result);

  // Click the "Submit" button on Google's demo page
  await page.click("input[type='submit']");
  console.log("Clicked the submit button...");

  // Wait for navigation to the result page
  await page.waitForLoadState("load", { timeout: 15000 }).catch(() => {});
  // Read the result text from the page
  const resultText = await page.evaluate(() => document.body.innerText);
  console.log("Result page text:", resultText);
  await page.screenshot({ path: "./screenshots/google-demo-auto.png" });
  console.log("Screenshot saved to ./screenshots/google-demo-auto.png");

  await browser.close();
} catch (e) {
  console.error(e);
  process.exit(1);
}
