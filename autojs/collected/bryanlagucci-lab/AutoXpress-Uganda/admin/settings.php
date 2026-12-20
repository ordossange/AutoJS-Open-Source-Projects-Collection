<?php
// ============================================================
// admin/settings.php - Site Settings (Admin only)
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';
requireAdmin();

$pdo = getDB();

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    if (isset($_POST['remove_hero_slide'])) {
        $removeIndex = (int)$_POST['remove_hero_slide'];
        if ($removeIndex >= 1 && $removeIndex <= 5) {
            $settingKey = 'hero_slider_image_' . $removeIndex;
            $existing = getSetting($settingKey);
            if ($existing) {
                $pdo->prepare("DELETE FROM settings WHERE setting_key = ?")->execute([$settingKey]);
                if (file_exists(UPLOADS_DIR . $existing)) {
                    @unlink(UPLOADS_DIR . $existing);
                }
            }
        }
        setFlash('success', 'Hero image removed successfully.');
        header('Location: settings.php');
        exit;
    }

    $fields = ['site_name', 'site_tagline', 'site_email', 'site_phone', 'site_address',
               'site_whatsapp', 'facebook_url', 'twitter_url', 'instagram_url'];

    foreach ($fields as $field) {
        $value = sanitize($_POST[$field] ?? '');
        $stmt  = $pdo->prepare("INSERT INTO settings (setting_key, setting_value) VALUES (?, ?) ON DUPLICATE KEY UPDATE setting_value=?");
        $stmt->execute([$field, $value, $value]);
    }

    for ($i = 1; $i <= 5; $i++) {
        $fieldName = 'hero_slider_image_' . $i;
        $existing = getSetting($fieldName);
        if (isset($_FILES[$fieldName]) && !empty($_FILES[$fieldName]['name'])) {
            $upload = uploadImage($_FILES[$fieldName], 'hero');
            if ($upload['success']) {
                $imageValue = $upload['filename'];
                $stmt = $pdo->prepare("INSERT INTO settings (setting_key, setting_value) VALUES (?, ?) ON DUPLICATE KEY UPDATE setting_value=?");
                $stmt->execute([$fieldName, $imageValue, $imageValue]);
                if ($existing && file_exists(UPLOADS_DIR . $existing)) {
                    @unlink(UPLOADS_DIR . $existing);
                }
            } else {
                $errors[] = $upload['error'];
            }
        }
    }

    if (empty($errors)) {
        setFlash('success', 'Settings saved successfully.');
        header('Location: settings.php');
        exit;
    }
}

$adminPageTitle = 'Site Settings';
include __DIR__ . '/includes/admin_header.php';
?>

<?php showFlash(); ?>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h4 class="fw-bold mb-0">Site Settings</h4>
        <p class="text-muted small mb-0">Configure general website information and contact details</p>
    </div>
</div>

<form method="POST" enctype="multipart/form-data">
    <div class="row g-4">
        <!-- General -->
        <div class="col-lg-8">
            <div class="card shadow-sm rounded-3 mb-4">
                <div class="card-header fw-semibold"><i class="bi bi-globe me-2 text-primary"></i>General Settings</div>
                <div class="card-body p-4">
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Site Name</label>
                            <input type="text" name="site_name" class="form-control"
                                   value="<?php echo e(getSetting('site_name')); ?>" placeholder="AutoXpress Uganda">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Tagline</label>
                            <input type="text" name="site_tagline" class="form-control"
                                   value="<?php echo e(getSetting('site_tagline')); ?>" placeholder="Your tagline here">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Contact Email</label>
                            <input type="email" name="site_email" class="form-control"
                                   value="<?php echo e(getSetting('site_email')); ?>" placeholder="info@autoxpress.ug">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Phone Number</label>
                            <input type="text" name="site_phone" class="form-control"
                                   value="<?php echo e(getSetting('site_phone')); ?>" placeholder="+256 700 123 456">
                        </div>
                        <div class="col-12">
                            <label class="form-label fw-semibold">Physical Address</label>
                            <input type="text" name="site_address" class="form-control"
                                   value="<?php echo e(getSetting('site_address')); ?>" placeholder="Kisekka Market, Kampala, Uganda">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">WhatsApp Number</label>
                            <div class="input-group">
                                <span class="input-group-text"><i class="bi bi-whatsapp text-success"></i></span>
                                <input type="text" name="site_whatsapp" class="form-control"
                                       value="<?php echo e(getSetting('site_whatsapp')); ?>" placeholder="+256 700 123 456">
                            </div>
                            <div class="form-text">Include country code, e.g. +256700123456</div>
                        </div>
                        <div class="col-12">
                            <div class="card shadow-sm rounded-3 p-3 mb-3">
                                <div class="fw-semibold mb-3">Hero Slide Images</div>
                                <p class="small text-muted mb-3">Upload up to 5 hero images. The homepage will show them as a sliding hero backdrop with a slow zoom.</p>
                                <div class="row g-3">
                                    <?php for ($i = 1; $i <= 5; $i++): ?>
                                    <?php $slideKey = 'hero_slider_image_' . $i; ?>
                                    <?php $slideImage = getSetting($slideKey); ?>
                                    <div class="col-md-6">
                                        <label class="form-label fw-semibold">Slide <?php echo $i; ?></label>
                                        <?php if ($slideImage): ?>
                                        <div class="mb-2 position-relative">
                                            <img src="<?php echo e(UPLOADS_URL . $slideImage); ?>" alt="Hero Slide <?php echo $i; ?>" class="img-fluid rounded-3" style="max-height:150px; object-fit:cover; width:100%;">
                                            <button type="submit" name="remove_hero_slide" value="<?php echo $i; ?>" class="btn btn-sm btn-outline-danger position-absolute top-0 end-0 m-2">
                                                Remove
                                            </button>
                                        </div>
                                        <?php endif; ?>
                                        <input type="file" name="<?php echo $slideKey; ?>" class="form-control" accept="image/*">
                                    </div>
                                    <?php endfor; ?>
                                </div>
                                <div class="form-text mt-2">If no slides are uploaded, the default hero layout appears.</div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="card shadow-sm rounded-3">
                <div class="card-header fw-semibold"><i class="bi bi-share me-2 text-primary"></i>Social Media</div>
                <div class="card-body p-4">
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label fw-semibold"><i class="bi bi-facebook me-1"></i>Facebook URL</label>
                            <input type="url" name="facebook_url" class="form-control"
                                   value="<?php echo e(getSetting('facebook_url')); ?>" placeholder="https://facebook.com/yourpage">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold"><i class="bi bi-twitter-x me-1"></i>Twitter/X URL</label>
                            <input type="url" name="twitter_url" class="form-control"
                                   value="<?php echo e(getSetting('twitter_url')); ?>" placeholder="https://twitter.com/yourhandle">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-semibold"><i class="bi bi-instagram me-1"></i>Instagram URL</label>
                            <input type="url" name="instagram_url" class="form-control"
                                   value="<?php echo e(getSetting('instagram_url')); ?>" placeholder="https://instagram.com/yourhandle">
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Info Sidebar -->
        <div class="col-lg-4">
            <div class="card border-0 rounded-3 p-4 mb-3 settings-note-card">
                <h6 class="fw-bold mb-2"><i class="bi bi-info-circle me-2 text-primary"></i>Configuration Notes</h6>
                <ul class="small text-muted mb-0">
                    <li class="mb-2">These settings are displayed across all pages of the website.</li>
                    <li class="mb-2">The WhatsApp number is used for the "Order Now" button and quick order links.</li>
                    <li class="mb-2">Include the full country code in phone numbers (+256 for Uganda).</li>
                    <li>Social media links open in a new tab.</li>
                </ul>
            </div>

            <div class="card border-0 bg-primary text-white rounded-3 p-4">
                <h6 class="fw-bold mb-2"><i class="bi bi-link me-2"></i>Website URL</h6>
                <div class="small mb-3">
                    To change the site URL, edit <code>SITE_URL</code> in <code>config/database.php</code>
                </div>
                <a href="../index.php" class="btn btn-light btn-sm" target="_blank">
                    <i class="bi bi-box-arrow-up-right me-1"></i>View Website
                </a>
            </div>
        </div>

        <!-- Save Button -->
        <div class="col-12">
            <button type="submit" class="btn btn-primary btn-lg px-5">
                <i class="bi bi-save me-2"></i>Save Settings
            </button>
        </div>
    </div>
</form>

<?php include __DIR__ . '/includes/admin_footer.php'; ?>
