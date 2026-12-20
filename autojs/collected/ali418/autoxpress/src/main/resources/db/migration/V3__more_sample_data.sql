-- migration 3: more sample data (for the demo)
-- batches from all 5 countries, more sales (cash and deferred) and more clinic jobs
-- we do not change V1 or V2, flyway do not allow it. new data = new file.

INSERT INTO customer (name, customer_type, phone, address) VALUES
('Namukasa Grace',          'INDIVIDUAL',   '0755 111222', 'Nakawa'),
('Uganda Safari Transport', 'ORGANIZATION', '0414 555666', 'Jinja Road');

-- the qty here is already after the sales below (batch qty minus sold qty)
INSERT INTO product (name, category, item_condition, brand, vehicle_type, size, unit_cost, resale_price, qty_in_stock) VALUES
('Tire 205/55R16', 'TIRE',       'NEW',  'Michelin', 'Saloon', '205/55R16', 210000, 290000, 14),
('Tire 235/75R15', 'TIRE',       'USED', 'Yokohama', 'SUV',    '235/75R15', 95000,  140000, 14),
('Oil Filter',     'SPARE PART', 'NEW',  'Toyota',   'Saloon', NULL,        8000,   15000,  80),
('Headlamp',       'SPARE PART', 'NEW',  'Philips',  'Saloon', NULL,        70000,  110000, 10);

-- batches 4 to 7: Germany, Japan, Kenya, China
INSERT INTO import_batch (supplier_id, arrival_date, notes) VALUES
(2, '2026-11-25', 'Michelin tires from Germany'),
(3, '2026-12-01', 'used SUV tires from Japan'),
(4, '2026-12-03', 'oil filters from Mombasa'),
(5, '2026-12-05', 'headlamps from Guangzhou');

INSERT INTO batch_item (batch_id, product_id, quantity, unit_cost, resale_price) VALUES
(4, 6, 16, 210000, 290000),
(5, 7, 20, 95000,  140000),
(6, 8, 100, 8000,  15000),
(7, 9, 12, 70000,  110000);

-- sale 3 = cash, sale 4 and 5 = deferred
INSERT INTO sale (customer_id, sale_date, payment_type, total_amount, amount_paid, due_date) VALUES
(2, '2026-12-02', 'CASH',     580000, 580000, NULL),
(3, '2026-12-04', 'DEFERRED', 840000, 300000, '2026-12-30'),
(4, '2026-12-06', 'DEFERRED', 520000, 100000, '2026-12-28');

INSERT INTO sale_item (sale_id, product_id, quantity, unit_price) VALUES
(3, 6, 2,  290000),
(4, 7, 6,  140000),
(5, 8, 20, 15000),
(5, 9, 2,  110000);

INSERT INTO payment (sale_id, pay_date, amount) VALUES
(3, '2026-12-02', 580000),
(4, '2026-12-04', 300000),
(5, '2026-12-06', 100000);

INSERT INTO clinic_job (customer_id, job_date, vehicle_reg, tire_details, problem, service_type, charge, status, is_paid) VALUES
(1, '2026-12-01', 'UBC 321M', 'rear right 265/70R16', 'slow puncture',        'REPAIR',    20000, 'DONE',    TRUE),
(5, '2026-12-03', 'UBD 654P', 'all 4 tires',         'vibration at speed',    'BALANCING', 40000, 'DONE',    FALSE),
(6, '2026-12-07', 'UAZ 987Q', 'all 6 tires',         'regular service',       'SERVICE',   90000, 'PENDING', FALSE);
