<!DOCTYPE html>
<html lang="en" data-bs-theme="<?php echo isset($_COOKIE['dark_mode']) && $_COOKIE['dark_mode'] === 'true' ? 'dark' : 'light'; ?>">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo isset($adminPageTitle) ? e($adminPageTitle) . ' - ' : ''; ?>Admin Panel | AutoXpress Uganda</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Rajdhani:wght@700&family=Inter:wght@300;400;500;600&display=swap" rel="stylesheet">
    
    <style>
        :root {
            --sidebar-width: 260px;
            --primary: #1a56db;
            --sidebar-bg: #0f172a;
            --sidebar-hover: rgba(255,255,255,0.08);
            --font-body: 'Inter', sans-serif;
            --font-heading: 'Rajdhani', sans-serif;
        }
        [data-bs-theme="dark"] {
            --bs-body-bg: #111827;
            --bs-card-bg: #1f2937;
        }
        * { box-sizing: border-box; }
        body { font-family: var(--font-body); min-height: 100vh; }

        /* SIDEBAR */
        .sidebar {
            width: var(--sidebar-width);
            background: var(--sidebar-bg);
            position: fixed;
            top: 0; left: 0; bottom: 0;
            overflow-y: auto;
            z-index: 1000;
            transition: transform 0.3s;
        }
        .sidebar-brand {
            padding: 1.2rem 1.5rem;
            border-bottom: 1px solid rgba(255,255,255,0.07);
            display: flex;
            align-items: center;
            gap: 0.75rem;
        }
        .brand-logo { font-family: var(--font-heading); font-size: 1.4rem; font-weight: 700; color: #fff; line-height: 1; }
        .brand-sub { font-size: 0.6rem; letter-spacing: 2px; text-transform: uppercase; color: #ffc107; }
        
        .sidebar-section {
            padding: 1rem 1rem 0.25rem;
            font-size: 0.65rem;
            font-weight: 700;
            letter-spacing: 2px;
            text-transform: uppercase;
            color: rgba(255,255,255,0.3);
        }
        .sidebar .nav-link {
            display: flex;
            align-items: center;
            gap: 0.75rem;
            padding: 0.65rem 1.5rem;
            color: rgba(255,255,255,0.65);
            font-size: 0.875rem;
            font-weight: 500;
            border-radius: 0;
            transition: all 0.15s;
            border-left: 3px solid transparent;
        }
        .sidebar .nav-link:hover { background: var(--sidebar-hover); color: #fff; }
        .sidebar .nav-link.active { background: rgba(26,86,219,0.2); color: #fff; border-left-color: #1a56db; }
        .sidebar .nav-link i { font-size: 1rem; width: 20px; text-align: center; }
        .sidebar .badge-count {
            margin-left: auto;
            background: #ef4444;
            color: white;
            font-size: 0.65rem;
            padding: 2px 7px;
            border-radius: 20px;
            font-weight: 700;
        }

        /* MAIN CONTENT */
        .main-content {
            margin-left: var(--sidebar-width);
            min-height: 100vh;
            transition: margin 0.3s;
        }

        /* TOP BAR */
        .topbar-admin {
            height: 60px;
            display: flex;
            align-items: center;
            padding: 0 1.5rem;
            border-bottom: 1px solid rgba(0,0,0,0.08);
            background: inherit;
            position: sticky;
            top: 0;
            z-index: 100;
        }
        [data-bs-theme="dark"] .topbar-admin { border-color: rgba(255,255,255,0.08); }

        /* STAT CARDS */
        .stat-card {
            border: none !important;
            border-radius: 14px !important;
            overflow: hidden;
        }
        .stat-icon {
            width: 52px; height: 52px;
            border-radius: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 1.4rem;
            flex-shrink: 0;
        }

        /* TABLES */
        .admin-table { font-size: 0.875rem; }
        .admin-table th { font-weight: 600; text-transform: uppercase; font-size: 0.7rem; letter-spacing: 0.5px; }

        .message-detail-content {
            background: #f8fafc;
            color: #111827;
        }
        .message-detail-content .fw-semibold {
            color: #0f172a;
        }
        .message-detail-text {
            color: #475569;
        }
        [data-bs-theme="dark"] .message-detail-content {
            background: #111827;
            color: #e2e8f0;
        }
        [data-bs-theme="dark"] .message-detail-content .fw-semibold {
            color: #f8fafc;
        }
        [data-bs-theme="dark"] .message-detail-text {
            color: #cbd5e1;
        }
        [data-bs-theme="dark"] .message-detail-panel .text-muted,
        [data-bs-theme="dark"] .message-detail-panel small,
        [data-bs-theme="dark"] .message-detail-panel .text-muted {
            color: rgba(226, 232, 240, 0.75) !important;
        }

        .settings-note-card {
            background-color: #f8fafc !important;
            color: #374151;
        }
        .settings-note-card h6,
        .settings-note-card .text-muted,
        .settings-note-card ul li,
        .settings-note-card small {
            color: #374151 !important;
        }
        .settings-note-card code {
            background-color: rgba(229,231,235,0.8) !important;
            color: #111827 !important;
            padding: 2px 6px;
            border-radius: 4px;
        }
        [data-bs-theme="dark"] .settings-note-card {
            background-color: #111827 !important;
            border: 1px solid rgba(255,255,255,0.08);
            color: #e2e8f0 !important;
        }
        [data-bs-theme="dark"] .settings-note-card h6,
        [data-bs-theme="dark"] .settings-note-card .text-muted,
        [data-bs-theme="dark"] .settings-note-card ul li,
        [data-bs-theme="dark"] .settings-note-card small {
            color: rgba(226,232,240,0.88) !important;
        }
        [data-bs-theme="dark"] .settings-note-card code {
            background-color: rgba(148,163,184,0.2) !important;
            color: #f8fafc !important;
        }

        .settings-note-card {
            position: relative;
            overflow: hidden;
            border-radius: 1rem;
            border: 1px solid rgba(255,255,255,0.08);
            background-color: #f8fafc !important;
        }
        .settings-note-card::before {
            content: '';
            position: absolute;
            inset: 0;
            padding: 2px;
            border-radius: 1rem;
            background: linear-gradient(90deg, rgba(56,189,248,0.9), rgba(16,185,129,0.9), rgba(248,113,113,0.9), rgba(59,130,246,0.9));
            background-size: 300% 300%;
            mask: linear-gradient(#fff 0 0) content-box, linear-gradient(#fff 0 0) padding-box;
            -webkit-mask: linear-gradient(#fff 0 0) content-box, linear-gradient(#fff 0 0) padding-box;
            mask-composite: exclude;
            -webkit-mask-composite: destination-out;
            animation: glowing-outline 4s linear infinite;
            pointer-events: none;
            z-index: 0;
        }
        .settings-note-card::after {
            content: '';
            position: absolute;
            inset: 0;
            border-radius: 1rem;
            box-shadow: inset 0 0 0 1px rgba(255,255,255,0.2);
            pointer-events: none;
            z-index: 0;
        }
        .settings-note-card > * {
            position: relative;
            z-index: 1;
        }
        @keyframes glowing-outline {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        [data-bs-theme="dark"] .settings-note-card {
            background-color: #111827 !important;
            border-color: rgba(255,255,255,0.08);
            color: #e2e8f0 !important;
        }
        [data-bs-theme="dark"] .settings-note-card::before {
            background: linear-gradient(90deg, rgba(56,189,248,0.8), rgba(16,185,129,0.8), rgba(248,113,113,0.8), rgba(59,130,246,0.8));
        }
        [data-bs-theme="dark"] .settings-note-card h6,
        [data-bs-theme="dark"] .settings-note-card .text-muted,
        [data-bs-theme="dark"] .settings-note-card ul li,
        [data-bs-theme="dark"] .settings-note-card small {
            color: rgba(226,232,240,0.88) !important;
        }
        [data-bs-theme="dark"] .settings-note-card code {
            background-color: rgba(148,163,184,0.2) !important;
            color: #f8fafc !important;
        }

        /* ---- COMMENTS TABLE (DARK MODE) ---- */
        [data-bs-theme="dark"] .table tbody tr {
            border-bottom-color: rgba(255,255,255,0.08);
        }
        [data-bs-theme="dark"] .table tbody tr:hover {
            background-color: rgba(255,255,255,0.03) !important;
        }
        [data-bs-theme="dark"] .table td {
            color: #e2e8f0;
        }
        [data-bs-theme="dark"] .table .text-muted {
            color: rgba(226,232,240,0.65) !important;
        }
        [data-bs-theme="dark"] .table a {
            color: #64b5f6;
        }
        [data-bs-theme="dark"] .table a:hover {
            color: #90caf9;
        }

        /* ---- ROLE PERMISSIONS CARD ---- */
        .role-permissions-card {
            background-color: #f8fafc !important;
            color: #374151;
            border: 1px solid #e5e7eb !important;
            border-radius: 1rem;
        }
        .role-permissions-card .fw-semibold,
        .role-permissions-card .text-muted,
        .role-permissions-card .small {
            color: #374151;
        }
        [data-bs-theme="dark"] .role-permissions-card {
            background-color: #111827 !important;
            border: 1px solid rgba(255,255,255,0.12) !important;
            color: #e2e8f0;
        }
        [data-bs-theme="dark"] .role-permissions-card .fw-semibold,
        [data-bs-theme="dark"] .role-permissions-card .text-muted,
        [data-bs-theme="dark"] .role-permissions-card .small {
            color: #e2e8f0 !important;
        }


        /* SIDEBAR TOGGLE (mobile) */
        @media (max-width: 768px) {
            .sidebar { transform: translateX(-100%); }
            .sidebar.show { transform: translateX(0); }
            .main-content { margin-left: 0; }
        }
    </style>
</head>
<body>

<?php $currentUser = getCurrentUser(); ?>

<!-- SIDEBAR -->
<nav class="sidebar" id="adminSidebar">
    <!-- Brand -->
    <div class="sidebar-brand">
        <i class="bi bi-gear-fill text-warning fs-4"></i>
        <div>
            <div class="brand-logo">AutoXpress</div>
            <div class="brand-sub">Admin Panel</div>
        </div>
    </div>

    <!-- Nav -->
    <ul class="nav flex-column py-2">
        
        <div class="sidebar-section">Main</div>

        <li class="nav-item">
            <a class="nav-link <?php echo basename($_SERVER['PHP_SELF']) == 'index.php' ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/index.php">
                <i class="bi bi-speedometer2"></i> Dashboard
            </a>
        </li>

        <div class="sidebar-section mt-2">Content</div>

        <li class="nav-item">
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'products') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/products.php">
                <i class="bi bi-gear-wide-connected"></i> Products
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'posts') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/posts.php">
                <i class="bi bi-file-earmark-text"></i> Blog Posts
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'gallery') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/gallery.php">
                <i class="bi bi-images"></i> Gallery
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'team') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/team.php">
                <i class="bi bi-people-fill"></i> Team
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'categories') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/categories.php">
                <i class="bi bi-tags"></i> Categories
            </a>
        </li>

        <div class="sidebar-section mt-2">Interactions</div>

        <li class="nav-item">
            <?php
            $newOrders = $pdo->query("SELECT COUNT(*) FROM orders WHERE is_read=0")->fetchColumn();
            ?>
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'orders') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/orders.php">
                <i class="bi bi-bag-check"></i> Orders
                <?php if ($newOrders > 0): ?>
                <span class="badge-count"><?php echo $newOrders; ?></span>
                <?php endif; ?>
            </a>
        </li>

        <li class="nav-item">
            <?php
            $pdo = getDB();
            $pendingComments = $pdo->query("SELECT COUNT(*) FROM comments WHERE status='pending'")->fetchColumn();
            ?>
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'comments') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/comments.php">
                <i class="bi bi-chat-square-text"></i> Comments
                <?php if ($pendingComments > 0): ?>
                <span class="badge-count"><?php echo $pendingComments; ?></span>
                <?php endif; ?>
            </a>
        </li>
        <li class="nav-item">
            <?php
            $unreadMessages = $pdo->query("SELECT COUNT(*) FROM messages WHERE is_read=0")->fetchColumn();
            ?>
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'messages') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/messages.php">
                <i class="bi bi-envelope"></i> Messages
                <?php if ($unreadMessages > 0): ?>
                <span class="badge-count"><?php echo $unreadMessages; ?></span>
                <?php endif; ?>
            </a>
        </li>

        <?php if (isAdmin()): ?>
        <div class="sidebar-section mt-2">Settings</div>
        <li class="nav-item">
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'settings') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/settings.php">
                <i class="bi bi-sliders"></i> Site Settings
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link <?php echo strpos($_SERVER['PHP_SELF'], 'users') !== false ? 'active' : ''; ?>" href="<?php echo ADMIN_URL; ?>/users.php">
                <i class="bi bi-people"></i> Users
            </a>
        </li>
        <?php endif; ?>

        <li class="nav-item mt-3 border-top border-secondary pt-3">
            <a class="nav-link" href="../index.php" target="_blank">
                <i class="bi bi-box-arrow-up-right"></i> View Website
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link text-danger" href="logout.php">
                <i class="bi bi-box-arrow-right"></i> Sign Out
            </a>
        </li>
    </ul>
</nav>

<!-- MAIN CONTENT -->
<div class="main-content">

    <!-- TOP BAR -->
    <div class="topbar-admin bg-body shadow-sm">
        <button class="btn btn-sm btn-outline-secondary d-md-none me-3" id="sidebarToggle">
            <i class="bi bi-list"></i>
        </button>
        
        <span class="fw-semibold text-muted small d-none d-md-block">
            <?php echo isset($adminPageTitle) ? '<i class="bi bi-chevron-right me-1 opacity-50"></i>' . e($adminPageTitle) : ''; ?>
        </span>
        
        <div class="ms-auto d-flex align-items-center gap-3">
            <!-- Dark Mode Toggle -->
            <button class="btn btn-sm btn-outline-secondary rounded-circle" id="darkModeToggle" title="Toggle dark mode" style="width:36px;height:36px;">
                <i class="bi bi-<?php echo (isset($_COOKIE['dark_mode']) && $_COOKIE['dark_mode'] === 'true') ? 'sun' : 'moon'; ?>"></i>
            </button>
            
            <!-- Notifications -->
            <a href="messages.php" class="btn btn-sm btn-outline-secondary position-relative" title="Messages">
                <i class="bi bi-bell"></i>
                <?php if ($unreadMessages > 0): ?>
                <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger" style="font-size:0.6rem"><?php echo $unreadMessages; ?></span>
                <?php endif; ?>
            </a>

            <!-- User Dropdown -->
            <div class="dropdown">
                <button class="btn btn-sm d-flex align-items-center gap-2 text-start" data-bs-toggle="dropdown">
                    <div class="rounded-circle bg-primary text-white d-flex align-items-center justify-content-center fw-bold" style="width:34px;height:34px;font-size:0.85rem">
                        <?php echo strtoupper(substr($currentUser['name'], 0, 1)); ?>
                    </div>
                    <div class="d-none d-md-block lh-sm">
                        <div class="small fw-semibold"><?php echo e($currentUser['name']); ?></div>
                        <div class="text-muted" style="font-size:0.7rem;text-transform:uppercase"><?php echo e($currentUser['role']); ?></div>
                    </div>
                    <i class="bi bi-chevron-down text-muted small"></i>
                </button>
                <ul class="dropdown-menu dropdown-menu-end shadow">
                    <li class="px-3 py-2 small text-muted border-bottom"><?php echo e($currentUser['username']); ?></li>
                    <li><a class="dropdown-item" href="logout.php"><i class="bi bi-box-arrow-right me-2 text-danger"></i>Sign Out</a></li>
                </ul>
            </div>
        </div>
    </div>

    <!-- PAGE CONTENT START -->
    <div class="p-3 p-md-4">
