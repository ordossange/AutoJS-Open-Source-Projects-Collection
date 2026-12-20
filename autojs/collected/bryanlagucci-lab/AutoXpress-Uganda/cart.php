<?php
// ============================================================
// cart.php - Shopping Cart Page
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

$pdo = getDB();

// Initialize cart
if (!isset($_SESSION['cart'])) {
    $_SESSION['cart'] = [];
}

$cartItems = $_SESSION['cart'];
$subtotal = 0;
foreach ($cartItems as $item) {
    $subtotal += $item['price'] * $item['qty'];
}

$pageTitle = 'Your Cart';
include 'includes/header.php';
?>

<!-- PAGE HERO -->
<div class="page-hero" style="padding: 2.5rem 0;">
    <div class="container position-relative">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb mb-0">
                <li class="breadcrumb-item"><a href="index.php">Home</a></li>
                <li class="breadcrumb-item"><a href="products.php">Products</a></li>
                <li class="breadcrumb-item active">Cart</li>
            </ol>
        </nav>
    </div>
</div>

<section class="cart-section py-5">
    <div class="container">

        <!-- Cart Header -->
        <div class="cart-header mb-2">
            <h1 class="cart-title">Your Cart</h1>
            <p class="cart-subtitle">
                Not ready to checkout? 
                <a href="products.php" class="continue-shopping-link">Continue Shopping <i class="bi bi-arrow-up-right"></i></a>
            </p>
        </div>

        <?php if (empty($cartItems)): ?>
        <!-- EMPTY CART -->
        <div class="empty-cart-container text-center py-5">
            <div class="empty-cart-icon">
                <i class="bi bi-cart-x"></i>
            </div>
            <h3 class="mt-4 mb-2">Your cart is empty</h3>
            <p class="text-muted mb-4">Looks like you haven't added any products yet.</p>
            <a href="products.php" class="btn btn-primary btn-lg px-5">
                <i class="bi bi-bag me-2"></i>Browse Products
            </a>
        </div>

        <?php else: ?>
        <div class="row g-4">
            <!-- LEFT COLUMN: Cart Items + Booking Details -->
            <div class="col-lg-7">

                <!-- Cart Items -->
                <div class="cart-items-container" id="cart-items-container">
                    <?php foreach ($cartItems as $item): ?>
                    <div class="cart-item-card" data-product-id="<?php echo $item['id']; ?>" data-price="<?php echo $item['price']; ?>">
                        <div class="cart-item-inner">
                            <div class="cart-item-img-wrapper">
                                <div class="cart-item-check">
                                    <i class="bi bi-check-lg"></i>
                                </div>
                                <?php if ($item['image'] && file_exists(__DIR__ . '/uploads/' . $item['image'])): ?>
                                    <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($item['image']); ?>" alt="<?php echo e($item['name']); ?>" class="cart-item-img">
                                <?php else: ?>
                                    <div class="cart-item-no-img"><i class="bi bi-gear-wide-connected"></i></div>
                                <?php endif; ?>
                            </div>
                            <div class="cart-item-details">
                                <div class="d-flex justify-content-between align-items-start mb-1">
                                    <h5 class="cart-item-name"><?php echo e($item['name']); ?></h5>
                                    <span class="cart-item-price"><?php echo formatPrice($item['price']); ?></span>
                                </div>
                                <div class="d-flex align-items-center gap-3 mt-3">
                                    <div class="qty-selector qty-selector-sm">
                                        <button type="button" class="qty-btn qty-minus cart-qty-btn" data-action="minus" aria-label="Decrease">
                                            <i class="bi bi-dash"></i>
                                        </button>
                                        <input type="number" class="qty-input cart-qty-input" value="<?php echo $item['qty']; ?>" min="1" max="99" readonly>
                                        <button type="button" class="qty-btn qty-plus cart-qty-btn" data-action="plus" aria-label="Increase">
                                            <i class="bi bi-plus"></i>
                                        </button>
                                    </div>
                                    <button type="button" class="btn-remove-item" title="Remove from cart">
                                        <i class="bi bi-trash3 me-1"></i> Remove
                                    </button>
                                </div>
                            </div>
                        </div>
                    </div>
                    <?php endforeach; ?>
                </div>

                <!-- Booking Details -->
                <div class="booking-details-card mt-4">
                    <div class="booking-header d-flex justify-content-between align-items-center">
                        <h4 class="mb-0"><i class="bi bi-calendar-event me-2"></i>Booking Details</h4>
                        <button type="button" class="btn btn-sm btn-success rounded-pill px-3" id="toggle-booking-btn">
                            <i class="bi bi-plus-lg me-1"></i>Add Details
                        </button>
                    </div>

                    <div class="booking-body" id="booking-body" style="display:none;">
                        <hr>
                        <!-- Branch Select -->
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Select Branch</label>
                            <select class="form-select" id="branch-select">
                                <option value="">Choose a branch...</option>
                                <option value="kampala-main">Kampala — Main Branch (Kisekka Market)</option>
                                <option value="kampala-ntinda">Kampala — Ntinda Branch</option>
                                <option value="jinja">Jinja Branch</option>
                            </select>
                        </div>

                        <!-- Date & Time Section -->
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Select Date & Time</label>
                            <div class="calendar-widget" id="calendar-widget">
                                <div class="calendar-nav">
                                    <button type="button" class="cal-nav-btn" id="cal-prev"><i class="bi bi-chevron-left"></i></button>
                                    <span class="cal-month-label" id="cal-month-label"></span>
                                    <button type="button" class="cal-nav-btn" id="cal-next"><i class="bi bi-chevron-right"></i></button>
                                </div>
                                <div class="calendar-days" id="calendar-days"></div>
                            </div>
                            <p class="text-muted small mt-2" id="branch-hint">
                                <i class="bi bi-info-circle me-1"></i>Please select a branch for the appointment to make timeslot selection.
                            </p>
                        </div>

                        <!-- Time Slot -->
                        <div class="mb-3" id="time-slot-section" style="display:none;">
                            <label class="form-label fw-semibold">Select Time Slot</label>
                            <div class="time-slots-grid" id="time-slots">
                                <!-- Filled by JS -->
                            </div>
                        </div>

                        <!-- Customer Notes -->
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Additional Notes <span class="text-muted fw-normal">(optional)</span></label>
                            <textarea class="form-control" id="customer-notes" rows="3" placeholder="Any special requests or vehicle information..."></textarea>
                        </div>

                        <!-- Customer Info -->
                        <div class="row g-3 mb-3">
                            <div class="col-md-6">
                                <label class="form-label fw-semibold">Your Name</label>
                                <input type="text" class="form-control" id="customer-name" placeholder="Full name">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label fw-semibold">Phone Number</label>
                                <input type="tel" class="form-control" id="customer-phone" placeholder="+256 7XX XXX XXX">
                            </div>
                        </div>
                    </div>
                </div>

            </div>

            <!-- RIGHT COLUMN: Order Summary -->
            <div class="col-lg-5">
                <div class="order-summary-card" id="order-summary">
                    <h4 class="summary-title"><i class="bi bi-receipt me-2"></i>Order Summary</h4>

                    <!-- Coupon Code -->
                    <div class="coupon-section mb-3">
                        <label class="form-label small fw-semibold text-muted">Coupon Code</label>
                        <div class="input-group">
                            <input type="text" class="form-control" id="coupon-input" placeholder="Enter coupon code">
                            <button class="btn btn-outline-warning coupon-apply-btn" type="button" id="apply-coupon">
                                <i class="bi bi-arrow-right"></i>
                            </button>
                        </div>
                        <div class="coupon-message mt-1 small" id="coupon-message"></div>
                    </div>

                    <hr>

                    <!-- Summary Lines -->
                    <div class="summary-lines">
                        <div class="summary-line">
                            <span>Subtotal</span>
                            <span id="summary-subtotal"><?php echo formatPrice($subtotal); ?></span>
                        </div>
                        <div class="summary-line" id="discount-line" style="display:none;">
                            <span class="text-success">Discount</span>
                            <span class="text-success" id="summary-discount">- UGX 0</span>
                        </div>
                    </div>

                    <hr>

                    <div class="summary-total">
                        <span>Total</span>
                        <span id="summary-total"><?php echo formatPrice($subtotal); ?></span>
                    </div>

                    <!-- Payment Method -->
                    <div class="payment-methods mt-4">
                        <label class="form-label small fw-semibold text-muted text-uppercase">Payment Method</label>
                        <div class="payment-option selected" data-method="mobile-money">
                            <div class="payment-radio"></div>
                            <div class="payment-info">
                                <i class="bi bi-phone me-2"></i>
                                <span>Mobile Money</span>
                            </div>
                            <span class="payment-badges">
                                <span class="badge bg-warning text-dark">MTN</span>
                                <span class="badge bg-danger">Airtel</span>
                            </span>
                        </div>
                        <div class="payment-option" data-method="pay-on-delivery">
                            <div class="payment-radio"></div>
                            <div class="payment-info">
                                <i class="bi bi-cash-stack me-2"></i>
                                <span>Pay on Delivery</span>
                            </div>
                        </div>
                        <div class="payment-option" data-method="bank-transfer">
                            <div class="payment-radio"></div>
                            <div class="payment-info">
                                <i class="bi bi-bank me-2"></i>
                                <span>Bank Transfer</span>
                            </div>
                        </div>
                    </div>

                    <!-- Mobile Money Form (conditionally shown) -->
                    <div class="momo-form mt-3" id="momo-form">
                        <div class="mb-3">
                            <label class="form-label small fw-semibold">Mobile Money Number</label>
                            <input type="tel" class="form-control" id="momo-number" placeholder="07XX XXX XXX">
                        </div>
                        <div class="momo-providers d-flex gap-2 mb-3">
                            <label class="momo-provider-option selected">
                                <input type="radio" name="momo_provider" value="mtn" checked hidden>
                                <span class="momo-provider-badge mtn">
                                    <i class="bi bi-phone-fill me-1"></i>MTN MoMo
                                </span>
                            </label>
                            <label class="momo-provider-option">
                                <input type="radio" name="momo_provider" value="airtel" hidden>
                                <span class="momo-provider-badge airtel">
                                    <i class="bi bi-phone-fill me-1"></i>Airtel Money
                                </span>
                            </label>
                        </div>
                    </div>

                    <!-- Confirm Booking Button -->
                    <button type="button" class="btn btn-warning btn-confirm-booking w-100 mt-3" id="confirm-booking-btn">
                        <i class="bi bi-check2-circle me-2"></i>Confirm Booking
                    </button>

                    <!-- Security badges -->
                    <div class="text-center mt-3">
                        <div class="d-flex justify-content-center gap-3 text-muted small">
                            <span><i class="bi bi-shield-lock me-1"></i>Secure</span>
                            <span><i class="bi bi-truck me-1"></i>Fast Delivery</span>
                            <span><i class="bi bi-arrow-repeat me-1"></i>Easy Returns</span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <?php endif; ?>

    </div>
</section>

<!-- ORDER CONFIRMATION MODAL -->
<div class="modal fade" id="confirmationModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content border-0 rounded-4 overflow-hidden">
            <div class="modal-body text-center p-5">
                <div class="confirmation-check-circle">
                    <i class="bi bi-check-lg"></i>
                </div>
                <h3 class="fw-bold mt-4 mb-2">Order Confirmed!</h3>
                <p class="text-muted mb-1">Thank you for your order.</p>
                <p class="text-muted mb-4">You will receive a confirmation call/SMS shortly.</p>
                <div class="order-ref-badge mb-4">
                    Order Ref: <strong id="order-ref-number">AXP-000000</strong>
                </div>
                <div class="d-flex gap-3 justify-content-center flex-wrap">
                    <a href="products.php" class="btn btn-primary px-4">
                        <i class="bi bi-bag me-1"></i>Continue Shopping
                    </a>
                    <a href="index.php" class="btn btn-outline-secondary px-4">
                        <i class="bi bi-house me-1"></i>Go Home
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
document.addEventListener('DOMContentLoaded', function() {

    // ========================================================
    // CART QUANTITY & REMOVE
    // ========================================================
    const cartContainer = document.getElementById('cart-items-container');
    if (cartContainer) {
        cartContainer.addEventListener('click', function(e) {
            const card = e.target.closest('.cart-item-card');
            if (!card) return;
            const productId = card.dataset.productId;
            const unitPrice = parseFloat(card.dataset.price);

            // Quantity buttons
            if (e.target.closest('.cart-qty-btn')) {
                const btn = e.target.closest('.cart-qty-btn');
                const input = card.querySelector('.cart-qty-input');
                let val = parseInt(input.value) || 1;

                if (btn.dataset.action === 'minus' && val > 1) val--;
                if (btn.dataset.action === 'plus' && val < 99) val++;
                input.value = val;

                // Update price display
                const priceEl = card.querySelector('.cart-item-price');
                priceEl.textContent = formatUGX(unitPrice * val);

                // Update server
                fetch('cart_action.php', {
                    method: 'POST',
                    headers: {'Content-Type': 'application/x-www-form-urlencoded'},
                    body: 'action=update_qty&product_id=' + productId + '&qty=' + val
                });

                recalcSummary();
            }

            // Remove button
            if (e.target.closest('.btn-remove-item')) {
                card.style.transition = 'all 0.35s ease';
                card.style.opacity = '0';
                card.style.transform = 'translateX(-30px)';
                setTimeout(() => {
                    card.remove();
                    recalcSummary();
                    if (!cartContainer.querySelector('.cart-item-card')) {
                        location.reload();
                    }
                }, 350);

                fetch('cart_action.php', {
                    method: 'POST',
                    headers: {'Content-Type': 'application/x-www-form-urlencoded'},
                    body: 'action=remove&product_id=' + productId
                });
            }
        });
    }

    function recalcSummary() {
        let subtotal = 0;
        document.querySelectorAll('.cart-item-card').forEach(card => {
            const price = parseFloat(card.dataset.price);
            const qty = parseInt(card.querySelector('.cart-qty-input').value) || 1;
            subtotal += price * qty;
        });
        const subtotalEl = document.getElementById('summary-subtotal');
        const totalEl = document.getElementById('summary-total');
        if (subtotalEl) subtotalEl.textContent = formatUGX(subtotal);
        if (totalEl) totalEl.textContent = formatUGX(subtotal);
    }

    function formatUGX(amount) {
        return 'UGX ' + amount.toLocaleString('en-US', {minimumFractionDigits: 0});
    }

    // ========================================================
    // PAYMENT METHOD SELECTION
    // ========================================================
    document.querySelectorAll('.payment-option').forEach(opt => {
        opt.addEventListener('click', function() {
            document.querySelectorAll('.payment-option').forEach(o => o.classList.remove('selected'));
            this.classList.add('selected');
            const momoForm = document.getElementById('momo-form');
            if (this.dataset.method === 'mobile-money') {
                momoForm.style.display = 'block';
            } else {
                momoForm.style.display = 'none';
            }
        });
    });

    // MoMo provider toggle
    document.querySelectorAll('.momo-provider-option').forEach(opt => {
        opt.addEventListener('click', function() {
            document.querySelectorAll('.momo-provider-option').forEach(o => o.classList.remove('selected'));
            this.classList.add('selected');
        });
    });

    // ========================================================
    // BOOKING DETAILS TOGGLE
    // ========================================================
    const toggleBtn = document.getElementById('toggle-booking-btn');
    const bookingBody = document.getElementById('booking-body');
    if (toggleBtn && bookingBody) {
        toggleBtn.addEventListener('click', function() {
            const visible = bookingBody.style.display !== 'none';
            bookingBody.style.display = visible ? 'none' : 'block';
            this.innerHTML = visible 
                ? '<i class="bi bi-plus-lg me-1"></i>Add Details' 
                : '<i class="bi bi-dash-lg me-1"></i>Hide Details';
            this.classList.toggle('btn-success', visible);
            this.classList.toggle('btn-outline-secondary', !visible);
        });
    }

    // ========================================================
    // CALENDAR WIDGET
    // ========================================================
    let calDate = new Date();
    const calDays = document.getElementById('calendar-days');
    const calLabel = document.getElementById('cal-month-label');
    let selectedDate = null;

    function renderCalendar() {
        if (!calDays || !calLabel) return;
        const year = calDate.getFullYear();
        const month = calDate.getMonth();
        const today = new Date();
        today.setHours(0,0,0,0);

        const months = ['January','February','March','April','May','June',
                        'July','August','September','October','November','December'];
        calLabel.textContent = months[month] + ' ' + year;

        const firstDay = new Date(year, month, 1).getDay();
        const daysInMonth = new Date(year, month + 1, 0).getDate();
        const daysInPrev = new Date(year, month, 0).getDate();

        let html = '<div class="calendar-grid">';
        // Day headers
        ['S','M','T','W','T','F','S'].forEach(d => {
            html += '<div class="cal-day-header">' + d + '</div>';
        });

        // Previous month trailing days
        for (let i = firstDay - 1; i >= 0; i--) {
            html += '<div class="cal-day disabled">' + (daysInPrev - i) + '</div>';
        }

        // Current month days
        for (let d = 1; d <= daysInMonth; d++) {
            const thisDate = new Date(year, month, d);
            const isPast = thisDate < today;
            const isSunday = thisDate.getDay() === 0;
            const isDisabled = isPast || isSunday;
            const isSelected = selectedDate && 
                               selectedDate.getDate() === d && 
                               selectedDate.getMonth() === month && 
                               selectedDate.getFullYear() === year;
            
            let cls = 'cal-day';
            if (isDisabled) cls += ' disabled';
            if (isSelected) cls += ' selected';
            if (thisDate.toDateString() === today.toDateString()) cls += ' today';

            html += '<div class="' + cls + '" data-day="' + d + '">' + d + '</div>';
        }

        // Fill remaining cells
        const totalCells = firstDay + daysInMonth;
        const remaining = 7 - (totalCells % 7);
        if (remaining < 7) {
            for (let i = 1; i <= remaining; i++) {
                html += '<div class="cal-day disabled">' + i + '</div>';
            }
        }

        html += '</div>';
        calDays.innerHTML = html;

        // Day click handlers
        calDays.querySelectorAll('.cal-day:not(.disabled)').forEach(dayEl => {
            dayEl.addEventListener('click', function() {
                calDays.querySelectorAll('.cal-day').forEach(d => d.classList.remove('selected'));
                this.classList.add('selected');
                selectedDate = new Date(year, month, parseInt(this.dataset.day));
                showTimeSlots();
            });
        });
    }

    const calPrev = document.getElementById('cal-prev');
    const calNext = document.getElementById('cal-next');
    if (calPrev) calPrev.addEventListener('click', () => { calDate.setMonth(calDate.getMonth() - 1); renderCalendar(); });
    if (calNext) calNext.addEventListener('click', () => { calDate.setMonth(calDate.getMonth() + 1); renderCalendar(); });
    renderCalendar();

    // Branch select → show hint
    const branchSelect = document.getElementById('branch-select');
    const branchHint = document.getElementById('branch-hint');
    if (branchSelect) {
        branchSelect.addEventListener('change', function() {
            if (this.value) {
                branchHint.innerHTML = '<i class="bi bi-check-circle text-success me-1"></i>Branch selected. Now pick a date.';
            }
        });
    }

    function showTimeSlots() {
        const section = document.getElementById('time-slot-section');
        const grid = document.getElementById('time-slots');
        if (!section || !grid) return;
        section.style.display = 'block';

        const slots = ['08:00 AM','09:00 AM','10:00 AM','11:00 AM','12:00 PM',
                        '01:00 PM','02:00 PM','03:00 PM','04:00 PM','05:00 PM'];
        let html = '';
        slots.forEach(slot => {
            html += '<button type="button" class="time-slot-btn">' + slot + '</button>';
        });
        grid.innerHTML = html;

        grid.querySelectorAll('.time-slot-btn').forEach(btn => {
            btn.addEventListener('click', function() {
                grid.querySelectorAll('.time-slot-btn').forEach(b => b.classList.remove('selected'));
                this.classList.add('selected');
            });
        });
    }

    // ========================================================
    // COUPON CODE (Demo)
    // ========================================================
    const couponBtn = document.getElementById('apply-coupon');
    if (couponBtn) {
        couponBtn.addEventListener('click', function() {
            const code = document.getElementById('coupon-input').value.trim().toUpperCase();
            const msg = document.getElementById('coupon-message');
            if (code === 'AUTOXPRESS10') {
                msg.innerHTML = '<span class="text-success"><i class="bi bi-check-circle me-1"></i>10% discount applied!</span>';
                // Apply 10% discount
                const subtotalText = document.getElementById('summary-subtotal').textContent;
                const subtotal = parseFloat(subtotalText.replace(/[^0-9.]/g, ''));
                const discount = Math.round(subtotal * 0.1);
                document.getElementById('discount-line').style.display = 'flex';
                document.getElementById('summary-discount').textContent = '- ' + formatUGX(discount);
                document.getElementById('summary-total').textContent = formatUGX(subtotal - discount);
            } else if (code) {
                msg.innerHTML = '<span class="text-danger"><i class="bi bi-x-circle me-1"></i>Invalid coupon code.</span>';
            }
        });
    }

    // ========================================================
    // CONFIRM BOOKING
    // ========================================================
    const confirmBtn = document.getElementById('confirm-booking-btn');
    if (confirmBtn) {
        confirmBtn.addEventListener('click', function() {
            // Generate order reference
            const ref = 'AXP-' + Math.floor(100000 + Math.random() * 900000);

            // Gather customer details
            const customerName  = (document.getElementById('customer-name') || {}).value || '';
            const customerPhone = (document.getElementById('customer-phone') || {}).value || '';
            const customerNotes = (document.getElementById('customer-notes') || {}).value || '';
            const branch        = (document.getElementById('branch-select') || {}).value || '';

            // Booking date
            const selectedDayEl = document.querySelector('.cal-day.selected');
            let bookingDate = '';
            if (selectedDayEl && typeof calDate !== 'undefined') {
                const y = calDate.getFullYear();
                const m = String(calDate.getMonth() + 1).padStart(2, '0');
                const d = String(selectedDayEl.dataset.day).padStart(2, '0');
                bookingDate = y + '-' + m + '-' + d;
            }

            // Booking time
            const selectedTimeEl = document.querySelector('.time-slot-btn.selected');
            const bookingTime = selectedTimeEl ? selectedTimeEl.textContent.trim() : '';

            // Payment method
            const selectedPayment = document.querySelector('.payment-option.selected');
            const paymentMethod = selectedPayment ? selectedPayment.dataset.method : 'mobile-money';

            // MoMo details
            const momoNumber   = (document.getElementById('momo-number') || {}).value || '';
            const momoSelected = document.querySelector('.momo-provider-option.selected input');
            const momoProvider = momoSelected ? momoSelected.value : '';

            // Coupon
            const couponCode = (document.getElementById('coupon-input') || {}).value || '';
            const discountLine = document.getElementById('discount-line');
            const discountPct = (discountLine && discountLine.style.display !== 'none') ? 10 : 0;

            // Visual feedback
            confirmBtn.disabled = true;
            confirmBtn.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span>Processing Order...';

            // Send to server
            fetch('save_order.php', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({
                    order_ref: ref,
                    customer_name: customerName,
                    customer_phone: customerPhone,
                    customer_notes: customerNotes,
                    branch: branch,
                    booking_date: bookingDate,
                    booking_time: bookingTime,
                    payment_method: paymentMethod,
                    momo_number: momoNumber,
                    momo_provider: momoProvider,
                    coupon_code: couponCode,
                    discount_pct: discountPct
                })
            })
            .then(res => res.json())
            .then(data => {
                if (data.success) {
                    document.getElementById('order-ref-number').textContent = data.order_ref || ref;
                    const modal = new bootstrap.Modal(document.getElementById('confirmationModal'));
                    modal.show();
                } else {
                    alert(data.message || 'Failed to place order. Please try again.');
                    confirmBtn.disabled = false;
                    confirmBtn.innerHTML = '<i class="bi bi-check2-circle me-2"></i>Confirm Booking';
                }
            })
            .catch(() => {
                alert('Connection error. Please try again.');
                confirmBtn.disabled = false;
                confirmBtn.innerHTML = '<i class="bi bi-check2-circle me-2"></i>Confirm Booking';
            });
        });
    }

});
</script>

<?php include 'includes/footer.php'; ?>
