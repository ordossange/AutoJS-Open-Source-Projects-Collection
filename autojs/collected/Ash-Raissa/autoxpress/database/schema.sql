CREATE DATABASE autoxpress;
USE autoxpress;

--Employees table
 CREATE TABLE employees (
     employee_id INT AUTO_INCREMENT PRIMARY KEY,
     full_name VARCHAR(100) NOT NULL,
     phone VARCHAR(20) UNIQUE,
     role ENUM ('ADMIN','SALES_ATTENDANT','STOREKEEPER', 'TIRE_TECHNICIAN') NOT NULL
 );

--CUSTOMERS TABLE
 CREATE TABLE customers (
 customer_id INT AUTO_INCREMENT PRIMARY KEY,
 full_name VARCHAR(100) NOT NULL,
 phone VARCHAR(20),
 address VARCHAR(255)
 );

--SUPPLIERS TABLE
 CREATE TABLE suppliers(
     supplier_id INT AUTO_INCREMENT PRIMARY KEY,
     supplier_name VARCHAR(100) NOT NULL,
     country VARCHAR(50),
     phone VARCHAR(20)
 );

-- PRODUCTS TABLE
 CREATE TABLE products (
     product_id INT AUTO_INCREMENT PRIMARY KEY,
     product_name VARCHAR(100) NOT NULL,
     brand VARCHAR(50),
     category ENUM('TIRE', 'SPARE_PART') NOT NULL,
     buying_price DECIMAL(12,2) NOT NULL,
     selling_price DECIMAL(12,2) NOT NULL,
     quantity_in_stock INT NOT NULL DEFAULT 0
 );

--IMPORT BATCHES TABLE
 CREATE TABLE import_batches (
     batch_id INT AUTO_INCREMENT PRIMARY KEY,
     product_id INT NOT NULL,
     supplier_id INT NOT NULL,
     quantity_imported INT NOT NULL,
     unit_cost DECIMAL(12,2) NOT NULL,
     import_date DATE NOT NULL,

     FOREIGN KEY (product_id)
         REFERENCES products(product_id),

     FOREIGN KEY (supplier_id)
         REFERENCES suppliers(supplier_id)
 );

--SALES TABLE
 CREATE TABLE sales (
     sale_id INT AUTO_INCREMENT PRIMARY KEY,
     customer_id INT NOT NULL,
     employee_id INT NOT NULL,
     sale_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
     total_amount DECIMAL(12,2) NOT NULL,
     payment_status ENUM('PAID', 'PARTIALLY_PAID', 'UNPAID')
         NOT NULL DEFAULT 'UNPAID',

     FOREIGN KEY (customer_id)
         REFERENCES customers(customer_id),

     FOREIGN KEY (employee_id)
         REFERENCES employees(employee_id)
 );

--SALES ITEMS TABLE
 CREATE TABLE sale_items (
     sale_item_id INT AUTO_INCREMENT PRIMARY KEY,
     sale_id INT NOT NULL,
     product_id INT NOT NULL,
     quantity INT NOT NULL,
     unit_price DECIMAL(12,2) NOT NULL,

     FOREIGN KEY (sale_id)
         REFERENCES sales(sale_id),

     FOREIGN KEY (product_id)
         REFERENCES products(product_id)
 );

-- PAYMENTS TABLE
 CREATE TABLE payments (
     payment_id INT AUTO_INCREMENT PRIMARY KEY,
     sale_id INT NOT NULL,
     amount_paid DECIMAL(12,2) NOT NULL,
     payment_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
     payment_method ENUM(
         'CASH',
         'MOBILE_MONEY',
         'BANK_TRANSFER'
     ) NOT NULL,

     FOREIGN KEY (sale_id)
         REFERENCES sales(sale_id)
 );

--TIRE SERVICES TABLE
 CREATE TABLE tire_services (
     service_id INT AUTO_INCREMENT PRIMARY KEY,
     customer_id INT NOT NULL,
     employee_id INT NOT NULL,
     service_description VARCHAR(255) NOT NULL,
     service_cost DECIMAL(12,2) NOT NULL,
     service_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

     FOREIGN KEY (customer_id)
         REFERENCES customers(customer_id),

     FOREIGN KEY (employee_id)
         REFERENCES employees(employee_id)
 );

-- USERS TABLE
 CREATE TABLE IF NOT EXISTS users (
     user_id INT AUTO_INCREMENT PRIMARY KEY,
     employee_id INT NOT NULL UNIQUE,
     username VARCHAR(50) NOT NULL UNIQUE,
     password VARCHAR(255) NOT NULL,
     role VARCHAR(30) NOT NULL,

     CONSTRAINT fk_users_employee
         FOREIGN KEY (employee_id)
         REFERENCES employees(employee_id)
         ON DELETE RESTRICT
         ON UPDATE CASCADE
 );




















