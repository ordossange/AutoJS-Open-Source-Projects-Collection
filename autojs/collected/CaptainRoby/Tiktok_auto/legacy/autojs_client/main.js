/**
 * Mobile Agent Client (Auto.js)
 * 
 * This script runs on the Android device.
 * It captures screenshots, sends them to the server, and executes returned commands.
 */

// Configuration
const SERVER_URL = "http://192.168.31.198:8000"; // e.g. local: http://192.168.x.x:8000, deployed: https://your-domain.com/tiktok_auto/api
const DEVICE_TOKEN = ""; // Set the same value as DEVICE_API_TOKEN on server when enabled
const STARTUP_DELAY_MS = 5000;
const JPEG_QUALITY = 50;

function isAutomationHostApp(pkg) {
    if (!pkg) return false;
    const p = String(pkg).toLowerCase();
    return p.indexOf("autojs") >= 0 || p.indexOf("hamibot") >= 0;
}

function main() {
    toast("Agent Started");
    if (!requestScreenCapture()) {
        toast("Screen capture request failed");
        exit();
    }

    // Give operator time to switch to target app / launcher before first upload.
    sleep(STARTUP_DELAY_MS);

    let pendingCmd = null;

    while (true) {
        try {
            // Avoid uploading screenshots while still inside Auto.js/Hamibot host app.
            let currentPkg = currentPackage();
            if (isAutomationHostApp(currentPkg)) {
                console.log("Still in automation host app, waiting...");
                sleep(1200);
                continue;
            }

            // Execute previous command first, then capture current screen state.
            // This keeps the server/dashboard closer to real-time UI after action.
            if (pendingCmd) {
                handleCommand(pendingCmd);
                pendingCmd = null;
            }

            // 1. Capture Screenshot
            let img = captureScreen();
            let base64Img = images.toBase64(img, "jpg", JPEG_QUALITY); // Quality 50 to save bandwidth

            // 2. Get Current Activity (Requires Accessibility Service)
            let currentAct = currentActivity();

            // 3. Send to Server
            let response = http.postJson(SERVER_URL + "/analyze", {
                "screenshot_base64": base64Img,
                "package_name": currentPkg,
                "activity_name": currentAct,
                "timestamp": new Date().getTime(),
                "device_token": DEVICE_TOKEN || null
            });

            if (response.statusCode == 200) {
                pendingCmd = response.body.json();
            } else {
                console.error("Server Error: " + response.statusCode);
                sleep(2000); // Wait before retrying on server error
            }

        } catch (e) {
            console.error(e);
            sleep(2000); // Wait before retrying on script error
        }
    }
}

function handleCommand(cmd) {
    console.log("Executing: " + cmd.action + " (" + cmd.details + ")");

    if (cmd.action == "click" && cmd.x && cmd.y) {
        // Use press with duration instead of simple click for better reliability
        press(cmd.x, cmd.y, 150);
    } else if (cmd.action == "input_text" && cmd.x && cmd.y && cmd.text) {
        // Method 1: Try to find the editable text field directly using Auto.js API
        var inputField = className("EditText").findOne(1000);
        if (inputField) {
            inputField.setText(cmd.text);
            console.log("Set text via API success");
        } else {
            // Method 2: Fallback to physical clicks and keys
            press(cmd.x, cmd.y, 150); // Focus with press
            sleep(1000);
            for (var i = 0; i < 30; i++) {  
                backSpace(); 
                sleep(20); 
            }
            input(cmd.text);
        }
    } else if (cmd.action == "swipe" && cmd.startX && cmd.startY && cmd.endX && cmd.endY) {
        // Generic swipe command
        swipe(cmd.startX, cmd.startY, cmd.endX, cmd.endY, cmd.duration || 500);
    } else if (cmd.action == "scroll_up") {
        // Swipe up to see next (from bottom to top)
        swipe(device.width / 2, device.height * 0.8, device.width / 2, device.height * 0.2, 500);
    } else if (cmd.action == "scroll_down") {
        swipe(device.width / 2, device.height * 0.2, device.width / 2, device.height * 0.8, 500);
    } else if (cmd.action == "back") {
        back();
    } else if (cmd.action == "double_back") {
        back();
        sleep(200);
        back();
    } else if (cmd.action == "terminate") {
        toast("Agent finished.");
        exit();
    }

    // Critical: Wait for the action to complete and the UI to settle.
    // This is not a random timeout; it is the estimated time for the UI to transition 
    // (e.g., app launch animation, page load, scrolling).
    // The server calculates this based on the action type.
    let waitTime = cmd.sleep_ms || 1500;
    console.log("Action complete. Waiting " + waitTime + "ms for UI state change...");
    sleep(waitTime);
}

// Start
main();
