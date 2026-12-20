-- migration 2: some test data so the system is not empty when we show it
-- (when the real work start you can delete this file BEFORE the first run)

INSERT INTO supplier (name, country, phone, email) VALUES
('Pirelli Parts Milano', 'Italy',   '+39 02 555 100', 'sales@pmilano.it'),
('Auto Teile GmbH',      'Germany', '+49 30 777 200', 'info@autoteile.de'),
('Tokyo Used Tyres',     'Japan',   '+81 3 444 300',  'tokyo@usedtyres.jp'),
('Mombasa Motor Spares', 'Kenya',   '+254 722 111 222', 'mms@gmail.com'),
('Guangzhou Auto Co',    'China',   '+86 20 888 400', 'gz@autoco.cn');

-- the qty here is already after the 2 test sales below
INSERT INTO product (name, category, item_condition, brand, vehicle_type, size, unit_cost, resale_price, qty_in_stock) VALUES
('Tire 195/65R15',     'TIRE',       'NEW',  'Pirelli',     'Saloon',  '195/65R15', 180000, 250000, 18),
('Tire 265/70R16',     'TIRE',       'USED', 'Bridgestone', 'Pickup',  '265/70R16', 120000, 170000, 15),
('Tire 315/80R22.5',   'TIRE',       'NEW',  'Double Coin', 'Truck',   '315/80R22.5', 650000, 850000, 6),
('Brake Pads (front)', 'SPARE PART', 'NEW',  'Bosch',       'Saloon',  NULL, 60000, 95000, 30),
('Shock Absorber',     'SPARE PART', 'USED', 'Kayaba',      'Pickup',  NULL, 90000, 140000, 4);

INSERT INTO import_batch (supplier_id, arrival_date, notes) VALUES
(1, '2026-11-02', 'first container from Italy'),
(3, '2026-11-10', 'used tires from Japan'),
(2, '2026-11-15', 'brake pads and shocks');

INSERT INTO batch_item (batch_id, product_id, quantity, unit_cost, resale_price) VALUES
(1, 1, 20, 180000, 250000),
(2, 2, 15, 120000, 170000),
(1, 3, 8,  650000, 850000),
(3, 4, 30, 60000,  95000),
(3, 5, 4,  90000,  140000);

INSERT INTO customer (name, customer_type, phone, address) VALUES
('Okello John',         'INDIVIDUAL',   '0772 123456', 'Kisenyi'),
('Nakato Sarah',        'INDIVIDUAL',   '0701 654321', 'Ntinda'),
('Kampala Taxi Owners', 'ORGANIZATION', '0414 222333', 'Old Taxi Park'),
('Mukwano Transport',   'ORGANIZATION', '0414 999888', 'Industrial Area');

INSERT INTO sale (customer_id, sale_date, payment_type, total_amount, amount_paid, due_date) VALUES
(1, '2026-11-20', 'CASH',     500000,  500000,  NULL),
(3, '2026-11-22', 'DEFERRED', 1700000, 700000,  '2026-12-22');

INSERT INTO sale_item (sale_id, product_id, quantity, unit_price) VALUES
(1, 1, 2, 250000),
(2, 3, 2, 850000);

INSERT INTO payment (sale_id, pay_date, amount) VALUES
(1, '2026-11-20', 500000),
(2, '2026-11-22', 700000);

INSERT INTO clinic_job (customer_id, job_date, vehicle_reg, tire_details, problem, service_type, charge, status, is_paid) VALUES
(2, '2026-11-25', 'UBB 456K', 'front left 195/65R15', 'puncture by nail', 'REPAIR',    15000, 'DONE',    TRUE),
(4, '2026-11-28', 'UAX 789T', 'all 6 tires',          'car pulling to one side', 'ALIGNMENT', 60000, 'PENDING', FALSE);
