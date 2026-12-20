-- AutoXpress Uganda Limited (Kisenyi, Kampala)
-- migration 1: all the tables for the 3 books and the views for reports
-- flyway run this file one time only, when the app start


-- ========== 4QUIRE BOOK (imports) ==========

-- the people outside who send us tires and parts
CREATE TABLE supplier (
    supplier_id  SERIAL PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    country      VARCHAR(20)  NOT NULL CHECK (country IN ('Italy','Germany','Japan','Kenya','China')),
    phone        VARCHAR(20),
    email        VARCHAR(60)
);

-- every tire or spare part we sell
CREATE TABLE product (
    product_id     SERIAL PRIMARY KEY,
    name           VARCHAR(100) NOT NULL,
    category       VARCHAR(15)  NOT NULL CHECK (category IN ('TIRE','SPARE PART')),
    item_condition VARCHAR(5)   NOT NULL CHECK (item_condition IN ('NEW','USED')),
    brand          VARCHAR(50),
    vehicle_type   VARCHAR(50),   -- like saloon, truck, bus, pickup
    size           VARCHAR(30),   -- for tires eg 195/65R15
    unit_cost      NUMERIC(12,2) DEFAULT 0 CHECK (unit_cost >= 0),
    resale_price   NUMERIC(12,2) DEFAULT 0 CHECK (resale_price >= 0),
    qty_in_stock   INT DEFAULT 0 CHECK (qty_in_stock >= 0)
);

-- one batch = one import that come in one time
CREATE TABLE import_batch (
    batch_id      SERIAL PRIMARY KEY,
    supplier_id   INT NOT NULL REFERENCES supplier(supplier_id),
    arrival_date  DATE NOT NULL DEFAULT CURRENT_DATE,
    notes         VARCHAR(200)
);

-- the items inside a batch with there cost and resale price
CREATE TABLE batch_item (
    batch_item_id SERIAL PRIMARY KEY,
    batch_id      INT NOT NULL REFERENCES import_batch(batch_id),
    product_id    INT NOT NULL REFERENCES product(product_id),
    quantity      INT NOT NULL CHECK (quantity > 0),
    unit_cost     NUMERIC(12,2) NOT NULL CHECK (unit_cost >= 0),
    resale_price  NUMERIC(12,2) NOT NULL CHECK (resale_price >= 0)
);


-- ========== SALES BOOK ==========

-- customer can be a person or a organization
CREATE TABLE customer (
    customer_id   SERIAL PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    customer_type VARCHAR(15)  NOT NULL CHECK (customer_type IN ('INDIVIDUAL','ORGANIZATION')),
    phone         VARCHAR(20),
    address       VARCHAR(100)
);

-- payment_type is CASH or DEFERRED (pay later)
CREATE TABLE sale (
    sale_id       SERIAL PRIMARY KEY,
    customer_id   INT NOT NULL REFERENCES customer(customer_id),
    sale_date     DATE NOT NULL DEFAULT CURRENT_DATE,
    payment_type  VARCHAR(10) NOT NULL CHECK (payment_type IN ('CASH','DEFERRED')),
    total_amount  NUMERIC(12,2) NOT NULL DEFAULT 0,
    amount_paid   NUMERIC(12,2) NOT NULL DEFAULT 0,
    due_date      DATE,          -- only for deferred
    CHECK (amount_paid <= total_amount)
);

CREATE TABLE sale_item (
    sale_item_id  SERIAL PRIMARY KEY,
    sale_id       INT NOT NULL REFERENCES sale(sale_id),
    product_id    INT NOT NULL REFERENCES product(product_id),
    quantity      INT NOT NULL CHECK (quantity > 0),
    unit_price    NUMERIC(12,2) NOT NULL CHECK (unit_price >= 0)
);

-- every money that customer pay for a sale (cash or the deferred installments)
CREATE TABLE payment (
    payment_id    SERIAL PRIMARY KEY,
    sale_id       INT NOT NULL REFERENCES sale(sale_id),
    pay_date      DATE NOT NULL DEFAULT CURRENT_DATE,
    amount        NUMERIC(12,2) NOT NULL CHECK (amount > 0)
);


-- ========== TIRE CLINIC BOOK ==========

CREATE TABLE clinic_job (
    job_id        SERIAL PRIMARY KEY,
    customer_id   INT NOT NULL REFERENCES customer(customer_id),
    job_date      DATE NOT NULL DEFAULT CURRENT_DATE,
    vehicle_reg   VARCHAR(20) NOT NULL,   -- number plate eg UBA 123X
    tire_details  VARCHAR(100),
    problem       VARCHAR(200),
    service_type  VARCHAR(20) NOT NULL CHECK (service_type IN ('REPAIR','SERVICE','BALANCING','ALIGNMENT')),
    charge        NUMERIC(12,2) NOT NULL DEFAULT 0 CHECK (charge >= 0),
    status        VARCHAR(10) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING','DONE')),
    is_paid       BOOLEAN NOT NULL DEFAULT FALSE
);


-- ========== VIEWS FOR REPORTS ==========

-- who still owe us money
CREATE VIEW v_debtors AS
SELECT s.sale_id, c.name, c.phone, s.sale_date, s.due_date,
       s.total_amount, s.amount_paid, (s.total_amount - s.amount_paid) AS balance
FROM sale s
JOIN customer c ON c.customer_id = s.customer_id
WHERE s.total_amount > s.amount_paid;

-- items that are almost finish
CREATE VIEW v_low_stock AS
SELECT product_id, name, category, item_condition, qty_in_stock
FROM product
WHERE qty_in_stock < 5;

-- profit for each product (we use average cost from the batches)
CREATE VIEW v_profit AS
SELECT p.product_id, p.name,
       SUM(si.quantity) AS qty_sold,
       SUM(si.quantity * si.unit_price) AS income,
       SUM(si.quantity * c.avg_cost) AS cost,
       SUM(si.quantity * si.unit_price) - SUM(si.quantity * c.avg_cost) AS profit
FROM sale_item si
JOIN product p ON p.product_id = si.product_id
JOIN (SELECT product_id, AVG(unit_cost) AS avg_cost
      FROM batch_item GROUP BY product_id) c ON c.product_id = p.product_id
GROUP BY p.product_id, p.name;
