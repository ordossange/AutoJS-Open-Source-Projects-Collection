<?php
// ============================================================
// admin/orders.php - View Customer Orders
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$pdo = getDB();

// ---- ACTIONS ----
$action = $_GET['action'] ?? '';
$id     = (int)($_GET['id'] ?? 0);

if ($id && $action === 'delete' && isAdmin()) {
    $pdo->prepare("DELETE FROM orders WHERE id=?")->execute([$id]);
    setFlash('success', 'Order deleted.');
    header('Location: orders.php');
    exit;
}

if ($id && $action === 'status') {
    $newStatus = sanitize($_GET['status'] ?? '');
    if (in_array($newStatus, ['new', 'processing', 'completed', 'cancelled'])) {
        $pdo->prepare("UPDATE orders SET status=? WHERE id=?")->execute([$newStatus, $id]);
        setFlash('success', 'Order status updated to ' . ucfirst($newStatus) . '.');
    }
    header('Location: orders.php?action=view&id=' . $id);
    exit;
}

// Mark as read when viewing
if ($id && $action === 'view') {
    $pdo->prepare("UPDATE orders SET is_read=1 WHERE id=?")->execute([$id]);
}

// ---- VIEW SINGLE ORDER ----
$viewOrder = null;
$orderItems = [];
if ($id && $action === 'view') {
    $stmt = $pdo->prepare("SELECT * FROM orders WHERE id=?");
    $stmt->execute([$id]);
    $viewOrder = $stmt->fetch();

    if ($viewOrder) {
        $itemStmt = $pdo->prepare("SELECT * FROM order_items WHERE order_id=?");
        $itemStmt->execute([$id]);
        $orderItems = $itemStmt->fetchAll();
    }
}

// ---- FILTER ----
$filterStatus = sanitize($_GET['filter'] ?? '');
$whereSQL = '';
$params = [];
if ($filterStatus && in_array($filterStatus, ['new', 'processing', 'completed', 'cancelled'])) {
    $whereSQL = 'WHERE status = ?';
    $params[] = $filterStatus;
}

// ---- LIST ----
$page    = max(1, (int)($_GET['page'] ?? 1));
$perPage = 20;
$offset  = ($page - 1) * $perPage;

$total    = $pdo->prepare("SELECT COUNT(*) FROM orders $whereSQL");
$total->execute($params);
$totalCount = $total->fetchColumn();

$listStmt = $pdo->prepare("SELECT * FROM orders $whereSQL ORDER BY created_at DESC LIMIT $perPage OFFSET $offset");
$listStmt->execute($params);
$orders = $listStmt->fetchAll();

$newOrders = $pdo->query("SELECT COUNT(*) FROM orders WHERE is_read=0")->fetchColumn();

// Status badge helper
function orderStatusBadge($status) {
    $map = [
        'new'        => ['bg-primary', 'bi-circle-fill'],
        'processing' => ['bg-warning text-dark', 'bi-arrow-repeat'],
        'completed'  => ['bg-success', 'bi-check-circle-fill'],
        'cancelled'  => ['bg-secondary', 'bi-x-circle-fill'],
    ];
    $cls = $map[$status] ?? ['bg-secondary', 'bi-circle'];
    return '<span class="badge ' . $cls[0] . ' rounded-pill"><i class="bi ' . $cls[1] . ' me-1"></i>' . ucfirst($status) . '</span>';
}

$adminPageTitle = 'Orders';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<div class="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
    <div>
        <h4 class="fw-bold mb-0"><i class="bi bi-bag-check me-2"></i>Customer Orders</h4>
        <p class="text-muted small mb-0">
            <?php echo $totalCount; ?> total orders
            <?php if ($newOrders > 0): ?><span class="badge bg-danger ms-1"><?php echo $newOrders; ?> new</span><?php endif; ?>
        </p>
    </div>
    <!-- Status Filter -->
    <div class="d-flex gap-2">
        <a href="orders.php" class="btn btn-sm <?php echo !$filterStatus ? 'btn-primary' : 'btn-outline-secondary'; ?>">All</a>
        <a href="orders.php?filter=new" class="btn btn-sm <?php echo $filterStatus === 'new' ? 'btn-primary' : 'btn-outline-secondary'; ?>">New</a>
        <a href="orders.php?filter=processing" class="btn btn-sm <?php echo $filterStatus === 'processing' ? 'btn-warning' : 'btn-outline-secondary'; ?>">Processing</a>
        <a href="orders.php?filter=completed" class="btn btn-sm <?php echo $filterStatus === 'completed' ? 'btn-success' : 'btn-outline-secondary'; ?>">Completed</a>
        <a href="orders.php?filter=cancelled" class="btn btn-sm <?php echo $filterStatus === 'cancelled' ? 'btn-secondary' : 'btn-outline-secondary'; ?>">Cancelled</a>
    </div>
</div>

<div class="row g-4">
    <!-- Orders List -->
    <div class="col-lg-<?php echo $viewOrder ? '5' : '12'; ?>">
        <div class="card shadow-sm rounded-3">
            <div class="table-responsive">
                <table class="table table-hover admin-table align-middle mb-0">
                    <thead>
                        <tr>
                            <th>Order</th>
                            <th>Customer</th>
                            <th>Total</th>
                            <th>Status</th>
                            <th>Date</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <?php if ($orders): ?>
                        <?php foreach ($orders as $order): ?>
                        <tr class="<?php echo !$order['is_read'] ? 'fw-semibold' : ''; ?> <?php echo ($viewOrder && $viewOrder['id'] == $order['id']) ? 'table-active' : ''; ?>">
                            <td>
                                <div class="d-flex align-items-center gap-2">
                                    <?php if (!$order['is_read']): ?>
                                    <span class="badge bg-danger rounded-circle p-1" style="width:8px;height:8px;"></span>
                                    <?php endif; ?>
                                    <span class="small fw-bold"><?php echo e($order['order_ref']); ?></span>
                                </div>
                            </td>
                            <td>
                                <div class="small"><?php echo e($order['customer_name'] ?: 'Guest'); ?></div>
                                <?php if ($order['customer_phone']): ?>
                                <div class="text-muted" style="font-size:0.72rem"><?php echo e($order['customer_phone']); ?></div>
                                <?php endif; ?>
                            </td>
                            <td class="fw-bold small"><?php echo formatPrice($order['total']); ?></td>
                            <td><?php echo orderStatusBadge($order['status']); ?></td>
                            <td class="text-muted small text-nowrap"><?php echo timeAgo($order['created_at']); ?></td>
                            <td>
                                <div class="d-flex gap-1">
                                    <a href="orders.php?action=view&id=<?php echo $order['id']; ?>" class="btn btn-sm btn-outline-primary" title="View">
                                        <i class="bi bi-eye"></i>
                                    </a>
                                    <?php if (isAdmin()): ?>
                                    <a href="orders.php?action=delete&id=<?php echo $order['id']; ?>"
                                       class="btn btn-sm btn-outline-danger" title="Delete"
                                       onclick="return confirm('Delete this order?')">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                    <?php endif; ?>
                                </div>
                            </td>
                        </tr>
                        <?php endforeach; ?>
                        <?php else: ?>
                        <tr><td colspan="6" class="text-center text-muted py-4">No orders yet.</td></tr>
                        <?php endif; ?>
                    </tbody>
                </table>
            </div>
            <?php if ($totalCount > $perPage): ?>
            <div class="card-footer bg-transparent">
                <?php echo paginate($totalCount, $perPage, $page, 'orders.php' . ($filterStatus ? '?filter=' . $filterStatus : '')); ?>
            </div>
            <?php endif; ?>
        </div>
    </div>

    <!-- Order Detail Panel -->
    <?php if ($viewOrder): ?>
    <div class="col-lg-7">
        <div class="card shadow-sm rounded-3">
            <div class="card-header d-flex justify-content-between align-items-center">
                <h6 class="fw-bold mb-0">
                    <i class="bi bi-receipt me-2"></i>Order <?php echo e($viewOrder['order_ref']); ?>
                </h6>
                <a href="orders.php<?php echo $filterStatus ? '?filter=' . $filterStatus : ''; ?>" class="btn btn-sm btn-outline-secondary"><i class="bi bi-x"></i></a>
            </div>
            <div class="card-body p-4">

                <!-- Status Bar -->
                <div class="d-flex justify-content-between align-items-center mb-4 p-3 rounded-3" style="background:rgba(26,86,219,0.05);">
                    <div>
                        <div class="text-muted small">Status</div>
                        <div class="mt-1"><?php echo orderStatusBadge($viewOrder['status']); ?></div>
                    </div>
                    <div class="dropdown">
                        <button class="btn btn-sm btn-outline-primary dropdown-toggle" data-bs-toggle="dropdown">
                            Update Status
                        </button>
                        <ul class="dropdown-menu dropdown-menu-end">
                            <li><a class="dropdown-item" href="orders.php?action=status&id=<?php echo $viewOrder['id']; ?>&status=new"><i class="bi bi-circle-fill text-primary me-2" style="font-size:0.5rem"></i>New</a></li>
                            <li><a class="dropdown-item" href="orders.php?action=status&id=<?php echo $viewOrder['id']; ?>&status=processing"><i class="bi bi-circle-fill text-warning me-2" style="font-size:0.5rem"></i>Processing</a></li>
                            <li><a class="dropdown-item" href="orders.php?action=status&id=<?php echo $viewOrder['id']; ?>&status=completed"><i class="bi bi-circle-fill text-success me-2" style="font-size:0.5rem"></i>Completed</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item text-danger" href="orders.php?action=status&id=<?php echo $viewOrder['id']; ?>&status=cancelled"><i class="bi bi-x-circle me-2"></i>Cancelled</a></li>
                        </ul>
                    </div>
                </div>

                <!-- Customer Info -->
                <div class="mb-4">
                    <h6 class="fw-bold text-uppercase small text-muted mb-3"><i class="bi bi-person me-1"></i>Customer Information</h6>
                    <div class="d-flex align-items-center gap-3 mb-3">
                        <div class="rounded-circle bg-primary text-white d-flex align-items-center justify-content-center fw-bold" style="width:48px;height:48px;font-size:1.1rem;flex-shrink:0">
                            <?php echo strtoupper(substr($viewOrder['customer_name'] ?: 'G', 0, 1)); ?>
                        </div>
                        <div>
                            <div class="fw-bold"><?php echo e($viewOrder['customer_name'] ?: 'Guest Customer'); ?></div>
                            <?php if ($viewOrder['customer_phone']): ?>
                            <div class="text-muted small"><i class="bi bi-telephone me-1"></i><?php echo e($viewOrder['customer_phone']); ?></div>
                            <?php endif; ?>
                        </div>
                    </div>
                    <?php if ($viewOrder['customer_notes']): ?>
                    <div class="p-3 rounded-3" style="background:rgba(0,0,0,0.03);">
                        <div class="small fw-semibold mb-1">Notes:</div>
                        <p class="mb-0 small"><?php echo nl2br(e($viewOrder['customer_notes'])); ?></p>
                    </div>
                    <?php endif; ?>
                </div>

                <!-- Booking Details -->
                <?php if ($viewOrder['branch'] || $viewOrder['booking_date']): ?>
                <div class="mb-4">
                    <h6 class="fw-bold text-uppercase small text-muted mb-3"><i class="bi bi-calendar-event me-1"></i>Booking Details</h6>
                    <div class="row g-3">
                        <?php if ($viewOrder['branch']): ?>
                        <div class="col-sm-6">
                            <div class="small text-muted">Branch</div>
                            <div class="fw-semibold"><?php echo e(ucwords(str_replace('-', ' ', $viewOrder['branch']))); ?></div>
                        </div>
                        <?php endif; ?>
                        <?php if ($viewOrder['booking_date']): ?>
                        <div class="col-sm-3">
                            <div class="small text-muted">Date</div>
                            <div class="fw-semibold"><?php echo date('M j, Y', strtotime($viewOrder['booking_date'])); ?></div>
                        </div>
                        <?php endif; ?>
                        <?php if ($viewOrder['booking_time']): ?>
                        <div class="col-sm-3">
                            <div class="small text-muted">Time</div>
                            <div class="fw-semibold"><?php echo e($viewOrder['booking_time']); ?></div>
                        </div>
                        <?php endif; ?>
                    </div>
                </div>
                <?php endif; ?>

                <!-- Order Items -->
                <div class="mb-4">
                    <h6 class="fw-bold text-uppercase small text-muted mb-3"><i class="bi bi-box me-1"></i>Order Items (<?php echo count($orderItems); ?>)</h6>
                    <?php foreach ($orderItems as $item): ?>
                    <div class="d-flex align-items-center gap-3 p-3 mb-2 rounded-3 border">
                        <div class="rounded-2 overflow-hidden" style="width:56px;height:56px;flex-shrink:0;background:#f3f4f6;">
                            <?php if ($item['product_image'] && file_exists(__DIR__ . '/../uploads/' . $item['product_image'])): ?>
                                <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($item['product_image']); ?>" style="width:100%;height:100%;object-fit:cover;">
                            <?php else: ?>
                                <div class="d-flex align-items-center justify-content-center h-100 text-muted"><i class="bi bi-gear"></i></div>
                            <?php endif; ?>
                        </div>
                        <div class="flex-grow-1">
                            <div class="fw-semibold small"><?php echo e($item['product_name']); ?></div>
                            <div class="text-muted" style="font-size:0.78rem">Qty: <?php echo $item['qty']; ?> × <?php echo formatPrice($item['price']); ?></div>
                        </div>
                        <div class="fw-bold"><?php echo formatPrice($item['price'] * $item['qty']); ?></div>
                    </div>
                    <?php endforeach; ?>
                </div>

                <!-- Payment & Totals -->
                <div class="mb-4">
                    <h6 class="fw-bold text-uppercase small text-muted mb-3"><i class="bi bi-credit-card me-1"></i>Payment</h6>
                    <div class="row g-3 mb-3">
                        <div class="col-sm-6">
                            <div class="small text-muted">Payment Method</div>
                            <div class="fw-semibold">
                                <?php 
                                $methodLabels = [
                                    'mobile-money' => '<i class="bi bi-phone me-1"></i>Mobile Money',
                                    'pay-on-delivery' => '<i class="bi bi-cash-stack me-1"></i>Pay on Delivery',
                                    'bank-transfer' => '<i class="bi bi-bank me-1"></i>Bank Transfer',
                                ];
                                echo $methodLabels[$viewOrder['payment_method']] ?? e($viewOrder['payment_method']);
                                ?>
                            </div>
                        </div>
                        <?php if ($viewOrder['momo_number']): ?>
                        <div class="col-sm-6">
                            <div class="small text-muted">MoMo Number</div>
                            <div class="fw-semibold"><?php echo e($viewOrder['momo_number']); ?> <span class="badge bg-warning text-dark"><?php echo e(strtoupper($viewOrder['momo_provider'])); ?></span></div>
                        </div>
                        <?php endif; ?>
                    </div>

                    <!-- Totals -->
                    <div class="border-top pt-3">
                        <div class="d-flex justify-content-between small mb-1">
                            <span class="text-muted">Subtotal</span>
                            <span><?php echo formatPrice($viewOrder['subtotal']); ?></span>
                        </div>
                        <?php if ($viewOrder['discount'] > 0): ?>
                        <div class="d-flex justify-content-between small mb-1 text-success">
                            <span>Discount <?php echo $viewOrder['coupon_code'] ? '(' . e($viewOrder['coupon_code']) . ')' : ''; ?></span>
                            <span>- <?php echo formatPrice($viewOrder['discount']); ?></span>
                        </div>
                        <?php endif; ?>
                        <div class="d-flex justify-content-between fw-bold mt-2 pt-2 border-top">
                            <span>Total</span>
                            <span class="fs-5 text-primary"><?php echo formatPrice($viewOrder['total']); ?></span>
                        </div>
                    </div>
                </div>

                <!-- Timestamp -->
                <div class="text-muted small">
                    <i class="bi bi-clock me-1"></i>Ordered: <?php echo date('F j, Y \a\t g:i A', strtotime($viewOrder['created_at'])); ?>
                </div>

                <!-- Quick Actions -->
                <div class="border-top pt-3 mt-3">
                    <div class="fw-semibold small mb-2">Quick Actions</div>
                    <div class="d-flex gap-2 flex-wrap">
                        <?php if ($viewOrder['customer_phone']): ?>
                        <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', $viewOrder['customer_phone']); ?>?text=<?php echo urlencode('Hello ' . ($viewOrder['customer_name'] ?: 'Customer') . ', regarding your order ' . $viewOrder['order_ref'] . ' at AutoXpress Uganda...'); ?>"
                           class="btn btn-success btn-sm" target="_blank">
                            <i class="bi bi-whatsapp me-1"></i>WhatsApp Customer
                        </a>
                        <a href="tel:<?php echo e($viewOrder['customer_phone']); ?>" class="btn btn-outline-primary btn-sm">
                            <i class="bi bi-telephone me-1"></i>Call
                        </a>
                        <?php endif; ?>
                    </div>
                </div>

            </div>
        </div>
    </div>
    <?php endif; ?>
</div>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
