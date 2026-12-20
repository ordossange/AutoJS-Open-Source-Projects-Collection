# AutoXpress Uganda — CMS Setup Guide

A complete PHP + MySQL CMS for a car spare parts and accessories store.

---

## 📁 Project Structure

```
autoxpress/
├── config/
│   ├── database.php         ← DB connection + site constants
│   └── .htaccess            ← Protects config from web access
├── includes/
│   ├── functions.php        ← Global helpers (sanitize, upload, paginate…)
│   ├── auth.php             ← Login / session / role functions
│   ├── header.php           ← Frontend navigation header
│   └── footer.php           ← Frontend footer
├── admin/
│   ├── includes/
│   │   ├── admin_header.php ← Sidebar + topbar layout
│   │   └── admin_footer.php ← Scripts + dark-mode JS
│   ├── login.php            ← Admin login page
│   ├── logout.php           ← Session destroy
│   ├── index.php            ← Dashboard with stats
│   ├── products.php         ← Products CRUD + stock status
│   ├── orders.php           ← Customer orders management
│   ├── posts.php            ← Blog posts CRUD + TinyMCE
│   ├── categories.php       ← Categories management
│   ├── gallery.php          ← Gallery image uploads
│   ├── comments.php         ← Moderate comments
│   ├── messages.php         ← View contact messages
│   ├── users.php            ← User management (Admin only)
│   └── settings.php         ← Site settings (Admin only)
├── assets/
│   ├── css/style.css        ← Frontend styles (Bootstrap + custom)
│   └── js/main.js           ← Frontend JavaScript
├── uploads/                 ← All uploaded images stored here
│   ├── products/
│   ├── blog/
│   └── gallery/
├── index.php                ← Home page
├── about.php                ← About page
├── products.php             ← Products listing + search
├── product.php              ← Single product detail page
├── cart.php                 ← Shopping cart + booking + checkout
├── cart_action.php          ← Cart session handler (AJAX add/remove/update)
├── save_order.php           ← Order save endpoint (AJAX → database)
├── blog.php                 ← Blog list + single post + comments
├── contact.php              ← Contact form
├── autoxpress.sql           ← Database setup + seed data
└── setup_passwords.php      ← One-time password hash setup (DELETE after use)
```

---

## ⚙️ Requirements

- **PHP** 7.4+ (8.x recommended)
- **MySQL** 5.7+ / MariaDB 10.3+
- **Apache** with mod_rewrite enabled (or NGINX equivalent)
- **XAMPP / WAMP / LAMP** for local development

---

## 🚀 Installation Steps

### Step 1 — Copy Files
Place the entire `autoxpress/` folder inside your web root:
- XAMPP: `C:\xampp\htdocs\autoxpress\`
- WAMP:  `C:\wamp64\www\autoxpress\`
- Linux: `/var/www/html/autoxpress/`

### Step 2 — Create the Database
1. Open **phpMyAdmin** → `http://localhost/phpmyadmin`
2. Click **New** (left sidebar) → Name it `autoxpress_uganda` → Create
3. Click the new database → click **Import** tab
4. Choose `autoxpress.sql` → Click **Go**

### Step 3 — Configure Database Connection
Open `config/database.php` and update:

```php
define('DB_HOST', 'localhost');
define('DB_USER', 'root');       // your MySQL username
define('DB_PASS', '');           // your MySQL password
define('DB_NAME', 'autoxpress_uganda');
define('SITE_URL', 'http://localhost/autoxpress'); // your URL
```

### Step 4 — Set Admin Passwords
Visit: `http://localhost/autoxpress/setup_passwords.php`

This sets the correct bcrypt hashes for:
- `admin` / `admin123`
- `editor` / `editor123`

> ⚠️ **Delete `setup_passwords.php` immediately after running it!**

### Step 5 — Set Folder Permissions
Make sure `uploads/` is writable:
```bash
chmod -R 755 uploads/
# On Linux if needed:
chmod -R 777 uploads/
```

### Step 6 — Access the Site
| Page | URL |
|------|-----|
| Website Home | `http://localhost/autoxpress/` |
| Admin Panel | `http://localhost/autoxpress/admin/` |
| Admin Login | `http://localhost/autoxpress/admin/login.php` |

---

## 🔑 Default Credentials

| Username | Password | Role |
|----------|----------|------|
| `admin`  | `admin123` | Admin (full access) |
| `editor` | `editor123` | Editor (content only) |

**Change these passwords after first login via Admin → Users.**

---

## ✨ Features

### Frontend (7 Pages)
| Page | Features |
|------|---------|
| **Home** | Hero slider, stats counter, product grid, blog preview, CTA, WhatsApp button |
| **About** | Story, mission/vision, team cards, core values |
| **Products** | Grid with search, category filter, pagination, "Shop Now" links to product detail |
| **Product Detail** | Large image, brand badge, stock status, star rating, quantity selector, Add/Remove from Cart (AJAX toggle), Buy Now → cart, specifications, related products |
| **Cart** | Cart items with qty controls, booking details (branch selector, calendar, time slots, customer info), order summary, coupon code, payment methods (Mobile Money / Pay on Delivery / Bank Transfer), confirmation modal |
| **Blog/Gallery** | Post list, single post view, comments, photo gallery |
| **Contact** | Form with validation → saves to DB, contact info, embedded map |

### Admin Panel
| Module | Features |
|--------|---------|
| **Dashboard** | Summary stats, recent messages table, recent products |
| **Products** | Add/Edit/Delete via modal, image upload with preview, stock status management (In Stock / Low Stock / Out of Stock), filter/search, pagination |
| **Orders** | View customer orders with status badges (New/Processing/Completed/Cancelled), order detail panel with items, customer info, booking details, payment info, status updates, WhatsApp/call quick actions |
| **Blog Posts** | Full WYSIWYG editor (TinyMCE), image upload, excerpt, draft/publish |
| **Categories** | Separate product & blog categories, shows item counts |
| **Gallery** | Grid upload, edit titles/descriptions |
| **Comments** | Approve / spam / delete, filter by status |
| **Messages** | Read/reply/delete, email + WhatsApp reply buttons |
| **Users** | Add/edit/delete users, role assignment (Admin only) |
| **Settings** | Site name, contact info, social links (Admin only) |

### Shopping Cart & Orders System
- **Session-based cart** — works via PHP `$_SESSION`, persisted until checkout
- **AJAX interactions** — Add to Cart / Remove from Cart toggle without page reload
- **Buy Now** — adds to cart and redirects to checkout in one click
- **Quantity controls** — increment/decrement on both product detail and cart pages
- **Booking details** — branch selector, interactive calendar (disables past dates & Sundays), time slot picker, customer info fields
- **Payment methods** — Mobile Money (MTN/Airtel toggle), Pay on Delivery, Bank Transfer
- **Coupon codes** — demo coupon `AUTOXPRESS10` for 10% discount
- **Order persistence** — orders saved to `orders` + `order_items` tables with full customer details
- **Admin notifications** — new orders appear in admin sidebar with badge count, detail panel shows items, customer info, booking, payment, and totals
- **Order status workflow** — New → Processing → Completed / Cancelled, updated from admin
- **Stock status** — products can be marked In Stock / Low Stock / Out of Stock from admin, badge updates dynamically on product detail page
- **Order confirmation** — modal with animated checkmark and unique order reference number

### Technical
- **Security**: PDO prepared statements, password_hash(), XSS output escaping, file type validation, upload directory PHP execution blocked
- **Authentication**: PHP sessions, role-based access (Admin vs Editor)
- **Cart**: Session-based cart with AJAX add/remove/update via `cart_action.php`
- **Dark Mode**: Cookie-persisted dark/light toggle in admin
- **WYSIWYG**: jsdelivr.com | TinyMCE 6 for blog post editing
- **Responsive**: Bootstrap 5.3 + custom CSS for mobile/tablet/desktop
- **Design**: Professional off-white background (`#f5f6fa`), smooth micro-animations, hover effects
- **Image Handling**: Upload validation (type + size), preview before upload, old image cleanup on replace

---

## 🎨 Customisation

### Change Color Scheme
Edit `assets/css/style.css`:
```css
:root {
    --primary: #1a56db;   /* Main blue */
    --secondary: #ff6b00; /* Orange accent */
    --accent: #ffc107;    /* Yellow */
}
```

### Change Fonts
Edit the Google Fonts import in `includes/header.php`:
```html
<link href="https://fonts.googleapis.com/css2?family=YourFont&display=swap" rel="stylesheet">
```

### Add New Admin Pages
1. Create `admin/yourpage.php`
2. Add `require_once auth.php` + `requireLogin()`
3. Add a `<li>` nav item in `admin/includes/admin_header.php`

---

## 🔒 Security Checklist
- [x] PDO prepared statements for all queries
- [x] `htmlspecialchars()` on all output
- [x] `password_hash()` / `password_verify()` for passwords
- [x] File upload validation (MIME type + size + extension)
- [x] `.htaccess` blocks PHP execution in `/uploads/`
- [x] `.htaccess` blocks direct access to `/config/`
- [x] Session-based authentication with role checks
- [ ] Change default passwords (do this first!)
- [ ] Delete `setup_passwords.php` after use
- [ ] Enable HTTPS on production server

---

## 🚢 Production Deployment (cPanel / Ubuntu VPS)

1. Upload files via FTP/cPanel File Manager
2. Create MySQL DB in cPanel → import `autoxpress.sql`
3. Update `config/database.php` with production credentials
4. Update `SITE_URL` to your actual domain
5. Set `uploads/` folder to `755` permissions
6. Run `setup_passwords.php` → delete it
7. Enable SSL certificate (Let's Encrypt / cPanel AutoSSL)

---

## 📞 Support

For questions or customizations, contact:
**AutoXpress Uganda** | `info@autoxpress.ug` | WhatsApp: +256 700 123 456
