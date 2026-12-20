<?php
// ============================================================
// admin/users.php - Manage Users (Admin only)
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireAdmin(); // Only admins can manage users

$pdo    = getDB();
$errors = [];

// ---- DELETE ----
if (($_GET['action'] ?? '') === 'delete') {
    $id = (int)($_GET['id'] ?? 0);
    if ($id == getCurrentUser()['id']) {
        setFlash('error', 'You cannot delete your own account.');
    } else {
        $pdo->prepare("DELETE FROM users WHERE id=?")->execute([$id]);
        setFlash('success', 'User deleted.');
    }
    header('Location: users.php');
    exit;
}

// ---- SAVE ----
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $username  = sanitize($_POST['username'] ?? '');
    $fullName  = sanitize($_POST['full_name'] ?? '');
    $email     = filter_var($_POST['email'] ?? '', FILTER_SANITIZE_EMAIL);
    $role      = in_array($_POST['role'] ?? '', ['admin', 'editor']) ? $_POST['role'] : 'editor';
    $password  = $_POST['password'] ?? '';
    $editId    = (int)($_POST['edit_id'] ?? 0);

    if (empty($username))  $errors[] = 'Username is required.';
    if (empty($fullName))  $errors[] = 'Full name is required.';
    if (!$editId && empty($password)) $errors[] = 'Password is required for new users.';
    if ($password && strlen($password) < 6) $errors[] = 'Password must be at least 6 characters.';

    // Check duplicate username
    if (empty($errors)) {
        $stmt = $pdo->prepare("SELECT id FROM users WHERE username=? AND id != ?");
        $stmt->execute([$username, $editId]);
        if ($stmt->fetch()) $errors[] = 'Username already taken.';
    }

    if (empty($errors)) {
        if ($editId) {
            if ($password) {
                $pdo->prepare("UPDATE users SET username=?, full_name=?, email=?, role=?, password=? WHERE id=?")
                    ->execute([$username, $fullName, $email, $role, password_hash($password, PASSWORD_DEFAULT), $editId]);
            } else {
                $pdo->prepare("UPDATE users SET username=?, full_name=?, email=?, role=? WHERE id=?")
                    ->execute([$username, $fullName, $email, $role, $editId]);
            }
            setFlash('success', 'User updated.');
        } else {
            $pdo->prepare("INSERT INTO users (username, password, full_name, email, role) VALUES (?, ?, ?, ?, ?)")
                ->execute([$username, password_hash($password, PASSWORD_DEFAULT), $fullName, $email, $role]);
            setFlash('success', 'User created.');
        }
        header('Location: users.php');
        exit;
    }
}

$users = $pdo->query("SELECT * FROM users ORDER BY role, username")->fetchAll();

$adminPageTitle = 'Users';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Users</h4>
        <p class="text-muted small mb-0">Manage admin panel access and roles</p>
    </div>
    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#userModal" id="addUserBtn">
        <i class="bi bi-person-plus me-2"></i>Add User
    </button>
</div>

<?php if (!empty($errors)): ?>
<div class="alert alert-danger"><?php foreach ($errors as $err) echo e($err) . '<br>'; ?></div>
<?php endif; ?>

<div class="card shadow-sm rounded-3">
    <div class="table-responsive">
        <table class="table table-hover admin-table align-middle mb-0">
            <thead>
                <tr>
                    <th>Name</th>
                    <th>Username</th>
                    <th>Email</th>
                    <th>Role</th>
                    <th>Created</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <?php foreach ($users as $user): ?>
                <tr>
                    <td>
                        <div class="d-flex align-items-center gap-2">
                            <div class="rounded-circle bg-primary text-white d-flex align-items-center justify-content-center fw-bold flex-shrink-0"
                                 style="width:36px;height:36px;font-size:0.85rem">
                                <?php echo strtoupper(substr($user['full_name'], 0, 1)); ?>
                            </div>
                            <span class="fw-semibold"><?php echo e($user['full_name']); ?></span>
                        </div>
                    </td>
                    <td class="text-muted small"><?php echo e($user['username']); ?></td>
                    <td class="text-muted small"><?php echo e($user['email'] ?: '—'); ?></td>
                    <td>
                        <span class="badge bg-<?php echo $user['role'] === 'admin' ? 'danger' : 'info'; ?>">
                            <?php echo ucfirst(e($user['role'])); ?>
                        </span>
                    </td>
                    <td class="text-muted small"><?php echo date('d M Y', strtotime($user['created_at'])); ?></td>
                    <td>
                        <div class="d-flex gap-1">
                            <button class="btn btn-sm btn-outline-primary edit-user-btn"
                                    data-id="<?php echo $user['id']; ?>"
                                    data-username="<?php echo e($user['username']); ?>"
                                    data-fullname="<?php echo e($user['full_name']); ?>"
                                    data-email="<?php echo e($user['email']); ?>"
                                    data-role="<?php echo e($user['role']); ?>">
                                <i class="bi bi-pencil"></i>
                            </button>
                            <?php if ($user['id'] != getCurrentUser()['id']): ?>
                            <a href="users.php?action=delete&id=<?php echo $user['id']; ?>"
                               class="btn btn-sm btn-outline-danger"
                               data-confirm="Delete user '<?php echo e($user['username']); ?>'?">
                                <i class="bi bi-trash"></i>
                            </a>
                            <?php endif; ?>
                        </div>
                    </td>
                </tr>
                <?php endforeach; ?>
            </tbody>
        </table>
    </div>
</div>

<!-- Roles explanation -->
<div class="card border-0 rounded-3 p-3 mt-4 role-permissions-card">
    <div class="fw-semibold mb-2">Role Permissions</div>
    <div class="row g-3 small text-muted">
        <div class="col-md-6">
            <span class="badge bg-danger me-1">Admin</span> Full access: manage all content, delete records, manage users and settings.
        </div>
        <div class="col-md-6">
            <span class="badge bg-info me-1">Editor</span> Can add and edit content (products, posts, gallery) but cannot delete or manage users/settings.
        </div>
    </div>
</div>

<!-- ADD/EDIT USER MODAL -->
<div class="modal fade" id="userModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="POST">
                <input type="hidden" name="edit_id" id="userEditId" value="">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold" id="userModalTitle">Add New User</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Full Name *</label>
                            <input type="text" name="full_name" id="userFullName" class="form-control" placeholder="John Doe" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Username *</label>
                            <input type="text" name="username" id="userUsername" class="form-control" placeholder="johndoe" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Email</label>
                            <input type="email" name="email" id="userEmail" class="form-control" placeholder="john@example.com">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Role</label>
                            <select name="role" id="userRole" class="form-select">
                                <option value="editor">Editor</option>
                                <option value="admin">Admin</option>
                            </select>
                        </div>
                        <div class="col-12">
                            <label class="form-label fw-semibold">Password <span id="pwdHint" class="text-muted fw-normal small">(required)</span></label>
                            <input type="password" name="password" class="form-control" placeholder="Minimum 6 characters" autocomplete="new-password">
                        </div>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary"><i class="bi bi-save me-2"></i>Save User</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
document.querySelectorAll('.edit-user-btn').forEach(btn => {
    btn.addEventListener('click', function() {
        document.getElementById('userModalTitle').textContent = 'Edit User';
        document.getElementById('userEditId').value = this.dataset.id;
        document.getElementById('userFullName').value = this.dataset.fullname;
        document.getElementById('userUsername').value = this.dataset.username;
        document.getElementById('userEmail').value = this.dataset.email;
        document.getElementById('userRole').value = this.dataset.role;
        document.getElementById('pwdHint').textContent = '(leave blank to keep current)';
        new bootstrap.Modal(document.getElementById('userModal')).show();
    });
});
document.getElementById('addUserBtn').addEventListener('click', function() {
    document.getElementById('userModalTitle').textContent = 'Add New User';
    document.getElementById('userEditId').value = '';
    document.getElementById('userFullName').value = '';
    document.getElementById('userUsername').value = '';
    document.getElementById('userEmail').value = '';
    document.getElementById('userRole').value = 'editor';
    document.getElementById('pwdHint').textContent = '(required)';
});
</script>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
