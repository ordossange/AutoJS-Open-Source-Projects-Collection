-- AutoXpress Uganda Limited (Kisenyi, Kampala)
-- Reference MySQL Schema & Reporting Queries (Hibernate also auto-creates tables on startup)

CREATE DATABASE IF NOT EXISTS autoxpress;
USE autoxpress;

-- 1. Current Inventory Valuation & Low Stock Check
SELECT sku, product_type, name, origin_country, condition_type,
       unit_cost, resale_price, quantity_in_stock,
       (resale_price * quantity_in_stock) AS stock_resale_value
FROM products
ORDER BY quantity_in_stock ASC;

-- 2. Sales Ledger with Customer Details & Outstanding Balance
SELECT s.id AS sale_id, c.full_name AS customer, c.customer_type,
       s.payment_type, s.subtotal, s.vat_amount, s.total_amount,
       s.amount_paid, (s.total_amount - s.amount_paid) AS balance_due,
       s.due_date, s.sold_at
FROM sales s
JOIN customers c ON s.customer_id = c.id
ORDER BY s.sold_at DESC;

-- 3. Sale Line Items Breakdown
SELECT s.id AS sale_id, p.sku, p.name, si.quantity, si.unit_price,
       (si.quantity * si.unit_price) AS line_total
FROM sale_items si
JOIN sales s ON si.sale_id = s.id
JOIN products p ON si.product_id = p.id;

-- 4. Tire Clinic Revenue Summary by Service Type
SELECT service_type, status, COUNT(*) AS jobs_count, SUM(fee_amount) AS total_ugx
FROM clinic_jobs
GROUP BY service_type, status;
