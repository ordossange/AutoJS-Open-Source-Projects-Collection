<?php
// ============================================================
// admin/comments.php - Manage Comments
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireLogin();

$pdo = getDB();

// ---- ACTIONS ----
$action = $_GET['action'] ?? '';
$id     = (int)($_GET['id'] ?? 0);

if ($id) {
    switch ($action) {
        case 'approve':
            $pdo->prepare("UPDATE comments SET status='approved' WHERE id=?")->execute([$id]);
            setFlash('success', 'Comment approved.');
            break;
        case 'spam':
            $pdo->prepare("UPDATE comments SET status='spam' WHERE id=?")->execute([$id]);
            setFlash('success', 'Comment marked as spam.');
            break;
        case 'delete':
            requireAdmin();
            $pdo->prepare("DELETE FROM comments WHERE id=?")->execute([$id]);
            setFlash('success', 'Comment deleted.');
            break;
    }
    header('Location: comments.php');
    exit;
}

// ---- LIST ----
$statusFilter = sanitize($_GET['status'] ?? '');
$page    = max(1, (int)($_GET['page'] ?? 1));
$perPage = 20;
$offset  = ($page - 1) * $perPage;

$where  = []; $params = [];
if ($statusFilter) { $where[] = "c.status = ?"; $params[] = $statusFilter; }
$whereSQL = $where ? 'WHERE ' . implode(' AND ', $where) : '';

$total = $pdo->prepare("SELECT COUNT(*) FROM comments c $whereSQL"); $total->execute($params); $total = $total->fetchColumn();
$stmt  = $pdo->prepare("
    SELECT c.*, p.title AS post_title
    FROM comments c
    LEFT JOIN posts p ON c.post_id = p.id
    $whereSQL
    ORDER BY c.created_at DESC
    LIMIT $perPage OFFSET $offset
");
$stmt->execute($params);
$comments = $stmt->fetchAll();

$counts = [
    'all'      => $pdo->query("SELECT COUNT(*) FROM comments")->fetchColumn(),
    'pending'  => $pdo->query("SELECT COUNT(*) FROM comments WHERE status='pending'")->fetchColumn(),
    'approved' => $pdo->query("SELECT COUNT(*) FROM comments WHERE status='approved'")->fetchColumn(),
    'spam'     => $pdo->query("SELECT COUNT(*) FROM comments WHERE status='spam'")->fetchColumn(),
];

$adminPageTitle = 'Comments';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Comments</h4>
        <p class="text-muted small mb-0">Review and moderate reader comments</p>
    </div>
</div>

<!-- Filter Tabs -->
<ul class="nav nav-pills mb-4">
    <?php
    $tabs = ['all' => 'All', 'pending' => 'Pending', 'approved' => 'Approved', 'spam' => 'Spam'];
    foreach ($tabs as $val => $label):
        $active = ($statusFilter === $val || ($val === 'all' && !$statusFilter)) ? 'active' : '';
        $url    = $val === 'all' ? 'comments.php' : 'comments.php?status=' . $val;
    ?>
    <li class="nav-item">
        <a class="nav-link <?php echo $active; ?>" href="<?php echo $url; ?>">
            <?php echo $label; ?>
            <span class="badge bg-secondary ms-1"><?php echo $counts[$val === 'all' ? 'all' : $val]; ?></span>
        </a>
    </li>
    <?php endforeach; ?>
</ul>

<div class="card shadow-sm rounded-3">
    <div class="table-responsive">
        <table class="table table-hover admin-table align-middle mb-0">
            <thead>
                <tr>
                    <th>Author</th>
                    <th>Comment</th>
                    <th>Post</th>
                    <th>Status</th>
                    <th>Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <?php if ($comments): ?>
                <?php foreach ($comments as $comment): ?>
                <tr>
                    <td>
                        <div class="fw-semibold small"><?php echo e($comment['name']); ?></div>
                        <?php if ($comment['email']): ?>
                        <div class="text-muted" style="font-size:0.75rem"><?php echo e($comment['email']); ?></div>
                        <?php endif; ?>
                    </td>
                    <td style="max-width:300px">
                        <div class="small text-truncate"><?php echo e($comment['comment']); ?></div>
                    </td>
                    <td class="small">
                        <?php if ($comment['post_title']): ?>
                        <a href="../blog.php?id=<?php echo $comment['post_id']; ?>" target="_blank" class="text-decoration-none">
                            <?php echo e(truncate($comment['post_title'], 40)); ?>
                        </a>
                        <?php else: ?>
                        <span class="text-muted">—</span>
                        <?php endif; ?>
                    </td>
                    <td>
                        <?php
                        $badgeMap = ['pending' => 'info', 'approved' => 'success', 'spam' => 'danger'];
                        ?>
                        <span class="badge bg-<?php echo $badgeMap[$comment['status']] ?? 'secondary'; ?>">
                            <?php echo ucfirst(e($comment['status'])); ?>
                        </span>
                    </td>
                    <td class="text-muted small"><?php echo timeAgo($comment['created_at']); ?></td>
                    <td>
                        <div class="d-flex gap-1">
                            <?php if ($comment['status'] !== 'approved'): ?>
                            <a href="comments.php?action=approve&id=<?php echo $comment['id']; ?>"
                               class="btn btn-sm btn-success" title="Approve">
                                <i class="bi bi-check-lg"></i>
                            </a>
                            <?php endif; ?>
                            <?php if ($comment['status'] !== 'spam'): ?>
                            <a href="comments.php?action=spam&id=<?php echo $comment['id']; ?>"
                               class="btn btn-sm btn-warning btn-sm" title="Mark as spam">
                                <i class="bi bi-slash-circle"></i>
                            </a>
                            <?php endif; ?>
                            <?php if (isAdmin()): ?>
                            <a href="comments.php?action=delete&id=<?php echo $comment['id']; ?>"
                               class="btn btn-sm btn-outline-danger"
                               data-confirm="Permanently delete this comment?">
                                <i class="bi bi-trash"></i>
                            </a>
                            <?php endif; ?>
                        </div>
                    </td>
                </tr>
                <?php endforeach; ?>
                <?php else: ?>
                <tr><td colspan="6" class="text-center text-muted py-4">No comments found.</td></tr>
                <?php endif; ?>
            </tbody>
        </table>
    </div>
    <?php if ($total > $perPage): ?>
    <div class="card-footer bg-transparent">
        <?php echo paginate($total, $perPage, $page, 'comments.php' . ($statusFilter ? '?status=' . $statusFilter : '')); ?>
    </div>
    <?php endif; ?>
</div>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
