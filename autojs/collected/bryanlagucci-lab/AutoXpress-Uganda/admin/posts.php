<?php
// ============================================================
// admin/posts.php - Manage Blog Posts
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$pdo    = getDB();
$action = $_GET['action'] ?? 'list';
$id     = (int)($_GET['id'] ?? 0);
$errors = [];

// ---- DELETE ----
if ($action === 'delete' && $id) {
    requireAdmin();
    $stmt = $pdo->prepare("SELECT image FROM posts WHERE id = ?");
    $stmt->execute([$id]);
    $post = $stmt->fetch();
    if ($post && $post['image'] && file_exists(UPLOADS_DIR . $post['image'])) {
        unlink(UPLOADS_DIR . $post['image']);
    }
    $pdo->prepare("DELETE FROM posts WHERE id = ?")->execute([$id]);
    setFlash('success', 'Post deleted successfully.');
    header('Location: posts.php');
    exit;
}

// ---- SAVE ----
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $title          = sanitize($_POST['title'] ?? '');
    $content        = $_POST['content'] ?? '';   // raw HTML from TinyMCE
    $excerpt        = sanitize($_POST['excerpt'] ?? '');
    $categoryId     = (int)($_POST['category_id'] ?? 0);
    $status         = in_array($_POST['status'] ?? '', ['published', 'draft']) ? $_POST['status'] : 'published';
    $existingImage  = sanitize($_POST['existing_image'] ?? '');

    if (empty($title))   $errors[] = 'Post title is required.';
    if (empty($content)) $errors[] = 'Post content is required.';

    $imagePath = $existingImage;
    if (!empty($_FILES['image']['name'])) {
        $upload = uploadImage($_FILES['image'], 'blog');
        if ($upload['success']) {
            $imagePath = $upload['filename'];
            if ($existingImage && file_exists(UPLOADS_DIR . $existingImage)) unlink(UPLOADS_DIR . $existingImage);
        } else {
            $errors[] = $upload['error'];
        }
    }

    if (empty($errors)) {
        $currentUser = getCurrentUser();
        $editId = (int)($_POST['edit_id'] ?? 0);
        if ($editId) {
            $stmt = $pdo->prepare("UPDATE posts SET title=?, content=?, excerpt=?, category_id=?, image=?, status=? WHERE id=?");
            $stmt->execute([$title, $content, $excerpt, $categoryId ?: null, $imagePath, $status, $editId]);
            setFlash('success', 'Post updated successfully.');
        } else {
            $stmt = $pdo->prepare("INSERT INTO posts (title, content, excerpt, category_id, image, author_id, status) VALUES (?, ?, ?, ?, ?, ?, ?)");
            $stmt->execute([$title, $content, $excerpt, $categoryId ?: null, $imagePath, $currentUser['id'], $status]);
            setFlash('success', 'Post published successfully.');
        }
        header('Location: posts.php');
        exit;
    }
}

// ---- FETCH FOR EDIT ----
$editPost = null;
if (($action === 'edit' || $action === 'add') && $id) {
    $stmt = $pdo->prepare("SELECT * FROM posts WHERE id = ?");
    $stmt->execute([$id]);
    $editPost = $stmt->fetch();
    if (!$editPost) { header('Location: posts.php'); exit; }
}

// Show add/edit form?
$showForm = ($action === 'add' || ($action === 'edit' && $editPost) || !empty($errors));

// ---- LIST ----
$search  = sanitize($_GET['search'] ?? '');
$page    = max(1, (int)($_GET['page'] ?? 1));
$perPage = 15;
$offset  = ($page - 1) * $perPage;

$where  = []; $params = [];
if ($search) { $where[] = "(p.title LIKE ? OR p.content LIKE ?)"; $params[] = "%$search%"; $params[] = "%$search%"; }
$whereSQL = $where ? 'WHERE ' . implode(' AND ', $where) : '';

$total = $pdo->prepare("SELECT COUNT(*) FROM posts p $whereSQL"); $total->execute($params); $total = $total->fetchColumn();
$stmt  = $pdo->prepare("SELECT p.*, c.name AS category_name,
    COALESCE(u.full_name, 'Admin') AS author_name
    FROM posts p
    LEFT JOIN categories c ON p.category_id = c.id
    LEFT JOIN users u ON p.author_id = u.id
    $whereSQL ORDER BY p.created_at DESC LIMIT $perPage OFFSET $offset");
$stmt->execute($params);
$posts = $stmt->fetchAll();

$categories = $pdo->query("SELECT * FROM categories WHERE type='blog' ORDER BY name")->fetchAll();

$adminPageTitle = $showForm ? ($editPost ? 'Edit Post' : 'New Post') : 'Blog Posts';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<?php if ($showForm): ?>
<!-- ============================================================
     ADD / EDIT POST FORM
============================================================ -->
<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0"><?php echo $editPost ? 'Edit Post' : 'New Blog Post'; ?></h4>
        <p class="text-muted small mb-0"><?php echo $editPost ? 'Update post content and settings' : 'Create a new article or guide'; ?></p>
    </div>
    <a href="posts.php" class="btn btn-outline-secondary"><i class="bi bi-arrow-left me-2"></i>Back to Posts</a>
</div>

<?php if (!empty($errors)): ?>
<div class="alert alert-danger">
    <?php foreach ($errors as $err): ?><div><?php echo e($err); ?></div><?php endforeach; ?>
</div>
<?php endif; ?>

<form method="POST" enctype="multipart/form-data">
    <input type="hidden" name="edit_id"        value="<?php echo $editPost ? $editPost['id'] : ''; ?>">
    <input type="hidden" name="existing_image" value="<?php echo $editPost ? e($editPost['image']) : ''; ?>">

    <div class="row g-4">
        <!-- Main Content -->
        <div class="col-lg-8">
            <div class="card shadow-sm rounded-3 mb-4">
                <div class="card-body p-4">
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Post Title *</label>
                        <input type="text" name="title" class="form-control form-control-lg"
                               placeholder="Enter post title..."
                               value="<?php echo e($editPost['title'] ?? ($_POST['title'] ?? '')); ?>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Content *</label>
                        <textarea name="content" class="form-control wysiwyg" rows="12"><?php echo htmlspecialchars($editPost['content'] ?? ($_POST['content'] ?? '')); ?></textarea>
                    </div>
                    <div>
                        <label class="form-label fw-semibold">Excerpt <span class="text-muted fw-normal">(short summary shown in listings)</span></label>
                        <textarea name="excerpt" class="form-control" rows="2"
                                  placeholder="A brief summary of this post..."><?php echo e($editPost['excerpt'] ?? ($_POST['excerpt'] ?? '')); ?></textarea>
                    </div>
                </div>
            </div>
        </div>

        <!-- Sidebar Settings -->
        <div class="col-lg-4">
            <!-- Publish Box -->
            <div class="card shadow-sm rounded-3 mb-3">
                <div class="card-header fw-semibold">Publish</div>
                <div class="card-body">
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Status</label>
                        <select name="status" class="form-select">
                            <option value="published" <?php echo ($editPost['status'] ?? '') === 'published' ? 'selected' : ''; ?>>Published</option>
                            <option value="draft"     <?php echo ($editPost['status'] ?? '') === 'draft'     ? 'selected' : ''; ?>>Draft</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Category</label>
                        <select name="category_id" class="form-select">
                            <option value="">No category</option>
                            <?php foreach ($categories as $cat): ?>
                            <option value="<?php echo $cat['id']; ?>" <?php echo ($editPost['category_id'] ?? 0) == $cat['id'] ? 'selected' : ''; ?>>
                                <?php echo e($cat['name']); ?>
                            </option>
                            <?php endforeach; ?>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">
                        <i class="bi bi-save me-2"></i><?php echo $editPost ? 'Update Post' : 'Publish Post'; ?>
                    </button>
                </div>
            </div>

            <!-- Featured Image -->
            <div class="card shadow-sm rounded-3">
                <div class="card-header fw-semibold">Featured Image</div>
                <div class="card-body">
                    <?php if (!empty($editPost['image']) && file_exists(UPLOADS_DIR . $editPost['image'])): ?>
                    <img src="<?php echo UPLOADS_URL . e($editPost['image']); ?>" class="img-fluid rounded mb-2" alt="Current image">
                    <div class="text-muted small mb-2">Current image. Upload a new one to replace.</div>
                    <?php endif; ?>
                    <img id="newImgPreview" src="" alt="Preview" class="img-fluid rounded mb-2" style="display:none;">
                    <input type="file" name="image" class="form-control" accept="image/*"
                           onchange="previewImage(this, 'newImgPreview')">
                    <div class="form-text">JPG, PNG, WEBP — Max 5MB</div>
                </div>
            </div>
        </div>
    </div>
</form>

<?php else: ?>
<!-- ============================================================
     POSTS LIST
============================================================ -->
<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Blog Posts</h4>
        <p class="text-muted small mb-0">Manage articles, tips and guides</p>
    </div>
    <a href="posts.php?action=add" class="btn btn-primary">
        <i class="bi bi-plus-lg me-2"></i>New Post
    </a>
</div>

<!-- Search -->
<div class="card shadow-sm mb-4">
    <div class="card-body p-3">
        <form method="GET" class="row g-2">
            <div class="col-md-8">
                <input type="text" name="search" class="form-control" placeholder="Search posts by title..." value="<?php echo e($search); ?>">
            </div>
            <div class="col-md-4 d-flex gap-2">
                <button type="submit" class="btn btn-primary flex-fill"><i class="bi bi-search me-1"></i>Search</button>
                <a href="posts.php" class="btn btn-outline-secondary"><i class="bi bi-x"></i></a>
            </div>
        </form>
    </div>
</div>

<div class="card shadow-sm rounded-3">
    <div class="card-header"><span class="fw-semibold"><?php echo $total; ?> Posts</span></div>
    <div class="table-responsive">
        <table class="table table-hover admin-table align-middle mb-0">
            <thead>
                <tr>
                    <th>Title</th>
                    <th>Category</th>
                    <th>Author</th>
                    <th>Status</th>
                    <th>Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <?php if ($posts): ?>
                <?php foreach ($posts as $post): ?>
                <tr>
                    <td>
                        <div class="d-flex align-items-center gap-2">
                            <?php if ($post['image'] && file_exists(UPLOADS_DIR . $post['image'])): ?>
                            <img src="<?php echo UPLOADS_URL . e($post['image']); ?>" class="rounded" style="width:40px;height:40px;object-fit:cover" alt="">
                            <?php else: ?>
                            <div class="bg-light rounded d-flex align-items-center justify-content-center" style="width:40px;height:40px;">
                                <i class="bi bi-file-text text-muted"></i>
                            </div>
                            <?php endif; ?>
                            <div>
                                <div class="fw-semibold"><?php echo e(truncate($post['title'], 50)); ?></div>
                                <div class="text-muted small"><?php echo e(truncate(strip_tags($post['excerpt'] ?: $post['content']), 60)); ?></div>
                            </div>
                        </div>
                    </td>
                    <td class="text-muted small"><?php echo e($post['category_name'] ?? '—'); ?></td>
                    <td class="text-muted small"><?php echo e($post['author_name'] ?? '—'); ?></td>
                    <td>
                        <span class="badge bg-<?php echo $post['status'] === 'published' ? 'success' : 'secondary'; ?>">
                            <?php echo ucfirst(e($post['status'])); ?>
                        </span>
                    </td>
                    <td class="text-muted small"><?php echo date('d M Y', strtotime($post['created_at'])); ?></td>
                    <td>
                        <div class="d-flex gap-1">
                            <a href="posts.php?action=edit&id=<?php echo $post['id']; ?>" class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i></a>
                            <a href="../blog.php?id=<?php echo $post['id']; ?>" class="btn btn-sm btn-outline-secondary" target="_blank"><i class="bi bi-eye"></i></a>
                            <?php if (isAdmin()): ?>
                            <a href="posts.php?action=delete&id=<?php echo $post['id']; ?>"
                               class="btn btn-sm btn-outline-danger"
                               data-confirm="Delete this post? All its comments will also be deleted.">
                                <i class="bi bi-trash"></i>
                            </a>
                            <?php endif; ?>
                        </div>
                    </td>
                </tr>
                <?php endforeach; ?>
                <?php else: ?>
                <tr><td colspan="6" class="text-center text-muted py-4">No posts found. <a href="posts.php?action=add">Write your first post</a>.</td></tr>
                <?php endif; ?>
            </tbody>
        </table>
    </div>
    <?php if ($total > $perPage): ?>
    <div class="card-footer bg-transparent">
        <?php
        $paginationUrl = 'posts.php?' . ($search ? 'search=' . urlencode($search) . '&' : '');
        echo paginate($total, $perPage, $page, rtrim($paginationUrl, '&?'));
        ?>
    </div>
    <?php endif; ?>
</div>
<?php endif; ?>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
