INSERT INTO suppliers (supplier_name, country, phone)
VALUES
 ('AutoParts Italia', 'Italy', '+393451234567'),
 ('German Auto Supplies', 'Germany', '+4915123456789'),
 ('Tokyo Motor Parts', 'Japan', '+819012345678'),
 ('Nairobi Auto Traders', 'Kenya', '+254712345678'),
 ('China Auto Imports', 'China', '+8613812345678');

INSERT INTO import_batches (product_id, supplier_id, quantity_imported, unit_cost, import_date, resale_price, quantity_remaining, item_condition)
VALUES(2, 3, 100, 850000, '2026-12-10', 90000, 100, 'USED');

INSERT INTO users (employee_id, username, password, role)
VALUES
   (1, 'raissa', '$2a$10$GEfkYaiNkREmMO16mM.JW.CcCbmK2AdzUa95/Y4GfC2caP4DjBgMS', 'ADMIN'),
   (2, 'john', '$2a$10$xjiWmEvzArqSVjKXvuVPce5g9VC6qt6MA.5xai5lu7bW3kv3vc5.W', 'SALES_ATTENDANT');

INSERT INTO employees(employee_id, full_name, phone, role)
VALUES
 (3, 'Shade Samantha', '0723456789', 'STOREKEEPER'),
 (4, 'James Okoth','0751923456', 'TIRE_TECHNICIAN'),
 (5, 'Maya Joyce', '0712345786','STOREKEEPER'),
 (6, 'Jonathan Boateng','0785643567', 'TIRE_TECHNICIAN');

INSERT INTO products (product_name, brand, category)
VALUES
  -- Tires
 ('Car Tyre', 'Bridgestone', 'TIRE'),
 ('Car Tyre', 'Michelin', 'TIRE'),
 ('Truck Tyre', 'Goodyear', 'TIRE'),
 ('Motorcycle Tyre', 'Pirelli', 'TIRE'),
 ('SUV Tyre', 'Continental', 'TIRE'),
 -- Spare parts
 ('Brake Pads', 'Bosch', 'SPARE_PART'),
 ('Oil Filter', 'Toyota', 'SPARE_PART'),
 ('Air Filter', 'Mann', 'SPARE_PART'),
 ('Spark Plugs', 'NGK', 'SPARE_PART'),
 ('Shock Absorbers', 'KYB', 'SPARE_PART'),
 ('Clutch Kit', 'Valeo', 'SPARE_PART'),
 ('Alternator', 'Denso', 'SPARE_PART');

 INSERT INTO import_batches
 (product_id, supplier_id, quantity_imported, unit_cost,
 import_date, resale_price, quantity_remaining, item_condition)
 VALUES
 -- Tires
 (5, 5, 50, 250000, '2026-01-15', 350000, 50, 'NEW'),
 (6, 6, 40, 280000, '2026-02-10', 390000, 40, 'NEW'),
 (7, 6, 20, 450000, '2026-02-20', 600000, 20, 'NEW'),
 (8, 7, 60, 85000, '2026-03-05', 120000, 60, 'NEW'),
 (9, 5, 30, 320000, '2026-03-15', 450000, 30, 'NEW'),

 -- Used tires
 (5, 7, 25, 120000, '2026-04-02', 190000, 25, 'USED'),
 (7, 7, 15, 220000, '2026-04-10', 320000, 15, 'USED'),

 -- Spare parts
 (10, 9, 100, 45000, '2026-04-15', 70000, 100, 'NEW'),
 (11, 8, 80, 25000, '2026-05-01', 40000, 80, 'NEW'),
 (12, 9, 70, 30000, '2026-05-10', 48000, 70, 'NEW'),
 (13, 7, 120, 18000, '2026-05-20', 30000, 120, 'NEW'),
 (14, 6, 35, 150000, '2026-06-01', 220000, 35, 'NEW');

 INSERT INTO customers (full_name, phone, address, customer_type)
 VALUES
 ('Daniel Mukasa', '0772345678', 'Ntinda, Kampala', 'INDIVIDUAL'),
 ('Grace Nakato', '0701234567', 'Bukoto, Kampala', 'INDIVIDUAL'),
 ('Peter Okello', '0756789123', 'Kawempe, Kampala', 'INDIVIDUAL'),
 ('Mary Atim', '0783456789', 'Entebbe, Uganda', 'INDIVIDUAL'),
 ('Robert Kato', '0712345678', 'Mbarara, Uganda', 'INDIVIDUAL'),

 ('City Transport Services Ltd', '0709876543', 'Industrial Area, Kampala', 'ORGANISATION'),
 ('Kampala Logistics Ltd', '0751234567', 'Nakawa, Kampala', 'ORGANISATION'),
 ('Uganda Delivery Solutions', '0773456789', 'Namanve, Uganda', 'ORGANISATION'),
 ('Eastern Bus Company', '0784567890', 'Jinja, Uganda', 'ORGANISATION'),
 ('Prime Construction Ltd', '0704567891', 'Kampala, Uganda', 'ORGANISATION');

 INSERT INTO sales
 (customer_id, employee_id, sale_date, total_amount, payment_status, due_date)
 VALUES
 (4, 2, '2026-12-01 10:00:00', 820000, 'PAID', NULL),
 (5, 2, '2026-12-02 11:30:00', 280000, 'PAID', NULL),
 (9, 2, '2026-12-03 14:00:00', 1800000, 'PARTIALLY_PAID', '2026-12-20'),
 (10, 2, '2026-12-04 09:15:00', 960000, 'UNPAID', '2026-12-20'),
 (6, 2, '2026-12-05 12:00:00', 450000, 'PAID', NULL),
 (11, 2, '2026-12-06 15:30:00', 700000, 'PARTIALLY_PAID', '2026-12-25');

INSERT INTO sale_items
(sale_id, quantity, unit_price, batch_id, subtotal, product_id)
VALUES
 (4, 4, 70000, 11, 280000, 10),
 (5, 3, 600000, 6, 1800000, 7),
 (6, 2, 390000, 5, 780000, 6),
 (6, 6, 30000, 14, 180000, 13),
 (7, 1, 450000, 8, 450000, 9),
 (8, 2, 350000, 4, 700000, 5);





