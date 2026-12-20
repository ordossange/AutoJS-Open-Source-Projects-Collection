<?php
// ============================================================
// product.php - Single Product Detail Page
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

$pdo = getDB();

// Get product ID
$productId = (int)($_GET['id'] ?? 0);

if (!$productId) {
    header('Location: products.php');
    exit;
}

// Fetch product with category
$stmt = $pdo->prepare("
    SELECT p.*, c.name AS category_name 
    FROM products p 
    LEFT JOIN categories c ON p.category_id = c.id 
    WHERE p.id = ? AND p.status = 'active'
");
$stmt->execute([$productId]);
$product = $stmt->fetch();

if (!$product) {
    header('Location: products.php');
    exit;
}

// Fetch related products (same category, exclude current)
$relatedStmt = $pdo->prepare("
    SELECT p.*, c.name AS category_name 
    FROM products p 
    LEFT JOIN categories c ON p.category_id = c.id 
    WHERE p.category_id = ? AND p.id != ? AND p.status = 'active' 
    ORDER BY RAND() 
    LIMIT 4
");
$relatedStmt->execute([$product['category_id'], $productId]);
$relatedProducts = $relatedStmt->fetchAll();

// If not enough related products from same category, fill with others
if (count($relatedProducts) < 4) {
    $needed = 4 - count($relatedProducts);
    $excludeIds = array_merge([$productId], array_column($relatedProducts, 'id'));
    $placeholders = implode(',', array_fill(0, count($excludeIds), '?'));
    $fillStmt = $pdo->prepare("
        SELECT p.*, c.name AS category_name 
        FROM products p 
        LEFT JOIN categories c ON p.category_id = c.id 
        WHERE p.id NOT IN ($placeholders) AND p.status = 'active' 
        ORDER BY RAND() 
        LIMIT $needed
    ");
    $fillStmt->execute($excludeIds);
    $relatedProducts = array_merge($relatedProducts, $fillStmt->fetchAll());
}

// WhatsApp number
$whatsapp = preg_replace('/[^0-9]/', '', getSetting('site_whatsapp'));

$pageTitle = $product['name'];
$pageDesc = truncate($product['description'], 160);
include 'includes/header.php';
?>

<!-- PAGE HERO -->
<div class="page-hero" style="padding: 2.5rem 0;">
    <div class="container position-relative">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb mb-0">
                <li class="breadcrumb-item"><a href="index.php">Home</a></li>
                <li class="breadcrumb-item"><a href="products.php">Products</a></li>
                <li class="breadcrumb-item active"><?php echo e($product['name']); ?></li>
            </ol>
        </nav>
    </div>
</div>

<!-- PRODUCT DETAIL -->
<section class="py-5">
    <div class="container">
        <div class="row g-5">
            <!-- Product Image -->
            <div class="col-lg-6">
                <div class="product-detail-img-wrapper">
                    <?php if ($product['image'] && file_exists(__DIR__ . '/uploads/' . $product['image'])): ?>
                        <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($product['image']); ?>" 
                             alt="<?php echo e($product['name']); ?>" 
                             class="product-detail-img" id="main-product-image">
                    <?php else: ?>
                        <div class="product-detail-no-img">
                            <i class="bi bi-gear-wide-connected"></i>
                        </div>
                    <?php endif; ?>
                </div>
            </div>

            <!-- Product Info -->
            <div class="col-lg-6">
                <div class="product-detail-info">
                    <!-- Brand & Stock -->
                    <div class="d-flex justify-content-between align-items-start mb-3">
                        <div class="product-detail-brand">
                            <i class="bi bi-gear-fill text-warning"></i>
                            <span class="fw-bold">Auto<span class="text-danger">X</span>press</span>
                        </div>
                        <?php
                        $stockStatus = $product['stock_status'] ?? 'in_stock';
                        $stockBadges = [
                            'in_stock'     => ['stock-in', 'bi-check-circle-fill', 'In Stock'],
                            'low_stock'    => ['stock-low', 'bi-exclamation-circle-fill', 'Low Stock'],
                            'out_of_stock' => ['stock-out', 'bi-x-circle-fill', 'Out of Stock'],
                        ];
                        $sb = $stockBadges[$stockStatus] ?? $stockBadges['in_stock'];
                        ?>
                        <span class="stock-badge <?php echo $sb[0]; ?>">
                            <i class="bi <?php echo $sb[1]; ?> me-1"></i><?php echo $sb[2]; ?>
                        </span>
                    </div>

                    <!-- Product Name -->
                    <h1 class="product-detail-title"><?php echo e($product['name']); ?></h1>

                    <!-- Category -->
                    <p class="product-detail-category"><?php echo e($product['category_name'] ?? 'Uncategorized'); ?></p>

                    <!-- Star Rating -->
                    <div class="star-rating mb-3">
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star-fill"></i>
                    </div>

                    <!-- Short Description -->
                    <?php if ($product['description']): ?>
                    <p class="product-detail-short-desc"><?php echo e(truncate($product['description'], 150)); ?></p>
                    <?php endif; ?>

                    <hr class="my-3">

                    <!-- Price -->
                    <div class="product-detail-price-block">
                        <div class="product-detail-price"><?php echo formatPrice($product['price']); ?></div>
                        <div class="product-detail-total">
                            Order Total: <span class="total-amount" id="order-total"><?php echo formatPrice($product['price']); ?></span>
                        </div>
                    </div>

                    <!-- Quantity & Add to Cart -->
                    <div class="d-flex align-items-center gap-3 mb-3 flex-wrap">
                        <div class="qty-selector">
                            <button type="button" class="qty-btn qty-minus" id="qty-minus" aria-label="Decrease quantity">
                                <i class="bi bi-dash"></i>
                            </button>
                            <input type="number" class="qty-input" id="qty-input" value="1" min="1" max="99" readonly>
                            <button type="button" class="qty-btn qty-plus" id="qty-plus" aria-label="Increase quantity">
                                <i class="bi bi-plus"></i>
                            </button>
                        </div>
                        <button type="button" class="btn btn-outline-dark btn-add-cart flex-grow-1" id="btn-add-cart"
                                data-product-id="<?php echo $product['id']; ?>"
                                data-in-cart="<?php echo isset($_SESSION['cart'][$product['id']]) ? '1' : '0'; ?>">
                            <?php if (isset($_SESSION['cart'][$product['id']])): ?>
                                <i class="bi bi-cart-dash me-1"></i> Remove from Cart
                            <?php else: ?>
                                <i class="bi bi-cart-plus me-1"></i> Add to Cart
                            <?php endif; ?>
                        </button>
                    </div>

                    <!-- Buy Now -->
                    <button type="button" class="btn btn-warning btn-buy-now w-100 mb-3" id="btn-buy-now"
                            data-product-id="<?php echo $product['id']; ?>">
                        <i class="bi bi-bag-check me-1"></i> Buy Now
                    </button>

                    <!-- Product Code -->
                    <div class="product-code">
                        <strong>Product Code:</strong> <?php echo str_pad($product['id'], 8, '0', STR_PAD_LEFT); ?>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>

<!-- SPECIFICATIONS -->
<section class="specs-section">
    <div class="container">
        <div class="specs-card">
            <h2 class="specs-title">
                <i class="bi bi-clipboard-check me-2"></i>Specifications
            </h2>
            <div class="specs-content">
                <?php
                // Parse description into specification lines
                $descText = strip_tags($product['description'] ?? '');
                $lines = preg_split('/[.\n]+/', $descText);
                $lines = array_filter(array_map('trim', $lines));
                
                if (!empty($lines)):
                    foreach ($lines as $line):
                        if (strlen($line) > 5):
                ?>
                <div class="spec-item">
                    <i class="bi bi-check2-circle text-primary me-2"></i>
                    <span><?php echo e($line); ?></span>
                </div>
                <?php 
                        endif;
                    endforeach;
                else:
                ?>
                <p class="text-muted">No specifications available for this product.</p>
                <?php endif; ?>
            </div>

            <!-- Additional Info -->
            <div class="row g-4 mt-4">
                <div class="col-md-4">
                    <div class="spec-feature">
                        <div class="spec-feature-icon">
                            <i class="bi bi-shield-check"></i>
                        </div>
                        <div>
                            <strong>Quality Guaranteed</strong>
                            <p class="mb-0 small text-muted">Genuine OEM parts</p>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="spec-feature">
                        <div class="spec-feature-icon">
                            <i class="bi bi-truck"></i>
                        </div>
                        <div>
                            <strong>Fast Delivery</strong>
                            <p class="mb-0 small text-muted">Nationwide shipping</p>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="spec-feature">
                        <div class="spec-feature-icon">
                            <i class="bi bi-arrow-repeat"></i>
                        </div>
                        <div>
                            <strong>Easy Returns</strong>
                            <p class="mb-0 small text-muted">30-day return policy</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>

<!-- RELATED PRODUCTS -->
<?php if (!empty($relatedProducts)): ?>
<section class="py-5">
    <div class="container">
        <div class="section-header">
            <span class="section-label">You May Also Like</span>
            <h2 class="section-title">Related <span>Products</span></h2>
            <div class="section-divider"></div>
        </div>
        <div class="row g-4">
            <?php foreach ($relatedProducts as $related): ?>
            <div class="col-6 col-md-4 col-lg-3">
                <div class="product-card related-product-card">
                    <div class="product-card-img">
                        <?php if ($related['image'] && file_exists(__DIR__ . '/uploads/' . $related['image'])): ?>
                            <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($related['image']); ?>" alt="<?php echo e($related['name']); ?>" loading="lazy">
                        <?php else: ?>
                            <i class="bi bi-gear-wide-connected no-img"></i>
                        <?php endif; ?>
                    </div>
                    <div class="product-card-body">
                        <div class="product-card-cat"><?php echo e($related['category_name'] ?? 'Uncategorized'); ?></div>
                        <div class="product-card-title"><?php echo e($related['name']); ?></div>
                        <!-- Star Rating -->
                        <div class="star-rating star-rating-sm mb-2">
                            <i class="bi bi-star-fill"></i>
                            <i class="bi bi-star-fill"></i>
                            <i class="bi bi-star-fill"></i>
                            <i class="bi bi-star-fill"></i>
                            <i class="bi bi-star-fill"></i>
                        </div>
                        <div class="d-flex justify-content-between align-items-center mt-auto pt-2 border-top">
                            <span class="product-price"><?php echo formatPrice($related['price']); ?></span>
                            <a href="product.php?id=<?php echo $related['id']; ?>" class="btn btn-sm btn-outline-dark rounded-pill">
                                View Detail
                            </a>
                        </div>
                    </div>
                </div>
            </div>
            <?php endforeach; ?>
        </div>
    </div>
</section>
<?php endif; ?>

<!-- Quantity & Cart JS -->
<script>
document.addEventListener('DOMContentLoaded', function() {
    const qtyInput = document.getElementById('qty-input');
    const qtyMinus = document.getElementById('qty-minus');
    const qtyPlus = document.getElementById('qty-plus');
    const orderTotal = document.getElementById('order-total');
    const btnAddCart = document.getElementById('btn-add-cart');
    const btnBuyNow = document.getElementById('btn-buy-now');
    const unitPrice = <?php echo (float)$product['price']; ?>;
    const productId = <?php echo (int)$product['id']; ?>;

    let inCart = btnAddCart.dataset.inCart === '1';

    function formatUGX(amount) {
        return 'UGX ' + amount.toLocaleString('en-US', { minimumFractionDigits: 0 });
    }

    function updateTotal() {
        const qty = parseInt(qtyInput.value) || 1;
        const total = unitPrice * qty;
        orderTotal.textContent = formatUGX(total);
    }

    // Update button appearance based on cart state
    function updateCartButton() {
        if (inCart) {
            btnAddCart.innerHTML = '<i class="bi bi-cart-dash me-1"></i> Remove from Cart';
            btnAddCart.classList.remove('btn-outline-dark');
            btnAddCart.classList.add('btn-dark');
        } else {
            btnAddCart.innerHTML = '<i class="bi bi-cart-plus me-1"></i> Add to Cart';
            btnAddCart.classList.remove('btn-dark');
            btnAddCart.classList.add('btn-outline-dark');
        }
    }

    // Quantity buttons
    qtyMinus.addEventListener('click', function() {
        let val = parseInt(qtyInput.value) || 1;
        if (val > 1) {
            qtyInput.value = val - 1;
            updateTotal();
        }
    });

    qtyPlus.addEventListener('click', function() {
        let val = parseInt(qtyInput.value) || 1;
        if (val < 99) {
            qtyInput.value = val + 1;
            updateTotal();
        }
    });

    // Add to Cart / Remove from Cart toggle
    btnAddCart.addEventListener('click', function() {
        const qty = parseInt(qtyInput.value) || 1;
        const action = inCart ? 'remove' : 'add';

        // Visual feedback
        btnAddCart.disabled = true;
        btnAddCart.innerHTML = '<span class="spinner-border spinner-border-sm me-1"></span> Processing...';

        fetch('cart_action.php', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: 'action=' + action + '&product_id=' + productId + '&qty=' + qty
        })
        .then(res => res.json())
        .then(data => {
            if (data.success) {
                inCart = !inCart;
                btnAddCart.dataset.inCart = inCart ? '1' : '0';
                updateCartButton();
            }
            btnAddCart.disabled = false;
        })
        .catch(() => {
            btnAddCart.disabled = false;
            updateCartButton();
        });
    });

    // Buy Now → add to cart then redirect to cart page
    btnBuyNow.addEventListener('click', function() {
        const qty = parseInt(qtyInput.value) || 1;

        btnBuyNow.disabled = true;
        btnBuyNow.innerHTML = '<span class="spinner-border spinner-border-sm me-1"></span> Processing...';

        fetch('cart_action.php', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: 'action=add&product_id=' + productId + '&qty=' + qty
        })
        .then(res => res.json())
        .then(data => {
            if (data.success) {
                window.location.href = 'cart.php';
            } else {
                btnBuyNow.disabled = false;
                btnBuyNow.innerHTML = '<i class="bi bi-bag-check me-1"></i> Buy Now';
            }
        })
        .catch(() => {
            btnBuyNow.disabled = false;
            btnBuyNow.innerHTML = '<i class="bi bi-bag-check me-1"></i> Buy Now';
        });
    });

    // Initialize button state
    updateCartButton();
});
</script>

<?php include 'includes/footer.php'; ?>
