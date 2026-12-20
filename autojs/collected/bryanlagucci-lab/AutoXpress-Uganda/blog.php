<?php
// ============================================================
// blog.php - Blog & Gallery Page
// ============================================================
session_start();
require_once __DIR__ . '/includes/functions.php';

$pdo = getDB();

// Check if viewing single post
$postId = (int)($_GET['id'] ?? 0);

if ($postId) {
    // Single Post View
    $stmt = $pdo->prepare("
        SELECT p.*, c.name AS category_name,
        COALESCE(u.full_name, 'Admin') AS author_name 
        FROM posts p 
        LEFT JOIN categories c ON p.category_id = c.id 
        LEFT JOIN users u ON p.author_id = u.id
        WHERE p.id = ? AND p.status = 'published'
    ");
    $stmt->execute([$postId]);
    $post = $stmt->fetch();

    if (!$post) {
        header("Location: blog.php");
        exit;
    }

    // Comments for this post
    $comments = $pdo->prepare("SELECT * FROM comments WHERE post_id = ? AND status = 'approved' ORDER BY created_at ASC");
    $comments->execute([$postId]);
    $comments = $comments->fetchAll();

    // Handle comment submission
    $commentSuccess = false;
    $commentError = '';
    if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['comment_submit'])) {
        $cName    = sanitize($_POST['name'] ?? '');
        $cEmail   = filter_var($_POST['email'] ?? '', FILTER_SANITIZE_EMAIL);
        $cComment = sanitize($_POST['comment'] ?? '');
        
        if (empty($cName) || empty($cComment)) {
            $commentError = 'Name and comment are required.';
        } elseif (!filter_var($cEmail, FILTER_VALIDATE_EMAIL) && !empty($cEmail)) {
            $commentError = 'Please enter a valid email.';
        } else {
            $stmt = $pdo->prepare("INSERT INTO comments (post_id, name, email, comment, status) VALUES (?, ?, ?, ?, 'pending')");
            $stmt->execute([$postId, $cName, $cEmail, $cComment]);
            $commentSuccess = true;
        }
    }

    $pageTitle = e($post['title']);

    include 'includes/header.php';
?>
<!-- PAGE HERO -->
<div class="page-hero">
    <div class="container position-relative">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="index.php">Home</a></li>
                <li class="breadcrumb-item"><a href="blog.php">Blog</a></li>
                <li class="breadcrumb-item active text-truncate" style="max-width:200px"><?php echo e($post['title']); ?></li>
            </ol>
        </nav>
        <h1 class="h2 fw-bold mb-0"><?php echo e($post['title']); ?></h1>
    </div>
</div>

<div class="py-5">
    <div class="container">
        <div class="row g-5">
            <div class="col-lg-8">
                <?php if ($post['image'] && file_exists(__DIR__ . '/uploads/' . $post['image'])): ?>
                <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($post['image']); ?>" class="img-fluid rounded-3 mb-4 w-100" style="max-height:400px;object-fit:cover;" alt="<?php echo e($post['title']); ?>">
                <?php endif; ?>

                <div class="d-flex gap-3 flex-wrap text-muted small mb-4">
                    <?php if ($post['category_name']): ?>
                    <span><i class="bi bi-tag me-1"></i><?php echo e($post['category_name']); ?></span>
                    <?php endif; ?>
                    <span><i class="bi bi-calendar me-1"></i><?php echo date('M d, Y', strtotime($post['created_at'])); ?></span>
                    <?php if ($post['author_name']): ?>
                    <span><i class="bi bi-person me-1"></i><?php echo e($post['author_name']); ?></span>
                    <?php endif; ?>
                </div>

                <div class="post-content" style="line-height:1.8;">
                    <?php echo $post['content']; // Already sanitized by TinyMCE/admin ?>
                </div>

                <!-- Comments -->
                <hr class="my-5">
                <h4 class="fw-bold mb-4">
                    Comments (<?php echo count($comments); ?>)
                </h4>

                <?php if ($commentSuccess): ?>
                <div class="alert alert-success">
                    <i class="bi bi-check-circle me-2"></i>Your comment has been submitted and is pending approval. Thank you!
                </div>
                <?php endif; ?>
                <?php if ($commentError): ?>
                <div class="alert alert-danger"><?php echo e($commentError); ?></div>
                <?php endif; ?>

                <?php foreach ($comments as $comment): ?>
                <div class="d-flex gap-3 mb-4">
                    <div class="team-avatar flex-shrink-0" style="width:45px;height:45px;font-size:1.2rem;">
                        <?php echo strtoupper(substr($comment['name'], 0, 1)); ?>
                    </div>
                    <div class="flex-grow-1">
                        <div class="d-flex justify-content-between">
                            <h6 class="fw-bold mb-1"><?php echo e($comment['name']); ?></h6>
                            <small class="text-muted"><?php echo timeAgo($comment['created_at']); ?></small>
                        </div>
                        <p class="text-muted mb-0"><?php echo e($comment['comment']); ?></p>
                    </div>
                </div>
                <?php endforeach; ?>

                <!-- Comment Form -->
                <div class="card border-0 bg-light rounded-4 p-4 mt-4">
                    <h5 class="fw-bold mb-3">Leave a Comment</h5>
                    <form method="POST">
                        <div class="row g-3">
                            <div class="col-md-6">
                                <input type="text" name="name" class="form-control" placeholder="Your Name *" required>
                            </div>
                            <div class="col-md-6">
                                <input type="email" name="email" class="form-control" placeholder="Your Email (optional)">
                            </div>
                            <div class="col-12">
                                <textarea name="comment" class="form-control" rows="4" placeholder="Write your comment..." required></textarea>
                            </div>
                            <div class="col-12">
                                <button type="submit" name="comment_submit" class="btn btn-primary px-4">
                                    <i class="bi bi-send me-2"></i>Submit Comment
                                </button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>

            <!-- SIDEBAR -->
            <div class="col-lg-4">
                <div class="card border-0 shadow-sm rounded-4 p-3 mb-4">
                    <h6 class="fw-bold text-uppercase text-muted small mb-3">Recent Posts</h6>
                    <?php
                    $recent = $pdo->query("SELECT id, title, created_at FROM posts WHERE status='published' ORDER BY created_at DESC LIMIT 5")->fetchAll();
                    foreach ($recent as $r):
                    ?>
                    <a href="blog.php?id=<?php echo $r['id']; ?>" class="d-flex gap-2 mb-3 text-decoration-none">
                        <i class="bi bi-file-text text-primary mt-1 flex-shrink-0"></i>
                        <div>
                            <div class="text-dark small fw-semibold"><?php echo e(truncate($r['title'], 60)); ?></div>
                            <div class="text-muted" style="font-size:0.75rem"><?php echo timeAgo($r['created_at']); ?></div>
                        </div>
                    </a>
                    <?php endforeach; ?>
                </div>

                <div class="card border-0 bg-primary text-white rounded-4 p-4">
                    <h5 class="fw-bold mb-2">Need a Part?</h5>
                    <p class="small opacity-80 mb-3">Contact us on WhatsApp for quick sourcing of any car part.</p>
                    <a href="https://wa.me/<?php echo preg_replace('/[^0-9]/', '', getSetting('site_whatsapp')); ?>" 
                       class="btn btn-warning btn-sm" target="_blank">
                        <i class="bi bi-whatsapp me-1"></i> Chat with Us
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<?php
} else {
    // Blog List View
    $page    = max(1, (int)($_GET['page'] ?? 1));
    $perPage = 9;
    $offset  = ($page - 1) * $perPage;

    $total = $pdo->query("SELECT COUNT(*) FROM posts WHERE status='published'")->fetchColumn();
    $posts = $pdo->query("
        SELECT p.*, c.name AS category_name 
        FROM posts p 
        LEFT JOIN categories c ON p.category_id = c.id 
        WHERE p.status = 'published' 
        ORDER BY p.created_at DESC 
        LIMIT $perPage OFFSET $offset
    ")->fetchAll();

    // Gallery images
    $gallery = $pdo->query("SELECT * FROM gallery ORDER BY created_at DESC LIMIT 12")->fetchAll();

    $pageTitle = 'Blog & Gallery';
    include 'includes/header.php';
?>
<!-- PAGE HERO -->
<div class="page-hero">
    <div class="container position-relative">
        <nav aria-label="breadcrumb">
            <ol class="breadcrumb">
                <li class="breadcrumb-item"><a href="index.php">Home</a></li>
                <li class="breadcrumb-item active">Blog & Gallery</li>
            </ol>
        </nav>
        <h1 class="h2 fw-bold mb-0">Blog & Gallery</h1>
        <p class="opacity-75 mt-1 mb-0">Auto tips, news, and a look inside AutoXpress Uganda</p>
    </div>
</div>

<div class="py-5">
    <div class="container">

        <!-- BLOG POSTS -->
        <div class="section-header text-start mb-4">
            <span class="section-label">Auto Tips & News</span>
            <h2 class="section-title">Latest <span>Blog Posts</span></h2>
            <div class="section-divider" style="margin:0.75rem 0"></div>
        </div>

        <?php if (!empty($posts)): ?>
        <div class="row g-4 mb-5">
            <?php foreach ($posts as $post): ?>
            <div class="col-md-6 col-lg-4">
                <div class="blog-card card">
                    <div class="blog-img">
                        <?php if ($post['image'] && file_exists(__DIR__ . '/uploads/' . $post['image'])): ?>
                            <img src="<?php echo SITE_URL; ?>/uploads/<?php echo e($post['image']); ?>" alt="<?php echo e($post['title']); ?>" loading="lazy">
                        <?php else: ?>
                            <div class="d-flex align-items-center justify-content-center h-100 bg-light">
                                <i class="bi bi-newspaper text-muted" style="font-size:3rem"></i>
                            </div>
                        <?php endif; ?>
                    </div>
                    <div class="card-body p-4">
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
        <?php echo paginate($total, $perPage, $page, 'blog.php'); ?>
        <?php else: ?>
        <div class="text-center py-4 text-muted mb-5">
            <i class="bi bi-newspaper fs-1 d-block mb-3"></i>
            <p>No blog posts yet. Check back soon!</p>
        </div>
        <?php endif; ?>

        <!-- GALLERY -->
        <?php if (!empty($gallery)): ?>
        <hr class="my-5">
        <div class="section-header text-start mb-4">
            <span class="section-label">Photo Gallery</span>
            <h2 class="section-title">Our <span>Store Gallery</span></h2>
            <div class="section-divider" style="margin:0.75rem 0"></div>
        </div>
        <div class="row g-3">
            <?php foreach ($gallery as $img): ?>
            <div class="col-6 col-md-4 col-lg-3">
                <div class="gallery-item">
                    <?php if ($img['image'] && file_exists(__DIR__ . '/uploads/gallery/' . $img['image'])): ?>
                        <img src="<?php echo SITE_URL; ?>/uploads/gallery/<?php echo e($img['image']); ?>" alt="<?php echo e($img['title']); ?>" loading="lazy">
                    <?php else: ?>
                        <div class="bg-light d-flex align-items-center justify-content-center" style="height:220px;">
                            <i class="bi bi-image text-muted fs-1"></i>
                        </div>
                    <?php endif; ?>
                    <div class="gallery-overlay">
                        <div>
                            <div class="fw-bold"><?php echo e($img['title']); ?></div>
                            <?php if ($img['description']): ?>
                            <div class="small mt-1 opacity-80"><?php echo e(truncate($img['description'], 60)); ?></div>
                            <?php endif; ?>
                        </div>
                    </div>
                </div>
            </div>
            <?php endforeach; ?>
        </div>
        <?php endif; ?>

    </div>
</div>

<?php
}
include 'includes/footer.php';
?>
