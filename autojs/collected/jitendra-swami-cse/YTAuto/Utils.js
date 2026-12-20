// ---------- Utility ----------

function randomSleep(min, max) {
  min = min || 2000;
  max = max || 3000;
  sleep(Math.floor(Math.random() * (max - min + 1)) + min);
}

// ---------- Polling ----------

function poll(action, verify, retryTimeGap, timeout, maxAttempts) {
  retryTimeGap = retryTimeGap || 1000;
  timeout = timeout || 30000;
  maxAttempts = maxAttempts || Infinity;

  let startTime = Date.now();
  let attempts = 0;

  while (Date.now() - startTime < timeout && attempts < maxAttempts) {
    attempts++;

    let actionResult = action();

    log("Poll attempt " + attempts + " | action = " + actionResult);

    if (verify()) {
      log("Poll successful after " + attempts + " attempt(s)");

      return true;
    }

    if (Date.now() - startTime < timeout && attempts < maxAttempts) {
      sleep(retryTimeGap);
    }
  }

  log("Poll failed after " + attempts + " attempt(s)");

  return false;
}

module.exports = {
  randomSleep,
  poll,
};
