# Mobile Client Setup Instructions

This guide explains how to set up and run the Agent Client on your Android device.

## Prerequisites
1.  **Android Phone**: Android 7.0 or higher.
2.  **Auto.js App**:
    *   You need **Auto.js Pro** (paid) or **Hamibot** (free alternative).
    *   *Note: The free version of Auto.js 4.1.1a might also work but is older.*
3.  **Network**: Your phone and PC (Server) MUST be on the **same Wi-Fi network**.

## Step 1: Prepare the Script
1.  Open `legacy/autojs_client/main.js` on your PC.
2.  Find line 10:
    ```javascript
    const SERVER_URL = "http://192.168.1.10:8000"; // REPLACE WITH YOUR PC IP
    ```
3.  **Find your PC's IP address**:
    *   Windows: Open terminal, type `ipconfig`, look for `IPv4 Address`.
    *   Mac/Linux: Open terminal, type `ifconfig`, look for the IP (inet).
4.  Replace `192.168.1.10` with your actual IP address.
    *   Example: `const SERVER_URL = "http://192.168.0.105:8000";`
5.  Save the file.

## Step 2: Transfer to Phone
You have a few options to get the script onto your phone:
*   **Option A (USB/File Transfer)**: Connect phone to PC, copy `main.js` to a folder on your phone storage.
*   **Option B (VS Code Extension)**: If using Auto.js Pro, use the VS Code extension "Auto.js-Pro-Ext" to push code directly (Ctrl+Shift+P -> Auto.js: Run).
*   **Option C (Copy-Paste)**: Send the text of `main.js` to yourself (via WeChat/Telegram/Email) and paste it into the Auto.js editor on your phone.

## Step 3: Configure Android Permissions
Before running, you must grant permissions on your phone:
1.  Open the Auto.js / Hamibot app.
2.  **Accessibility Service (无障碍服务)**:
    *   The app will ask for this. Go to Settings -> Accessibility -> Installed Services -> Enable Auto.js.
    *   *This is required for clicking and scrolling.*
3.  **Screen Capture (录屏权限)**:
    *   When the script starts, a popup will ask "Start recording or casting with Auto.js?".
    *   Check "Don't show again" and click **Start now**.
4.  **Floating Window (悬浮窗)**:
    *   Optional, but helpful to see logs or stop the script easily.

## Step 4: Run the Agent
1.  Open the script in the Auto.js app.
2.  Click the **Play (▶)** button.
3.  Switch to the target app (e.g., Douyin/TikTok).
4.  The Agent will now:
    *   Take a screenshot.
    *   Send it to your PC.
    *   Execute the action returned by the PC (Scroll/Click).

## Troubleshooting
*   **"Server Error" / Connection Refused**:
    *   Check if PC Firewall is blocking port 8000.
    *   Ensure Phone and PC are on the same Wi-Fi.
    *   Try pinging your phone IP from your PC to verify connectivity.
*   **Script Stops**:
    *   Check the logs in Auto.js for error messages.
    *   Ensure "Background Activity" is allowed for Auto.js in Android Battery settings.
