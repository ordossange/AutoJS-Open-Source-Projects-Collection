<?php
/**
 * generate.php
 * Polling endpoint to check voucher status
 * Returns voucher code when payment is confirmed
 */

header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type');

// Handle preflight requests
if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

// Get session ID from query parameter
$sessionId = $_GET['session'] ?? '';

if (empty($sessionId)) {
    http_response_code(400);
    echo json_encode([
        'ready' => false,
        'message' => 'Session ID required'
    ]);
    exit;
}

// Session storage directory
$sessionsDir = __DIR__ . '/sessions';
$sessionFile = $sessionsDir . '/' . $sessionId . '.json';

// Check if session file exists
if (!file_exists($sessionFile)) {
    http_response_code(404);
    echo json_encode([
        'ready' => false,
        'message' => 'Session not found'
    ]);
    exit;
}

// Read session data
$sessionData = json_decode(file_get_contents($sessionFile), true);

if (!$sessionData) {
    http_response_code(500);
    echo json_encode([
        'ready' => false,
        'message' => 'Invalid session data'
    ]);
    exit;
}

// Check session status
$status = $sessionData['status'] ?? 'unknown';
$voucherCode = $sessionData['voucher_code'] ?? null;

if ($status === 'paid' && !empty($voucherCode)) {
    // Payment confirmed, voucher ready
    echo json_encode([
        'ready' => true,
        'code' => $voucherCode,
        'message' => 'Voucher ready'
    ]);
} else {
    // Still pending
    echo json_encode([
        'ready' => false,
        'status' => $status,
        'message' => 'Payment pending'
    ]);
}
?>

