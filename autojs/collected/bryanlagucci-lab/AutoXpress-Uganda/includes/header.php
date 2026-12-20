<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo isset($pageTitle) ? e($pageTitle) . ' - ' : ''; ?>AutoXpress Uganda</title>
    <meta name="description" content="<?php echo isset($pageDesc) ? e($pageDesc) : 'AutoXpress Uganda - Your trusted source for genuine car spare parts and accessories in Kampala, Uganda.'; ?>">
    
    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Rajdhani:wght@400;500;600;700&family=Inter:wght@300;400;500;600&display=swap" rel="stylesheet">
    <!-- Custom CSS -->
    <link href="<?php echo SITE_URL; ?>/assets/css/style.css" rel="stylesheet">
</head>
<body>

<!-- TOP BAR -->
<div class="topbar bg-dark text-white py-1">
    <div class="container">
        <div class="d-flex justify-content-between align-items-center flex-wrap gap-2">
            <div class="d-flex gap-3 flex-wrap">
                <small><i class="bi bi-telephone-fill text-warning me-1"></i><?php echo e(getSetting('site_phone')); ?></small>
                <small><i class="bi bi-envelope-fill text-warning me-1"></i><?php echo e(getSetting('site_email')); ?></small>
                <small><i class="bi bi-geo-alt-fill text-warning me-1"></i><?php echo e(getSetting('site_address')); ?></small>
            </div>
            <div class="d-flex gap-2">
                <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>" class="text-white" target="_blank"><i class="bi bi-whatsapp"></i></a>
                <a href="<?php echo e(getSetting('facebook_url')); ?>" class="text-white" target="_blank"><i class="bi bi-facebook"></i></a>
                <a href="<?php echo e(getSetting('instagram_url')); ?>" class="text-white" target="_blank"><i class="bi bi-instagram"></i></a>
            </div>
        </div>
    </div>
</div>

<!-- MAIN NAVIGATION -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary sticky-top shadow">
    <div class="container">
        <a class="navbar-brand d-flex align-items-center gap-2" href="<?php echo SITE_URL; ?>/">
            <span class="logo-icon"><i class="bi bi-gear-fill"></i></span>
            <div>
                <div class="brand-name">AutoXpress</div>
                <div class="brand-sub">Uganda</div>
            </div>
        </a>
        
        <button class="navbar-toggler border-0" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        
        <div class="collapse navbar-collapse" id="mainNav">
            <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link <?php echo basename($_SERVER['PHP_SELF']) == 'index.php' && dirname($_SERVER['PHP_SELF']) == dirname(SITE_URL) ? 'active' : ''; ?>" href="<?php echo SITE_URL; ?>/index.php">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="<?php echo SITE_URL; ?>/about.php">About</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="<?php echo SITE_URL; ?>/products.php">Products</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="<?php echo SITE_URL; ?>/blog.php">Blog</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="<?php echo SITE_URL; ?>/contact.php">Contact</a>
                </li>
            </ul>
            <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>" class="btn btn-warning ms-3 fw-semibold" target="_blank">
                <i class="bi bi-whatsapp me-1"></i> Order Now
            </a>
        </div>
    </div>
</nav>
