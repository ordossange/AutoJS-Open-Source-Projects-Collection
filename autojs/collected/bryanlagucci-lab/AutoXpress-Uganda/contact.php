<?php
// ============================================================
// contact.php - Contact Page
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

$pdo = getDB();
$success = false;
$errors  = [];

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $name    = sanitize($_POST['name'] ?? '');
    $email   = filter_var($_POST['email'] ?? '', FILTER_SANITIZE_EMAIL);
    $phone   = sanitize($_POST['phone'] ?? '');
    $subject = sanitize($_POST['subject'] ?? '');
    $message = sanitize($_POST['message'] ?? '');

    if (empty($name))    $errors[] = 'Name is required.';
    if (!filter_var($email, FILTER_VALIDATE_EMAIL)) $errors[] = 'Valid email is required.';
    if (empty($message)) $errors[] = 'Message is required.';

    if (empty($errors)) {
        $stmt = $pdo->prepare("INSERT INTO messages (name, email, phone, subject, message) VALUES (?, ?, ?, ?, ?)");
        $stmt->execute([$name, $email, $phone, $subject, $message]);
        $success = true;
    }
}

$pageTitle = 'Contact Us';
include 'includes/header.php';
?>

<!-- PAGE HERO -->
<div class="page-hero">
    <div class="container position-relative">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="index.php">Home</a></li>
                <li class="breadcrumb-item active">Contact</li>
            </ol>
        </nav>
        <h1 class="h2 fw-bold mb-0">Contact AutoXpress Uganda</h1>
        <p class="opacity-75 mt-1 mb-0">Get in touch — we're here to help you find the right parts</p>
    </div>
</div>

<div class="py-5">
    <div class="container">
        <div class="row g-5">

            <!-- CONTACT INFO -->
            <div class="col-lg-4">
                <div class="contact-info-card mb-4">
                    <h4 class="fw-bold mb-4">Get in Touch</h4>
                    <div class="mb-4 d-flex gap-3">
                        <div class="flex-shrink-0 text-warning fs-4"><i class="bi bi-geo-alt-fill"></i></div>
                        <div>
                            <div class="fw-semibold mb-1">Store Location</div>
                            <div class="small opacity-80"><?php echo e(getSetting('site_address')); ?></div>
                        </div>
                    </div>
                    <div class="mb-4 d-flex gap-3">
                        <div class="flex-shrink-0 text-warning fs-4"><i class="bi bi-telephone-fill"></i></div>
                        <div>
                            <div class="fw-semibold mb-1">Phone / WhatsApp</div>
                            <a href="tel:<?php echo e(getSetting('site_phone')); ?>" class="text-white small opacity-80 d-block text-decoration-none">
                                <?php echo e(getSetting('site_phone')); ?>
                            </a>
                        </div>
                    </div>
                    <div class="mb-4 d-flex gap-3">
                        <div class="flex-shrink-0 text-warning fs-4"><i class="bi bi-envelope-fill"></i></div>
                        <div>
                            <div class="fw-semibold mb-1">Email</div>
                            <a href="mailto:<?php echo e(getSetting('site_email')); ?>" class="text-white small opacity-80 text-decoration-none">
                                <?php echo e(getSetting('site_email')); ?>
                            </a>
                        </div>
                    </div>
                    <div class="d-flex gap-3">
                        <div class="flex-shrink-0 text-warning fs-4"><i class="bi bi-clock-fill"></i></div>
                        <div>
                            <div class="fw-semibold mb-1">Business Hours</div>
                            <div class="small opacity-80">Mon – Sat: 8:00AM – 6:00PM</div>
                            <div class="small opacity-80">Sunday: Closed</div>
                        </div>
                    </div>

                    <hr class="border-white opacity-25 my-4">

                    <div class="d-flex gap-3">
                        <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>" 
                           class="btn btn-success" target="_blank">
                            <i class="bi bi-whatsapp me-2"></i>WhatsApp
                        </a>
                        <a href="<?php echo e(getSetting('facebook_url')); ?>" class="btn btn-outline-light" target="_blank">
                            <i class="bi bi-facebook me-2"></i>Facebook
                        </a>
                    </div>
                </div>

                <!-- Quick Order via WhatsApp -->
                <div class="card border-0 bg-warning rounded-4 p-4">
                    <h5 class="fw-bold mb-2">Quick Order</h5>
                    <p class="small text-dark mb-3">Know what you need? Send us a WhatsApp message for fastest response!</p>
                    <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>?text=Hello+AutoXpress+Uganda,+I+need+help+with+a+car+part" 
                       class="btn btn-dark btn-sm" target="_blank">
                        <i class="bi bi-whatsapp me-2"></i>Send WhatsApp Message
                    </a>
                </div>
            </div>

            <!-- CONTACT FORM -->
            <div class="col-lg-8">
                <div class="card border-0 shadow-sm rounded-4 p-4 p-md-5">
                    <h3 class="fw-bold mb-1">Send Us a Message</h3>
                    <p class="text-muted mb-4">Fill out the form below and we'll get back to you within 24 hours.</p>

                    <?php if ($success): ?>
                    <div class="alert alert-success rounded-3">
                        <i class="bi bi-check-circle-fill me-2"></i>
                        <strong>Message sent!</strong> Thank you for contacting AutoXpress Uganda. We'll reply within 24 hours.
                    </div>
                    <?php endif; ?>

                    <?php if (!empty($errors)): ?>
                    <div class="alert alert-danger rounded-3">
                        <ul class="mb-0">
                            <?php foreach ($errors as $err): ?>
                            <li><?php echo e($err); ?></li>
                            <?php endforeach; ?>
                        </ul>
                    </div>
                    <?php endif; ?>

                    <form method="POST" novalidate>
                        <div class="row g-3">
                            <div class="col-md-6">
                                <label class="form-label fw-semibold">Full Name <span class="text-danger">*</span></label>
                                <input type="text" name="name" class="form-control form-control-lg" 
                                       placeholder="e.g. John Ssekibuule"
                                       value="<?php echo e($_POST['name'] ?? ''); ?>" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label fw-semibold">Email Address <span class="text-danger">*</span></label>
                                <input type="email" name="email" class="form-control form-control-lg" 
                                       placeholder="you@example.com"
                                       value="<?php echo e($_POST['email'] ?? ''); ?>" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label fw-semibold">Phone Number</label>
                                <input type="tel" name="phone" class="form-control form-control-lg" 
                                       placeholder="+256 7XX XXX XXX"
                                       value="<?php echo e($_POST['phone'] ?? ''); ?>">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label fw-semibold">Subject</label>
                                <select name="subject" class="form-select form-select-lg">
                                    <option value="">Select a subject...</option>
                                    <option value="Product Inquiry">Product Inquiry</option>
                                    <option value="Price Quote">Price Quote</option>
                                    <option value="Delivery">Delivery Information</option>
                                    <option value="Bulk Order">Bulk Order / Wholesale</option>
                                    <option value="Technical Question">Technical Question</option>
                                    <option value="Other">Other</option>
                                </select>
                            </div>
                            <div class="col-12">
                                <label class="form-label fw-semibold">Message <span class="text-danger">*</span></label>
                                <textarea name="message" class="form-control form-control-lg" rows="5" 
                                          placeholder="Tell us what you need. Include your vehicle make, model, and year for better assistance."
                                          required><?php echo e($_POST['message'] ?? ''); ?></textarea>
                            </div>
                            <div class="col-12 mt-2">
                                <button type="submit" class="btn btn-primary btn-lg px-5">
                                    <i class="bi bi-send me-2"></i>Send Message
                                </button>
                            </div>
                        </div>
                    </form>
                </div>

                <!-- Map Embed -->
                <div class="mt-4 rounded-4 overflow-hidden shadow-sm" style="height:300px;">
                    <iframe 
                        src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3989.7531!2d32.5833!3d0.3163!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x0%3A0x0!2zMCwzMTYzLDMyLDU4MzM!5e0!3m2!1sen!2sug!4v1234567890" 
                        width="100%" height="100%" style="border:0;" allowfullscreen="" loading="lazy"
                        title="AutoXpress Uganda Location">
                    </iframe>
                </div>
            </div>
        </div>
    </div>
</div>

<?php include 'includes/footer.php'; ?>
