-- =====================================================================
-- AutoXpress Uganda Limited - database schema (MySQL 8.0.16 or newer)
-- 9 tables. Money is DECIMAL(14,0): whole Uganda shillings, no cents. VAT is 18 %.
-- CHECK constraints need MySQL 8.0.16+ (older versions accept them but ignore them).
--
--   Imports : supplier -> import_batch -> import_batch_line -> product
--   Sales   : customer -> sale -> sale_line -> product
--   Clinic  : customer -> clinic_job
--   Money   : payment (belongs to a sale OR a clinic job)
-- =====================================================================

USE autoxpress;

-- A company we import from. The country is plain text (no lookup table).
CREATE TABLE supplier (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(120) NOT NULL UNIQUE,
    country  VARCHAR(60)  NOT NULL,
    phone    VARCHAR(25)
);

-- Tires and spare parts live in ONE table.
-- The columns that only make sense for one type are optional (NULL) for the other type.
CREATE TABLE product (
    id                 BIGINT AUTO_INCREMENT PRIMARY KEY,
    sku                VARCHAR(30)    NOT NULL UNIQUE,
    name               VARCHAR(150)   NOT NULL,
    product_type       VARCHAR(12)    NOT NULL,
    resale_price       DECIMAL(14, 0) NOT NULL,
    quantity_in_stock  INT            NOT NULL DEFAULT 0,
    -- tire columns (NULL for spare parts)
    brand              VARCHAR(60),
    size               VARCHAR(20),                  -- e.g. 195/65R15
    tire_condition     VARCHAR(10),                  -- NEW or USED
    -- spare-part columns (NULL for tires)
    part_number        VARCHAR(40),
    compatible_make    VARCHAR(60),                  -- Toyota, Isuzu, Nissan ...
    origin_country     VARCHAR(60),
    CONSTRAINT ck_product_type  CHECK (product_type IN ('TIRE', 'SPARE_PART')),
    CONSTRAINT ck_product_price CHECK (resale_price > 0),
    CONSTRAINT ck_product_stock CHECK (quantity_in_stock >= 0),
    CONSTRAINT ck_tire_condition CHECK (tire_condition IS NULL OR tire_condition IN ('NEW', 'USED')),
    -- a TIRE needs the tire columns and no part columns; a SPARE_PART is the opposite
    CONSTRAINT ck_product_columns CHECK (
        (product_type = 'TIRE'
            AND brand IS NOT NULL AND size IS NOT NULL AND tire_condition IS NOT NULL
            AND part_number IS NULL AND compatible_make IS NULL AND origin_country IS NULL)
        OR
        (product_type = 'SPARE_PART'
            AND part_number IS NOT NULL AND compatible_make IS NOT NULL AND origin_country IS NOT NULL
            AND brand IS NULL AND size IS NULL AND tire_condition IS NULL))
);

-- One shipment (container). It has many lines, one per product.
CREATE TABLE import_batch (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    batch_ref      VARCHAR(40)    NOT NULL UNIQUE,   -- the reference written in the book
    supplier_id    BIGINT         NOT NULL,
    batch_type     VARCHAR(12)    NOT NULL,          -- TIRE or SPARE_PART: a batch holds only one kind
    import_date    DATE           NOT NULL,
    shipping_cost  DECIMAL(14, 0) NOT NULL DEFAULT 0,
    customs_duty   DECIMAL(14, 0) NOT NULL DEFAULT 0,
    CONSTRAINT fk_batch_supplier FOREIGN KEY (supplier_id) REFERENCES supplier (id),
    CONSTRAINT ck_batch_type     CHECK (batch_type IN ('TIRE', 'SPARE_PART')),
    CONSTRAINT ck_batch_costs    CHECK (shipping_cost >= 0 AND customs_duty >= 0)
);

CREATE TABLE import_batch_line (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    batch_id      BIGINT         NOT NULL,
    product_id    BIGINT         NOT NULL,
    quantity      INT            NOT NULL,
    unit_cost     DECIMAL(14, 0) NOT NULL,           -- what AutoXpress paid per unit
    resale_price  DECIMAL(14, 0) NOT NULL,           -- selling price decided for this batch
    CONSTRAINT uq_batch_product UNIQUE (batch_id, product_id),   -- a product appears once per batch
    CONSTRAINT fk_bline_batch   FOREIGN KEY (batch_id)   REFERENCES import_batch (id),
    CONSTRAINT fk_bline_product FOREIGN KEY (product_id) REFERENCES product (id),
    CONSTRAINT ck_bline_numbers CHECK (quantity > 0 AND unit_cost > 0 AND resale_price > 0)
);

CREATE TABLE customer (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_type  VARCHAR(12)    NOT NULL,
    name           VARCHAR(150)   NOT NULL,
    phone          VARCHAR(20)    NOT NULL,
    discount_rate  DECIMAL(5, 2)  NOT NULL DEFAULT 0,   -- percentage 0 to 100 (10.00 = 10 %)
    credit_limit   DECIMAL(14, 0) NOT NULL DEFAULT 0,   -- 0 = cannot buy on credit
    CONSTRAINT ck_customer_type   CHECK (customer_type IN ('INDIVIDUAL', 'ORGANIZATION')),
    CONSTRAINT ck_customer_discount CHECK (discount_rate >= 0 AND discount_rate <= 100),
    CONSTRAINT ck_customer_credit CHECK (credit_limit >= 0)
);

-- An invoice. The four amounts are stored so an issued invoice never changes, even if a product price
-- or the customer's discount rate changes later:
--   subtotal = sum of the lines          discount = subtotal x customer discount rate / 100
--   vat      = 18 % of (subtotal - discount)          total = subtotal - discount + vat
-- A CASH sale is paid in full when recorded; a DEFERRED sale needs a due date.
CREATE TABLE sale (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id   BIGINT         NOT NULL,
    sale_date     DATE           NOT NULL,
    payment_type  VARCHAR(10)    NOT NULL,
    due_date      DATE,
    status        VARCHAR(10)    NOT NULL DEFAULT 'ACTIVE',
    subtotal      DECIMAL(14, 0) NOT NULL,
    discount      DECIMAL(14, 0) NOT NULL DEFAULT 0,
    vat           DECIMAL(14, 0) NOT NULL DEFAULT 0,
    total         DECIMAL(14, 0) NOT NULL,
    CONSTRAINT fk_sale_customer FOREIGN KEY (customer_id) REFERENCES customer (id),
    CONSTRAINT ck_sale_payment_type CHECK (payment_type IN ('CASH', 'DEFERRED')),
    CONSTRAINT ck_sale_status       CHECK (status IN ('ACTIVE', 'CANCELLED')),
    CONSTRAINT ck_sale_due_date     CHECK (payment_type = 'CASH' OR due_date IS NOT NULL),
    CONSTRAINT ck_sale_amounts      CHECK (subtotal >= 0 AND discount >= 0 AND vat >= 0 AND total >= 0)
);

CREATE TABLE sale_line (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    sale_id     BIGINT         NOT NULL,
    product_id  BIGINT         NOT NULL,
    quantity    INT            NOT NULL,
    unit_price  DECIMAL(14, 0) NOT NULL,             -- price at the time of sale (copied from product)
    line_total  DECIMAL(14, 0) NOT NULL,             -- quantity * unit_price
    CONSTRAINT fk_sline_sale    FOREIGN KEY (sale_id)    REFERENCES sale (id),
    CONSTRAINT fk_sline_product FOREIGN KEY (product_id) REFERENCES product (id),
    CONSTRAINT ck_sline_numbers CHECK (quantity > 0 AND unit_price > 0)
);

-- Tire clinic: one row = one service done for a customer (the amount is quantity * unit_fee).
CREATE TABLE clinic_job (
    id                   BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id          BIGINT         NOT NULL,
    vehicle_reg          VARCHAR(15)    NOT NULL,      -- number plate, e.g. UBA 123X
    job_date             DATE           NOT NULL,
    service_description  VARCHAR(100)   NOT NULL,      -- e.g. Puncture repair
    quantity             INT            NOT NULL,      -- number of tires serviced
    unit_fee             DECIMAL(14, 0) NOT NULL,
    CONSTRAINT fk_job_customer FOREIGN KEY (customer_id) REFERENCES customer (id),
    CONSTRAINT ck_job_numbers  CHECK (quantity > 0 AND unit_fee > 0)
);

-- Money received. A deferred sale can have many payments (instalments).
-- Exactly one of sale_id / clinic_job_id is filled.
-- A clinic job is paid once, in full: UNIQUE (clinic_job_id) allows only one payment per clinic job.
-- (A sale can still have many payments: sale_id may repeat. Rows with clinic_job_id NULL do not clash,
-- because NULL is never equal to NULL in a UNIQUE constraint.)
CREATE TABLE payment (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    sale_id        BIGINT,
    clinic_job_id  BIGINT,
    amount         DECIMAL(14, 0) NOT NULL,
    method         VARCHAR(15)    NOT NULL,
    reference      VARCHAR(60),                        -- mobile-money or bank reference
    paid_at        DATETIME       NOT NULL,
    CONSTRAINT fk_payment_sale FOREIGN KEY (sale_id)       REFERENCES sale (id),
    CONSTRAINT fk_payment_job  FOREIGN KEY (clinic_job_id) REFERENCES clinic_job (id),
    CONSTRAINT uq_payment_clinic_job UNIQUE (clinic_job_id),
    CONSTRAINT ck_payment_amount CHECK (amount > 0),
    CONSTRAINT ck_payment_method CHECK (method IN ('CASH', 'MOBILE_MONEY', 'BANK_TRANSFER')),
    CONSTRAINT ck_payment_target CHECK (
        (sale_id IS NOT NULL AND clinic_job_id IS NULL)
        OR (sale_id IS NULL AND clinic_job_id IS NOT NULL))
);
