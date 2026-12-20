-- View all products
SELECT * FROM products;

-- View all customers
SELECT * FROM customers;

-- View all employees
SELECT * FROM employees;

-- View all sales
SELECT * FROM sales;

--View all sale-items
SELECT * FROM sale_items;

--View all payments made
SELECT * FROM payments;

--View all users
SELECT * FROM users;

--View all import-batches
SELECT * FROM import_batches;

--View all suppliers
SELECT * FROM suppliers;

--View all tire-services
SELECT * FROM tire_services;

--View import batches
 SELECT
     batch_id,
     product_id,
     supplier_id,
     quantity_imported,
     unit_cost,
     import_date,
     resale_price,
     quantity_remaining,
     item_condition
 FROM import_batches;

-- View sale items with product details
 SELECT
     si.sale_item_id,
     si.sale_id,
     p.product_name,
     p.brand,
     si.quantity,
     si.unit_price,
     si.subtotal
 FROM sale_items si
 JOIN products p
     ON si.product_id = p.product_id
 ORDER BY si.sale_id;

-- Counts records in  all main tables
 SELECT 'customers' AS table_name, COUNT(*) AS total_records FROM customers
 UNION ALL
 SELECT 'employees', COUNT(*) FROM employees
 UNION ALL
 SELECT 'products', COUNT(*) FROM products
 UNION ALL
 SELECT 'suppliers', COUNT(*) FROM suppliers
 UNION ALL
 SELECT 'import_batches', COUNT(*) FROM import_batches
 UNION ALL
 SELECT 'sales', COUNT(*) FROM sales
 UNION ALL
 SELECT 'sale_items', COUNT(*) FROM sale_items
 UNION ALL
 SELECT 'payments', COUNT(*) FROM payments
 UNION ALL
 SELECT 'tire_services', COUNT(*) FROM tire_services;


--View partially paid sales
 SELECT
     customers.customer_id,
     customers.full_name AS customer_name,
     sales.sale_id,
     sales.total_amount,
     sales.payment_status
 FROM sales
 INNER JOIN customers
     ON sales.customer_id = customers.customer_id
 WHERE payment_status = 'PARTIALLY_PAID';


--View sales with customer details
 SELECT
     sales.sale_id,
     customers.full_name AS customer_name,
     sales.total_amount,
     sales.sale_date
 FROM sales
 INNER JOIN customers
     ON sales.customer_id = customers.customer_id;


-- Update a product category
 UPDATE products
 SET category = 'TIRE'
 WHERE product_id = 18;

-- update a payment method
 UPDATE payments
 SET payment_method = 'MOBILE_MONEY'
 WHERE payment_id = 2;

















