<?php
// ============================================================
// products.php - Products Page
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

$pdo = getDB();

// Search & filter
$search     = sanitize($_GET['search'] ?? '');
$categoryId = (int)($_GET['category'] ?? 0);
$page       = max(1, (int)($_GET['page'] ?? 1));
$perPage    = 12;
$offset     = ($page - 1) * $perPage;

// Build query
$where = ["p.status = 'active'"];
$params = [];

if ($search) {
    $where[] = "(p.name LIKE ? OR p.description LIKE ?)";
    $params[] = "%$search%";
    $params[] = "%$search%";
}
if ($categoryId) {
    $where[] = "p.category_id = ?";
    $params[] = $categoryId;
}

$whereSQL = 'WHERE ' . implode(' AND ', $where);

// Count
$countStmt = $pdo->prepare("SELECT COUNT(*) FROM products p LEFT JOIN categories c ON p.category_id = c.id $whereSQL");
$countStmt->execute($params);
$total = $countStmt->fetchColumn();

// Fetch
$stmt = $pdo->prepare("
    SELECT p.*, c.name AS category_name 
    FROM products p 
    LEFT JOIN categories c ON p.category_id = c.id 
    $whereSQL 
    ORDER BY p.created_at DESC 
    LIMIT $perPage OFFSET $offset
");
$stmt->execute($params);
$products = $stmt->fetchAll();

// Categories for filter
$categories = $pdo->query("SELECT * FROM categories WHERE type='product' ORDER BY name")->fetchAll();

// Selected category name
$selectedCat = '';
if ($categoryId) {
    foreach ($categories as $c) {
        if ($c['id'] == $categoryId) $selectedCat = $c['name'];
    }
}

$pageTitle = 'Products';
include 'includes/header.php';
?>

<!-- PAGE HERO -->
<div class="page-hero">
    <div class="container position-relative">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="index.php">Home</a></li>
                <li class="breadcrumb-item active">Products</li>
            </ol>
        </nav>
        <h1 class="h2 fw-bold mb-0">
            <?php echo $selectedCat ? e($selectedCat) : 'All Products'; ?>
        </h1>
        <p class="opacity-75 mt-1 mb-0">Genuine parts and accessories for all major car brands</p>
    </div>
</div>

<div class="py-5">
    <div class="container">
        <!-- SEARCH & FILTER BAR -->
        <div class="card border-0 shadow-sm mb-4">
            <div class="card-body p-3">
                <form method="GET" action="">
                    <div class="row g-3 align-items-end">
                        <div class="col-md-5">
                            <label class="form-label small text-muted fw-semibold">Search Products</label>
                            <div class="input-group">
                                <span class="input-group-text bg-white"><i class="bi bi-search text-muted"></i></span>
                                <input type="text" name="search" class="form-control border-start-0 ps-0" 
                                       placeholder="Search by name or description..."
                                       value="<?php echo e($search); ?>">
                            </div>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label small text-muted fw-semibold">Filter by Category</label>
                            <select name="category" class="form-select">
                                <option value="">All Categories</option>
                                <?php foreach ($categories as $cat): ?>
                                <option value="<?php echo $cat['id']; ?>" <?php echo $categoryId == $cat['id'] ? 'selected' : ''; ?>>
                                    <?php echo e($cat['name']); ?>
                                </option>
                                <?php endforeach; ?>
                            </select>
                        </div>
                        <div class="col-md-3">
                            <button type="submit" class="btn btn-primary w-100">
                                <i class="bi bi-funnel me-1"></i>Apply Filter
                            </button>
                        </div>
                    </div>
                </form>
            </div>
        </div>

        <!-- RESULTS INFO -->
        <div class="d-flex justify-content-between align-items-center mb-3 flex-wrap gap-2">
            <p class="text-muted mb-0">
                Showing <strong><?php echo min($offset + 1, $total); ?>–<?php echo min($offset + $perPage, $total); ?></strong> 
                of <strong><?php echo $total; ?></strong> products
                <?php if ($search): ?> for "<strong><?php echo e($search); ?></strong>"<?php endif; ?>
                <?php if ($selectedCat): ?> in <strong><?php echo e($selectedCat); ?></strong><?php endif; ?>
            </p>
            <?php if ($search || $categoryId): ?>
            <a href="products.php" class="btn btn-sm btn-outline-secondary">
                <i class="bi bi-x me-1"></i>Clear Filters
            </a>
            <?php endif; ?>
        </div>

        <!-- PRODUCT GRID -->
        <?php if (!empty($products)): ?>
        <div class="row g-4">
            <?php foreach ($products as $product): ?>
            <div class="col-6 col-md-4 col-lg-3">
                <div class="product-card">
                    <div class="product-card-img">
                        <?php if ($product['image'] && file_exists(__DIR__ . '/uploads/' . $product['image'])): ?>
                            <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($product['image']); ?>" alt="<?php echo e($product['name']); ?>" loading="lazy">
                        <?php else: ?>
                            <i class="bi bi-gear-wide-connected no-img"></i>
                        <?php endif; ?>
                    </div>
                    <div class="product-card-body">
                        <div class="product-card-cat"><?php echo e($product['category_name'] ?? 'Uncategorized'); ?></div>
                        <div class="product-card-title"><?php echo e($product['name']); ?></div>
                        <div class="product-card-desc"><?php echo e(truncate($product['description'], 90)); ?></div>
                        <div class="d-flex justify-content-between align-items-center mt-2 pt-2 border-top">
                            <span class="product-price"><?php echo formatPrice($product['price']); ?></span>
                            <a href="product.php?id=<?php echo $product['id']; ?>" 
                               class="btn btn-sm btn-warning">
                                <i class="bi bi-cart3"></i> Shop Now
                            </a>
                        </div>
                    </div>
                </div>
            </div>
            <?php endforeach; ?>
        </div>

        <!-- PAGINATION -->
        <div class="mt-5">
            <?php
            $paginationUrl = 'products.php?' . ($search ? 'search=' . urlencode($search) . '&' : '') . ($categoryId ? 'category=' . $categoryId . '&' : '');
            echo paginate($total, $perPage, $page, rtrim($paginationUrl, '&?'));
            ?>
        </div>

        <?php else: ?>
        <div class="text-center py-5">
            <i class="bi bi-search text-muted" style="font-size:4rem;"></i>
            <h4 class="mt-3 text-muted">No products found</h4>
            <p class="text-muted">Try adjusting your search or filter.</p>
            <a href="products.php" class="btn btn-primary">View All Products</a>
        </div>
        <?php endif; ?>
    </div>
</div>

<?php include 'includes/footer.php'; ?>
