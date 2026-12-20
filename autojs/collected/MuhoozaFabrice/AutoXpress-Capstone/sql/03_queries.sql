-- Connect to autoxpress_capstone first.
SELECT * FROM customers;
-- Read the customer book.
SELECT * FROM imports WHERE category='TIRE';
-- Read only tire shipments.
SELECT s.id,c.name,s.total,s.paid,s.total-s.paid AS balance FROM sales s JOIN customers c ON c.id=s.customer_id WHERE s.total>s.paid;
-- JOIN connects a sale to its customer; subtraction gives the unpaid amount.
SELECT * FROM clinic;
-- Read the clinic book.
START TRANSACTION;
-- Practice changing data without keeping the changes.
INSERT INTO customers(name,kind,phone) VALUES ('Practice customer','INDIVIDUAL','0700000099');
-- Remember the new record's number.
UPDATE customers SET name='Updated practice customer' WHERE id=(SELECT max(id) FROM customers WHERE name='Practice customer');
-- WHERE limits the change to one customer.
DELETE FROM customers WHERE id=(SELECT max(id) FROM customers WHERE name='Updated practice customer');
-- Delete only the practice record.
ROLLBACK;
-- Undo the practice transaction.
