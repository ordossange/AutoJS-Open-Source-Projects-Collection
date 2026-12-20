-- =====================================================================
-- AutoXpress Uganda Limited - report queries.
-- Each query answers one question the owner used to answer by flipping through the black books.
-- =====================================================================

USE autoxpress;

-- R1. What is in stock?
SELECT sku, name, product_type, quantity_in_stock
FROM product
ORDER BY product_type, sku;

-- R2. Who owes us money? (deferred sales that are not fully paid; cancelled sales are ignored)
--     total is the final invoice amount (after discount, with VAT)
SELECT c.name AS customer,
       s.id   AS sale_id,
       s.due_date,
       s.total,
       COALESCE(SUM(p.amount), 0)           AS amount_paid,
       s.total - COALESCE(SUM(p.amount), 0) AS balance,
       GREATEST(DATEDIFF(CURDATE(), s.due_date), 0) AS days_overdue
FROM sale s
JOIN customer c     ON c.id = s.customer_id
LEFT JOIN payment p ON p.sale_id = s.id
WHERE s.status = 'ACTIVE' AND s.payment_type = 'DEFERRED'
GROUP BY s.id, c.name, s.due_date, s.total
HAVING balance > 0
ORDER BY s.due_date;

-- R3. Sales per month and payment type (cancelled sales are not counted)
--     subtotal - discount + vat = total invoiced
SELECT DATE_FORMAT(sale_date, '%Y-%m') AS month,
       payment_type,
       COUNT(*)      AS sales,
       SUM(subtotal) AS subtotal,
       SUM(discount) AS discount,
       SUM(vat)      AS vat,
       SUM(total)    AS total_invoiced
FROM sale
WHERE status = 'ACTIVE'
GROUP BY DATE_FORMAT(sale_date, '%Y-%m'), payment_type
ORDER BY month, payment_type;

-- R4. Best sellers by sales value (top 5, cancelled sales are not counted).
--     The value is the sum of the line totals, i.e. BEFORE the customer discount and VAT.
SELECT p.sku, p.name, SUM(sl.quantity) AS units, SUM(sl.line_total) AS sales_value
FROM sale_line sl
JOIN sale s    ON s.id = sl.sale_id
JOIN product p ON p.id = sl.product_id
WHERE s.status = 'ACTIVE'
GROUP BY p.id, p.sku, p.name
ORDER BY sales_value DESC
LIMIT 5;

-- R5. What did each import batch really cost? (goods + shipping + customs duty)
SELECT b.batch_ref,
       s.name                        AS supplier,
       b.import_date,
       SUM(l.quantity)               AS units,
       SUM(l.quantity * l.unit_cost) AS goods_cost,
       b.shipping_cost,
       b.customs_duty,
       SUM(l.quantity * l.unit_cost) + b.shipping_cost + b.customs_duty AS total_cost
FROM import_batch b
JOIN supplier s          ON s.id = b.supplier_id
JOIN import_batch_line l ON l.batch_id = b.id
GROUP BY b.id, b.batch_ref, s.name, b.import_date, b.shipping_cost, b.customs_duty
ORDER BY b.import_date;

-- R6. Clinic revenue per service.
--     Every clinic job is paid in full when it is recorded and has exactly one payment, so the money received
--     is always equal to the revenue (quantity x unit_fee). Clinic jobs carry no VAT or discount.
SELECT j.service_description    AS service,
       SUM(j.quantity)          AS tires_serviced,
       SUM(j.quantity * j.unit_fee) AS revenue,
       SUM(p.amount)            AS money_received
FROM clinic_job j
JOIN payment p ON p.clinic_job_id = j.id
GROUP BY j.service_description
ORDER BY revenue DESC;

-- Note: a profit report per product (sale price minus import cost) is NOT included. It would need an
-- average-cost calculation, which is outside the scope of this simplified project.
