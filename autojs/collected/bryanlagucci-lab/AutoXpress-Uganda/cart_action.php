<?php
// ============================================================
// cart_action.php — Add / Remove from Cart (Session-based)
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

header('Content-Type: application/json');

$action    = $_POST['action']    ?? '';
$productId = (int)($_POST['product_id'] ?? 0);
$qty       = max(1, (int)($_POST['qty'] ?? 1));

if (!$productId) {
    echo json_encode(['success' => false, 'message' => 'Invalid product.']);
    exit;
}

// Initialize cart
if (!isset($_SESSION['cart'])) {
    $_SESSION['cart'] = [];
}

$pdo = getDB();

if ($action === 'add') {
    // Fetch product from DB
    $stmt = $pdo->prepare("SELECT id, name, price, image FROM products WHERE id = ? AND status = 'active'");
    $stmt->execute([$productId]);
    $product = $stmt->fetch();

    if (!$product) {
        echo json_encode(['success' => false, 'message' => 'Product not found.']);
        exit;
    }

    $_SESSION['cart'][$productId] = [
        'id'    => $product['id'],
        'name'  => $product['name'],
        'price' => $product['price'],
        'image' => $product['image'],
        'qty'   => $qty,
    ];

    echo json_encode([
        'success'    => true,
        'action'     => 'added',
        'cart_count' => count($_SESSION['cart']),
    ]);

} elseif ($action === 'remove') {
    unset($_SESSION['cart'][$productId]);

    echo json_encode([
        'success'    => true,
        'action'     => 'removed',
        'cart_count' => count($_SESSION['cart']),
    ]);

} elseif ($action === 'update_qty') {
    if (isset($_SESSION['cart'][$productId])) {
        $_SESSION['cart'][$productId]['qty'] = $qty;
    }
    echo json_encode(['success' => true, 'action' => 'updated']);

} elseif ($action === 'check') {
    $inCart = isset($_SESSION['cart'][$productId]);
    echo json_encode([
        'success' => true,
        'in_cart' => $inCart,
        'cart_count' => count($_SESSION['cart']),
    ]);

} else {
    echo json_encode(['success' => false, 'message' => 'Unknown action.']);
}
