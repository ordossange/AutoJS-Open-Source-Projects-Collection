# AutoXpress Uganda Limited — Inventory, Deferred Sales & Tire Clinic Management System

## 1. Project Overview
This project is a full-stack relational database and web application designed for **AutoXpress Uganda Limited** in Kampala, Uganda. It replaces manual paper logbooks with a centralized, normalized MySQL database (`autoxpress_db`), a Spring Boot backend, an interactive Thymeleaf web dashboard, and a JSON REST API.

---

## 2. Business Problem
AutoXpress Uganda Limited previously relied on separate paper logbooks to track imported tires and spare parts, cash and deferred (credit) customer sales, partial installment payments, and vehicle bay services at its Tire Clinic. Manual record-keeping led to:
- Data duplication and inconsistent product or customer records across ledgers.
- Difficulty tracking remaining stock quantities per import batch and country of origin.
- Delayed reconciliation of partial installment payments on deferred corporate and individual credit accounts.
- Risk of overselling out-of-stock items and lack of real-time visibility into unpaid Tire Clinic service fees.

---

## 3. System Requirements
- **Java Development Kit (JDK):** Java 17 or higher
- **Database Server:** MySQL Server 8.0+
- **Build Tool:** Gradle (wrapper `./gradlew` included in repository)
- **Database Client / IDE (Optional):** MySQL Workbench 8.0+ and IntelliJ IDEA

---

## 4. Development Steps
1. **Requirements & Ledger Analysis:** Analyzed the company's manual inventory, sales, payment, and tire clinic workflows to identify core entities and business rules.
2. **Database Modeling & Normalization (3NF):** Designed a 7-table relational schema (`products`, `batches`, `customers`, `sales`, `sale_items`, `payments`, `clinic_services`) eliminating transitive and partial dependencies.
3. **SQL Schema & Integrity Constraints:** Implemented `schema_and_data.sql` with primary keys, foreign keys, `UNIQUE` batch codes, `NOT NULL` requirements, and `CHECK` constraints.
4. **Backend Architecture (Spring Boot):** Built JPA entities, Spring Data repositories, transactional service logic (`PaymentService`), initial seed loader (`DataInitializer`), web controller (`DashboardController`), and REST endpoints (`ApiController`).
5. **Frontend Dashboard (Thymeleaf):** Created `index.html` to manage products, customers, import batches, cash/deferred sales, partial payments, and clinic services.
6. **Automated Integration & HTTP Testing:** Verified business rules, database constraints, and REST endpoints using JUnit 5 and `MockMvc`.

---

## 5. Technologies Used
- **Backend:** Java, Spring Boot, Spring Web MVC, Spring Data JPA (Hibernate)
- **Frontend:** Thymeleaf, HTML5, CSS3
- **Database:** MySQL 8.0+
- **Build & Dependency Management:** Gradle
- **Testing:** JUnit 5, Spring Test (`MockMvc`)

---

## 6. Database Tables and Relationships
The database consists of **7 normalized tables**:

1. **`products`**: Master catalog of tires and spare parts (`id`, `name`, `category`, `item_condition`).
2. **`batches`**: Import shipments linked to `products` (`id`, `batch_code`, `origin_country`, `import_date`, `unit_cost`, `resale_price`, `qty_available`, `product_id`).
3. **`customers`**: Individual and organizational buyers (`id`, `name`, `phone`, `customer_type`).
4. **`sales`**: Customer purchase transactions (`id`, `sale_date`, `payment_type`, `total_amount`, `status`, `customer_id`).
5. **`sale_items`**: Line items linking each sale to specific import batches (`id`, `quantity`, `sold_price`, `sale_id`, `batch_id`).
6. **`payments`**: Full or partial installment payments against sales (`id`, `amount_paid`, `payment_date`, `sale_id`).
7. **`clinic_services`**: Tire clinic vehicle service records linked to customers (`id`, `vehicle_plate`, `description`, `service_fee`, `service_date`, `payment_status`, `customer_id`).

**Key Relationships:**
- One `Product` has many `Batches` (`1:N`).
- One `Customer` has many `Sales` and many `ClinicServices` (`1:N`).
- `Sales` and `Batches` have a many-to-many (`M:N`) relationship resolved through the associative table `sale_items`.
- One `Sale` has many `Payments` (`1:N`), supporting multi-installment deferred credit recovery.

---

## 7. ERD and Normalization

![AutoXpress 7-Table Entity-Relationship Diagram](ERD.png)

- **First Normal Form (1NF):** All columns store atomic values, and repeating sale line items are separated into `sale_items`.
- **Second Normal Form (2NF):** Every non-key attribute depends on the full primary key of its respective table.
- **Third Normal Form (3NF):** Product details (`name`, `category`, `item_condition`) are stored once in `products` rather than repeated per batch or sale, and customer details are isolated in `customers`.
- **Schema Indexing Note:** Database indexing is enforced via `PRIMARY KEY` indexes on all 7 tables, a `UNIQUE` index on `batches.batch_code`, and `FOREIGN KEY` indexes across relational columns (`product_id`, `customer_id`, `sale_id`, `batch_id`).

---

## 8. Database Setup
1. Start your local **MySQL 8.0+** server on port `3306`.
2. Execute `schema_and_data.sql` in MySQL Workbench or via the MySQL CLI to create `autoxpress_db`, all 7 tables, foreign keys, and `CHECK` constraints:
   ```bash
   mysql -u root -p < schema_and_data.sql