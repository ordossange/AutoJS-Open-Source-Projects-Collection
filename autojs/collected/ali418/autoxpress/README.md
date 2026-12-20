# AutoXpress Uganda Ltd

Stock (4quire book), sales book and tire clinic system.

- **Backend:** Java 17, Spring Boot, JPA/Hibernate
- **Database:** PostgreSQL, tables made by Flyway migrations
- **Frontend:** plain HTML + JavaScript (`fetch`), inside `src/main/resources/static`
- **Hosting:** Railway

## How the project is arranged

```
pom.xml                              maven file (libraries)
Dockerfile                           how railway build and run the project
src/main/java/autoxpress/
    Main.java                        start of the program
    entity/                          one class for every table (the ORM)
    repository/                      save and find the data
    service/                         the logic (new sale, new batch, payments)
    controller/                      the urls /api/... that the page call
src/main/resources/
    application.properties           database connection
    db/migration/V1__create_tables.sql   migration: tables and views
    db/migration/V2__test_data.sql       migration: test data
    static/index.html, app.js        the pages
```

## Run on your laptop
1. Install PostgreSQL and make an empty database:
   ```sql
   CREATE DATABASE autoxpress;
   ```
2. Open `src/main/resources/application.properties` and put your postgres password (the value after `PGPASSWORD:`).
3. Run `Main.java` in IntelliJ (or `mvn spring-boot:run`).
4. Open http://localhost:8080

The first time, Flyway make all the tables by itself. No need to run any sql by hand.

## Put it on Railway
1. Push the project to GitHub (one repository).
2. On https://railway.com make **New Project** then **Deploy from GitHub repo** and choose the repository.
   Railway see the `Dockerfile` and build it.
3. In the same project press **New** then **Database** then **Add PostgreSQL**.
4. Open the app service then **Variables** and add these 5 (use "Add Reference" and pick the Postgres service):
   ```
   PGHOST      = ${{Postgres.PGHOST}}
   PGPORT      = ${{Postgres.PGPORT}}
   PGDATABASE  = ${{Postgres.PGDATABASE}}
   PGUSER      = ${{Postgres.PGUSER}}
   PGPASSWORD  = ${{Postgres.PGPASSWORD}}
   ```
   (change `Postgres` to the real name of your database service)
5. App service then **Settings** then **Networking** then **Generate Domain**.
6. Open the domain. The tables are created automatically when the app start for the first time.

## API (what the page call)
| Url | What it do |
|---|---|
| GET/POST `/api/suppliers` | suppliers |
| GET/POST `/api/products` | products |
| GET/POST `/api/batches`, GET `/api/batches/{id}/items` | import batches (stock go up) |
| GET/POST `/api/customers` | customers |
| GET/POST `/api/sales`, GET `/api/sales/{id}/items` | sales (stock go down) |
| POST `/api/sales/{id}/payments` | receive payment for deferred sale |
| GET/POST `/api/jobs`, PUT `/api/jobs/{id}/done`, `/paid` | tire clinic |
| GET `/api/reports/low-stock`, `debtors`, `profit`, `clinic`, `sales?from=&to=` | reports |
