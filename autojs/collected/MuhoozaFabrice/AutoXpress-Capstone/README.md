# AutoXpress Uganda — Operations Management
Open **pom.xml** in IntelliJ. Uses Java 21, Spring Boot 4.1.1, PostgreSQL and plain HTML/CSS/JS. The capstone uses JdbcTemplate rather than the trainer API’s JPA/Flyway.

## Setup
1. Install PostgreSQL, JDK 21 and Maven (or IntelliJ bundled Maven).
2. In pgAdmin, create a fresh database named `autoxpress_capstone` owned by your local database user. Open its Query Tool and execute `sql/01_schema.sql`, then optionally `sql/02_sample.sql` once.
3. In PowerShell set `$env:DB_USER='your database user'` and `$env:DB_PASSWORD='your password'`. Do not commit credentials.
4. From this module run `mvn spring-boot:run`, then visit http://localhost:8080. Run `mvn test` for unit tests.

## Learn the files
Application starts Spring. controller/Api receives requests. service/Business runs parameterized SQL and transactions. model/Money calculates prices. static/index.html defines the UI, style.css styles it, app.js sends fetch requests. SQL scripts define five related tables and CRUD practice.

## Scope
One batch per sale; cash and deferred sales, partial payments, imports, clinic and customers. No authentication, VAT or multi-line invoice. Local application; not configured for public deployment. Full Maven build and PostgreSQL integration remain unverified. Separate SQL course attachments were not reviewed.

## Photography
The homepage references an Unsplash car photograph over HTTPS. Internet access is required for the photograph; a dark background is used if it cannot load. The image was not retrieved or visually verified in the build environment.
