<?php
// ============================================================
// admin/gallery.php - Manage Gallery
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$pdo    = getDB();
$errors = [];

// ---- DELETE ----
if (($_GET['action'] ?? '') === 'delete') {
    requireAdmin();
    $id   = (int)($_GET['id'] ?? 0);
    $stmt = $pdo->prepare("SELECT image FROM gallery WHERE id=?");
    $stmt->execute([$id]);
    $row = $stmt->fetch();
    if ($row && $row['image'] && file_exists(UPLOADS_DIR . 'gallery/' . $row['image'])) {
        unlink(UPLOADS_DIR . 'gallery/' . $row['image']);
    }
    $pdo->prepare("DELETE FROM gallery WHERE id=?")->execute([$id]);
    setFlash('success', 'Image deleted from gallery.');
    header('Location: gallery.php');
    exit;
}

// ---- UPLOAD ----
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $title       = sanitize($_POST['title'] ?? '');
    $description = sanitize($_POST['description'] ?? '');
    $editId      = (int)($_POST['edit_id'] ?? 0);
    $existing    = sanitize($_POST['existing_image'] ?? '');

    $imagePath = $existing;
    if (!empty($_FILES['image']['name'])) {
        $upload = uploadImage($_FILES['image'], 'gallery');
        if ($upload['success']) {
            // Store just filename for gallery
            $imagePath = basename($upload['filename']);
            if ($existing && file_exists(UPLOADS_DIR . 'gallery/' . $existing)) unlink(UPLOADS_DIR . 'gallery/' . $existing);
        } else {
            $errors[] = $upload['error'];
        }
    }

    if (empty($errors)) {
        if ($editId) {
            $pdo->prepare("UPDATE gallery SET title=?, description=?, image=? WHERE id=?")->execute([$title, $description, $imagePath, $editId]);
            setFlash('success', 'Gallery image updated.');
        } else {
            if (empty($imagePath)) {
                $errors[] = 'Please select an image to upload.';
            } else {
                $pdo->prepare("INSERT INTO gallery (title, description, image) VALUES (?, ?, ?)")->execute([$title, $description, $imagePath]);
                setFlash('success', 'Image added to gallery.');
            }
        }
        if (empty($errors)) { header('Location: gallery.php'); exit; }
    }
}

// ---- LIST ----
$gallery = $pdo->query("SELECT * FROM gallery ORDER BY created_at DESC")->fetchAll();

$adminPageTitle = 'Gallery';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Gallery</h4>
        <p class="text-muted small mb-0"><?php echo count($gallery); ?> images in the gallery</p>
    </div>
    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#galleryModal" id="addGalleryBtn">
        <i class="bi bi-image me-2"></i>Upload Image
    </button>
</div>

<?php if (!empty($errors)): ?>
<div class="alert alert-danger"><?php foreach ($errors as $err) echo e($err) . '<br>'; ?></div>
<?php endif; ?>

<!-- GALLERY GRID -->
<?php if ($gallery): ?>
<div class="row g-3">
    <?php foreach ($gallery as $img): ?>
    <div class="col-6 col-md-4 col-lg-3">
        <div class="card shadow-sm rounded-3 overflow-hidden h-100">
            <div style="height:180px;overflow:hidden;background:#f3f4f6">
                <?php if ($img['image'] && file_exists(UPLOADS_DIR . 'gallery/' . $img['image'])): ?>
                <img src="<?php echo UPLOADS_URL; ?>gallery/<?php echo e($img['image']); ?>"
                     class="w-100 h-100" style="object-fit:cover" alt="<?php echo e($img['title']); ?>">
                <?php else: ?>
                <div class="d-flex align-items-center justify-content-center h-100">
                    <i class="bi bi-image text-muted fs-1"></i>
                </div>
                <?php endif; ?>
            </div>
            <div class="card-body p-2">
                <div class="fw-semibold small text-truncate"><?php echo e($img['title'] ?: 'Untitled'); ?></div>
                <?php if ($img['description']): ?>
                <div class="text-muted" style="font-size:0.72rem"><?php echo e(truncate($img['description'], 50)); ?></div>
                <?php endif; ?>
                <div class="text-muted" style="font-size:0.7rem"><?php echo date('d M Y', strtotime($img['created_at'])); ?></div>
            </div>
            <div class="card-footer p-2 d-flex gap-1 bg-transparent">
                <button class="btn btn-sm btn-outline-primary flex-fill edit-gallery-btn"
                        data-id="<?php echo $img['id']; ?>"
                        data-title="<?php echo e($img['title']); ?>"
                        data-description="<?php echo e($img['description']); ?>"
                        data-image="<?php echo e($img['image']); ?>">
                    <i class="bi bi-pencil"></i>
                </button>
                <?php if (isAdmin()): ?>
                <a href="gallery.php?action=delete&id=<?php echo $img['id']; ?>"
                   class="btn btn-sm btn-outline-danger flex-fill"
                   data-confirm="Delete this gallery image?">
                    <i class="bi bi-trash"></i>
                </a>
                <?php endif; ?>
            </div>
        </div>
    </div>
    <?php endforeach; ?>
</div>
<?php else: ?>
<div class="text-center py-5 text-muted">
    <i class="bi bi-images fs-1 d-block mb-3"></i>
    <p>No gallery images yet. Upload your first photo!</p>
    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#galleryModal">
        <i class="bi bi-upload me-2"></i>Upload Image
    </button>
</div>
<?php endif; ?>

<!-- UPLOAD/EDIT MODAL -->
<div class="modal fade" id="galleryModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="POST" enctype="multipart/form-data">
                <input type="hidden" name="edit_id"       id="galleryEditId"    value="">
                <input type="hidden" name="existing_image" id="galleryExistImg"  value="">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold" id="galleryModalTitle">Upload Gallery Image</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Image Title</label>
                        <input type="text" name="title" id="galleryTitle" class="form-control" placeholder="e.g. Store Front">
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Description</label>
                        <textarea name="description" id="galleryDesc" class="form-control" rows="2" placeholder="Optional description..."></textarea>
                    </div>
                    <div>
                        <label class="form-label fw-semibold">Image</label>
                        <input type="file" name="image" class="form-control" accept="image/*"
                               onchange="previewImage(this,'galleryPreview')">
                        <div class="form-text">JPG, PNG, WEBP — Max 5MB</div>
                    </div>
                    <img id="galleryPreview"     src="" style="display:none;margin-top:10px" class="img-thumbnail" style="height:80px">
                    <img id="galleryExistPreview" src="" style="display:none;margin-top:10px" class="img-thumbnail" style="height:80px">
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary"><i class="bi bi-upload me-2"></i>Upload</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
document.querySelectorAll('.edit-gallery-btn').forEach(btn => {
    btn.addEventListener('click', function() {
        document.getElementById('galleryModalTitle').textContent = 'Edit Gallery Image';
        document.getElementById('galleryEditId').value = this.dataset.id;
        document.getElementById('galleryTitle').value = this.dataset.title;
        document.getElementById('galleryDesc').value = this.dataset.description;
        document.getElementById('galleryExistImg').value = this.dataset.image;
        const ep = document.getElementById('galleryExistPreview');
        ep.src = '<?php echo UPLOADS_URL; ?>gallery/' + this.dataset.image;
        ep.style.display = this.dataset.image ? 'block' : 'none';
        new bootstrap.Modal(document.getElementById('galleryModal')).show();
    });
});
document.getElementById('addGalleryBtn').addEventListener('click', function() {
    document.getElementById('galleryModalTitle').textContent = 'Upload Gallery Image';
    document.getElementById('galleryEditId').value = '';
    document.getElementById('galleryTitle').value = '';
    document.getElementById('galleryDesc').value = '';
    document.getElementById('galleryExistImg').value = '';
    document.getElementById('galleryPreview').style.display = 'none';
    document.getElementById('galleryExistPreview').style.display = 'none';
});
</script>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
