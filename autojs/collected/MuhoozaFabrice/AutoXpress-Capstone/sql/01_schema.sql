
-- AUTOXPRESS DATABASE
-- Run only in a fresh PostgreSQL database.

-- 1. CUSTOMERS
CREATE TABLE customers (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL CHECK (length(trim(name)) > 0),
    kind VARCHAR(20) NOT NULL CHECK (kind IN ('INDIVIDUAL', 'ORGANIZATION')),
    phone VARCHAR(30) NOT NULL
);


-- 2. IMPORTED TIRES AND SPARE PARTS
CREATE TABLE imports (
    id BIGSERIAL PRIMARY KEY,
    category VARCHAR(20) NOT NULL CHECK (category IN ('TIRE', 'SPARE_PART')),
    name VARCHAR(100) NOT NULL CHECK (length(trim(name)) > 0),
    item_condition VARCHAR(10) NOT NULL CHECK (item_condition IN ('NEW', 'USED')),
    country VARCHAR(50) NOT NULL,
    imported_on DATE NOT NULL DEFAULT CURRENT_DATE,
    quantity INT NOT NULL CHECK (quantity > 0),
    stock INT NOT NULL CHECK (stock BETWEEN 0 AND quantity),
    unit_cost NUMERIC(18,0) NOT NULL CHECK (unit_cost > 0),
    resale_price NUMERIC(18,0) NOT NULL CHECK (resale_price > 0)
);


-- 3. CASH AND DEFERRED SALES
CREATE TABLE sales (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES customers(id),
    import_id BIGINT NOT NULL REFERENCES imports(id),
    sold_on DATE NOT NULL DEFAULT CURRENT_DATE,
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(18,0) NOT NULL CHECK (unit_price > 0),
    total NUMERIC(18,0) NOT NULL CHECK (total = quantity * unit_price),
    arrangement VARCHAR(10) NOT NULL CHECK (arrangement IN ('CASH', 'DEFERRED')),
    paid NUMERIC(18,0) NOT NULL CHECK (paid BETWEEN 0 AND total),
    due_on DATE,

    -- Cash sale rules
    CHECK (arrangement != 'CASH' OR paid = total),
    CHECK (arrangement != 'CASH' OR due_on IS NULL),

    -- Deferred sale rules
    CHECK (arrangement != 'DEFERRED' OR due_on IS NOT NULL),
    CHECK (due_on >= sold_on)
);


-- 4. TIRE CLINIC
CREATE TABLE clinic (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES customers(id),
    vehicle VARCHAR(30) NOT NULL,
    service VARCHAR(100) NOT NULL,
    serviced_on DATE NOT NULL DEFAULT CURRENT_DATE,
    charge NUMERIC(18,0) NOT NULL CHECK (charge > 0)
);


-- 5. PAYMENT RECORDS
CREATE TABLE payments (
    id BIGSERIAL PRIMARY KEY,
    sale_id BIGINT NOT NULL REFERENCES sales(id),
    amount DECIMAL(18,0) NOT NULL CHECK (amount > 0),
    paid_on DATE NOT NULL DEFAULT CURRENT_DATE
);
