CREATE DATABASE IF NOT EXISTS autoxpress_db;
USE autoxpress_db;

CREATE TABLE IF NOT EXISTS products (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        name VARCHAR(255) NOT NULL,
    category VARCHAR(50) NOT NULL CHECK (category IN ('TIRE', 'SPARE_PART')),
    item_condition VARCHAR(50) NOT NULL CHECK (item_condition IN ('NEW', 'USED'))
    );

CREATE TABLE IF NOT EXISTS batches (
                                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                       batch_code VARCHAR(100) NOT NULL UNIQUE,
    origin_country VARCHAR(100) NOT NULL,
    import_date DATE,
    unit_cost DECIMAL(15,2) NOT NULL CHECK (unit_cost > 0),
    resale_price DECIMAL(15,2) NOT NULL CHECK (resale_price > 0),
    qty_available INT NOT NULL CHECK (qty_available >= 0),
    product_id BIGINT NOT NULL,
    CONSTRAINT fk_batch_product FOREIGN KEY (product_id) REFERENCES products(id)
    );

CREATE TABLE IF NOT EXISTS customers (
                                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         name VARCHAR(255) NOT NULL,
    phone VARCHAR(50),
    customer_type VARCHAR(50) NOT NULL CHECK (customer_type IN ('INDIVIDUAL', 'ORGANIZATION'))
    );

CREATE TABLE IF NOT EXISTS sales (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     sale_date DATETIME DEFAULT CURRENT_TIMESTAMP,
                                     payment_type VARCHAR(50) NOT NULL CHECK (payment_type IN ('CASH', 'DEFERRED')),
    total_amount DECIMAL(15,2) NOT NULL CHECK (total_amount > 0),
    status VARCHAR(50) NOT NULL CHECK (status IN ('PAID', 'PARTIALLY_PAID', 'PENDING')),
    customer_id BIGINT,
    CONSTRAINT fk_sale_customer FOREIGN KEY (customer_id) REFERENCES customers(id)
    );

CREATE TABLE IF NOT EXISTS sale_items (
                                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                          quantity INT NOT NULL CHECK (quantity > 0),
    sold_price DECIMAL(15,2) NOT NULL CHECK (sold_price > 0),
    sale_id BIGINT NOT NULL,
    batch_id BIGINT NOT NULL,
    CONSTRAINT fk_item_sale FOREIGN KEY (sale_id) REFERENCES sales(id),
    CONSTRAINT fk_item_batch FOREIGN KEY (batch_id) REFERENCES batches(id)
    );

CREATE TABLE IF NOT EXISTS payments (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        amount_paid DECIMAL(15,2) NOT NULL CHECK (amount_paid > 0),
    payment_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    sale_id BIGINT NOT NULL,
    CONSTRAINT fk_payment_sale FOREIGN KEY (sale_id) REFERENCES sales(id)
    );

CREATE TABLE IF NOT EXISTS clinic_services (
                                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                               vehicle_plate VARCHAR(50),
    description VARCHAR(255) NOT NULL,
    service_fee DECIMAL(15,2) NOT NULL CHECK (service_fee > 0),
    service_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    payment_status VARCHAR(50) NOT NULL CHECK (payment_status IN ('PAID', 'UNPAID')),
    customer_id BIGINT,
    CONSTRAINT fk_clinic_customer FOREIGN KEY (customer_id) REFERENCES customers(id)
    );