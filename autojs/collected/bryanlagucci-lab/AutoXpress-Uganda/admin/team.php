<?php
// ============================================================
// admin/team.php - Manage Team Members
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$pdo = getDB();
$action = $_GET['action'] ?? 'list';
$id = (int)($_GET['id'] ?? 0);
$errors = [];

// ---- DELETE ----
if ($action === 'delete' && $id) {
    requireAdmin();
    $stmt = $pdo->prepare("SELECT image FROM team_members WHERE id = ?");
    $stmt->execute([$id]);
    $member = $stmt->fetch();
    if ($member && $member['image'] && file_exists(UPLOADS_DIR . $member['image'])) {
        unlink(UPLOADS_DIR . $member['image']);
    }
    $pdo->prepare("DELETE FROM team_members WHERE id = ?")->execute([$id]);
    setFlash('success', 'Team member deleted successfully.');
    header('Location: team.php');
    exit;
}

// ---- SAVE ----
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $name = sanitize($_POST['name'] ?? '');
    $role = sanitize($_POST['role'] ?? '');
    $description = sanitize($_POST['description'] ?? '');
    $displayOrder = (int)($_POST['display_order'] ?? 0);
    $status = in_array($_POST['status'] ?? '', ['active', 'inactive']) ? $_POST['status'] : 'active';
    $existingImage = sanitize($_POST['existing_image'] ?? '');

    if (empty($name)) $errors[] = 'Team member name is required.';
    if (empty($role)) $errors[] = 'Role is required.';

    $imagePath = $existingImage;
    if (!empty($_FILES['image']['name'])) {
        $upload = uploadImage($_FILES['image'], 'team');
        if ($upload['success']) {
            $imagePath = $upload['filename'];
            if ($existingImage && file_exists(UPLOADS_DIR . $existingImage)) unlink(UPLOADS_DIR . $existingImage);
        } else {
            $errors[] = $upload['error'];
        }
    }

    if (empty($errors)) {
        $editId = (int)($_POST['edit_id'] ?? 0);
        if ($editId) {
            $stmt = $pdo->prepare("UPDATE team_members SET name=?, role=?, description=?, image=?, display_order=?, status=? WHERE id=?");
            $stmt->execute([$name, $role, $description, $imagePath, $displayOrder, $status, $editId]);
            setFlash('success', 'Team member updated successfully.');
        } else {
            $stmt = $pdo->prepare("INSERT INTO team_members (name, role, description, image, display_order, status) VALUES (?, ?, ?, ?, ?, ?)");
            $stmt->execute([$name, $role, $description, $imagePath, $displayOrder, $status]);
            setFlash('success', 'Team member added successfully.');
        }
        header('Location: team.php');
        exit;
    }
}

// ---- FETCH FOR EDIT ----
$editMember = null;
if (($action === 'edit' || $action === 'add') && $id) {
    $stmt = $pdo->prepare("SELECT * FROM team_members WHERE id = ?");
    $stmt->execute([$id]);
    $editMember = $stmt->fetch();
    if (!$editMember) { header('Location: team.php'); exit; }
}

// Show add/edit form?
$showForm = ($action === 'add' || ($action === 'edit' && $editMember) || !empty($errors));

// ---- LIST ----
$members = $pdo->query("SELECT * FROM team_members ORDER BY display_order ASC, created_at DESC")->fetchAll();

$adminPageTitle = $showForm ? ($editMember ? 'Edit Team Member' : 'New Team Member') : 'Team Members';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<?php if ($showForm): ?>
<!-- ============================================================
     ADD / EDIT TEAM MEMBER FORM
============================================================ -->
<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0"><?php echo $editMember ? 'Edit Team Member' : 'New Team Member'; ?></h4>
        <p class="text-muted small mb-0"><?php echo $editMember ? 'Update team member information' : 'Add a new team member to your about page'; ?></p>
    </div>
    <a href="team.php" class="btn btn-outline-secondary"><i class="bi bi-arrow-left me-2"></i>Back to Team</a>
</div>

<?php if (!empty($errors)): ?>
<div class="alert alert-danger">
    <?php foreach ($errors as $err): ?><div><?php echo e($err); ?></div><?php endforeach; ?>
</div>
<?php endif; ?>

<form method="POST" enctype="multipart/form-data">
    <input type="hidden" name="edit_id" value="<?php echo $editMember ? $editMember['id'] : ''; ?>">
    <input type="hidden" name="existing_image" value="<?php echo $editMember ? e($editMember['image']) : ''; ?>">

    <div class="row g-4">
        <!-- Main Content -->
        <div class="col-lg-8">
            <div class="card shadow-sm rounded-3 mb-4">
                <div class="card-body p-4">
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Full Name *</label>
                            <input type="text" name="name" class="form-control"
                                   value="<?php echo e($editMember['name'] ?? ($_POST['name'] ?? '')); ?>" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Role/Position *</label>
                            <input type="text" name="role" class="form-control"
                                   value="<?php echo e($editMember['role'] ?? ($_POST['role'] ?? '')); ?>" required>
                        </div>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Description</label>
                        <textarea name="description" class="form-control" rows="3"
                                  placeholder="Brief description of this team member's role and experience..."><?php echo e($editMember['description'] ?? ($_POST['description'] ?? '')); ?></textarea>
                    </div>
                </div>
            </div>
        </div>

        <!-- Sidebar Settings -->
        <div class="col-lg-4">
            <!-- Publish Box -->
            <div class="card shadow-sm rounded-3 mb-3">
                <div class="card-header fw-semibold">Settings</div>
                <div class="card-body">
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Display Order</label>
                        <input type="number" name="display_order" class="form-control"
                               value="<?php echo $editMember['display_order'] ?? 0; ?>" min="0"
                               placeholder="0 = first, higher numbers appear later">
                        <div class="form-text">Lower numbers appear first</div>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Status</label>
                        <select name="status" class="form-select">
                            <option value="active" <?php echo ($editMember['status'] ?? '') === 'active' ? 'selected' : ''; ?>>Active</option>
                            <option value="inactive" <?php echo ($editMember['status'] ?? '') === 'inactive' ? 'selected' : ''; ?>>Inactive</option>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">
                        <i class="bi bi-save me-2"></i><?php echo $editMember ? 'Update Member' : 'Add Member'; ?>
                    </button>
                </div>
            </div>

            <!-- Profile Image -->
            <div class="card shadow-sm rounded-3">
                <div class="card-header fw-semibold">Profile Image</div>
                <div class="card-body">
                    <?php if (!empty($editMember['image']) && file_exists(UPLOADS_DIR . $editMember['image'])): ?>
                    <img src="<?php echo UPLOADS_URL . e($editMember['image']); ?>" class="img-fluid rounded mb-2" alt="Current image">
                    <div class="text-muted small mb-2">Current image. Upload a new one to replace.</div>
                    <?php endif; ?>
                    <img id="newImgPreview" src="" alt="Preview" class="img-fluid rounded mb-2" style="display:none;">
                    <input type="file" name="image" class="form-control" accept="image/*"
                           onchange="previewImage(this, 'newImgPreview')">
                    <div class="form-text">JPG, PNG, WEBP — Max 5MB — Square images work best</div>
                </div>
            </div>
        </div>
    </div>
</form>

<?php else: ?>
<!-- ============================================================
     TEAM MEMBERS LIST
============================================================ -->
<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Team Members</h4>
        <p class="text-muted small mb-0">Manage team members displayed on the About page</p>
    </div>
    <a href="team.php?action=add" class="btn btn-primary">
        <i class="bi bi-plus-lg me-2"></i>Add Team Member
    </a>
</div>

<!-- Team Members Table -->
<div class="card shadow-sm">
    <div class="card-body p-0">
        <?php if (empty($members)): ?>
        <div class="text-center py-5">
            <i class="bi bi-people text-muted" style="font-size:3rem;"></i>
            <h5 class="text-muted mt-3">No Team Members Yet</h5>
            <p class="text-muted">Add your first team member to get started.</p>
            <a href="team.php?action=add" class="btn btn-primary">Add Team Member</a>
        </div>
        <?php else: ?>
        <div class="table-responsive">
            <table class="table table-hover admin-table mb-0">
                <thead>
                    <tr>
                        <th>Image</th>
                        <th>Name</th>
                        <th>Role</th>
                        <th>Order</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <?php foreach ($members as $member): ?>
                    <tr>
                        <td>
                            <?php if ($member['image'] && file_exists(UPLOADS_DIR . $member['image'])): ?>
                                <img src="<?php echo UPLOADS_URL . e($member['image']); ?>" class="rounded" width="40" height="40" alt="Profile">
                            <?php else: ?>
                                <div class="bg-light rounded d-flex align-items-center justify-content-center" style="width:40px;height:40px;">
                                    <i class="bi bi-person text-muted"></i>
                                </div>
                            <?php endif; ?>
                        </td>
                        <td class="fw-semibold"><?php echo e($member['name']); ?></td>
                        <td><?php echo e($member['role']); ?></td>
                        <td><?php echo $member['display_order']; ?></td>
                        <td>
                            <span class="badge bg-<?php echo $member['status'] === 'active' ? 'success' : 'secondary'; ?>">
                                <?php echo ucfirst($member['status']); ?>
                            </span>
                        </td>
                        <td>
                            <div class="action-buttons d-flex gap-2">
                                <a href="team.php?action=edit&id=<?php echo $member['id']; ?>" class="btn btn-outline-primary btn-sm">
                                    <i class="bi bi-pencil"></i>
                                </a>
                                <a href="team.php?action=delete&id=<?php echo $member['id']; ?>"
                                   onclick="return confirm('Are you sure you want to delete this team member?')"
                                   class="btn btn-outline-danger btn-sm">
                                    <i class="bi bi-trash"></i>
                                </a>
                            </div>
                        </td>
                    </tr>
                    <?php endforeach; ?>
                </tbody>
            </table>
        </div>
        <?php endif; ?>
    </div>
</div>

<?php endif; ?>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>