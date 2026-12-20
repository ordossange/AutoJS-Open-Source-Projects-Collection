<?php
// ============================================================
// admin/index.php - Admin Dashboard
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$adminPageTitle = 'Dashboard';
$stats = getDashboardStats();
$pdo = getDB();

// Recent messages
$recentMessages = $pdo->query("SELECT * FROM messages ORDER BY created_at DESC LIMIT 5")->fetchAll();

// Recent products
$recentProducts = $pdo->query("SELECT p.*, c.name AS category_name FROM products p LEFT JOIN categories c ON p.category_id = c.id ORDER BY p.created_at DESC LIMIT 5")->fetchAll();

// Recent posts
$recentPosts = $pdo->query("SELECT p.*, c.name AS category_name FROM posts p LEFT JOIN categories c ON p.category_id = c.id ORDER BY p.created_at DESC LIMIT 5")->fetchAll();

include __DIR__ . '/includes/admin_header.php';
?>

<!-- PAGE TITLE -->
<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Dashboard</h4>
        <p class="text-muted small mb-0">Welcome back, <?php echo e(getCurrentUser()['name']); ?>! Here's what's happening.</p>
    </div>
    <div class="text-muted small">
        <i class="bi bi-calendar me-1"></i><?php echo date('l, F j, Y'); ?>
    </div>
</div>

<!-- STAT CARDS -->
<div class="row g-3 mb-4">
    <?php
    $statCards = [
        ['label' => 'Active Products', 'value' => $stats['products'], 'icon' => 'gear-wide-connected', 'color' => 'primary', 'link' => 'products.php'],
        ['label' => 'Published Posts', 'value' => $stats['posts'], 'icon' => 'file-earmark-text', 'color' => 'success', 'link' => 'posts.php'],
        ['label' => 'Contact Messages', 'value' => $stats['messages'], 'icon' => 'envelope', 'color' => 'warning', 'link' => 'messages.php'],
        ['label' => 'Pending Comments', 'value' => $stats['comments'], 'icon' => 'chat-square-text', 'color' => 'danger', 'link' => 'comments.php'],
        ['label' => 'Categories', 'value' => $stats['categories'], 'icon' => 'tags', 'color' => 'info', 'link' => 'categories.php'],
        ['label' => 'Gallery Images', 'value' => $stats['gallery'], 'icon' => 'images', 'color' => 'secondary', 'link' => 'gallery.php'],
        ['label' => 'Unread Messages', 'value' => $stats['unread_messages'], 'icon' => 'envelope-exclamation', 'color' => 'danger', 'link' => 'messages.php'],
    ];
    foreach (array_slice($statCards, 0, 4) as $card):
    ?>
    <div class="col-6 col-md-3">
        <a href="<?php echo e($card['link']); ?>" class="text-decoration-none">
            <div class="card stat-card shadow-sm h-100">
                <div class="card-body d-flex align-items-center gap-3 p-3">
                    <div class="stat-icon bg-<?php echo $card['color']; ?> bg-opacity-10 text-<?php echo $card['color']; ?>">
                        <i class="bi bi-<?php echo $card['icon']; ?>"></i>
                    </div>
                    <div>
                        <div class="fw-bold fs-4 lh-1"><?php echo $card['value']; ?></div>
                        <div class="text-muted small"><?php echo $card['label']; ?></div>
                    </div>
                </div>
            </div>
        </a>
    </div>
    <?php endforeach; ?>
</div>

<!-- SECOND ROW STATS -->
<div class="row g-3 mb-4">
    <?php foreach (array_slice($statCards, 4) as $card): ?>
    <div class="col-6 col-md-3">
        <a href="<?php echo e($card['link']); ?>" class="text-decoration-none">
            <div class="card stat-card shadow-sm h-100">
                <div class="card-body d-flex align-items-center gap-3 p-3">
                    <div class="stat-icon bg-<?php echo $card['color']; ?> bg-opacity-10 text-<?php echo $card['color']; ?>">
                        <i class="bi bi-<?php echo $card['icon']; ?>"></i>
                    </div>
                    <div>
                        <div class="fw-bold fs-4 lh-1"><?php echo $card['value']; ?></div>
                        <div class="text-muted small"><?php echo $card['label']; ?></div>
                    </div>
                </div>
            </div>
        </a>
    </div>
    <?php endforeach; ?>
    
    <!-- Quick Actions -->
    <div class="col-6 col-md-3">
        <div class="card stat-card shadow-sm h-100">
            <div class="card-body p-3">
                <div class="text-muted small mb-2 fw-semibold">Quick Actions</div>
                <div class="d-flex flex-column gap-1">
                    <a href="products.php?action=add" class="btn btn-sm btn-outline-primary"><i class="bi bi-plus me-1"></i>Add Product</a>
                    <a href="posts.php?action=add" class="btn btn-sm btn-outline-success"><i class="bi bi-plus me-1"></i>Add Post</a>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- TABLES ROW -->
<div class="row g-4">
    <!-- Recent Messages -->
    <div class="col-lg-6">
        <div class="card shadow-sm rounded-3">
            <div class="card-header d-flex justify-content-between align-items-center">
                <h6 class="fw-bold mb-0"><i class="bi bi-envelope me-2 text-warning"></i>Recent Messages</h6>
                <a href="messages.php" class="btn btn-sm btn-outline-secondary">View All</a>
            </div>
            <div class="table-responsive">
                <table class="table table-hover admin-table mb-0">
                    <thead>
                        <tr>
                            <th>From</th>
                            <th>Subject</th>
                            <th>Date</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <?php if ($recentMessages): ?>
                        <?php foreach ($recentMessages as $msg): ?>
                        <tr class="<?php echo !$msg['is_read'] ? 'fw-semibold' : ''; ?>">
                            <td><?php echo e($msg['name']); ?></td>
                            <td class="text-muted"><?php echo e(truncate($msg['subject'] ?: $msg['message'], 30)); ?></td>
                            <td class="text-muted small"><?php echo timeAgo($msg['created_at']); ?></td>
                            <td>
                                <?php if (!$msg['is_read']): ?>
                                <span class="badge bg-danger">New</span>
                                <?php endif; ?>
                            </td>
                        </tr>
                        <?php endforeach; ?>
                        <?php else: ?>
                        <tr><td colspan="4" class="text-center text-muted py-3">No messages yet</td></tr>
                        <?php endif; ?>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <!-- Recent Products -->
    <div class="col-lg-6">
        <div class="card shadow-sm rounded-3">
            <div class="card-header d-flex justify-content-between align-items-center">
                <h6 class="fw-bold mb-0"><i class="bi bi-gear-wide-connected me-2 text-primary"></i>Recent Products</h6>
                <a href="products.php" class="btn btn-sm btn-outline-secondary">View All</a>
            </div>
            <div class="table-responsive">
                <table class="table table-hover admin-table mb-0">
                    <thead>
                        <tr>
                            <th>Product</th>
                            <th>Category</th>
                            <th>Price</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <?php if ($recentProducts): ?>
                        <?php foreach ($recentProducts as $prod): ?>
                        <tr>
                            <td><?php echo e(truncate($prod['name'], 30)); ?></td>
                            <td class="text-muted small"><?php echo e($prod['category_name'] ?? '—'); ?></td>
                            <td class="text-nowrap"><?php echo formatPrice($prod['price']); ?></td>
                            <td>
                                <span class="badge bg-<?php echo $prod['status'] === 'active' ? 'success' : 'secondary'; ?>">
                                    <?php echo ucfirst(e($prod['status'])); ?>
                                </span>
                            </td>
                        </tr>
                        <?php endforeach; ?>
                        <?php else: ?>
                        <tr><td colspan="4" class="text-center text-muted py-3">No products yet</td></tr>
                        <?php endif; ?>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
