# Spring Boot REST API & Hibernate / JPA Persistence

A Java 17 Spring Boot project demonstrating customer and order management with REST CRUD endpoints, Spring Data JPA, MySQL configuration, entity relationships, Jakarta Validation, and JUnit tests.

## Main modules
- **Entity:** `Customer` and `PurchaseOrder` with `@OneToMany` / `@ManyToOne`.
- **Repository:** Spring Data `JpaRepository` interfaces and a custom `@Query`.
- **Service:** Business logic and transactional operations.
- **Controller:** REST endpoints for customers and orders.
- **Validation:** `@NotNull`, `@Size`, and `@Email`.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/customers` | List customers |
| GET | `/api/customers/{id}` | Get one customer |
| POST | `/api/customers` | Create customer |
| PUT | `/api/customers/{id}` | Update customer |
| DELETE | `/api/customers/{id}` | Delete customer |
| GET | `/api/orders` | List orders |
| GET | `/api/orders/{id}` | Get one order |
| POST | `/api/orders` | Create order for a customer |
| PUT | `/api/orders/{id}` | Update order |
| DELETE | `/api/orders/{id}` | Delete order |

## Database setup
The default configuration uses MySQL. Create a database named `business_db`, then set your local database username/password in `src/main/resources/application.properties` or as environment variables `DB_USERNAME` and `DB_PASSWORD`.

The automated tests use an in-memory H2 database and do not require a local MySQL server.

## Run
Requires Java 17 and Maven:
```bash
mvn spring-boot:run
```
For GitHub Actions, the hosted runner installs the required Java/Maven environment automatically.
