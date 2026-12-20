<?php
// ============================================================
// includes/functions.php
// Global Helper Functions
// ============================================================

require_once __DIR__ . '/../config/database.php';

// ---- OUTPUT SANITIZATION ----
function e($str) {
    return htmlspecialchars($str ?? '', ENT_QUOTES, 'UTF-8');
}

function sanitize($str) {
    return trim(strip_tags($str ?? ''));
}

// ---- SLUG GENERATION ----
function createSlug($text) {
    $text = strtolower(trim($text));
    $text = preg_replace('/[^a-z0-9\s-]/', '', $text);
    $text = preg_replace('/[\s-]+/', '-', $text);
    return trim($text, '-');
}

// ---- PAGINATION ----
function paginate($total, $perPage, $currentPage, $url) {
    $totalPages = ceil($total / $perPage);
    if ($totalPages <= 1) return '';

    $html = '<nav aria-label="Pagination"><ul class="pagination justify-content-center">';

    if ($currentPage > 1) {
        $html .= '<li class="page-item"><a class="page-link" href="' . $url . '?page=' . ($currentPage - 1) . '">«</a></li>';
    }

    for ($i = 1; $i <= $totalPages; $i++) {
        $active = ($i == $currentPage) ? ' active' : '';
        $html .= '<li class="page-item' . $active . '"><a class="page-link" href="' . $url . '?page=' . $i . '">' . $i . '</a></li>';
    }

    if ($currentPage < $totalPages) {
        $html .= '<li class="page-item"><a class="page-link" href="' . $url . '?page=' . ($currentPage + 1) . '">»</a></li>';
    }

    $html .= '</ul></nav>';
    return $html;
}

// ---- IMAGE UPLOAD ----
function uploadImage($file, $folder = 'products') {
    $allowed = ['image/jpeg', 'image/png', 'image/gif', 'image/webp'];
    $maxSize = 5 * 1024 * 1024; // 5MB

    if (!isset($file['error']) || $file['error'] !== UPLOAD_ERR_OK) {
        return ['success' => false, 'error' => 'Upload failed.'];
    }
    if (!in_array($file['type'], $allowed)) {
        return ['success' => false, 'error' => 'Only JPG, PNG, GIF, WEBP images allowed.'];
    }
    if ($file['size'] > $maxSize) {
        return ['success' => false, 'error' => 'Image must be under 5MB.'];
    }

    $ext = pathinfo($file['name'], PATHINFO_EXTENSION);
    $filename = uniqid('img_', true) . '.' . strtolower($ext);
    $uploadPath = UPLOADS_DIR . $folder . '/' . $filename;

    if (!is_dir(UPLOADS_DIR . $folder)) {
        mkdir(UPLOADS_DIR . $folder, 0755, true);
    }

    if (move_uploaded_file($file['tmp_name'], $uploadPath)) {
        return ['success' => true, 'filename' => $folder . '/' . $filename];
    }
    return ['success' => false, 'error' => 'Could not save file.'];
}

// ---- FORMAT PRICE ----
function formatPrice($price) {
    return 'UGX ' . number_format($price, 0);
}

// ---- TIME AGO ----
function timeAgo($datetime) {
    $now = new DateTime();
    $ago = new DateTime($datetime);
    $diff = $now->diff($ago);

    if ($diff->days == 0) return 'Today';
    if ($diff->days == 1) return 'Yesterday';
    if ($diff->days < 7) return $diff->days . ' days ago';
    if ($diff->days < 30) return floor($diff->days / 7) . ' weeks ago';
    if ($diff->days < 365) return floor($diff->days / 30) . ' months ago';
    return floor($diff->days / 365) . ' years ago';
}

// ---- FLASH MESSAGES ----
function setFlash($type, $message) {
    if (!isset($_SESSION)) session_start();
    $_SESSION['flash'] = ['type' => $type, 'message' => $message];
}

function getFlash() {
    if (!isset($_SESSION)) session_start();
    if (isset($_SESSION['flash'])) {
        $flash = $_SESSION['flash'];
        unset($_SESSION['flash']);
        return $flash;
    }
    return null;
}

function showFlash() {
    $flash = getFlash();
    if ($flash) {
        $type = $flash['type'] === 'error' ? 'danger' : $flash['type'];
        echo '<div class="alert alert-' . e($type) . ' alert-dismissible fade show" role="alert">';
        echo e($flash['message']);
        echo '<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>';
    }
}

// ---- SITE SETTINGS ----
function getSetting($key) {
    $pdo = getDB();
    $stmt = $pdo->prepare("SELECT setting_value FROM settings WHERE setting_key = ?");
    $stmt->execute([$key]);
    $row = $stmt->fetch();
    return $row ? $row['setting_value'] : '';
}

// ---- DASHBOARD STATS ----
function getDashboardStats() {
    $pdo = getDB();
    $stats = [];

    $stats['products'] = $pdo->query("SELECT COUNT(*) FROM products WHERE status='active'")->fetchColumn();
    $stats['posts'] = $pdo->query("SELECT COUNT(*) FROM posts WHERE status='published'")->fetchColumn();
    $stats['messages'] = $pdo->query("SELECT COUNT(*) FROM messages")->fetchColumn();
    $stats['unread_messages'] = $pdo->query("SELECT COUNT(*) FROM messages WHERE is_read=0")->fetchColumn();
    $stats['comments'] = $pdo->query("SELECT COUNT(*) FROM comments WHERE status='pending'")->fetchColumn();
    $stats['categories'] = $pdo->query("SELECT COUNT(*) FROM categories")->fetchColumn();
    $stats['gallery'] = $pdo->query("SELECT COUNT(*) FROM gallery")->fetchColumn();

    return $stats;
}

// ---- TRUNCATE TEXT ----
function truncate($text, $limit = 150) {
    $text = strip_tags($text);
    if (strlen($text) <= $limit) return $text;
    return substr($text, 0, $limit) . '...';
}
?>
