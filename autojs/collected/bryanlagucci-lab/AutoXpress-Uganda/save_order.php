<?php
// ============================================================
// save_order.php — Save order to database (AJAX)
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    echo json_encode(['success' => false, 'message' => 'Invalid request.']);
    exit;
}

// Get cart items
if (empty($_SESSION['cart'])) {
    echo json_encode(['success' => false, 'message' => 'Cart is empty.']);
    exit;
}

$pdo = getDB();

// Parse input
$data = json_decode(file_get_contents('php://input'), true);
if (!$data) {
    // Fallback to POST
    $data = $_POST;
}

$orderRef      = $data['order_ref'] ?? ('AXP-' . rand(100000, 999999));
$customerName  = sanitize($data['customer_name'] ?? '');
$customerPhone = sanitize($data['customer_phone'] ?? '');
$customerNotes = sanitize($data['customer_notes'] ?? '');
$branch        = sanitize($data['branch'] ?? '');
$bookingDate   = sanitize($data['booking_date'] ?? '');
$bookingTime   = sanitize($data['booking_time'] ?? '');
$paymentMethod = sanitize($data['payment_method'] ?? 'mobile-money');
$momoNumber    = sanitize($data['momo_number'] ?? '');
$momoProvider  = sanitize($data['momo_provider'] ?? '');
$couponCode    = sanitize($data['coupon_code'] ?? '');
$discountPct   = (float)($data['discount_pct'] ?? 0);

// Calculate totals from cart
$subtotal = 0;
$cartItems = $_SESSION['cart'];
foreach ($cartItems as $item) {
    $subtotal += $item['price'] * $item['qty'];
}

$discount = ($discountPct > 0) ? round($subtotal * ($discountPct / 100), 2) : 0;
$total = $subtotal - $discount;

try {
    $pdo->beginTransaction();

    // Insert order
    $stmt = $pdo->prepare("
        INSERT INTO orders (order_ref, customer_name, customer_phone, customer_notes, branch, booking_date, booking_time, payment_method, momo_number, momo_provider, subtotal, discount, total, coupon_code, status, is_read) 
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'new', 0)
    ");
    $stmt->execute([
        $orderRef,
        $customerName,
        $customerPhone,
        $customerNotes,
        $branch,
        $bookingDate ?: null,
        $bookingTime,
        $paymentMethod,
        $momoNumber,
        $momoProvider,
        $subtotal,
        $discount,
        $total,
        $couponCode
    ]);

    $orderId = $pdo->lastInsertId();

    // Insert order items
    $itemStmt = $pdo->prepare("
        INSERT INTO order_items (order_id, product_id, product_name, product_image, price, qty) 
        VALUES (?, ?, ?, ?, ?, ?)
    ");

    foreach ($cartItems as $item) {
        $itemStmt->execute([
            $orderId,
            $item['id'],
            $item['name'],
            $item['image'] ?? '',
            $item['price'],
            $item['qty']
        ]);
    }

    $pdo->commit();

    // Clear cart
    $_SESSION['cart'] = [];

    echo json_encode([
        'success'   => true,
        'order_ref' => $orderRef,
        'order_id'  => $orderId,
    ]);

} catch (Exception $e) {
    $pdo->rollBack();
    echo json_encode(['success' => false, 'message' => 'Failed to save order.']);
}
