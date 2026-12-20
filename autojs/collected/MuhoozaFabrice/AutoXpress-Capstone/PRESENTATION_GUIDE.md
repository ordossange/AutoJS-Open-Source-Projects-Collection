# Presentation and defense
Introduce the problem: AutoXpress records imports, sales and clinic services on paper. This project stores those records in PostgreSQL and provides a browser interface powered by Java.

Demonstrate the workflow in README. Open the database and show the same sale with SELECT. Refresh the browser to demonstrate persistence. Explain the ER diagram in DESIGN.md.

## Explain each layer
HTML creates the form. CSS styles it. JavaScript reads the form and uses fetch to send JSON. Api receives it through PostMapping. Business checks the quantity and price and runs SQL. Money multiplies using BigDecimal. JdbcTemplate supplies values to SQL question marks. PostgreSQL stores the records. Application starts the server. Maven downloads dependencies.

## Questions to practice
- Why not calculate the official price in JavaScript? Browser data can be changed; Java must read the trusted database price.
- Why BigDecimal? Exact decimal arithmetic for money.
- Why foreign keys? Prevent sales for missing customers or batches.
- Why a transaction? A sale, payment and stock change must succeed together.
- GET vs POST? GET reads records; POST creates records or performs a payment.
- What is JSON? A text format for exchanging named values.
- What is dependency injection? Spring supplies the database helper to the constructor.
- Why separate payment history? One sale may receive multiple payments.
- Why PostgreSQL? It matches SQL classroom practice; the official brief does not mandate an engine.
- Why JDBC instead of JPA? Direct SQL is easier to connect to the SQL lessons.

## Live coding practice
Add a field to the customer form and database, then update the INSERT. Write a SELECT for low stock. Change the sample resale price and demonstrate that existing sales retain their original price. Add a unit test for an oversized amount. Explain each change before running it.

Describe your actual contributions and AI assistance accurately under your institution's rules. Do not memorize a claim that you independently wrote code you have not rebuilt.
