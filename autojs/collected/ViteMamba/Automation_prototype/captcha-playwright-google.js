import playwright from "playwright-core";
import "dotenv/config";

const token = process.env.BROWSERLESS_TOKEN || process.env.Browser_less_key;
if (!token) {
  console.error("Error: BROWSERLESS_TOKEN not found in .env file");
  process.exit(1);
}

const pwEndpoint =
  `wss://production-sfo.browserless.io/stealth?token=${token}&proxy=residential&proxyCountry=us&timeout=60000`;

try {
  const browser = await playwright.chromium.connectOverCDP(pwEndpoint);
  const context = browser.contexts()[0];
  const page = context.pages()[0];
  const cdp = await page.context().newCDPSession(page);
  console.log("Page and CDP session created!");

  // Listen for captcha detection (just for logging)
  cdp.on("Browserless.captchaFound", () => {
    console.log("Captcha detected on page!");
  });

  console.log("Set up the Captcha listener.");

  // Navigate to Google's own reCAPTCHA demo
  await page.goto("https://www.google.com/recaptcha/api2/demo", {
    waitUntil: "load",
    timeout: 60000,
  });
  console.log("Navigation to Google reCAPTCHA demo page completed...");

  // Wait a moment for reCAPTCHA to fully render, then solve it fresh
  await new Promise((r) => setTimeout(r, 2000));
  console.log("Solving captcha...");
  const { solved, error } = await cdp.send("Browserless.solveCaptcha");
  console.log({ solved, error });

  // Submit form and wait for navigation/result
  await Promise.all([
    page.waitForNavigation({ waitUntil: "load", timeout: 15000 }).catch(() => {}),
    page.click("input[type='submit']"),
  ]);
  console.log("Submitted the form!");

  // Read result
  const resultText = await page.evaluate(() => document.body.innerText);
  console.log("Server response:", resultText);

  await page.screenshot({ path: "./screenshots/google-demo.png" });
  console.log("Screenshot saved to ./screenshots/google-demo.png");

  await browser.close();
} catch (e) {
  console.error(e);
  process.exit(1);
}
