/**
 * Android AutoX.js / Auto.js helper for WeCom teaching evaluation pages.
 *
 * How to use:
 * 1. Install AutoX.js on Android.
 * 2. Enable Accessibility permission for AutoX.js.
 * 3. Open WeCom and navigate to the evaluation list page.
 * 4. Run this script from AutoX.js.
 *
 * Notes:
 * - This script relies on visible text such as "评价", "很好", "提交".
 * - It does not bypass login, captcha, or app security.
 * - Start with DRY_RUN = true to verify the flow.
 */

"auto";

// --------------------
// User configuration
// --------------------

// Safety switch. true means the script opens forms and selects options, but does
// not click the final save/submit button.
var DRY_RUN = true;

// How many items to process on each page.
var ITEMS_PER_PAGE = 11;

// How many pages to process from the current page.
var MAX_PAGES = 1;

// Choices to click in each form. The observed theory-course form includes:
// Q1-Q9: 很好 / 好 / 一般 / 差
// Q10: 强烈推荐 / 推荐 / 不确定 / 不推荐
// Q11: 最满意课堂 / 最不满意课堂 / 都不推荐
var CHOICE_TEXTS = ["很好", "强烈推荐", "最满意课堂"];

// Which button to use after filling a form. Change to "暂时保存" if preferred.
var FINISH_BUTTON_TEXT = "提交";

// Text on the list page.
var EVALUATE_TEXT = "评价";
var REFRESH_DESC_OR_TEXT = "刷新";

// Timing.
var OPEN_FORM_WAIT_MS = 1500;
var AFTER_FINISH_WAIT_MS = 2500;
var AFTER_REFRESH_WAIT_MS = 1500;
var AFTER_PAGE_WAIT_MS = 2000;


// --------------------
// Helpers
// --------------------

function logStep(message) {
    toast(message);
    console.log(message);
}

function clickFirstByText(label, timeoutMs) {
    var node = text(label).findOne(timeoutMs || 1000);
    if (!node) {
        return false;
    }
    return clickNode(node);
}

function clickNode(node) {
    if (!node) {
        return false;
    }
    var clickable = node;
    while (clickable && !clickable.clickable()) {
        clickable = clickable.parent();
    }
    if (clickable) {
        return clickable.click();
    }
    var bounds = node.bounds();
    return click(bounds.centerX(), bounds.centerY());
}

function clickAllVisibleByText(label) {
    var nodes = text(label).find();
    var clicked = 0;
    for (var i = 0; i < nodes.length; i++) {
        if (clickNode(nodes[i])) {
            clicked += 1;
            sleep(80);
        }
    }
    return clicked;
}

function scrollDown() {
    var width = device.width;
    var height = device.height;
    swipe(width * 0.5, height * 0.78, width * 0.5, height * 0.28, 450);
    sleep(500);
}

function scrollToBottom(maxScrolls) {
    for (var i = 0; i < maxScrolls; i++) {
        scrollDown();
    }
}

function clickRefresh() {
    var node = desc(REFRESH_DESC_OR_TEXT).findOne(800) || text(REFRESH_DESC_OR_TEXT).findOne(800);
    if (node && clickNode(node)) {
        return true;
    }

    // Fallback: click near the common browser refresh location in WeCom.
    // Adjust this if your phone layout differs.
    return click(device.width * 0.16, device.height * 0.075);
}

function openFirstEvaluation() {
    var nodes = text(EVALUATE_TEXT).find();
    for (var i = 0; i < nodes.length; i++) {
        var node = nodes[i];
        if (node.visibleToUser && !node.visibleToUser()) {
            continue;
        }
        if (clickNode(node)) {
            return true;
        }
    }
    return false;
}

function fillCurrentForm() {
    var totalClicked = 0;
    for (var round = 0; round < 8; round++) {
        for (var i = 0; i < CHOICE_TEXTS.length; i++) {
            totalClicked += clickAllVisibleByText(CHOICE_TEXTS[i]);
        }
        scrollDown();
    }

    // Some forms are already at bottom after the loop; this extra pass catches
    // recommendation options that appear near the end.
    for (var j = 0; j < CHOICE_TEXTS.length; j++) {
        totalClicked += clickAllVisibleByText(CHOICE_TEXTS[j]);
    }

    return totalClicked;
}

function finishForm() {
    if (DRY_RUN) {
        logStep("DRY_RUN enabled: not clicking " + FINISH_BUTTON_TEXT);
        return true;
    }
    if (!clickFirstByText(FINISH_BUTTON_TEXT, 2000)) {
        logStep("Could not find finish button: " + FINISH_BUTTON_TEXT);
        return false;
    }
    return true;
}

function clickNextPage(pageNumber) {
    return clickFirstByText(String(pageNumber), 1500);
}


// --------------------
// Main flow
// --------------------

auto.waitFor();
console.show();
logStep("Auto evaluation helper started. DRY_RUN=" + DRY_RUN);

for (var page = 1; page <= MAX_PAGES; page++) {
    logStep("Processing page " + page + "/" + MAX_PAGES);

    for (var item = 1; item <= ITEMS_PER_PAGE; item++) {
        logStep("Finding " + EVALUATE_TEXT + " item " + item + "/" + ITEMS_PER_PAGE);

        if (!openFirstEvaluation()) {
            logStep("No visible " + EVALUATE_TEXT + " found on this page.");
            break;
        }

        sleep(OPEN_FORM_WAIT_MS);
        var clicked = fillCurrentForm();
        logStep("Selected " + clicked + " option(s).");

        if (!finishForm()) {
            logStep("Stopped because finish button was not found.");
            exit();
        }

        sleep(AFTER_FINISH_WAIT_MS);
        clickRefresh();
        sleep(AFTER_REFRESH_WAIT_MS);
    }

    if (page < MAX_PAGES) {
        var nextPage = page + 1;
        logStep("Opening page " + nextPage);
        if (!clickNextPage(nextPage)) {
            logStep("Could not click page " + nextPage + ". Stopping.");
            break;
        }
        sleep(AFTER_PAGE_WAIT_MS);
    }
}

logStep("Done.");
