# AutoXpress Uganda — Complete Project Overview

## Project Description
AutoXpress Uganda is a comprehensive PHP and MySQL-based Content Management System (CMS) designed for a car spare parts and accessories store. It includes a fully functional e-commerce frontend with shopping cart, booking system, and an admin panel for content management, order processing, and user administration.

## Project Structure

### Root Directory (`autoxpress/`)
- `README.md` — This documentation file
- `autoxpress.sql` — Database schema and seed data
- `setup_passwords.php` — One-time script to hash default passwords (delete after use)

### Configuration (`config/`)
- `database.php` — Database connection settings, site constants, and PDO setup

### Core Includes (`includes/`)
- `functions.php` — Global helper functions (sanitization, uploads, pagination, stats)
- `auth.php` — Authentication functions (login, logout, role checks)
- `header.php` — Frontend navigation header with Bootstrap and fonts
- `footer.php` — Frontend footer with contact info and scripts

### Admin Panel (`admin/`)
- `index.php` — Dashboard with statistics and recent activity
- `login.php` — Admin login page
- `logout.php` — Session destruction
- `products.php` — Product CRUD (Create, Read, Update, Delete) with stock management
- `orders.php` — Customer order management with status updates
- `posts.php` — Blog post management with WYSIWYG editor
- `categories.php` — Category management for products and blog
- `gallery.php` — Image gallery management
- `comments.php` — Comment moderation
- `messages.php` — Contact message management
- `users.php` — User account management (admin only)
- `settings.php` — Site configuration (admin only)
- `includes/admin_header.php` — Admin sidebar and topbar layout
- `includes/admin_footer.php` — Admin scripts and dark mode toggle

### Assets (`assets/`)
- `css/style.css` — Frontend styles (Bootstrap + custom)
- `js/main.js` — Frontend JavaScript for interactions

### Uploads (`uploads/`)
- `products/` — Product images
- `blog/` — Blog post images
- `gallery/` — Gallery images
- `team/` — Team member photos
- `hero/` — Hero slider images

## Frontend Pages

### Public Pages
1. **`index.php`** — Homepage featuring hero slider, product grid, blog preview, statistics counter, and call-to-action sections
2. **`about.php`** — About page with company story, mission/vision, team members, and core values
3. **`products.php`** — Product catalog with search, category filtering, and pagination
4. **`product.php`** — Individual product detail page with image gallery, specifications, stock status, and add-to-cart functionality
5. **`cart.php`** — Shopping cart with quantity controls, booking form (branch, date, time), customer details, payment options, and checkout
6. **`blog.php`** — Blog listing and single post view with comments section
7. **`contact.php`** — Contact form with validation, company information, and embedded map

### AJAX Endpoints
- **`cart_action.php`** — Handles cart operations (add, remove, update quantities) via AJAX
- **`save_order.php`** — Processes order submission and saves to database

## Admin Panel Pages

### Dashboard & Authentication
- **`admin/index.php`** — Main dashboard showing key statistics, recent messages, products, and posts
- **`admin/login.php`** — Secure login form for admin/editor access
- **`admin/logout.php`** — Logs out user and destroys session

### Content Management
- **`admin/products.php`** — Manage products: add/edit/delete, image uploads, stock status, search/filter
- **`admin/posts.php`** — Manage blog posts: WYSIWYG editor, categories, draft/publish status
- **`admin/categories.php`** — Manage categories for products and blog posts
- **`admin/gallery.php`** — Upload and manage gallery images with titles/descriptions
- **`admin/team.php`** — Manage team member profiles with photos and roles

### User Interaction Management
- **`admin/orders.php`** — View and manage customer orders: status updates, order details, customer contact
- **`admin/comments.php`** — Moderate blog comments: approve, mark as spam, delete
- **`admin/messages.php`** — View contact form submissions: mark as read, reply via email/WhatsApp

### Administration (Admin Role Only)
- **`admin/users.php`** — Manage admin/editor accounts: add/edit/delete, role assignment
- **`admin/settings.php`** — Configure site settings: name, contact info, social links

## Database Tables
- `users` — Admin and editor accounts
- `categories` — Product and blog categories
- `products` — Product catalog with pricing and stock
- `posts` — Blog articles
- `gallery` — Image gallery
- `comments` — Blog post comments
- `messages` — Contact form submissions
- `orders` — Customer orders
- `order_items` — Individual order line items
- `team_members` — About page team profiles
- `settings` — Site configuration values

## Key Features
- **E-commerce**: Session-based cart, booking system, multiple payment methods
- **Content Management**: WYSIWYG blog editor, image uploads, category organization
- **User Management**: Role-based access (Admin/Editor), secure authentication
- **Responsive Design**: Bootstrap 5 with custom styling and dark mode in admin
- **Security**: PDO prepared statements, input sanitization, file upload validation
- **AJAX Interactions**: Seamless cart updates without page reloads

## Installation Requirements
- PHP 7.4+ with PDO extension
- MySQL 5.7+ or MariaDB 10.3+
- Apache/Nginx with mod_rewrite
- Composer (optional, for dependencies)

For detailed installation steps, refer to the original README.md file.