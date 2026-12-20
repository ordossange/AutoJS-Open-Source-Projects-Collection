<?php
// ============================================================
// index.php - Home Page
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

$pageTitle = 'Home';
$pageDesc = 'AutoXpress Uganda - Your trusted source for genuine car spare parts, tyres, and accessories in Kampala.';

$pdo = getDB();

// Fetch featured products
$products = $pdo->query("
    SELECT p.*, c.name AS category_name 
    FROM products p 
    LEFT JOIN categories c ON p.category_id = c.id 
    WHERE p.status = 'active' 
    ORDER BY p.created_at DESC 
    LIMIT 8
")->fetchAll();

// Fetch latest blog posts
$posts = $pdo->query("
    SELECT p.*, c.name AS category_name 
    FROM posts p 
    LEFT JOIN categories c ON p.category_id = c.id 
    WHERE p.status = 'published' 
    ORDER BY p.created_at DESC 
    LIMIT 3
")->fetchAll();

// Fetch product categories
$categories = $pdo->query("SELECT * FROM categories WHERE type='product' ORDER BY name")->fetchAll();

include 'includes/header.php';

$heroSlides = [];
for ($i = 1; $i <= 5; $i++) {
    $slide = getSetting('hero_slider_image_' . $i);
    if ($slide) {
        $heroSlides[] = UPLOADS_URL . $slide;
    }
}
?>

<!-- HERO SECTION -->
<section class="hero<?php echo !empty($heroSlides) ? ' hero-has-slides' : ''; ?>">
    <?php if (!empty($heroSlides)): ?>
    <div class="hero-slider">
        <?php foreach ($heroSlides as $index => $slideUrl): ?>
            <div class="hero-slide<?php echo $index === 0 ? ' active' : ''; ?>" style="background-image:url('<?php echo e($slideUrl); ?>');"></div>
        <?php endforeach; ?>
    </div>
    <div class="hero-dots">
        <?php for ($i = 0; $i < count($heroSlides); $i++): ?>
            <button class="hero-dot<?php echo $i === 0 ? ' active' : ''; ?>" data-slide="<?php echo $i; ?>"></button>
        <?php endfor; ?>
    </div>
    <?php endif; ?>
    <div class="container position-relative">
        <div class="row align-items-center">
            <div class="col-lg-7">
                <span class="hero-badge">🇺🇬 Kampala's #1 Auto Parts Store</span>
                <h1>Quality <span>Car Parts</span> &amp; Accessories</h1>
                <p>From engine components to tyres and accessories — we stock genuine and quality parts for all major car brands. Fast delivery across Uganda.</p>
                <div class="d-flex gap-3 flex-wrap">
                    <a href="products.php" class="btn btn-warning btn-lg fw-bold px-4">
                        <i class="bi bi-grid-fill me-2"></i>Browse Products
                    </a>
                    <a href="products.php" class="btn btn-outline-light btn-lg px-4">
                        <i class="bi bi-cart4 me-2"></i>Shop Now
                    </a>
                </div>
                <div class="hero-stats">
                    <div>
                        <div class="hero-stat-num"><span class="counter" data-target="5000">0</span>+</div>
                        <div class="hero-stat-label">Products</div>
                    </div>
                    <div>
                        <div class="hero-stat-num"><span class="counter" data-target="10000">0</span>+</div>
                        <div class="hero-stat-label">Happy Customers</div>
                    </div>
                    <div>
                        <div class="hero-stat-num"><span class="counter" data-target="8">0</span>+</div>
                        <div class="hero-stat-label">Years Experience</div>
                    </div>
                </div>
            </div>
            <div class="col-lg-5 d-none d-lg-block text-center">
                <div style="font-size:16rem;opacity:0.07;line-height:1;color:#fff;margin-top:-2rem;">
                    <i class="bi bi-car-front-fill"></i>
                </div>
            </div>
        </div>
    </div>
</section>

<?php if (!empty($heroSlides)): ?>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        const slides = document.querySelectorAll('.hero-slide');
        const dots = document.querySelectorAll('.hero-dot');
        if (slides.length < 2) return;

        let current = 0;
        let autoSlide = setInterval(() => {
            changeSlide((current + 1) % slides.length);
        }, 8000);

        function changeSlide(index) {
            slides[current].classList.remove('active');
            dots[current].classList.remove('active');
            current = index;
            slides[current].classList.add('active');
            dots[current].classList.add('active');
        }

        dots.forEach((dot, index) => {
            dot.addEventListener('click', () => {
                clearInterval(autoSlide);
                changeSlide(index);
                autoSlide = setInterval(() => {
                    changeSlide((current + 1) % slides.length);
                }, 8000);
            });
        });
    });
</script>
<?php endif; ?>

<!-- CATEGORIES STRIP -->
<section class="py-4 bg-light border-bottom">
    <div class="container">
        <div class="d-flex gap-2 flex-wrap justify-content-center">
            <a href="products.php" class="btn btn-sm btn-outline-secondary rounded-pill px-3">All Products</a>
            <?php foreach ($categories as $cat): ?>
            <a href="products.php?category=<?php echo $cat['id']; ?>" class="btn btn-sm btn-outline-secondary rounded-pill px-3">
                <?php echo e($cat['name']); ?>
            </a>
            <?php endforeach; ?>
        </div>
    </div>
</section>

<!-- WHY CHOOSE US -->
<section class="py-5 bg-white">
    <div class="container">
        <div class="section-header">
            <span class="section-label">Why AutoXpress</span>
            <h2 class="section-title">Uganda's Most Trusted <span>Auto Parts</span> Store</h2>
            <div class="section-divider"></div>
        </div>
        <div class="row g-4">
            <?php
            $features = [
                ['icon' => 'shield-check', 'title' => 'Genuine Quality Parts', 'desc' => 'We stock only genuine OEM and quality aftermarket parts from trusted suppliers worldwide.'],
                ['icon' => 'lightning-charge', 'title' => 'Fast Delivery', 'desc' => 'Same-day delivery within Kampala. We also ship to all major towns across Uganda.'],
                ['icon' => 'currency-dollar', 'title' => 'Best Prices', 'desc' => 'Competitive pricing with bulk discounts for mechanics and garages. Price match guarantee.'],
                ['icon' => 'headset', 'title' => 'Expert Advice', 'desc' => 'Our team of auto experts helps you find exactly the right parts for your vehicle make and model.'],
            ];
            foreach ($features as $f):
            ?>
            <div class="col-md-6 col-lg-3">
                <div class="d-flex gap-3 p-3 rounded-3 bg-primary-subtle h-100">
                    <div class="feature-icon"><i class="bi bi-<?php echo $f['icon']; ?>"></i></div>
                    <div>
                        <h5 class="fw-bold mb-1"><?php echo $f['title']; ?></h5>
                        <p class="text-muted small mb-0"><?php echo $f['desc']; ?></p>
                    </div>
                </div>
            </div>
            <?php endforeach; ?>
        </div>
    </div>
</section>

<!-- FEATURED PRODUCTS -->
<section class="py-5 bg-light">
    <div class="container">
        <div class="section-header">
            <span class="section-label">Our Products</span>
            <h2 class="section-title">Featured <span>Car Parts</span> & Accessories</h2>
            <div class="section-divider"></div>
            <p class="text-muted mt-2">Browse our top-selling products. Fresh stock updated weekly.</p>
        </div>

        <?php if (!empty($products)): ?>
        <div class="row g-4">
            <?php foreach ($products as $product): ?>
            <div class="col-6 col-md-4 col-lg-3">
                <div class="product-card">
                    <div class="product-card-img">
                        <?php if ($product['image'] && file_exists(__DIR__ . '/uploads/' . $product['image'])): ?>
                            <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($product['image']); ?>" alt="<?php echo e($product['name']); ?>">
                        <?php else: ?>
                            <i class="bi bi-gear-wide-connected no-img"></i>
                        <?php endif; ?>
                    </div>
                    <div class="product-card-body">
                        <div class="product-card-cat"><?php echo e($product['category_name'] ?? 'Uncategorized'); ?></div>
                        <div class="product-card-title"><?php echo e($product['name']); ?></div>
                        <div class="product-card-desc"><?php echo e(truncate($product['description'], 80)); ?></div>
                        <div class="d-flex justify-content-between align-items-center mt-2">
                            <span class="product-price"><?php echo formatPrice($product['price']); ?></span>
                            <a href="product.php?id=<?php echo $product['id']; ?>" 
                               class="btn btn-sm btn-warning">
                                <i class="bi bi-cart3"></i> Shop Now
                            </a>
                        </div>
                    </div>
                </div>
            </div>
            <?php endforeach; ?>
        </div>
        <div class="text-center mt-4">
            <a href="products.php" class="btn btn-primary btn-lg px-5">
                View All Products <i class="bi bi-arrow-right ms-2"></i>
            </a>
        </div>
        <?php else: ?>
        <div class="text-center py-5 text-muted">
            <i class="bi bi-box-seam fs-1 d-block mb-3"></i>
            <p>Products coming soon. Check back shortly!</p>
        </div>
        <?php endif; ?>
    </div>
</section>

<!-- CTA BANNER -->
<section class="cta-section">
    <div class="container text-center">
        <h2 class="display-5 fw-bold mb-3">Need a Specific Part?</h2>
        <p class="lead mb-4 opacity-90">Can't find what you're looking for? Contact us on WhatsApp and our experts will source it for you!</p>
        <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>" 
           class="btn btn-dark btn-lg px-5 fw-bold" target="_blank">
            <i class="bi bi-whatsapp me-2"></i>Chat with Us on WhatsApp
        </a>
    </div>
</section>

<!-- LATEST BLOG POSTS -->
<?php if (!empty($posts)): ?>
<section class="py-5 bg-white">
    <div class="container">
        <div class="section-header">
            <span class="section-label">Our Blog</span>
            <h2 class="section-title">Latest <span>Auto Tips</span> & News</h2>
            <div class="section-divider"></div>
        </div>
        <div class="row g-4">
            <?php foreach ($posts as $post): ?>
            <div class="col-md-4">
                <div class="blog-card card">
                    <div class="blog-img">
                        <?php if ($post['image'] && file_exists(__DIR__ . '/uploads/' . $post['image'])): ?>
                            <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($post['image']); ?>" alt="<?php echo e($post['title']); ?>">
                        <?php else: ?>
                            <div class="d-flex align-items-center justify-content-center h-100 bg-light">
                                <i class="bi bi-newspaper text-muted" style="font-size:3rem"></i>
                            </div>
                        <?php endif; ?>
                    </div>
                    <div class="card-body">
                        <?php if ($post['category_name']): ?>
                        <span class="badge-cat d-inline-block mb-2"><?php echo e($post['category_name']); ?></span>
                        <?php endif; ?>
                        <h5 class="card-title fw-bold"><?php echo e($post['title']); ?></h5>
                        <p class="card-text text-muted small"><?php echo e(truncate($post['excerpt'] ?: $post['content'], 120)); ?></p>
                        <div class="d-flex justify-content-between align-items-center mt-3">
                            <small class="text-muted"><i class="bi bi-clock me-1"></i><?php echo timeAgo($post['created_at']); ?></small>
                            <a href="blog.php?id=<?php echo $post['id']; ?>" class="btn btn-sm btn-outline-primary">Read More</a>
                        </div>
                    </div>
                </div>
            </div>
            <?php endforeach; ?>
        </div>
        <div class="text-center mt-4">
            <a href="blog.php" class="btn btn-outline-primary btn-lg px-5">View All Posts</a>
        </div>
    </div>
</section>
<?php endif; ?>

<?php include 'includes/footer.php'; ?>
