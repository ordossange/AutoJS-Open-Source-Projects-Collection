<?php
// ============================================================
// admin/messages.php - View Contact Messages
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
    if ($action === 'delete') {
        requireAdmin();
        $pdo->prepare("DELETE FROM messages WHERE id=?")->execute([$id]);
        setFlash('success', 'Message deleted.');
        header('Location: messages.php');
        exit;
    }
    // Mark as read when viewing
    $pdo->prepare("UPDATE messages SET is_read=1 WHERE id=?")->execute([$id]);
}

// ---- VIEW SINGLE MESSAGE ----
$viewMessage = null;
if ($id && $action === 'view') {
    $stmt = $pdo->prepare("SELECT * FROM messages WHERE id=?");
    $stmt->execute([$id]);
    $viewMessage = $stmt->fetch();
}

// ---- LIST ----
$page    = max(1, (int)($_GET['page'] ?? 1));
$perPage = 20;
$offset  = ($page - 1) * $perPage;

$total    = $pdo->query("SELECT COUNT(*) FROM messages")->fetchColumn();
$messages = $pdo->query("SELECT * FROM messages ORDER BY is_read ASC, created_at DESC LIMIT $perPage OFFSET $offset")->fetchAll();
$unread   = $pdo->query("SELECT COUNT(*) FROM messages WHERE is_read=0")->fetchColumn();

$adminPageTitle = 'Messages';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Contact Messages</h4>
        <p class="text-muted small mb-0">
            <?php echo $total; ?> total messages
            <?php if ($unread > 0): ?><span class="badge bg-danger ms-1"><?php echo $unread; ?> unread</span><?php endif; ?>
        </p>
    </div>
</div>

<div class="row g-4">
    <!-- Message List -->
    <div class="col-lg-<?php echo $viewMessage ? '5' : '12'; ?>">
        <div class="card shadow-sm rounded-3">
            <div class="table-responsive">
                <table class="table table-hover admin-table align-middle mb-0">
                    <thead>
                        <tr>
                            <th>From</th>
                            <th>Subject / Message</th>
                            <th>Date</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <?php if ($messages): ?>
                        <?php foreach ($messages as $msg): ?>
                        <tr class="<?php echo !$msg['is_read'] ? 'fw-semibold' : ''; ?> <?php echo ($viewMessage && $viewMessage['id'] == $msg['id']) ? 'table-active' : ''; ?>">
                            <td>
                                <div class="d-flex align-items-center gap-2">
                                    <?php if (!$msg['is_read']): ?>
                                    <span class="badge bg-danger rounded-circle p-1" style="width:8px;height:8px;"></span>
                                    <?php endif; ?>
                                    <div>
                                        <div class="small"><?php echo e($msg['name']); ?></div>
                                        <div class="text-muted" style="font-size:0.72rem"><?php echo e($msg['email']); ?></div>
                                    </div>
                                </div>
                            </td>
                            <td style="max-width:250px">
                                <div class="small text-truncate">
                                    <?php echo e($msg['subject'] ?: truncate($msg['message'], 50)); ?>
                                </div>
                            </td>
                            <td class="text-muted small text-nowrap"><?php echo timeAgo($msg['created_at']); ?></td>
                            <td>
                                <div class="d-flex gap-1">
                                    <a href="messages.php?action=view&id=<?php echo $msg['id']; ?>" class="btn btn-sm btn-outline-primary">
                                        <i class="bi bi-eye"></i>
                                    </a>
                                    <?php if ($msg['email']): ?>
                                    <a href="mailto:<?php echo e($msg['email']); ?>?subject=Re:+<?php echo urlencode($msg['subject'] ?: 'Your message'); ?>"
                                       class="btn btn-sm btn-outline-success" title="Reply via email">
                                        <i class="bi bi-reply"></i>
                                    </a>
                                    <?php endif; ?>
                                    <?php if (isAdmin()): ?>
                                    <a href="messages.php?action=delete&id=<?php echo $msg['id']; ?>"
                                       class="btn btn-sm btn-outline-danger"
                                       data-confirm="Delete this message?">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                    <?php endif; ?>
                                </div>
                            </td>
                        </tr>
                        <?php endforeach; ?>
                        <?php else: ?>
                        <tr><td colspan="4" class="text-center text-muted py-4">No messages yet.</td></tr>
                        <?php endif; ?>
                    </tbody>
                </table>
            </div>
            <?php if ($total > $perPage): ?>
            <div class="card-footer bg-transparent">
                <?php echo paginate($total, $perPage, $page, 'messages.php'); ?>
            </div>
            <?php endif; ?>
        </div>
    </div>

    <!-- Message Detail Panel -->
    <?php if ($viewMessage): ?>
    <div class="col-lg-7">
        <div class="card shadow-sm rounded-3 message-detail-panel">
            <div class="card-header d-flex justify-content-between align-items-center">
                <h6 class="fw-bold mb-0">Message Details</h6>
                <a href="messages.php" class="btn btn-sm btn-outline-secondary"><i class="bi bi-x"></i></a>
            </div>
            <div class="card-body p-4">
                <div class="mb-4">
                    <div class="d-flex align-items-center gap-3 mb-3">
                        <div class="team-avatar" style="width:50px;height:50px;background:linear-gradient(135deg,#1a56db,#0d2461);border-radius:50%;display:flex;align-items:center;justify-content:center;color:white;font-weight:700;font-size:1.2rem">
                            <?php echo strtoupper(substr($viewMessage['name'], 0, 1)); ?>
                        </div>
                        <div>
                            <div class="fw-bold"><?php echo e($viewMessage['name']); ?></div>
                            <div class="text-muted small"><?php echo e($viewMessage['email']); ?></div>
                            <?php if ($viewMessage['phone']): ?>
                            <div class="text-muted small"><i class="bi bi-telephone me-1"></i><?php echo e($viewMessage['phone']); ?></div>
                            <?php endif; ?>
                        </div>
                    </div>
                    
                    <div class="message-detail-content rounded-3 p-3 mb-3">
                        <?php if ($viewMessage['subject']): ?>
                        <div class="fw-semibold mb-2"><?php echo e($viewMessage['subject']); ?></div>
                        <?php endif; ?>
                        <p class="mb-0 message-detail-text"><?php echo nl2br(e($viewMessage['message'])); ?></p>
                    </div>
                    
                    <div class="text-muted small">
                        <i class="bi bi-clock me-1"></i>Received: <?php echo date('F j, Y g:i A', strtotime($viewMessage['created_at'])); ?>
                    </div>
                </div>

                <!-- Reply Actions -->
                <div class="border-top pt-3">
                    <div class="fw-semibold mb-2">Reply Options</div>
                    <div class="d-flex gap-2 flex-wrap">
                        <a href="https://mail.google.com/mail/?view=cm&fs=1&to=<?php echo urlencode($viewMessage['email']); ?>&su=<?php echo urlencode('Re: ' . ($viewMessage['subject'] ?: 'Your enquiry to AutoXpress Uganda')); ?>&body=<?php echo urlencode('Hi ' . $viewMessage['name'] . ",\n\nThank you for contacting AutoXpress Uganda.\n\n"); ?>"
                           class="btn btn-primary" target="_blank">
                            <i class="bi bi-envelope me-2"></i>Reply via Gmail
                        </a>
                        <?php if ($viewMessage['phone']): ?>
                        <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', $viewMessage['phone']); ?>?text=Hello+<?php echo urlencode($viewMessage['name']); ?>,+thank+you+for+contacting+AutoXpress+Uganda!"
                           class="btn btn-success" target="_blank">
                            <i class="bi bi-whatsapp me-2"></i>WhatsApp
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
