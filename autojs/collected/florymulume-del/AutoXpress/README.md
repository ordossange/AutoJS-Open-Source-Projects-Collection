# AutoXpress Management System

## 1. Project Overview
AutoXpress Management System

Project Overview

AutoXpress Management System is a Java and MySQL-based application developed to digitalise and improve the daily operations of AutoXpress Uganda Limited.

The system manages tyre and spare-parts inventory, sales, imported batches, customers, payments, and tyre clinic services.

Its main goal is to reduce manual work, improve record keeping, and make business information easier to access and manage.

## 2. Technologies Used

- Java
- MySQL
- JDBC
- Maven
- IntelliJ IDEA
- Git and GitHub

## 3. Main Features

- Customer management
- Product management
- Supplier management
- Imported batch recording
- Cash sales
- Deferred sales
- Payment management
- Tyre clinic services
- Sales reports

## 4. Database

The project uses a MySQL database named `autoxpress_db`.

The database contains the following tables:

- users
- customers
- products
- suppliers
- import_batches
- batch_items
- sales
- sale_items
- payments
- clinic_services
- clinic_transactions

Database scripts are available in the `database` folder:

- `schema.sql` – Creates the database tables and relationships.
- `sample_data.sql` – Provides example records for testing.

## 5. Project Structure

```text
AutoXpress/
│
├── src/
│   └── main/
│       └── java/
│
├── database/
│   ├── schema.sql
│   └── sample_data.sql
│
├── pom.xml
├── .gitignore
└── README.md
```

## 6. Installation and Setup

1. Install Java and MySQL.
2. Clone or download this repository.
3. Create the database by running `database/schema.sql` in MySQL.
4. Optionally run `database/sample_data.sql` to insert example records.
5. Configure the database connection in the Java application.
6. Open the project in IntelliJ IDEA.
7. Reload Maven dependencies.
8. Run the main Java class.

## 7. Project Purpose

This project demonstrates the use of Java programming and relational database management to solve practical business management problems.