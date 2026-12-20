<?php
// ============================================================
// admin/products.php - Manage Products
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$pdo = getDB();
$action = $_GET['action'] ?? 'list';
$id     = (int)($_GET['id'] ?? 0);
$errors = [];

// ---- DELETE ----
if ($action === 'delete' && $id) {
    requireAdmin();
    $product = $pdo->prepare("SELECT image FROM products WHERE id = ?")->execute([$id]);
    $stmt = $pdo->prepare("SELECT image FROM products WHERE id = ?");
    $stmt->execute([$id]);
    $prod = $stmt->fetch();
    if ($prod && $prod['image'] && file_exists(UPLOADS_DIR . $prod['image'])) {
        unlink(UPLOADS_DIR . $prod['image']);
    }
    $pdo->prepare("DELETE FROM products WHERE id = ?")->execute([$id]);
    setFlash('success', 'Product deleted successfully.');
    header('Location: products.php');
    exit;
}

// ---- SAVE (Add/Edit) ----
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $name         = sanitize($_POST['name'] ?? '');
    $desc         = sanitize($_POST['description'] ?? '');
    $price        = (float)($_POST['price'] ?? 0);
    $categoryId   = (int)($_POST['category_id'] ?? 0);
    $status       = in_array($_POST['status'] ?? '', ['active', 'inactive']) ? $_POST['status'] : 'active';
    $stockStatus  = in_array($_POST['stock_status'] ?? '', ['in_stock', 'out_of_stock', 'low_stock']) ? $_POST['stock_status'] : 'in_stock';
    $existingImage = sanitize($_POST['existing_image'] ?? '');

    if (empty($name))  $errors[] = 'Product name is required.';
    if ($price < 0)    $errors[] = 'Price must be zero or more.';

    // Handle image upload
    $imagePath = $existingImage;
    if (!empty($_FILES['image']['name'])) {
        $upload = uploadImage($_FILES['image'], 'products');
        if ($upload['success']) {
            $imagePath = $upload['filename'];
            // Remove old image
            if ($existingImage && file_exists(UPLOADS_DIR . $existingImage)) {
                unlink(UPLOADS_DIR . $existingImage);
            }
        } else {
            $errors[] = $upload['error'];
        }
    }

    if (empty($errors)) {
        $editId = (int)($_POST['edit_id'] ?? 0);
        if ($editId) {
            $stmt = $pdo->prepare("UPDATE products SET name=?, description=?, price=?, category_id=?, image=?, status=?, stock_status=? WHERE id=?");
            $stmt->execute([$name, $desc, $price, $categoryId ?: null, $imagePath, $status, $stockStatus, $editId]);
            setFlash('success', 'Product updated successfully.');
        } else {
            $stmt = $pdo->prepare("INSERT INTO products (name, description, price, category_id, image, status, stock_status) VALUES (?, ?, ?, ?, ?, ?, ?)");
            $stmt->execute([$name, $desc, $price, $categoryId ?: null, $imagePath, $status, $stockStatus]);
            setFlash('success', 'Product added successfully.');
        }
        header('Location: products.php');
        exit;
    }
}

// ---- FETCH FOR EDIT ----
$editProduct = null;
if ($action === 'edit' && $id) {
    $stmt = $pdo->prepare("SELECT * FROM products WHERE id = ?");
    $stmt->execute([$id]);
    $editProduct = $stmt->fetch();
    if (!$editProduct) { header('Location: products.php'); exit; }
}

// ---- LIST ----
$search     = sanitize($_GET['search'] ?? '');
$catFilter  = (int)($_GET['cat'] ?? 0);
$page       = max(1, (int)($_GET['page'] ?? 1));
$perPage    = 15;
$offset     = ($page - 1) * $perPage;

$where = []; $params = [];
if ($search) { $where[] = "(p.name LIKE ? OR p.description LIKE ?)"; $params[] = "%$search%"; $params[] = "%$search%"; }
if ($catFilter) { $where[] = "p.category_id = ?"; $params[] = $catFilter; }
$whereSQL = $where ? 'WHERE ' . implode(' AND ', $where) : '';

$total = $pdo->prepare("SELECT COUNT(*) FROM products p $whereSQL"); $total->execute($params); $total = $total->fetchColumn();
$stmt = $pdo->prepare("SELECT p.*, c.name AS category_name FROM products p LEFT JOIN categories c ON p.category_id = c.id $whereSQL ORDER BY p.created_at DESC LIMIT $perPage OFFSET $offset");
$stmt->execute($params);
$products = $stmt->fetchAll();

$categories = $pdo->query("SELECT * FROM categories WHERE type='product' ORDER BY name")->fetchAll();

$adminPageTitle = 'Products';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<!-- PAGE HEADER -->
<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Products</h4>
        <p class="text-muted small mb-0">Manage your car parts and accessories inventory</p>
    </div>
    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#productModal" id="addProductBtn">
        <i class="bi bi-plus-lg me-2"></i>Add Product
    </button>
</div>

<!-- SEARCH & FILTER -->
<div class="card shadow-sm mb-4">
    <div class="card-body p-3">
        <form method="GET" class="row g-2 align-items-end">
            <div class="col-md-5">
                <input type="text" name="search" class="form-control" placeholder="Search products..." value="<?php echo e($search); ?>">
            </div>
            <div class="col-md-4">
                <select name="cat" class="form-select">
                    <option value="">All Categories</option>
                    <?php foreach ($categories as $cat): ?>
                    <option value="<?php echo $cat['id']; ?>" <?php echo $catFilter == $cat['id'] ? 'selected' : ''; ?>><?php echo e($cat['name']); ?></option>
                    <?php endforeach; ?>
                </select>
            </div>
            <div class="col-md-3 d-flex gap-2">
                <button type="submit" class="btn btn-primary flex-fill"><i class="bi bi-search me-1"></i>Search</button>
                <a href="products.php" class="btn btn-outline-secondary"><i class="bi bi-x"></i></a>
            </div>
        </form>
    </div>
</div>

<!-- PRODUCTS TABLE -->
<div class="card shadow-sm rounded-3">
    <div class="card-header d-flex justify-content-between align-items-center">
        <span class="fw-semibold"><?php echo $total; ?> Products</span>
    </div>
    <div class="table-responsive">
        <table class="table table-hover admin-table align-middle mb-0">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Product</th>
                    <th>Category</th>
                    <th>Price</th>
                    <th>Stock</th>
                    <th>Status</th>
                    <th>Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <?php if ($products): ?>
                <?php foreach ($products as $i => $prod): ?>
                <tr>
                    <td class="text-muted small"><?php echo $offset + $i + 1; ?></td>
                    <td>
                        <div class="d-flex align-items-center gap-2">
                            <?php if ($prod['image'] && file_exists(UPLOADS_DIR . $prod['image'])): ?>
                            <img src="<?php echo UPLOADS_URL . e($prod['image']); ?>" class="rounded" style="width:40px;height:40px;object-fit:cover" alt="">
                            <?php else: ?>
                            <div class="bg-light rounded d-flex align-items-center justify-content-center" style="width:40px;height:40px;">
                                <i class="bi bi-gear text-muted"></i>
                            </div>
                            <?php endif; ?>
                            <span class="fw-semibold"><?php echo e(truncate($prod['name'], 40)); ?></span>
                        </div>
                    </td>
                    <td class="text-muted small"><?php echo e($prod['category_name'] ?? '—'); ?></td>
                    <td class="fw-semibold text-nowrap"><?php echo formatPrice($prod['price']); ?></td>
                    <td>
                        <?php
                        $stockMap = ['in_stock' => ['success','In Stock'], 'low_stock' => ['warning text-dark','Low Stock'], 'out_of_stock' => ['danger','Out of Stock']];
                        $sk = $stockMap[$prod['stock_status'] ?? 'in_stock'] ?? $stockMap['in_stock'];
                        ?>
                        <span class="badge bg-<?php echo $sk[0]; ?>"><?php echo $sk[1]; ?></span>
                    </td>
                    <td>
                        <span class="badge bg-<?php echo $prod['status'] === 'active' ? 'success' : 'secondary'; ?>">
                            <?php echo ucfirst(e($prod['status'])); ?>
                        </span>
                    </td>
                    <td class="text-muted small"><?php echo date('d M Y', strtotime($prod['created_at'])); ?></td>
                    <td>
                        <div class="d-flex gap-1">
                            <button class="btn btn-sm btn-outline-primary edit-product-btn" 
                                data-id="<?php echo $prod['id']; ?>"
                                data-name="<?php echo e($prod['name']); ?>"
                                data-description="<?php echo e($prod['description']); ?>"
                                data-price="<?php echo $prod['price']; ?>"
                                data-category="<?php echo $prod['category_id']; ?>"
                                data-status="<?php echo e($prod['status']); ?>"
                                data-stock="<?php echo e($prod['stock_status'] ?? 'in_stock'); ?>"
                                data-image="<?php echo e($prod['image']); ?>">
                                <i class="bi bi-pencil"></i>
                            </button>
                            <a href="products.php?action=delete&id=<?php echo $prod['id']; ?>" 
                               class="btn btn-sm btn-outline-danger"
                               data-confirm="Delete '<?php echo e($prod['name']); ?>'? This cannot be undone.">
                                <i class="bi bi-trash"></i>
                            </a>
                        </div>
                    </td>
                </tr>
                <?php endforeach; ?>
                <?php else: ?>
                <tr><td colspan="8" class="text-center text-muted py-4">No products found. <a href="?action=add">Add your first product</a>.</td></tr>
                <?php endif; ?>
            </tbody>
        </table>
    </div>
    <?php if ($total > $perPage): ?>
    <div class="card-footer bg-transparent">
        <?php
        $paginationUrl = 'products.php?' . ($search ? 'search=' . urlencode($search) . '&' : '') . ($catFilter ? 'cat=' . $catFilter . '&' : '');
        echo paginate($total, $perPage, $page, rtrim($paginationUrl, '&?'));
        ?>
    </div>
    <?php endif; ?>
</div>

<!-- ADD/EDIT PRODUCT MODAL -->
<div class="modal fade" id="productModal" tabindex="-1">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <form method="POST" enctype="multipart/form-data">
                <input type="hidden" name="edit_id" id="modalEditId" value="">
                <input type="hidden" name="existing_image" id="modalExistingImage" value="">
                
                <div class="modal-header">
                    <h5 class="modal-title fw-bold" id="modalTitle">Add New Product</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <?php if (!empty($errors)): ?>
                    <div class="alert alert-danger">
                        <?php foreach ($errors as $e): ?><div><?php echo e($e); ?></div><?php endforeach; ?>
                    </div>
                    <?php endif; ?>

                    <div class="row g-3">
                        <div class="col-12">
                            <label class="form-label fw-semibold">Product Name *</label>
                            <input type="text" name="name" id="modalName" class="form-control" placeholder="e.g. Toyota Camry Oil Filter" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Category</label>
                            <select name="category_id" id="modalCategory" class="form-select">
                                <option value="">Select category...</option>
                                <?php foreach ($categories as $cat): ?>
                                <option value="<?php echo $cat['id']; ?>"><?php echo e($cat['name']); ?></option>
                                <?php endforeach; ?>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Price (UGX)</label>
                            <div class="input-group">
                                <span class="input-group-text">UGX</span>
                                <input type="number" name="price" id="modalPrice" class="form-control" placeholder="0" min="0" step="100">
                            </div>
                        </div>
                        <div class="col-12">
                            <label class="form-label fw-semibold">Description</label>
                            <textarea name="description" id="modalDescription" class="form-control" rows="3" placeholder="Product details, compatibility, specifications..."></textarea>
                        </div>
                        <div class="col-md-8">
                            <label class="form-label fw-semibold">Product Image</label>
                            <input type="file" name="image" class="form-control" accept="image/*" 
                                   onchange="previewImage(this, 'imgPreview')">
                            <div class="form-text">JPG, PNG, WEBP. Max 5MB.</div>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Preview</label>
                            <img id="imgPreview" src="" alt="Preview" class="img-thumbnail" style="height:80px;display:none;object-fit:cover;">
                            <img id="existingImgPreview" src="" alt="Current" class="img-thumbnail" style="height:80px;display:none;object-fit:cover;">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Status</label>
                            <select name="status" id="modalStatus" class="form-select">
                                <option value="active">Active</option>
                                <option value="inactive">Inactive</option>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Stock Status</label>
                            <select name="stock_status" id="modalStockStatus" class="form-select">
                                <option value="in_stock">✅ In Stock</option>
                                <option value="low_stock">⚠️ Low Stock</option>
                                <option value="out_of_stock">❌ Out of Stock</option>
                            </select>
                        </div>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary"><i class="bi bi-save me-2"></i>Save Product</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
// Populate modal for EDIT
document.querySelectorAll('.edit-product-btn').forEach(btn => {
    btn.addEventListener('click', function() {
        document.getElementById('modalTitle').textContent = 'Edit Product';
        document.getElementById('modalEditId').value = this.dataset.id;
        document.getElementById('modalName').value = this.dataset.name;
        document.getElementById('modalDescription').value = this.dataset.description;
        document.getElementById('modalPrice').value = this.dataset.price;
        document.getElementById('modalStatus').value = this.dataset.status;
        document.getElementById('modalStockStatus').value = this.dataset.stock || 'in_stock';
        document.getElementById('modalExistingImage').value = this.dataset.image;
        
        // Set category
        const select = document.getElementById('modalCategory');
        for (let option of select.options) {
            option.selected = (option.value == this.dataset.category);
        }
        
        // Show existing image
        const existPrev = document.getElementById('existingImgPreview');
        if (this.dataset.image) {
            existPrev.src = '<?php echo UPLOADS_URL; ?>' + this.dataset.image;
            existPrev.style.display = 'block';
        } else {
            existPrev.style.display = 'none';
        }
        
        const modal = new bootstrap.Modal(document.getElementById('productModal'));
        modal.show();
    });
});

// Reset modal on ADD
document.getElementById('addProductBtn').addEventListener('click', function() {
    document.getElementById('modalTitle').textContent = 'Add New Product';
    document.getElementById('modalEditId').value = '';
    document.getElementById('modalName').value = '';
    document.getElementById('modalDescription').value = '';
    document.getElementById('modalPrice').value = '';
    document.getElementById('modalStatus').value = 'active';
    document.getElementById('modalStockStatus').value = 'in_stock';
    document.getElementById('modalExistingImage').value = '';
    document.getElementById('imgPreview').style.display = 'none';
    document.getElementById('existingImgPreview').style.display = 'none';
    document.getElementById('modalCategory').selectedIndex = 0;
});
</script>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
