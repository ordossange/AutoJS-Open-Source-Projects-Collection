import playwright from "playwright";

// ============================================================
// Configuration — set your 2captcha API key below
// ============================================================
const TWO_CAPTCHA_KEY = "YOUR_2CAPTCHA_API_KEY";
const TARGET_URL = "https://www.google.com/recaptcha/api2/demo";

// ============================================================
// Helper: call 2captcha API
// ============================================================
async function call2Captcha(action, params = {}) {
  const base = "https://2captcha.com";
  const url = action === "in"
    ? `${base}/in.php`
    : `${base}/res.php`;

  const searchParams = new URLSearchParams({
    key: TWO_CAPTCHA_KEY,
    ...params,
  });

  const resp = await fetch(url + "?" + searchParams.toString());
  return resp.text();
}

/**
 * Solve reCAPTCHA v2 via 2captcha.
 * Returns the solution token (g-recaptcha-response value).
 */
async function solveRecaptchaV2(siteKey, pageUrl) {
  // 1. Send the CAPTCHA to 2captcha
  console.log("Sending CAPTCHA to 2captcha...");
  const captchaIdRaw = await call2Captcha("in", {
    method: "userrecaptcha",
    googlekey: siteKey,
    pageurl: pageUrl,
    json: "1",
  });

  const captchaId = JSON.parse(captchaIdRaw);
  if (captchaId.status === 0) {
    throw new Error(`2captcha error: ${captchaId.request}`);
  }
  console.log("CAPTCHA sent, ID:", captchaId.request);

  // 2. Poll for the result
  const requestId = captchaId.request;
  for (let i = 0; i < 60; i++) {
    await new Promise((r) => setTimeout(r, 5000)); // poll every 5 seconds

    const resultRaw = await call2Captcha("res", {
      action: "get",
      id: requestId,
      json: "1",
    });

    const result = JSON.parse(resultRaw);
    if (result.status === 1) {
      console.log("CAPTCHA solved!");
      return result.request;
    }

    if (result.request !== "CAPCHA_NOT_READY") {
      throw new Error(`2captcha error: ${result.request}`);
    }

    console.log("Waiting for solution...");
  }

  throw new Error("Timeout: CAPTCHA was not solved within 5 minutes");
}

// ============================================================
// Main
// ============================================================
try {
  const browser = await playwright.chromium.launch({ headless: false });
  const page = await browser.newPage();
  console.log("Browser launched!");

  // Navigate to Google's reCAPTCHA demo
  await page.goto(TARGET_URL, { waitUntil: "networkidle0" });
  console.log("Navigation completed!");

  // Extract the reCAPTCHA site key
  const siteKey = await page.evaluate(() => {
    const widget = document.querySelector(".g-recaptcha");
    return widget ? widget.getAttribute("data-sitekey") : null;
  });

  if (!siteKey) {
    throw new Error("Could not find reCAPTCHA site key on the page");
  }
  console.log("Found site key:", siteKey);

  // Solve via 2captcha
  const solution = await solveRecaptchaV2(siteKey, TARGET_URL);
  console.log("Solution token received.");

  // Inject the solution into the page
  await page.evaluate((token) => {
    const textarea = document.getElementById("g-recaptcha-response");
    if (textarea) {
      textarea.style.display = "block";
      textarea.value = token;
    }
    // Trigger the callback so Google knows it's solved
    const widget = document.querySelector(".g-recaptcha");
    if (widget && widget.___grecaptcha_cfg) {
      const widgetId = widget.getAttribute("data-widget-id")
        ? parseInt(widget.getAttribute("data-widget-id"))
        : 0;
      const frames = document.querySelectorAll(
        'iframe[src*="recaptcha/api2/anchor"]'
      );
      frames.forEach((frame) => {
        try {
          frame.contentWindow?.postMessage(
            { type: "response", response: token },
            "*"
          );
        } catch (_) {}
      });
    }
  }, solution);

  // Wait a moment for reCAPTCHA to register the solution
  await new Promise((r) => setTimeout(r, 2000));

  // Click the submit button
  await page.click("input[type='submit']");
  console.log("Clicked the submit button!");

  // Wait for result and take a screenshot
  await new Promise((r) => setTimeout(r, 2000));
  await page.screenshot({ path: "./screenshots/2captcha-result.png" });
  console.log("Screenshot saved to ./screenshots/2captcha-result.png");

  await browser.close();
  console.log("Done!");
} catch (e) {
  console.error("Error:", e.message);
  process.exit(1);
}
