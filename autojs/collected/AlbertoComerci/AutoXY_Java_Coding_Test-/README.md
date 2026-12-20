# AutoXY - Car Catalog REST API

> Spring Boot REST API for automobile catalog management with CRUD operations, advanced filtering, data persistence, error handling, and comprehensive unit testing.

## 🚀 Overview

A production-ready REST API built with Spring Boot that manages an automobile catalog with user authentication, role-based access control, and advanced search capabilities. The application follows clean architecture principles with clear separation of concerns.

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 21 | Core language |
| **Spring Boot** | 3.4.2 | Framework |
| **Spring Data JPA** | - | Data persistence |
| **Spring Security** | - | Authentication & authorization |
| **MySQL** | - | Production database |
| **H2** | - | In-memory database for testing |
| **Lombok** | - | Boilerplate reduction |
| **ModelMapper** | 3.2.0 | DTO mapping |
| **SpringDoc OpenAPI** | 2.8.4 | API documentation (Swagger) |
| **JUnit 5 & Mockito** | - | Unit & integration testing |
| **JaCoCo** | 0.8.12 | Code coverage |

## 📁 Project Structure

```
autoxy_java_coding_test/
├── docs/
│   └── autoxy_test_diagramma_002.png    # ER diagram
├── sql/
│   ├── create.sql                       # Database schema
│   ├── drop.sql                         # Cleanup script
│   └── insert.sql                       # Sample data
├── src/
│   ├── main/
│   │   ├── java/.../autoxy_java_coding_test/
│   │   │   ├── config/                  # Security & app configuration
│   │   │   ├── controllers/             # REST endpoints
│   │   │   ├── dtos/                    # Data Transfer Objects
│   │   │   ├── exceptions/              # Custom exceptions & handlers
│   │   │   ├── models/                  # JPA entities
│   │   │   ├── repositories/            # Data access layer
│   │   │   └── services/                # Business logic
│   │   └── resources/
│   │       └── application.properties   # Configuration
│   └── test/
│       ├── java/.../autoxy_java_coding_test/
│       │   ├── controllers/             # Controller tests
│       │   ├── models/                  # Entity tests
│       │   ├── repositories/            # Repository tests
│       │   └── services/                # Service tests
│       └── resources/
│           └── sql/test-data.sql        # Test fixtures
└── pom.xml
```

## ⚙️ Setup & Installation

### Prerequisites
- Java 21+
- MySQL 8.0+
- Maven 3.6+ (or use included wrapper)

### 1. Clone Repository
```bash
git clone git@github.com:AlbertoComerci/AutoXY_Java_Coding_Test-.git
cd autoxy_java_coding_test
```

### 2. Database Setup
```bash
# Create database
mysql -u root -p
CREATE DATABASE autoxyJavaTest;
USE autoxyJavaTest;

# Run SQL scripts
source sql/create.sql
source sql/insert.sql
```

### 3. Configure Application
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/autoxyJavaTest
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 4. Run Application
```bash
# Using Maven wrapper
./mvnw spring-boot:run

# Or using Maven
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`

## 📚 API Documentation

### Interactive Documentation
Swagger UI: `http://localhost:8080/swagger-ui.html`

### Automobile Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/automobili` | Get all cars |
| `GET` | `/api/automobili/{id}` | Get car by ID |
| `POST` | `/api/automobili` | Create new car |
| `PUT` | `/api/automobili/{id}` | Update car |
| `DELETE` | `/api/automobili/{id}` | Delete car |
| `GET` | `/api/automobili/utente/{utenteId}` | Filter by user |
| `GET` | `/api/automobili/marca/{marcaId}` | Filter by brand |
| `GET` | `/api/automobili/modello/{modelloId}` | Filter by model |
| `GET` | `/api/automobili/regione/{regioneId}` | Filter by region |
| `GET` | `/api/automobili/stato/{statoId}` | Filter by condition |
| `GET` | `/api/automobili/alimentazione/{alimentazioneId}` | Filter by fuel type |
| `GET` | `/api/automobili/prezzo?prezzoMin=X&prezzoMax=Y` | Filter by price range |
| `GET` | `/api/automobili/search?marcaNome=X&...` | Advanced search |

#### Request Body Example (POST/PUT)
```json
{
  "anno": 2020,
  "prezzo": 15000.50,
  "km": 50000,
  "utenteId": 1,
  "marcaId": 2,
  "modelloId": 5,
  "regioneId": 3,
  "statoId": 1,
  "alimentazioneId": 4
}
```

### User Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/utenti` | Get all users |
| `POST` | `/api/utenti/register` | Register new user |

## 🔒 Security

- **Authentication**: Spring Security with password encryption (BCrypt)
- **Authorization**: Role-based access control
- **Public endpoints**: User registration
- **Protected endpoints**: Car management operations (requires authentication)
- **Password storage**: Securely hashed using BCrypt

## 🧪 Testing

### Run Tests
```bash
# All tests
./mvnw test

# With coverage report
./mvnw clean test jacoco:report
```

### Test Coverage
- **Unit Tests**: Services and repositories (Mockito)
- **Integration Tests**: Full application context with H2 in-memory database
- **Coverage Report**: `target/site/jacoco/index.html`

### Test Structure
- Repository tests: `@DataJpaTest` with H2 database
- Service tests: Unit tests with mocked dependencies
- Controller tests: MockMvc integration tests

## 🏗️ Architecture & Design Patterns

### Layered Architecture
```
Controllers (REST Layer)
    ↓
Services (Business Logic)
    ↓
Repositories (Data Access)
    ↓
Entities (Domain Models)
```

### Key Features
- **DTOs**: Separation between API contracts and domain models
- **Exception Handling**: Centralized error handling with `@ControllerAdvice`
- **Optional Usage**: Modern null-safety with `Optional<T>` for repository methods
- **Entity Graphs**: Optimized query performance with `@EntityGraph`
- **Validation**: Bean validation with `@Valid` annotations
- **ModelMapper**: Automated DTO-Entity mapping

## 📊 Database Schema

See ER diagram: `docs/autoxy_test_diagramma_002.png`

**Main Entities**:
- `Automobile` - Car listings
- `Utente` - Users
- `Marca` - Car brands
- `Modello` - Car models
- `Regione` - Regions
- `Stato` - Condition status
- `Alimentazione` - Fuel types

## 🔧 Configuration

Key configuration in `application.properties`:
```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/autoxyJavaTest
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Application
spring.application.name=autoxy_java_coding_test
```

## 🚀 Deployment

### Build for Production
```bash
./mvnw clean package
java -jar target/autoxy_java_coding_test-0.0.1-SNAPSHOT.jar
```

### Environment Variables
```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://prod-host:3306/autoxy_db
export SPRING_DATASOURCE_USERNAME=prod_user
export SPRING_DATASOURCE_PASSWORD=prod_password
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License.

## 👤 Author

**Alberto Comerci**

- GitHub: [@AlbertoComerci](https://github.com/AlbertoComerci)

## 📞 Support

For questions or issues, please open an issue on GitHub.