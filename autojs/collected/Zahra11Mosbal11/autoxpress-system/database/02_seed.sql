-- =====================================================================
-- AutoXpress Uganda Limited - sample data (names and prices are invented).
-- =====================================================================

USE autoxpress;

INSERT INTO supplier (id, name, country, phone) VALUES
    (1, 'Tokyo Tire Traders',  'Japan', '+81355501234'),
    (2, 'Nairobi Auto Spares', 'Kenya', '+254722000111');

-- Stock starts at 0; it is filled in at the bottom of this file from the imports and sales.
INSERT INTO product (id, sku, name, product_type, resale_price, brand, size, tire_condition) VALUES
    (1, 'TYR-0101', 'Bridgestone 195/65R15 (new)', 'TIRE', 350000, 'Bridgestone', '195/65R15', 'NEW'),
    (2, 'TYR-0102', 'Yokohama 205/55R16 (new)',    'TIRE', 455000, 'Yokohama',    '205/55R16', 'NEW'),
    (3, 'TYR-0103', 'Toyo 175/70R13 (used)',       'TIRE',  85000, 'Toyo',        '175/70R13', 'USED');

INSERT INTO product (id, sku, name, product_type, resale_price, part_number, compatible_make, origin_country) VALUES
    (4, 'SPR-0101', 'Brake pads (rear)', 'SPARE_PART', 165000, '04466-0K090', 'Toyota', 'Japan'),
    (5, 'SPR-0102', 'Air filter',        'SPARE_PART',  45000, '17801-0L040', 'Toyota', 'Japan'),
    (6, 'SPR-0103', 'Fan belt',          'SPARE_PART',  38000, '6PK1873',     'Isuzu',  'Kenya');

-- Imports -----------------------------------------------------------------------------------
-- Batch 1 holds only tires (TIRE). Batch 2 holds only spare parts (SPARE_PART).
INSERT INTO import_batch (id, batch_ref, batch_type, supplier_id, import_date, shipping_cost, customs_duty) VALUES
    (1, 'TYR-2026-11-JP', 'TIRE',       1, '2026-11-03', 1800000, 4200000),
    (2, 'SPR-2026-11-KE', 'SPARE_PART', 2, '2026-11-10',  600000,  900000);

INSERT INTO import_batch_line (batch_id, product_id, quantity, unit_cost, resale_price) VALUES
    (1, 1, 40, 260000, 350000),
    (1, 2, 24, 340000, 455000),
    (1, 3, 30,  55000,  85000),
    (2, 4, 20, 120000, 165000),
    (2, 5, 35,  30000,  45000),
    (2, 6, 15,  26000,  38000);

-- Customers ---------------------------------------------------------------------------------
-- discount_rate is a percentage: 10 means 10 %.
INSERT INTO customer (id, customer_type, name, phone, discount_rate, credit_limit) VALUES
    (1, 'INDIVIDUAL',   'Walk-in customer',            '+256700000000',  0,        0),
    (2, 'INDIVIDUAL',   'Okello Brian',                '+256772123456',  0,        0),
    (3, 'ORGANIZATION', 'SafeRide Taxis Ltd',          '+256750998877', 10, 10000000),
    (4, 'ORGANIZATION', 'Kampala City Council Garage', '+256414230000',  5, 15000000);

-- Sales -------------------------------------------------------------------------------------
-- discount = subtotal x discount_rate / 100      vat = 18 % of (subtotal - discount)
-- total = subtotal - discount + vat              (all rounded to whole shillings)
-- 1, 2 = cash, no discount (paid in full)
-- 3 = deferred, customer with a 10 % discount, paid in three instalments (still owes money)
-- 4 = deferred, customer with a 5 % discount, nothing paid yet (overdue)
-- 5 = deferred sale that was cancelled (its stock is NOT deducted)
INSERT INTO sale (id, customer_id, sale_date, payment_type, due_date, status, subtotal, discount, vat, total) VALUES
    (1, 2, '2026-11-20', 'CASH',     NULL,         'ACTIVE',    1400000,       0, 252000, 1652000),
    (2, 1, '2026-12-01', 'CASH',     NULL,         'ACTIVE',     416000,       0,  74880,  490880),
    (3, 3, '2026-11-25', 'DEFERRED', '2026-12-25', 'ACTIVE',    3390000,  339000, 549180, 3600180),
    (4, 4, '2026-11-28', 'DEFERRED', '2026-12-05', 'ACTIVE',    1850000,   92500, 316350, 2073850),
    (5, 3, '2026-12-02', 'DEFERRED', '2026-12-20', 'CANCELLED',  165000,   16500,  26730,  175230);

INSERT INTO sale_line (sale_id, product_id, quantity, unit_price, line_total) VALUES
    (1, 1,  4, 350000, 1400000),
    (2, 3,  4,  85000,  340000),
    (2, 6,  2,  38000,   76000),
    (3, 2,  6, 455000, 2730000),
    (3, 4,  4, 165000,  660000),
    (4, 5, 10,  45000,  450000),
    (4, 1,  4, 350000, 1400000),
    (5, 4,  1, 165000,  165000);

-- Tire clinic -------------------------------------------------------------------------------
-- One row = one completed service, paid in full when it was recorded (see the payments below).
-- A visit with two services is recorded as two jobs.
INSERT INTO clinic_job (id, customer_id, vehicle_reg, job_date, service_description, quantity, unit_fee) VALUES
    (1, 2, 'UBA 123X', '2026-11-30', 'Puncture repair', 1, 15000),
    (2, 2, 'UBA 123X', '2026-11-30', 'Wheel balancing', 4, 20000),
    (3, 3, 'UAX 456B', '2026-12-03', 'Wheel alignment', 1, 50000),
    (4, 3, 'UAX 456B', '2026-12-03', 'Tire rotation',   4, 25000);

-- Payments ----------------------------------------------------------------------------------
-- Sales 1 and 2: paid in full. Sale 3: three instalments (balance 3,600,180 - 2,300,000 = 1,300,180).
-- Each clinic job has exactly one payment, equal to the full job amount (quantity x unit_fee).
INSERT INTO payment (sale_id, clinic_job_id, amount, method, reference, paid_at) VALUES
    (1,    NULL, 1652000, 'CASH',         NULL,                '2026-11-20 10:15:00'),
    (2,    NULL,  490880, 'MOBILE_MONEY', 'MP261201.0940.C33', '2026-12-01 09:40:00'),
    (3,    NULL, 1000000, 'MOBILE_MONEY', 'AT9918822',         '2026-11-25 14:00:00'),
    (3,    NULL,  800000, 'BANK_TRANSFER','BT-55120',          '2026-12-05 10:30:00'),
    (3,    NULL,  500000, 'MOBILE_MONEY', 'AT9930417',         '2026-12-10 16:45:00'),
    (NULL, 1,      15000, 'CASH',         NULL,                '2026-11-30 16:20:00'),
    (NULL, 2,      80000, 'CASH',         NULL,                '2026-11-30 16:20:00'),
    (NULL, 3,      50000, 'MOBILE_MONEY', 'MP261203.0930.B12', '2026-12-03 09:30:00'),
    (NULL, 4,     100000, 'MOBILE_MONEY', 'MP261204.1100.D07', '2026-12-04 11:00:00');

-- Stock = everything imported - everything sold in ACTIVE (not cancelled) sales ---------------
UPDATE product
SET quantity_in_stock =
      (SELECT COALESCE(SUM(l.quantity), 0) FROM import_batch_line l WHERE l.product_id = product.id)
    - (SELECT COALESCE(SUM(sl.quantity), 0)
         FROM sale_line sl JOIN sale s ON s.id = sl.sale_id
        WHERE sl.product_id = product.id AND s.status = 'ACTIVE');
