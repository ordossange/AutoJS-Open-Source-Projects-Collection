<?php
/**
 * notify.php
 * Handles session registration and payment notifications
 * 
 * Actions:
 * - register: Pre-register a payment session
 * - notify: Process payment notification from AutoJs
 */

header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: POST, GET, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type');

// Handle preflight requests
if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

// Get action parameter
$action = $_GET['action'] ?? '';

// Session storage directory (create if doesn't exist)
$sessionsDir = __DIR__ . '/sessions';
if (!is_dir($sessionsDir)) {
    mkdir($sessionsDir, 0755, true);
}

/**
 * Register a new payment session
 * Saves session data as JSON file for later matching
 */
function registerSession($data) {
    global $sessionsDir;
    
    $sessionId = $data['session'] ?? '';
    if (empty($sessionId)) {
        return ['success' => false, 'message' => 'Session ID required'];
    }
    
    // Validate required fields
    $required = ['plan', 'duration', 'amount', 'gcashNum', 'clientMac'];
    foreach ($required as $field) {
        if (empty($data[$field])) {
            return ['success' => false, 'message' => "Missing required field: $field"];
        }
    }
    
    // Add timestamp
    $data['registered_at'] = date('Y-m-d H:i:s');
    $data['status'] = 'pending';
    $data['voucher_code'] = null;
    
    // Save session file
    $sessionFile = $sessionsDir . '/' . $sessionId . '.json';
    if (file_put_contents($sessionFile, json_encode($data, JSON_PRETTY_PRINT))) {
        return ['success' => true, 'message' => 'Session registered', 'session' => $sessionId];
    } else {
        return ['success' => false, 'message' => 'Failed to save session'];
    }
}

/**
 * Process payment notification from AutoJs
 * Matches payment to pending session and generates voucher
 */
function processNotification($data) {
    global $sessionsDir;
    
    $amount = floatval($data['amount'] ?? 0);
    $senderNum = $data['senderNum'] ?? '';
    $plan = $data['plan'] ?? '';
    
    if (empty($amount) || empty($senderNum)) {
        return ['success' => false, 'message' => 'Amount and sender number required'];
    }
    
    // Find matching pending session
    // Match by: gcashNum + amount + recent time (<10 minutes)
    $matchedSession = null;
    $sessionFiles = glob($sessionsDir . '/*.json');
    $currentTime = time();
    $maxAge = 600; // 10 minutes in seconds
    
    foreach ($sessionFiles as $file) {
        $sessionData = json_decode(file_get_contents($file), true);
        
        if (!$sessionData || $sessionData['status'] !== 'pending') {
            continue;
        }
        
        // Check if gcashNum matches (normalize: remove leading 0 if present)
        $sessionGCash = preg_replace('/^0/', '', $sessionData['gcashNum'] ?? '');
        $senderGCash = preg_replace('/^0/', '', $senderNum);
        
        // Check amount match (allow small floating point differences)
        $sessionAmount = floatval($sessionData['amount'] ?? 0);
        $amountMatch = abs($sessionAmount - $amount) < 0.01;
        
        // Check if session is recent (within 10 minutes)
        $registeredTime = strtotime($sessionData['registered_at'] ?? '1970-01-01');
        $isRecent = ($currentTime - $registeredTime) < $maxAge;
        
        // Match criteria: gcashNum matches AND amount matches AND recent
        if ($sessionGCash === $senderGCash && $amountMatch && $isRecent) {
            $matchedSession = $sessionData;
            $matchedSession['file'] = $file;
            $matchedSession['session_id'] = basename($file, '.json');
            break; // Found match, stop searching
        }
    }
    
    if (!$matchedSession) {
        return [
            'success' => false, 
            'message' => 'No matching pending session found. Make sure payment amount and GCash number match.'
        ];
    }
    
    // Generate Omada voucher
    $duration = intval($matchedSession['duration'] ?? 1);
    $voucherCode = generateOmadaVoucher($duration);
    
    if (empty($voucherCode)) {
        return ['success' => false, 'message' => 'Failed to generate voucher'];
    }
    
    // Update session with voucher code
    $matchedSession['status'] = 'paid';
    $matchedSession['voucher_code'] = $voucherCode;
    $matchedSession['paid_at'] = date('Y-m-d H:i:s');
    $matchedSession['payment_amount'] = $amount;
    $matchedSession['payment_sender'] = $senderNum;
    
    // Save updated session
    if (file_put_contents($matchedSession['file'], json_encode($matchedSession, JSON_PRETTY_PRINT))) {
        return [
            'success' => true, 
            'message' => 'Payment processed and voucher generated',
            'session' => $matchedSession['session_id'],
            'voucher' => $voucherCode
        ];
    } else {
        return ['success' => false, 'message' => 'Failed to update session'];
    }
}

/**
 * Generate Omada voucher code
 * PLACEHOLDER: Replace with actual Omada API call
 * 
 * @param int $duration Hours of access
 * @return string Voucher code
 */
function generateOmadaVoucher($duration) {
    // TODO: Replace this with actual Omada API integration
    // Example API call structure:
    // $response = callOmadaAPI('/api/voucher/generate', [
    //     'duration' => $duration,
    //     'type' => 'time'
    // ]);
    // return $response['code'];
    
    // For demo: Generate a fake code
    // Format: 6 alphanumeric characters
    $chars = 'ABCDEFGHJKLMNPQRSTUVWXYZ23456789'; // Exclude confusing chars
    $code = '';
    for ($i = 0; $i < 6; $i++) {
        $code .= $chars[rand(0, strlen($chars) - 1)];
    }
    
    // Log for debugging (remove in production)
    error_log("Generated voucher for {$duration}h: {$code}");
    
    return $code;
}

// Route requests based on action
try {
    if ($action === 'register') {
        // Handle registration
        $input = file_get_contents('php://input');
        $data = json_decode($input, true);
        
        if (!$data) {
            http_response_code(400);
            echo json_encode(['success' => false, 'message' => 'Invalid JSON data']);
            exit;
        }
        
        $result = registerSession($data);
        echo json_encode($result);
        
    } elseif ($action === 'notify') {
        // Handle payment notification
        $input = file_get_contents('php://input');
        $data = json_decode($input, true);
        
        // Also accept GET parameters as fallback
        if (!$data) {
            $data = [
                'amount' => $_GET['amount'] ?? '',
                'senderNum' => $_GET['senderNum'] ?? '',
                'plan' => $_GET['plan'] ?? ''
            ];
        }
        
        $result = processNotification($data);
        echo json_encode($result);
        
    } else {
        http_response_code(400);
        echo json_encode(['success' => false, 'message' => 'Invalid action. Use ?action=register or ?action=notify']);
    }
    
} catch (Exception $e) {
    http_response_code(500);
    echo json_encode([
        'success' => false, 
        'message' => 'Server error: ' . $e->getMessage()
    ]);
}
?>

