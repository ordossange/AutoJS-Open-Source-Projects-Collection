# AutoXpress Uganda Limited: design and database documentation

## 1. The business and the problem

AutoXpress Uganda Limited is a shop in Kisenyi, Kampala. It:

- **imports** brand-new and used car tires, and car spare parts (Japan, Kenya, China ...);
- **sells** to individuals and organizations, for **cash** or on **deferred** (credit) terms;
- runs a **tire clinic** that repairs and services tires.

Everything was written in black books. The owner cannot easily answer: *what is in stock? who owes us money? what did
this container really cost?* This project is a MySQL database and a Spring Boot REST API that answers those questions.

## 2. Scope and assumptions

| # | Assumption |
|---|---|
| A1 | One shop, one kind of user. No login, no roles. |
| A2 | Money is in whole Uganda shillings (UGX). No cents. VAT is 18 %. Each customer has a discount rate (a percentage, 0 by default). |
| A3 | Stock is kept per product (not per batch). |
| A4 | A cash sale is paid in full when it is recorded. A deferred sale has a due date, may start with a deposit and can be paid in several instalments. |
| A5 | A clinic job is one completed service (for example "Wheel balancing" for 4 tires). A visit with two services is two jobs. A job is recorded together with its full payment (one request, one transaction). |
| A7 | An import batch contains either only tires or only spare parts (`batch_type`). |
| A6 | Cancelled sales stay in the database but do not count in stock, credit or reports. |

## 3. The 9 tables

![ER diagram](er-diagram.png)

| Table | What one row is | Key relationships |
|---|---|---|
| `supplier` | a company we import from | 1 supplier : many `import_batch` |
| `product` | a tire **or** a spare part | referenced by `import_batch_line` and `sale_line` |
| `import_batch` | one shipment: type (`TIRE` / `SPARE_PART`), shipping cost, customs duty | belongs to a `supplier` |
| `import_batch_line` | one product in a shipment (quantity, unit cost, resale price); a product appears once per batch | belongs to an `import_batch` and a `product` |
| `customer` | a person or organization, with a discount rate and a credit limit | 1 customer : many `sale` and `clinic_job` |
| `sale` | one invoice (cash or deferred) with subtotal, discount, VAT and total | belongs to a `customer` |
| `sale_line` | one product on an invoice | belongs to a `sale` and a `product` |
| `clinic_job` | one clinic service done for a customer | belongs to a `customer` |
| `payment` | money received | belongs to a `sale` **or** a `clinic_job` |

### From the ER diagram to the tables

| In the ER diagram | In the database |
|---|---|
| Entity | one table; the key attribute is the primary key |
| 1 : N relationship (customer 1 : N sale) | a foreign key on the "N" side (`sale.customer_id`) |
| "One document with many items" (shipment, invoice) | a header table and a line table: `import_batch` / `import_batch_line`, `sale` / `sale_line` |
| "Either A or B" (payment of a sale or of a clinic job) | two optional foreign keys and a `CHECK` that exactly one is filled |

## 4. Design decisions, in simple words

1. **One `product` table for tires and spare parts.** They share SKU, name, price and stock. The columns that belong to
   only one kind (`brand`, `size`, `tire_condition` for tires; `part_number`, `compatible_make`, `origin_country` for spare
   parts) are optional. A `CHECK` makes sure a tire has its tire columns and no part columns, and the other way round.
   This is simpler than two extra tables; the price is a few empty (NULL) cells in every row.
2. **Header and line tables.** One shipment has one supplier and one date, but many products, so the products go in
   `import_batch_line`. The same idea gives `sale` and `sale_line`.
3. **`sale_line.unit_price` is a copy of the product price on the day of the sale.** If the price changes later, old
   invoices do not change.
4. **`sale.subtotal`, `discount`, `vat` and `total` are stored** although they could be calculated again. If they were
   calculated each time, an old invoice would change when a price or the customer's discount rate changes. The amounts are
   worked out once, when the sale is recorded, in `SaleService`:

   | Step | Rule | Example (3 x 100,000, customer discount 10 %) |
   |---|---|---|
   | subtotal | sum of the line totals | 300,000 |
   | discount | subtotal x discount rate / 100 | 30,000 |
   | taxable amount | subtotal - discount | 270,000 |
   | VAT | 18 % of the taxable amount | 48,600 |
   | **total** | taxable amount + VAT | **318,600** |

   Discount and VAT are rounded to whole shillings with `BigDecimal` and `RoundingMode.HALF_UP`. The amount paid is
   **not** stored: it is the sum of the `payment` rows. The credit limit is checked against the final total, minus the
   deposit paid now.
5. **One `payment` table for sales and clinic jobs.** A deferred sale can have many payments (a deposit, then
   instalments), but never more than the invoice total. A clinic job has exactly one payment, equal to its full amount.
   `PaymentService.recordClinicJob` saves the job and the payment in one `@Transactional` method, so if the payment
   fails the job is not saved. The database also protects the rule: `UNIQUE (clinic_job_id)` allows one payment per
   clinic job, while `sale_id` can still repeat (many instalments) and the NULLs of sale payments never clash.
   There is no endpoint to pay a clinic job later, so partial or second payments cannot happen. Exactly one of `sale_id` / `clinic_job_id` is filled (`CHECK ck_payment_target`).
6. **Countries are plain text** (`supplier.country`, `product.origin_country`). There is no lookup table.
7. **`clinic_job` stores the service directly** (description, quantity, fee). It is a completed service. The amount is
   `quantity x unit_fee` and is not stored (no VAT is added to clinic jobs). The price of this simplicity: a visit with two
   services is two rows.
8. **`product.quantity_in_stock` is stored** so it is quick to read, and `CHECK (quantity_in_stock >= 0)` means the
   database itself refuses negative stock, even if the Java code had a bug. The stock changes only through imports (+),
   sales (-) and cancelled sales (+).
9. **`DECIMAL(14,0)` for money** (whole shillings). Java uses `BigDecimal`, never `double`.
10. **`CHECK`, `UNIQUE` and foreign keys** let the database refuse bad data. (`CHECK` works from MySQL 8.0.16.)
11. **`import_batch.batch_type` and the type rule.** A batch is `TIRE` or `SPARE_PART`. `ImportService` checks every
    product before changing anything, so one wrong product rejects the whole import. `UNIQUE (batch_id, product_id)`
    stops the same product appearing twice in one batch.
12. **A product keeps its type once it is used.** A product's `TIRE` / `SPARE_PART` type cannot be changed after it
    appears on an import line or a sale line (`ProductController.update` checks this), because old imports and
    invoices would then describe a different kind of product. Changing the price or name is still allowed.

## 5. Business rules

See the table in `README.md`, section 4: every rule with the place where it is enforced (database and/or Java).

## 6. Reports (`database/03_reports.sql`)

| # | Question the owner asks |
|---|---|
| R1 | What is in stock? |
| R2 | Who owes us money, and how late are they? |
| R3 | Sales per month and payment type (subtotal, discount, VAT, total invoiced) |
| R4 | Best sellers by sales value (before discount and VAT) |
| R5 | What did each import batch really cost (goods + shipping + customs)? |
| R6 | Clinic revenue per service (every clinic job is fully paid, so revenue = money received) |

**Not included:** a profit report per product (estimated gross profit). It needs an average-cost calculation over all
imports of a product, which is outside the scope of this simplified project. R5 shows what each import batch cost.

## 7. Files

| File | Purpose |
|---|---|
| `database/00_create_database.sql` | creates the database and the application user |
| `database/01_schema.sql` | the 9 tables with their constraints |
| `database/02_seed.sql` | sample data: 2 suppliers, 6 products, a TIRE batch and a SPARE_PART batch, 4 customers (two with a discount), 5 sales (1 cancelled; one deferred sale paid in 3 instalments), 4 clinic jobs, each paid in full |
| `database/03_reports.sql` | the six report queries |
| `docs/er-diagram.png`, `docs/er-diagram.mmd` | the ER diagram and its source |

## 8. Application architecture

Controller (HTTP and validation) -> service (business rules and transactions, only where there is logic) -> repository
(Spring Data JPA) -> MySQL. The tables are created by `database/01_schema.sql`; Hibernate does not change the schema
(`ddl-auto: none`).
