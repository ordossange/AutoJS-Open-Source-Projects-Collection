<?php
// ============================================================
// config/database.php
// Database Connection Configuration
// ============================================================

define('DB_HOST', 'localhost');
define('DB_USER', 'root');        // Change to your MySQL username
define('DB_PASS', '');            // Change to your MySQL password
define('DB_NAME', 'autoxpress_uganda');

// Site Configuration
define('SITE_URL', 'http://localhost/autoxpress');  // Change to your domain
define('SITE_NAME', 'AutoXpress Uganda');
define('ADMIN_URL', SITE_URL . '/admin');
define('UPLOADS_DIR', __DIR__ . '/../uploads/');
define('UPLOADS_URL', SITE_URL . '/uploads/');

// Create PDO connection
function getDB() {
    static $pdo = null;
    if ($pdo === null) {
        try {
            $dsn = "mysql:host=" . DB_HOST . ";dbname=" . DB_NAME . ";charset=utf8mb4";
            $options = [
                PDO::ATTR_ERRMODE            => PDO::ERRMODE_EXCEPTION,
                PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC,
                PDO::ATTR_EMULATE_PREPARES   => false,
            ];
            $pdo = new PDO($dsn, DB_USER, DB_PASS, $options);
        } catch (PDOException $e) {
            die('<div style="font-family:sans-serif;padding:20px;background:#fee;border:1px solid red;margin:20px;">
                <h3>Database Connection Error</h3>
                <p>' . htmlspecialchars($e->getMessage()) . '</p>
                <p>Please check your database configuration in <code>config/database.php</code></p>
            </div>');
        }
    }
    return $pdo;
}
?>
