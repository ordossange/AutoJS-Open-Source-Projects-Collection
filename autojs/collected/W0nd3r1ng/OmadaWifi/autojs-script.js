/**
 * AutoJs Script for GCash Payment Notification Detection
 * 
 * This script runs on Android using AutoJs app
 * It monitors GCash notifications and automatically posts payment data to the server
 * 
 * SETUP INSTRUCTIONS:
 * 1. Install AutoJs app from Play Store or GitHub
 * 2. Enable accessibility service for AutoJs
 * 3. Grant notification access permission
 * 4. Copy this script into AutoJs
 * 5. Set the SERVER_URL variable to your PHP server URL
 * 6. Run the script (it will keep running in background)
 */

// ============================================
// CONFIGURATION
// ============================================

// Your PHP server URL (replace with your InfinityFree or hosting URL)
const SERVER_URL = 'https://yourdomain.epizy.com/notify.php?action=notify';

// GCash notification package name
const GCASH_PACKAGE = 'com.globe.gcash.android';

// Amount to plan mapping (for reference, server will match by amount)
const AMOUNT_TO_PLAN = {
    1: '1',
    2: '2',
    3: '3'
};

// ============================================
// HELPER FUNCTIONS
// ============================================

/**
 * Extract amount from GCash notification text
 * Looks for patterns like "₱50", "PHP 50", "50.00", etc.
 */
function extractAmount(text) {
    // Try to find amount patterns
    // Pattern 1: ₱ followed by number
    let match = text.match(/₱\s*(\d+(?:\.\d{2})?)/i);
    if (match) {
        return parseFloat(match[1]);
    }
    
    // Pattern 2: PHP followed by number
    match = text.match(/PHP\s*(\d+(?:\.\d{2})?)/i);
    if (match) {
        return parseFloat(match[1]);
    }
    
    // Pattern 3: Number with .00 (common format)
    match = text.match(/(\d+)\.00/);
    if (match) {
        return parseFloat(match[1]);
    }
    
    // Pattern 4: Just a number (fallback)
    match = text.match(/(\d+(?:\.\d{2})?)/);
    if (match) {
        const num = parseFloat(match[1]);
        // Only return if it's a reasonable amount (1, 2, or 3 for testing)
        if ([1, 2, 3].includes(num)) {
            return num;
        }
    }
    
    return null;
}

/**
 * Extract sender phone number from GCash notification
 * Looks for patterns like "from 09123456789", "09123456789", etc.
 */
function extractPhoneNumber(text) {
    // Pattern 1: "from 09xxxxxxxxx" or "From 09xxxxxxxxx"
    let match = text.match(/from\s+(\+?63|0?9\d{9})/i);
    if (match) {
        let num = match[1];
        // Normalize: remove +63, convert to 09 format
        num = num.replace(/^\+63/, '0');
        if (!num.startsWith('0')) {
            num = '0' + num;
        }
        return num;
    }
    
    // Pattern 2: Direct phone number (09xxxxxxxxx)
    match = text.match(/(09\d{9})/);
    if (match) {
        return match[1];
    }
    
    // Pattern 3: 63xxxxxxxxxx format
    match = text.match(/(63\d{10})/);
    if (match) {
        return '0' + match[1].substring(2);
    }
    
    return null;
}

/**
 * Determine plan from amount
 */
function getPlanFromAmount(amount) {
    return AMOUNT_TO_PLAN[amount] || amount.toString();
}

/**
 * Send notification to server
 */
function notifyServer(amount, senderNum, plan) {
    const data = {
        amount: amount,
        senderNum: senderNum,
        plan: plan
    };
    
    // Try POST request
    try {
        const response = http.postJson(SERVER_URL, data);
        if (response.statusCode === 200) {
            const result = JSON.parse(response.body.string());
            if (result.success) {
                toast('Payment processed: ' + result.message);
                return true;
            } else {
                toast('Server error: ' + result.message);
                return false;
            }
        } else {
            toast('HTTP error: ' + response.statusCode);
            return false;
        }
    } catch (e) {
        toast('Network error: ' + e.message);
        return false;
    }
}

/**
 * Process GCash notification
 */
function processGCashNotification(notification) {
    const title = notification.getTitle();
    const text = notification.getText();
    const fullText = title + ' ' + text;
    
    // Log notification for debugging
    console.log('GCash notification:', fullText);
    
    // Check if it's a payment received notification
    // GCash notifications typically contain keywords like:
    // "received", "payment", "money", "sent you", etc.
    const paymentKeywords = ['received', 'payment', 'money', 'sent you', 'paid', 'transfer'];
    const isPayment = paymentKeywords.some(keyword => 
        fullText.toLowerCase().includes(keyword.toLowerCase())
    );
    
    if (!isPayment) {
        console.log('Not a payment notification, skipping');
        return;
    }
    
    // Extract amount and sender
    const amount = extractAmount(fullText);
    const senderNum = extractPhoneNumber(fullText);
    
    if (!amount) {
        console.log('Could not extract amount from notification');
        return;
    }
    
    if (!senderNum) {
        console.log('Could not extract sender number from notification');
        return;
    }
    
    // Determine plan
    const plan = getPlanFromAmount(amount);
    
    console.log('Extracted payment info:');
    console.log('  Amount: ₱' + amount);
    console.log('  Sender: ' + senderNum);
    console.log('  Plan: ' + plan);
    
    // Notify server
    notifyServer(amount, senderNum, plan);
}

// ============================================
// MAIN SCRIPT
// ============================================

console.log('GCash Payment Monitor Started');
console.log('Server URL: ' + SERVER_URL);
console.log('Monitoring GCash notifications...');

// Request notification access
if (!auto.service) {
    toast('Please enable AutoJs accessibility service');
    exit();
}

// Request notification listener permission
if (!notificationListener.requestPermission()) {
    toast('Please grant notification access permission');
    exit();
}

// Set up notification listener
notificationListener.on('notification', function(notification) {
    // Check if notification is from GCash
    if (notification.getPackageName() === GCASH_PACKAGE) {
        processGCashNotification(notification);
    }
});

// Keep script running
toast('GCash payment monitor is now active');
console.log('Waiting for GCash notifications...');

// Keep alive loop
while (true) {
    sleep(1000);
}

