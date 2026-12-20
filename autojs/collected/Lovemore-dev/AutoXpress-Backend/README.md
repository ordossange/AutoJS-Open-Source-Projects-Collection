# AutoXpress Uganda Limited — Operations Backend (Kisenyi, Kampala)

A Java 21 + Spring Boot + Spring Data JPA + MySQL REST backend built to replace AutoXpress Uganda Limited's four paper black books:
1. **Tire Imports ("4quire" book)**
2. **Spare-Part Imports (Italy, Germany, Japan, Kenya, China)**
3. **Sales Ledger (Cash & Deferred sales to Individuals & Organizations)**
4. **Tire Clinic Ledger (Puncture repair, wheel balancing, wheel alignment, tire rotation)**

---

## Prerequisites
- **JDK 21** (`java -version`)
- **MySQL 8+** running locally on `localhost:3306`
- **IntelliJ IDEA** (or Maven)

---

## Quick Setup
1. Clone the repository (or unzip `autoxpress-backend`) and open `pom.xml` in **IntelliJ IDEA** as a Maven project.
2. In MySQL Workbench or the MySQL CLI, ensure the database exists:
   ```sql
   CREATE DATABASE IF NOT EXISTS autoxpress;
   ```
3. Create a `.env` file in the project root (next to `pom.xml` — `.env` is ignored by Git) using `.env.example` as a template:
   ```env
   DB_URL=jdbc:mysql://localhost:3306/autoxpress
   DB_USERNAME=root
   DB_PASSWORD=your-mysql-password
   ```
   `src/main/resources/application.properties` imports `.env` automatically via `spring.config.import=optional:file:.env[.properties]`.
4. Run `AutoXpressApplication.java` (click the green play button next to `main`).
   - Hibernate runs with `spring.jpa.hibernate.ddl-auto=validate` to verify entity mappings against the MySQL schema (`products`, `import_batches`, `import_batch_items`, `customers`, `sales`, `sale_items`, `clinic_jobs`).
   - `SampleDataSeeder` inserts initial tires, spare parts, customers, and tire clinic jobs when the database is empty.
5. Run unit tests via Maven (`mvn test`) or right-click `AutoXpressDomainTest` -> **Run**.

---

## Architecture Overview
- `controller` — Thin REST endpoints (`@RestController`) with `@Valid` request validation
- `dto` — Immutable Java `record` request/response contracts separating HTTP payloads from JPA entities
- `service` — Use-case orchestration and `@Transactional` boundaries
- `model` — Domain entities and enums enforcing `BigDecimal` monetary math, stock rules, phone normalization, and job/payment state transitions
- `repository` — Spring Data JPA interfaces backed by MySQL
- `config` — Startup configuration and idempotent sample data seeding (`SampleDataSeeder`)
- `exception` — Domain and lookup exceptions (`InsufficientStockException`, `ResourceNotFoundException`)

---

## REST API Endpoints (Base URL: `http://localhost:8080`)

### 1. Products (Tires & Spare Parts)
- `GET /api/products` — List all products (`?type=TIRE` or `?type=SPARE_PART`)
- `GET /api/products/{sku}` — Get product by SKU (e.g., `/api/products/TYR-0001`)
- `GET /api/products/low-stock?threshold=5` — List low-stock items
- `POST /api/products` — Register a new tire or spare part:
  ```json
  {
    "sku": "TYR-0010",
    "productType": "TIRE",
    "name": "Dunlop SP Sport 215/60R16",
    "brand": "Dunlop",
    "specification": "215/60R16",
    "condition": "NEW",
    "originCountry": "JAPAN",
    "unitCost": 310000,
    "resalePrice": 390000,
    "quantityInStock": 16
  }
  ```

### 2. Import Batches ("4quire" Black Book)
- `GET /api/imports` — List all recorded import batches
- `POST /api/imports` — Record a new supplier shipment and automatically increment stock:
  ```json
  {
    "batchReference": "IMP-2026-12-01",
    "supplierName": "Osaka Auto Exports",
    "originCountry": "JAPAN",
    "receivedDate": "2026-12-09",
    "items": [
      {
        "sku": "TYR-0001",
        "quantityReceived": 10,
        "unitCost": 285000,
        "resalePrice": 355000
      }
    ]
  }
  ```

### 3. Customers
- `GET /api/customers` — List all customers
- `POST /api/customers` — Register an individual or organization:
  ```json
  {
    "customerType": "ORGANIZATION",
    "fullName": "Kisenyi Transport Cooperative",
    "phone": "0752998877",
    "email": "accounts@kisenyitransport.ug"
  }
  ```

### 4. Sales (Cash & Deferred + `@Transactional` Stock Deduction)
- `GET /api/sales` — List all sales (`?paymentType=CASH` or `?paymentType=DEFERRED`)
- `GET /api/sales/overdue` — List overdue deferred sales
- `POST /api/sales` — Record a cash or deferred sale (rolls back everything if any item lacks stock):
  ```json
  {
    "customerId": 2,
    "paymentType": "DEFERRED",
    "depositAmount": 400000,
    "items": [
      { "sku": "TYR-0001", "quantity": 4 },
      { "sku": "PRT-0101", "quantity": 1 }
    ]
  }
  ```
- `POST /api/sales/{id}/payments` — Record an installment payment on a deferred sale:
  ```json
  { "amount": 500000 }
  ```

### 5. Tire Clinic
- `GET /api/clinic-jobs` — List tire clinic jobs (`?status=OPEN`, `COMPLETED`, or `PAID`)
- `POST /api/clinic-jobs` — Log a motorist's tire service:
  ```json
  {
    "customerId": 1,
    "vehiclePlate": "UBD 774P",
    "serviceType": "WHEEL_BALANCING",
    "tireCount": 4,
    "technicianNotes": "Balanced all 4 wheels after highway vibration"
  }
  ```
- `PATCH /api/clinic-jobs/{id}/status?status=PAID` — Mark job `COMPLETED` or `PAID`

### 6. Management Summary
- `GET /api/dashboard` — Total products, low-stock count, inventory value, sales revenue, deferred receivables, and clinic revenue.