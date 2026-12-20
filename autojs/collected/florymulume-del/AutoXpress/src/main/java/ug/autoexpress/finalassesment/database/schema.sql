-- ============================================
-- AUTOXPRESS DATABASE SCHEMA
-- Database: autoxpress_db
-- ============================================

CREATE DATABASE IF NOT EXISTS autoxpress_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_0900_ai_ci;

USE autoxpress_db;

-- 1. CUSTOMERS
CREATE TABLE customers (
                           customer_id INT NOT NULL AUTO_INCREMENT,
                           first_name VARCHAR(80) NOT NULL,
                           lastname VARCHAR(80) NOT NULL,
                           phone VARCHAR(20) NOT NULL,
                           email VARCHAR(100) DEFAULT NULL,
                           address VARCHAR(255) DEFAULT NULL,
                           created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                           customer_type VARCHAR(200) DEFAULT 'REGULAR',
                           PRIMARY KEY (customer_id),
                           UNIQUE KEY unique_customer_phone (phone),
                           UNIQUE KEY unique_customer_email (email)
) ENGINE=InnoDB;

-- 2. PRODUCTS
CREATE TABLE products (
                          product_id INT NOT NULL AUTO_INCREMENT,
                          sku VARCHAR(50) NOT NULL,
                          name VARCHAR(150) NOT NULL,
                          category VARCHAR(50) NOT NULL,
                          description TEXT,
                          unit_price DECIMAL(12,2) NOT NULL,
                          quantity INT NOT NULL DEFAULT 0,
                          created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                          PRIMARY KEY (product_id),
                          UNIQUE KEY sku (sku)
) ENGINE=InnoDB;

-- 3. SUPPLIERS
CREATE TABLE suppliers (
                           supplier_id INT NOT NULL AUTO_INCREMENT,
                           supplier_name VARCHAR(150) NOT NULL,
                           country VARCHAR(100) NOT NULL,
                           phone VARCHAR(20) DEFAULT NULL,
                           email VARCHAR(100) DEFAULT NULL,
                           address VARCHAR(255) DEFAULT NULL,
                           created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                           PRIMARY KEY (supplier_id)
) ENGINE=InnoDB;

-- 4. USERS
CREATE TABLE users (
                       user_id INT NOT NULL AUTO_INCREMENT,
                       first_name VARCHAR(80) NOT NULL,
                       last_name VARCHAR(80) NOT NULL,
                       username VARCHAR(50) NOT NULL,
                       email VARCHAR(100) NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(30) NOT NULL,
                       status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
                       created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                       PRIMARY KEY (user_id),
                       UNIQUE KEY username (username),
                       UNIQUE KEY email (email)
) ENGINE=InnoDB;

-- 5. CLINIC SERVICES
CREATE TABLE clinic_services (
                                 service_id INT NOT NULL AUTO_INCREMENT,
                                 service_name VARCHAR(100) NOT NULL,
                                 description TEXT,
                                 service_price DECIMAL(12,2) NOT NULL,
                                 created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                                 PRIMARY KEY (service_id)
) ENGINE=InnoDB;

-- 6. IMPORT BATCHES
CREATE TABLE import_batches (
                                batch_id INT NOT NULL AUTO_INCREMENT,
                                supplier_id INT NOT NULL,
                                import_date DATE NOT NULL,
                                country_of_origin VARCHAR(100) DEFAULT NULL,
                                total_cost DECIMAL(12,2) DEFAULT NULL,
                                created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                                PRIMARY KEY (batch_id),
                                KEY fk_import_batches_supplier (supplier_id),
                                CONSTRAINT fk_import_batches_supplier
                                    FOREIGN KEY (supplier_id)
                                        REFERENCES suppliers (supplier_id)
) ENGINE=InnoDB;

-- 7. SALES
CREATE TABLE sales (
                       sale_id INT NOT NULL AUTO_INCREMENT,
                       customer_id INT DEFAULT NULL,
                       sale_date DATETIME DEFAULT CURRENT_TIMESTAMP,
                       total_amount DECIMAL(12,2) NOT NULL,
                       sale_type VARCHAR(20) NOT NULL,
                       user_id INT DEFAULT NULL,
                       PRIMARY KEY (sale_id),
                       KEY fk_sales_customer (customer_id),
                       KEY fk_sales_user (user_id),
                       CONSTRAINT fk_sales_customer
                           FOREIGN KEY (customer_id)
                               REFERENCES customers (customer_id),
                       CONSTRAINT fk_sales_user
                           FOREIGN KEY (user_id)
                               REFERENCES users (user_id)
) ENGINE=InnoDB;

-- 8. BATCH ITEMS
CREATE TABLE batch_items (
                             batch_item_id INT NOT NULL AUTO_INCREMENT,
                             batch_id INT NOT NULL,
                             product_id INT NOT NULL,
                             quantity INT NOT NULL,
                             unit_cost DECIMAL(12,2) NOT NULL,
                             PRIMARY KEY (batch_item_id),
                             KEY fk_batch_items_import_batches (batch_id),
                             KEY fk_batch_items_product (product_id),
                             CONSTRAINT fk_batch_items_import_batches
                                 FOREIGN KEY (batch_id)
                                     REFERENCES import_batches (batch_id),
                             CONSTRAINT fk_batch_items_product
                                 FOREIGN KEY (product_id)
                                     REFERENCES products (product_id)
) ENGINE=InnoDB;

-- 9. SALE ITEMS
CREATE TABLE sale_items (
                            sale_item_id INT NOT NULL AUTO_INCREMENT,
                            sale_id INT NOT NULL,
                            product_id INT NOT NULL,
                            quantity INT NOT NULL,
                            unit_price DECIMAL(12,2) NOT NULL,
                            PRIMARY KEY (sale_item_id),
                            KEY fk_sale_items_sale (sale_id),
                            KEY fk_sale_items_product (product_id),
                            CONSTRAINT fk_sale_items_product
                                FOREIGN KEY (product_id)
                                    REFERENCES products (product_id),
                            CONSTRAINT fk_sale_items_sale
                                FOREIGN KEY (sale_id)
                                    REFERENCES sales (sale_id)
) ENGINE=InnoDB;

-- 10. PAYMENTS
CREATE TABLE payments (
                          payment_id INT NOT NULL AUTO_INCREMENT,
                          sale_id INT NOT NULL,
                          amount_paid DECIMAL(12,2) NOT NULL,
                          payment_date DATETIME DEFAULT CURRENT_TIMESTAMP,
                          payment_method VARCHAR(30) NOT NULL,
                          PRIMARY KEY (payment_id),
                          KEY fk_payments_sale (sale_id),
                          CONSTRAINT fk_payments_sale
                              FOREIGN KEY (sale_id)
                                  REFERENCES sales (sale_id)
) ENGINE=InnoDB;

-- 11. CLINIC TRANSACTIONS
CREATE TABLE clinic_transactions (
                                     transaction_id INT NOT NULL AUTO_INCREMENT,
                                     customer_id INT NOT NULL,
                                     service_id INT NOT NULL,
                                     service_date DATETIME DEFAULT CURRENT_TIMESTAMP,
                                     quantity INT NOT NULL DEFAULT 1,
                                     total_amount DECIMAL(12,2) NOT NULL,
                                     PRIMARY KEY (transaction_id),
                                     KEY fk_clinic_transactions_customer (customer_id),
                                     KEY fk_clinic_transactions_service (service_id),
                                     CONSTRAINT fk_clinic_transactions_customer
                                         FOREIGN KEY (customer_id)
                                             REFERENCES customers (customer_id),
                                     CONSTRAINT fk_clinic_transactions_service
                                         FOREIGN KEY (service_id)
                                             REFERENCES clinic_services (service_id)
) ENGINE=InnoDB;