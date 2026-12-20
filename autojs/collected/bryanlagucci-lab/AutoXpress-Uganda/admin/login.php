<?php
// ============================================================
// admin/login.php - Admin Login Page
// ============================================================
session_start();
require_once __DIR__ . '/../includes/functions.php';
require_once __DIR__ . '/../includes/auth.php';

// Redirect if already logged in
if (isLoggedIn()) {
    header('Location: index.php');
    exit;
}

$error = '';

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $username = sanitize($_POST['username'] ?? '');
    $password = $_POST['password'] ?? '';

    if (empty($username) || empty($password)) {
        $error = 'Please enter both username and password.';
    } elseif (loginUser($username, $password)) {
        header('Location: index.php');
        exit;
    } else {
        $error = 'Invalid username or password. Please try again.';
    }
}
?>
<!DOCTYPE html>
<html lang="en" data-bs-theme="light">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Login - AutoXpress Uganda</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Rajdhani:wght@700&family=Inter:wght@400;500;600&display=swap" rel="stylesheet">
    <style>
        body { background: linear-gradient(135deg, #0f1729, #1a3a7c); min-height: 100vh; font-family: 'Inter', sans-serif; }
        .login-card { background: white; border-radius: 20px; box-shadow: 0 25px 60px rgba(0,0,0,0.3); max-width: 420px; }
        .brand-name { font-family: 'Rajdhani', sans-serif; font-size: 1.8rem; font-weight: 700; color: #1a56db; }
        .brand-sub { font-size: 0.65rem; letter-spacing: 3px; text-transform: uppercase; color: #ff6b00; }
        .form-control:focus { border-color: #1a56db; box-shadow: 0 0 0 3px rgba(26,86,219,0.12); }
        .btn-login { background: linear-gradient(135deg, #1a56db, #1341b0); border: none; padding: 12px; font-weight: 600; letter-spacing: 0.5px; }
        .btn-login:hover { background: linear-gradient(135deg, #1341b0, #0e2d85); }
        .demo-badge { background: #f8f9fa; border: 1px solid #e9ecef; border-radius: 10px; font-size: 0.8rem; }
    </style>
</head>
<body class="d-flex align-items-center justify-content-center p-4">
    <div class="login-card p-4 p-md-5 w-100 mx-auto">
        <!-- Logo -->
        <div class="text-center mb-4">
            <div class="d-inline-flex align-items-center gap-2 mb-3">
                <i class="bi bi-gear-fill text-warning" style="font-size:2rem"></i>
                <div>
                    <div class="brand-name">AutoXpress</div>
                    <div class="brand-sub">Uganda</div>
                </div>
            </div>
            <h4 class="fw-bold mb-1">Admin Panel</h4>
            <p class="text-muted small mb-0">Sign in to manage your store</p>
        </div>

        <!-- Error Alert -->
        <?php if ($error): ?>
        <div class="alert alert-danger alert-sm rounded-3 d-flex align-items-center gap-2">
            <i class="bi bi-exclamation-triangle-fill"></i>
            <span><?php echo e($error); ?></span>
        </div>
        <?php endif; ?>

        <!-- Login Form -->
        <form method="POST" novalidate>
            <div class="mb-3">
                <label class="form-label fw-semibold">Username</label>
                <div class="input-group">
                    <span class="input-group-text bg-light"><i class="bi bi-person text-muted"></i></span>
                    <input type="text" name="username" class="form-control form-control-lg border-start-0 ps-0"
                           placeholder="Enter username"
                           value="<?php echo e($_POST['username'] ?? ''); ?>"
                           autocomplete="username" autofocus required>
                </div>
            </div>
            <div class="mb-4">
                <label class="form-label fw-semibold">Password</label>
                <div class="input-group">
                    <span class="input-group-text bg-light"><i class="bi bi-lock text-muted"></i></span>
                    <input type="password" name="password" id="passwordInput" 
                           class="form-control form-control-lg border-start-0 border-end-0 ps-0"
                           placeholder="Enter password"
                           autocomplete="current-password" required>
                    <button class="btn btn-light border" type="button" onclick="togglePwd()">
                        <i class="bi bi-eye" id="pwdIcon"></i>
                    </button>
                </div>
            </div>
            <button type="submit" class="btn btn-login btn-primary w-100 btn-lg rounded-3">
                <i class="bi bi-box-arrow-in-right me-2"></i>Sign In
            </button>
        </form>

        <!-- Demo Credentials -->
        <div class="demo-badge p-3 mt-4">
            <div class="fw-semibold text-muted mb-2 small">
                <i class="bi bi-info-circle me-1"></i>Demo Credentials
            </div>
            <div class="d-flex justify-content-between">
                <div class="text-center">
                    <div class="small text-muted mb-1">Admin</div>
                    <code class="small">admin / admin123</code>
                </div>
                <div class="border-start"></div>
                <div class="text-center">
                    <div class="small text-muted mb-1">Editor</div>
                    <code class="small">editor / editor123</code>
                </div>
            </div>
        </div>

        <div class="text-center mt-3">
            <a href="../index.php" class="text-muted small text-decoration-none">
                <i class="bi bi-arrow-left me-1"></i>Back to Website
            </a>
        </div>
    </div>

    <script>
    function togglePwd() {
        const input = document.getElementById('passwordInput');
        const icon = document.getElementById('pwdIcon');
        if (input.type === 'password') {
            input.type = 'text';
            icon.classList.replace('bi-eye', 'bi-eye-slash');
        } else {
            input.type = 'password';
            icon.classList.replace('bi-eye-slash', 'bi-eye');
        }
    }
    </script>
</body>
</html>
