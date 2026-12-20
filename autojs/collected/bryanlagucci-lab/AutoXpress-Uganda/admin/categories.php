<?php
// ============================================================
// admin/categories.php - Manage Categories
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$pdo    = getDB();
$errors = [];

// ---- DELETE ----
if ($_GET['action'] ?? '' === 'delete') {
    requireAdmin();
    $id = (int)($_GET['id'] ?? 0);
    if ($id) {
        $pdo->prepare("DELETE FROM categories WHERE id = ?")->execute([$id]);
        setFlash('success', 'Category deleted.');
    }
    header('Location: categories.php');
    exit;
}

// ---- SAVE ----
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $name   = sanitize($_POST['name'] ?? '');
    $type   = in_array($_POST['type'] ?? '', ['product', 'blog']) ? $_POST['type'] : 'product';
    $editId = (int)($_POST['edit_id'] ?? 0);
    $slug   = createSlug($name);

    if (empty($name)) {
        $errors[] = 'Category name is required.';
    } else {
        // Check unique slug (excluding current on edit)
        $stmt = $pdo->prepare("SELECT id FROM categories WHERE slug = ? AND id != ?");
        $stmt->execute([$slug, $editId]);
        if ($stmt->fetch()) {
            $slug = $slug . '-' . time(); // Make unique
        }

        if ($editId) {
            $pdo->prepare("UPDATE categories SET name=?, slug=?, type=? WHERE id=?")->execute([$name, $slug, $type, $editId]);
            setFlash('success', 'Category updated.');
        } else {
            $pdo->prepare("INSERT INTO categories (name, slug, type) VALUES (?, ?, ?)")->execute([$name, $slug, $type]);
            setFlash('success', 'Category added.');
        }
        header('Location: categories.php');
        exit;
    }
}

// ---- LIST ----
$categories = $pdo->query("
    SELECT c.*,
        (SELECT COUNT(*) FROM products WHERE category_id = c.id) AS product_count,
        (SELECT COUNT(*) FROM posts WHERE category_id = c.id) AS post_count
    FROM categories c
    ORDER BY c.type, c.name
")->fetchAll();

$adminPageTitle = 'Categories';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Categories</h4>
        <p class="text-muted small mb-0">Organise products and blog posts</p>
    </div>
    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#catModal" id="addCatBtn">
        <i class="bi bi-plus-lg me-2"></i>Add Category
    </button>
</div>

<div class="row g-4">
    <!-- Product Categories -->
    <div class="col-md-6">
        <div class="card shadow-sm rounded-3">
            <div class="card-header fw-semibold d-flex align-items-center gap-2">
                <i class="bi bi-gear text-primary"></i> Product Categories
            </div>
            <div class="table-responsive">
                <table class="table table-hover admin-table mb-0">
                    <thead><tr><th>Name</th><th>Products</th><th>Actions</th></tr></thead>
                    <tbody>
                        <?php $pc = array_filter($categories, fn($c) => $c['type'] === 'product'); ?>
                        <?php if ($pc): ?>
                        <?php foreach ($pc as $cat): ?>
                        <tr>
                            <td><span class="fw-semibold"><?php echo e($cat['name']); ?></span><br><span class="text-muted small"><?php echo e($cat['slug']); ?></span></td>
                            <td><span class="badge bg-primary"><?php echo $cat['product_count']; ?></span></td>
                            <td>
                                <div class="d-flex gap-1">
                                    <button class="btn btn-sm btn-outline-primary edit-cat-btn"
                                            data-id="<?php echo $cat['id']; ?>"
                                            data-name="<?php echo e($cat['name']); ?>"
                                            data-type="<?php echo e($cat['type']); ?>">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <?php if (isAdmin()): ?>
                                    <a href="categories.php?action=delete&id=<?php echo $cat['id']; ?>"
                                       class="btn btn-sm btn-outline-danger"
                                       data-confirm="Delete '<?php echo e($cat['name']); ?>'? Products in this category will lose their category.">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                    <?php endif; ?>
                                </div>
                            </td>
                        </tr>
                        <?php endforeach; ?>
                        <?php else: ?>
                        <tr><td colspan="3" class="text-center text-muted py-3">No product categories yet.</td></tr>
                        <?php endif; ?>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <!-- Blog Categories -->
    <div class="col-md-6">
        <div class="card shadow-sm rounded-3">
            <div class="card-header fw-semibold d-flex align-items-center gap-2">
                <i class="bi bi-file-text text-success"></i> Blog Categories
            </div>
            <div class="table-responsive">
                <table class="table table-hover admin-table mb-0">
                    <thead><tr><th>Name</th><th>Posts</th><th>Actions</th></tr></thead>
                    <tbody>
                        <?php $bc = array_filter($categories, fn($c) => $c['type'] === 'blog'); ?>
                        <?php if ($bc): ?>
                        <?php foreach ($bc as $cat): ?>
                        <tr>
                            <td><span class="fw-semibold"><?php echo e($cat['name']); ?></span><br><span class="text-muted small"><?php echo e($cat['slug']); ?></span></td>
                            <td><span class="badge bg-success"><?php echo $cat['post_count']; ?></span></td>
                            <td>
                                <div class="d-flex gap-1">
                                    <button class="btn btn-sm btn-outline-primary edit-cat-btn"
                                            data-id="<?php echo $cat['id']; ?>"
                                            data-name="<?php echo e($cat['name']); ?>"
                                            data-type="<?php echo e($cat['type']); ?>">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <?php if (isAdmin()): ?>
                                    <a href="categories.php?action=delete&id=<?php echo $cat['id']; ?>"
                                       class="btn btn-sm btn-outline-danger"
                                       data-confirm="Delete '<?php echo e($cat['name']); ?>'? Posts in this category will lose their category.">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                    <?php endif; ?>
                                </div>
                            </td>
                        </tr>
                        <?php endforeach; ?>
                        <?php else: ?>
                        <tr><td colspan="3" class="text-center text-muted py-3">No blog categories yet.</td></tr>
                        <?php endif; ?>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<!-- ADD/EDIT MODAL -->
<div class="modal fade" id="catModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="POST">
                <input type="hidden" name="edit_id" id="catEditId" value="">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold" id="catModalTitle">Add Category</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <?php if (!empty($errors)): ?>
                    <div class="alert alert-danger small"><?php foreach ($errors as $err) echo e($err) . '<br>'; ?></div>
                    <?php endif; ?>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Category Name *</label>
                        <input type="text" name="name" id="catName" class="form-control" placeholder="e.g. Engine Parts" required>
                    </div>
                    <div>
                        <label class="form-label fw-semibold">Type</label>
                        <select name="type" id="catType" class="form-select">
                            <option value="product">Product Category</option>
                            <option value="blog">Blog Category</option>
                        </select>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary"><i class="bi bi-save me-2"></i>Save</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
document.querySelectorAll('.edit-cat-btn').forEach(btn => {
    btn.addEventListener('click', function() {
        document.getElementById('catModalTitle').textContent = 'Edit Category';
        document.getElementById('catEditId').value = this.dataset.id;
        document.getElementById('catName').value = this.dataset.name;
        document.getElementById('catType').value = this.dataset.type;
        new bootstrap.Modal(document.getElementById('catModal')).show();
    });
});
document.getElementById('addCatBtn').addEventListener('click', function() {
    document.getElementById('catModalTitle').textContent = 'Add Category';
    document.getElementById('catEditId').value = '';
    document.getElementById('catName').value = '';
    document.getElementById('catType').value = 'product';
});
</script>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
