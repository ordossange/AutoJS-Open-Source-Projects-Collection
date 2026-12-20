USE autoxpress_db;

-- 1. Display Products, Import Batches, Origin Countries, and Live Stock
SELECT
    p.name,
    p.category,
    p.item_condition,
    b.batch_code,
    b.origin_country,
    b.qty_available,
    b.resale_price
FROM products p
         JOIN batches b
              ON p.id = b.product_id
ORDER BY b.import_date DESC;

-- 2. Display Sales and Linked Customers
SELECT
    s.id,
    c.name AS customer_name,
    c.customer_type,
    s.payment_type,
    s.total_amount,
    s.status
FROM sales s
         JOIN customers c
              ON s.customer_id = c.id
ORDER BY s.id;

-- 3. Calculate Total Paid and Remaining Balance per Sale (JOIN, GROUP BY, SUM, COALESCE)
SELECT
    s.id,
    s.total_amount,
    COALESCE(SUM(p.amount_paid), 0) AS total_paid,
    s.total_amount - COALESCE(SUM(p.amount_paid), 0) AS balance
FROM sales s
         LEFT JOIN payments p
                   ON s.id = p.sale_id
GROUP BY s.id, s.total_amount
ORDER BY s.id;

-- 4. Unpaid Tire Clinic Services Report
SELECT
    cs.id,
    cs.vehicle_plate,
    cs.description,
    cs.service_fee,
    c.name AS customer_name,
    c.phone
FROM clinic_services cs
         JOIN customers c
              ON cs.customer_id = c.id
WHERE cs.payment_status = 'UNPAID';