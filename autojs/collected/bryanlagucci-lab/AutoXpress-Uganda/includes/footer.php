<!-- FOOTER -->
<footer class="footer bg-dark text-white pt-5 pb-3 mt-5">
    <div class="container">
        <div class="row g-4">
            <!-- Brand -->
            <div class="col-lg-3 col-md-6">
                <div class="d-flex align-items-center gap-2 mb-3">
                    <span class="logo-icon-lg"><i class="bi bi-gear-fill text-warning fs-2"></i></span>
                    <div>
                        <div class="fw-bold fs-5">AutoXpress</div>
                        <div class="text-warning small">Uganda</div>
                    </div>
                </div>
                <p class="text-muted small">Your trusted partner for genuine car spare parts, tyres, and accessories in Uganda. Quality products, competitive prices.</p>
                <div class="d-flex gap-3 mt-3 social-icons">
                    <a href="<?php echo e(getSetting('facebook_url')); ?>" class="social-link social-facebook"><i class="bi bi-facebook"></i></a>
                    <a href="<?php echo e(getSetting('twitter_url')); ?>" class="social-link social-twitter"><i class="bi bi-twitter"></i></a>
                    <a href="<?php echo e(getSetting('instagram_url')); ?>" class="social-link social-instagram"><i class="bi bi-instagram"></i></a>
                </div>
            </div>

            <!-- Quick Links -->
            <div class="col-lg-2 col-md-6">
                <h6 class="text-warning fw-bold mb-3 text-uppercase">Quick Links</h6>
                <ul class="list-unstyled">
                    <li class="mb-2"><a href="<?php echo SITE_URL; ?>/index.php" class="text-muted text-decoration-none footer-link">Home</a></li>
                    <li class="mb-2"><a href="<?php echo SITE_URL; ?>/about.php" class="text-muted text-decoration-none footer-link">About Us</a></li>
                    <li class="mb-2"><a href="<?php echo SITE_URL; ?>/products.php" class="text-muted text-decoration-none footer-link">Products</a></li>
                    <li class="mb-2"><a href="<?php echo SITE_URL; ?>/blog.php" class="text-muted text-decoration-none footer-link">Blog</a></li>
                    <li class="mb-2"><a href="<?php echo SITE_URL; ?>/contact.php" class="text-muted text-decoration-none footer-link">Contact</a></li>
                </ul>
            </div>

            <!-- Categories -->
            <div class="col-lg-3 col-md-6">
                <h6 class="text-warning fw-bold mb-3 text-uppercase">Product Categories</h6>
                <ul class="list-unstyled">
                    <?php
                    $pdo = getDB();
                    $cats = $pdo->query("SELECT * FROM categories WHERE type='product' LIMIT 6")->fetchAll();
                    foreach ($cats as $cat):
                    ?>
                    <li class="mb-2">
                        <a href="<?php echo SITE_URL; ?>/products.php?category=<?php echo $cat['id']; ?>" class="text-muted text-decoration-none footer-link">
                            <i class="bi bi-chevron-right text-warning small me-1"></i><?php echo e($cat['name']); ?>
                        </a>
                    </li>
                    <?php endforeach; ?>
                </ul>
            </div>

            <!-- Contact Info -->
            <div class="col-lg-4 col-md-6">
                <h6 class="text-warning fw-bold mb-3 text-uppercase">Contact Us</h6>
                <ul class="list-unstyled">
                    <li class="mb-3 d-flex align-items-start gap-2">
                        <span class="contact-icon-wrapper contact-location">
                            <i class="bi bi-geo-alt-fill"></i>
                        </span>
                        <span class="text-muted small"><?php echo e(getSetting('site_address')); ?></span>
                    </li>
                    <li class="mb-3 d-flex align-items-center gap-2">
                        <span class="contact-icon-wrapper contact-phone">
                            <i class="bi bi-telephone-fill"></i>
                        </span>
                        <a href="tel:<?php echo e(getSetting('site_phone')); ?>" class="text-muted text-decoration-none small"><?php echo e(getSetting('site_phone')); ?></a>
                    </li>
                    <li class="mb-3 d-flex align-items-center gap-2">
                        <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>" class="contact-icon-wrapper contact-whatsapp">
                            <i class="bi bi-whatsapp"></i>
                        </a>
                        <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>" class="text-muted text-decoration-none small"><?php echo e(getSetting('site_whatsapp')); ?></a>
                    </li>
                    <li class="mb-3 d-flex align-items-center gap-2">
                        <span class="contact-icon-wrapper contact-email">
                            <i class="bi bi-envelope-fill"></i>
                        </span>
                        <a href="mailto:<?php echo e(getSetting('site_email')); ?>" class="text-muted text-decoration-none small"><?php echo e(getSetting('site_email')); ?></a>
                    </li>
                </ul>
                <div class="mt-3 d-flex align-items-center gap-2">
                    <span class="contact-icon-wrapper contact-time">
                        <i class="bi bi-clock"></i>
                    </span>
                    <small class="text-muted">Mon–Sat: 8:00AM – 6:00PM</small>
                </div>
            </div>
        </div>

        <hr class="border-secondary mt-4">
        <div class="footer-bottom d-flex justify-content-between align-items-center flex-wrap gap-3">
            <small class="text-muted"><span class="footer-brand">AutoXpress Uganda</span> | All Rights Reserved ©<?php echo date('Y'); ?></small>
            <a href="#" id="back-to-top" class="text-muted text-decoration-none footer-link-bottom">Back to top</a>
        </div>
    </div>
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<!-- Custom JS -->
<script src="<?php echo SITE_URL; ?>/assets/js/main.js"></script>
</body>
</html>
