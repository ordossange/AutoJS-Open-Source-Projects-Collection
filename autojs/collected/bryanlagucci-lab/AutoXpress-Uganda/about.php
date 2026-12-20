<?php
// ============================================================
// about.php - About Page
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';
$pdo = getDB();

$pageTitle = 'About Us';
include 'includes/header.php';
?>

<!-- PAGE HERO -->
<div class="page-hero">
    <div class="container position-relative">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="index.php">Home</a></li>
                <li class="breadcrumb-item active">About Us</li>
            </ol>
        </nav>
        <h1 class="h2 fw-bold mb-0">About AutoXpress Uganda</h1>
        <p class="opacity-75 mt-1 mb-0">Uganda's trusted auto parts and accessories store since 2016</p>
    </div>
</div>

<!-- ABOUT INTRO -->
<section class="py-5 bg-white">
    <div class="container">
        <div class="row align-items-center g-5">
            <div class="col-lg-6">
                <span class="section-label d-inline-block mb-3">Our Story</span>
                <h2 class="section-title mb-3">8+ Years Serving <span>Ugandan Drivers</span></h2>
                <p class="text-muted">AutoXpress Uganda was founded in 2016 with a simple mission: to provide Ugandan vehicle owners and mechanics with access to genuine, high-quality car spare parts at fair prices.</p>
                <p class="text-muted">Located in the heart of Kisekka Market in Kampala, we have grown from a small stall to one of the market's most trusted suppliers, serving thousands of customers from all corners of Uganda.</p>
                <p class="text-muted">We specialize in Japanese and European vehicle parts including Toyota, Nissan, Honda, Subaru, Mercedes-Benz, BMW, and more. Our inventory spans over 5,000 product lines.</p>
                <div class="row g-3 mt-2">
                    <div class="col-4 text-center">
                        <div class="fw-bold text-primary" style="font-size:2rem;font-family:var(--font-heading)">8+</div>
                        <div class="small text-muted">Years in Business</div>
                    </div>
                    <div class="col-4 text-center">
                        <div class="fw-bold text-primary" style="font-size:2rem;font-family:var(--font-heading)">5K+</div>
                        <div class="small text-muted">Products Stocked</div>
                    </div>
                    <div class="col-4 text-center">
                        <div class="fw-bold text-primary" style="font-size:2rem;font-family:var(--font-heading)">10K+</div>
                        <div class="small text-muted">Happy Customers</div>
                    </div>
                </div>
            </div>
            <div class="col-lg-6">
                <div class="bg-primary rounded-4 p-4" style="position:relative;overflow:hidden;min-height:350px;">
                    <div style="position:absolute;right:-20px;bottom:-30px;font-size:20rem;opacity:0.05;color:white;line-height:1;">
                        <i class="bi bi-car-front-fill"></i>
                    </div>
                    <div class="row g-3 position-relative">
                        <?php
                        $stats = [
                            ['icon' => 'award', 'text' => 'Genuine OEM & Aftermarket Parts'],
                            ['icon' => 'truck', 'text' => 'Nationwide Delivery'],
                            ['icon' => 'people', 'text' => 'Expert Technical Support'],
                            ['icon' => 'clock-history', 'text' => '8:00AM – 6:00PM, Mon-Sat'],
                        ];
                        foreach ($stats as $s):
                        ?>
                        <div class="col-6">
                            <div class="bg-white bg-opacity-10 rounded-3 p-3 text-white">
                                <i class="bi bi-<?php echo $s['icon']; ?> text-warning fs-3 mb-2 d-block"></i>
                                <div class="small fw-semibold"><?php echo $s['text']; ?></div>
                            </div>
                        </div>
                        <?php endforeach; ?>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>

<!-- MISSION & VISION -->
<section class="py-5 bg-light">
    <div class="container">
        <div class="row g-4">
            <div class="col-md-6">
                <div class="card border-0 shadow-sm h-100 rounded-4 overflow-hidden">
                    <div class="bg-primary p-4 text-white">
                        <i class="bi bi-bullseye fs-1 mb-2 d-block text-warning"></i>
                        <h3 class="fw-bold mb-0">Our Mission</h3>
                    </div>
                    <div class="card-body p-4">
                        <p class="text-muted">To be Uganda's most reliable auto parts retailer by providing genuine, competitively-priced car parts with exceptional customer service — empowering every Ugandan to keep their vehicle running at its best.</p>
                        <ul class="text-muted">
                            <li>Stock only quality, genuine products</li>
                            <li>Offer fair and transparent pricing</li>
                            <li>Provide expert technical guidance</li>
                            <li>Ensure fast and reliable delivery</li>
                        </ul>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card border-0 shadow-sm h-100 rounded-4 overflow-hidden">
                    <div class="bg-warning p-4">
                        <i class="bi bi-eye fs-1 mb-2 d-block"></i>
                        <h3 class="fw-bold mb-0">Our Vision</h3>
                    </div>
                    <div class="card-body p-4">
                        <p class="text-muted">To become the leading auto parts and accessories e-commerce platform in East Africa — connecting drivers with quality parts instantly, affordably, and conveniently from anywhere in the region.</p>
                        <ul class="text-muted">
                            <li>Expand to all Ugandan major towns</li>
                            <li>Launch full e-commerce platform</li>
                            <li>Partner with major auto brands</li>
                            <li>Build East Africa's largest auto parts network</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>

<!-- TEAM SECTION -->
<section class="py-5 bg-white">
    <div class="container">
        <div class="section-header">
            <span class="section-label">Our People</span>
            <h2 class="section-title">Meet the <span>Team</span></h2>
            <div class="section-divider"></div>
        </div>
        <div class="row g-4 justify-content-center">
            <?php
            // Fetch active team members from database
            $team = $pdo->query("SELECT * FROM team_members WHERE status='active' ORDER BY display_order ASC, created_at DESC")->fetchAll();

            if (empty($team)) {
                // Fallback to hardcoded team if no database entries
                $team = [
                    ['name' => 'Robert Ssekibuule', 'role' => 'Founder & CEO', 'icon' => 'person-workspace', 'desc' => '8 years experience in auto parts trading. Former automotive technician.'],
                    ['name' => 'Sarah Nakato', 'role' => 'Sales Manager', 'icon' => 'person-check', 'desc' => 'Expert in customer relations and B2B sales to garages and fleet companies.'],
                    ['name' => 'David Tumwine', 'role' => 'Technical Expert', 'icon' => 'tools', 'desc' => 'Certified mechanic with deep knowledge of Japanese and European vehicle systems.'],
                    ['name' => 'Grace Auma', 'role' => 'Procurement Officer', 'icon' => 'box-seam', 'desc' => 'Manages supplier relationships and ensures quality control of all incoming stock.'],
                ];
                $useIcons = true;
            } else {
                $useIcons = false;
            }

            foreach ($team as $member):
                if ($useIcons) {
                    // Legacy hardcoded team with icons
                    $imageSrc = null;
                    $files = glob(UPLOADS_DIR . 'team/' . $member['name'] . '.*');
                    if ($files) {
                        $imageSrc = UPLOADS_URL . 'team/' . basename($files[0]);
                    }
                } else {
                    // Database team with images
                    $imageSrc = $member['image'] ? UPLOADS_URL . $member['image'] : null;
                }
            ?>
            <div class="col-6 col-md-4 col-lg-3">
                <div class="team-card">
                    <div class="team-avatar<?php echo $imageSrc ? ' team-avatar-image' : ''; ?>">
                        <?php if ($imageSrc): ?>
                            <img src="<?php echo e($imageSrc); ?>" alt="<?php echo e($member['name']); ?>">
                        <?php else: ?>
                            <i class="bi bi-<?php echo $member['icon'] ?? 'person'; ?>"></i>
                        <?php endif; ?>
                    </div>
                    <h5 class="fw-bold mb-1"><?php echo e($member['name']); ?></h5>
                    <div class="text-primary small fw-semibold mb-2"><?php echo e($member['role']); ?></div>
                    <p class="text-muted small mb-0"><?php echo e($member['description'] ?? $member['desc'] ?? ''); ?></p>
                </div>
            </div>
            <?php endforeach; ?>
        </div>
    </div>
</section>

<!-- VALUES -->
<section class="py-5" style="background:#1a56db;">
    <div class="container">
        <div class="section-header">
            <span class="section-label">What We Stand For</span>
            <h2 class="section-title text-white">Our Core <span style="color:#ffc107">Values</span></h2>
        </div>
        <div class="row g-4 text-center text-white">
            <?php
            $values = [
                ['icon' => 'shield-check', 'title' => 'Integrity', 'desc' => 'We are honest about what we stock, its quality, and its price.'],
                ['icon' => 'star', 'title' => 'Quality', 'desc' => 'No compromise on product quality. Every part we sell is tested or verified.'],
                ['icon' => 'heart', 'title' => 'Customer First', 'desc' => 'Our customers\' success drives every decision we make.'],
                ['icon' => 'lightning-charge', 'title' => 'Speed', 'desc' => 'Fast responses, quick sourcing, and timely delivery every time.'],
            ];
            foreach ($values as $v):
            ?>
            <div class="col-6 col-md-3">
                <div class="p-3">
                    <i class="bi bi-<?php echo $v['icon']; ?> text-warning" style="font-size:2.5rem"></i>
                    <h5 class="fw-bold mt-3 mb-2"><?php echo $v['title']; ?></h5>
                    <p class="opacity-75 small mb-0"><?php echo $v['desc']; ?></p>
                </div>
            </div>
            <?php endforeach; ?>
        </div>
    </div>
</section>

<?php include 'includes/footer.php'; ?>
