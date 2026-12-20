# Design and modelling
Problem: four paper books make it difficult to search stock, sales, payments and repairs. A relational database connects records through unique IDs.

| Entity | Primary key | Important facts | Foreign keys |
|---|---|---|---|
| customers | id | name, kind, phone | none |
| imports | id | category, name, condition, origin, quantity, stock, cost, resale price, date | none |
| sales | id | quantity, historical unit price, total, paid, arrangement, due date | customer_id, import_id |
| payments | id | amount, date | sale_id |
| clinic | id | vehicle, service, charge, date | customer_id |

```mermaid
erDiagram
 CUSTOMERS ||--o{ SALES : purchases
 IMPORTS ||--o{ SALES : supplies
 SALES ||--o{ PAYMENTS : receives
 CUSTOMERS ||--o{ CLINIC : requests
```
Tires and parts share a batch table because they have the same attributes; category separates the books. A product name includes tire size. Separate product catalog and multi-line invoices are possible future extensions. Customer facts are not copied into sales; historical price is saved because resale prices may change. Paid total and stock are deliberately stored summaries, updated atomically with the underlying transaction. Primary keys identify rows; foreign keys prevent orphan records. CHECK constraints reject invalid values.

Browser -> fetch JSON -> Api -> Business -> JdbcTemplate -> PostgreSQL. The response returns through the same chain. A transaction means all related writes succeed together or roll back. SELECT FOR UPDATE locks a row until the transaction ends, preventing concurrent overselling or overpayment. Parameter placeholders prevent SQL injection. This is a local teaching application, not a production system.
