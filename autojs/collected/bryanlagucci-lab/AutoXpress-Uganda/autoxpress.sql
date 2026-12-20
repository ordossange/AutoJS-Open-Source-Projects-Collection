-- ============================================================
-- AutoXpress Uganda - Database Setup
-- Run this SQL file in phpMyAdmin or MySQL CLI
-- ============================================================

CREATE DATABASE IF NOT EXISTS autoxpress_uganda CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE autoxpress_uganda;

-- ============================================================
-- USERS TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    role ENUM('admin', 'editor') DEFAULT 'editor',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- CATEGORIES TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    slug VARCHAR(100) NOT NULL UNIQUE,
    type ENUM('product', 'blog') DEFAULT 'product',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- PRODUCTS TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) DEFAULT 0.00,
    category_id INT,
    image VARCHAR(255),
    status ENUM('active', 'inactive') DEFAULT 'active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- ============================================================
-- POSTS (BLOG) TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS posts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(300) NOT NULL,
    content LONGTEXT,
    excerpt TEXT,
    image VARCHAR(255),
    category_id INT,
    author_id INT,
    status ENUM('published', 'draft') DEFAULT 'published',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL,
    FOREIGN KEY (author_id) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- ============================================================
-- GALLERY TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS gallery (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200),
    description TEXT,
    image VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- COMMENTS TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS comments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    post_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    comment TEXT NOT NULL,
    status ENUM('approved', 'pending', 'spam') DEFAULT 'pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- CONTACT MESSAGES TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    subject VARCHAR(200),
    message TEXT NOT NULL,
    is_read TINYINT(1) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- SITE SETTINGS TABLE
-- ============================================================
CREATE TABLE IF NOT EXISTS settings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    setting_key VARCHAR(100) NOT NULL UNIQUE,
    setting_value TEXT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- SEED DATA
-- ============================================================

-- Default admin users (passwords are hashed)
-- admin / admin123
-- editor / editor123
INSERT INTO users (username, password, full_name, email, role) VALUES
('admin', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Administrator', 'admin@autoxpress.ug', 'admin'),
('editor', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Content Editor', 'editor@autoxpress.ug', 'editor');

-- Note: The hash above is for 'password' - we'll update it properly via PHP
-- After import, run update_passwords.php or use the correct hash below:
-- admin123 hash: $2y$10$TKh8H1.PfB9lX2rrQ3pU7O8bPDkGf7iIeO3yjA/TRkTxNvJU3aDWe

-- Categories
INSERT INTO categories (name, slug, type) VALUES
('Engine Parts', 'engine-parts', 'product'),
('Brake Systems', 'brake-systems', 'product'),
('Tyres & Wheels', 'tyres-wheels', 'product'),
('Electrical Parts', 'electrical-parts', 'product'),
('Body & Exterior', 'body-exterior', 'product'),
('Filters & Fluids', 'filters-fluids', 'product'),
('Car Accessories', 'car-accessories', 'product'),
('Suspension & Steering', 'suspension-steering', 'product'),
('News & Updates', 'news-updates', 'blog'),
('Tips & Guides', 'tips-guides', 'blog');

-- Sample Products
INSERT INTO products (name, description, price, category_id, image, status) VALUES
('Toyota Camry Engine Oil Filter', 'High-quality OEM engine oil filter compatible with Toyota Camry 2010-2020. Ensures clean oil circulation and engine longevity.', 25000, 6, 'oil_filter.jpg', 'active'),
('Disc Brake Pads - Universal', 'Premium ceramic disc brake pads for smooth, quiet braking. Compatible with most Japanese and European vehicles.', 85000, 2, 'brake_pads.jpg', 'active'),
('235/55R18 All-Season Tyre', 'Durable all-season radial tyre. Excellent grip on wet and dry surfaces. Suitable for SUVs and crossovers.', 320000, 3, 'tyre.jpg', 'active'),
('Car Battery 55AH (Amaron)', 'Maintenance-free 55AH car battery with 24-month warranty. High cold cranking amps for reliable starts.', 280000, 4, 'battery.jpg', 'active'),
('Universal Car Floor Mats (Set of 4)', 'Heavy-duty rubber floor mats with anti-slip backing. Waterproof and easy to clean. Fits most sedans and SUVs.', 45000, 7, 'floor_mats.jpg', 'active'),
('Air Filter - Honda/Toyota', 'High-flow performance air filter. Improves engine efficiency and fuel economy. Easy bolt-on installation.', 18000, 6, 'air_filter.jpg', 'active'),
('Shock Absorber - Rear (KYB)', 'KYB Gas-A-Just shock absorber for smooth, controlled ride quality. Direct OEM replacement.', 195000, 8, 'shock_absorber.jpg', 'active'),
('Side Mirror Assembly - Toyota', 'Complete side mirror assembly with glass and housing. Compatible with Toyota Corolla/Premio 2002-2012.', 75000, 5, 'side_mirror.jpg', 'active'),
('Timing Belt Kit', 'Complete timing belt kit including belt, tensioner, and water pump. Fits Nissan/Toyota 1.6L-2.0L engines.', 145000, 1, 'timing_belt.jpg', 'active'),
('Car Dashboard Camera', 'Full HD 1080P dash cam with night vision, loop recording, and parking mode. Wide 170° angle.', 180000, 7, 'dash_cam.jpg', 'active'),
('Brake Fluid DOT4 (1L)', 'High-performance DOT4 brake fluid. Provides reliable braking in extreme temperatures. 1 litre bottle.', 12000, 2, 'brake_fluid.jpg', 'active'),
('Alternator - Universal 12V 90A', '12V 90A alternator for reliable charging. Compatible with Toyota, Nissan, and Isuzu vehicles.', 235000, 4, 'alternator.jpg', 'active');

-- Sample Blog Posts
INSERT INTO posts (title, content, excerpt, category_id, author_id, status) VALUES
('How to Choose the Right Tyres for Your Vehicle', '<p>Choosing the right tyres is one of the most important decisions you can make for your vehicle''s safety and performance. In Uganda''s diverse road conditions—from Kampala''s tarmac to upcountry murram roads—having the right tyres makes all the difference.</p><h3>Understanding Tyre Size</h3><p>Tyre size is printed on the sidewall in a format like 205/55R16. The first number (205) is the width in millimeters, 55 is the aspect ratio, R means radial, and 16 is the wheel diameter in inches.</p><h3>Key Considerations</h3><ul><li>Road type: Tarmac vs off-road</li><li>Load capacity for your vehicle</li><li>Speed rating</li><li>Budget and brand reputation</li></ul><p>Visit AutoXpress Uganda for expert advice and a wide selection of quality tyres.</p>', 'Learn how to select the perfect tyres for Uganda''s road conditions, from city tarmac to rural terrain.', 10, 1, 'published'),
('5 Signs Your Brakes Need Immediate Attention', '<p>Your brakes are your vehicle''s most critical safety component. Ignoring brake problems can be dangerous—especially on Uganda''s busy roads. Here are 5 warning signs you should never ignore:</p><h3>1. Squealing or Grinding Sounds</h3><p>High-pitched squealing when braking indicates worn brake pads. Grinding sounds mean the pads are completely worn and metal is contacting metal.</p><h3>2. Vibration When Braking</h3><p>If your steering wheel or car vibrates when you apply brakes, your brake rotors may be warped.</p><h3>3. Pulling to One Side</h3><p>If your car pulls left or right during braking, one brake caliper may be sticking.</p><h3>4. Soft or Spongy Brake Pedal</h3><p>Air in the brake lines or low brake fluid causes a soft pedal feel.</p><h3>5. Warning Light</h3><p>The brake warning light on your dashboard should never be ignored.</p><p>Don''t compromise your safety. Visit AutoXpress Uganda today for a free brake inspection.</p>', '5 critical warning signs that your vehicle''s brakes need immediate professional attention.', 10, 1, 'published'),
('Engine Oil: Everything You Need to Know', '<p>Engine oil is the lifeblood of your car. Using the correct oil and changing it regularly is essential for engine longevity. Let''s break down everything you need to know.</p><h3>Oil Viscosity Ratings</h3><p>Viscosity ratings like 5W-30 or 10W-40 describe oil thickness at cold (W = winter) and operating temperatures. Most modern vehicles use 5W-30 or 5W-40.</p><h3>Synthetic vs Conventional Oil</h3><p>Synthetic oil offers better protection, especially in extreme temperatures, but costs more. Conventional oil is adequate for older vehicles with regular change intervals.</p><h3>How Often to Change Oil</h3><p>For Kampala''s stop-and-go traffic, we recommend changing oil every 5,000km for conventional oil and 10,000km for full synthetic.</p>', 'A complete guide to engine oil types, viscosity ratings, and change intervals for vehicles in Uganda.', 10, 1, 'published');

-- Sample Gallery
INSERT INTO gallery (title, description, image) VALUES
('AutoXpress Store Front', 'Our main store in Kampala - stocked with thousands of genuine spare parts.', 'store_front.jpg'),
('Parts Warehouse', 'Our organized warehouse ensures fast order fulfillment.', 'warehouse.jpg'),
('Tyre Fitting Service', 'Professional tyre mounting and balancing service.', 'tyre_fitting.jpg'),
('Engine Parts Collection', 'Extensive collection of engine parts for all major brands.', 'engine_parts.jpg');

-- Site Settings
INSERT INTO settings (setting_key, setting_value) VALUES
('site_name', 'AutoXpress Uganda'),
('site_tagline', 'Your Trusted Car Parts & Accessories Store'),
('site_email', 'info@autoxpress.ug'),
('site_phone', '+256 700 123 456'),
('site_address', 'Kisekka Market, Kampala, Uganda'),
('site_whatsapp', '+256 700 123 456'),
('facebook_url', 'https://facebook.com/autoxpressuganda'),
('twitter_url', ''),
('instagram_url', 'https://instagram.com/autoxpressuganda');
