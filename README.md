# Basic Annotations - Micronaut

## Overview

This project is a basic REST API built with **Micronaut** that connects to a **MySQL** database, retrieves user data, and filters it through a service layer. It was developed as a first hands-on activity with the Micronaut framework.

---

## Project Structure

```
src/main/java/com/bsc/
├── controller/   → HTTP endpoints
├── entity/       → Database models
├── repository/   → Data access layer
└── service/      → Business logic
```

---

## Endpoints

| Method | Route | Description |
|--------|-------|-------------|
| `GET` | `/rgusers/users` | Returns all users from the database |
| `GET` | `/rgusers/filters` | Returns only users with an even ID |

---

## Components

### RgUsersController

The main controller, maps all routes under `/rgusers`.

```java
@Controller("/rgusers")
public class RgUsersController {

    @Inject
    private final RgUsersRepository rgUsersRepository;

    UserService us = new UserService();

    public RgUsersController(RgUsersRepository rgUsersRepository) {
        this.rgUsersRepository = rgUsersRepository;
    }

    @Get("users")
    public List list() {
        return rgUsersRepository.findAll();
    }

    @Get("filters")
    public List filterByParId() {
        return us.FilterByParId(rgUsersRepository);
    }
}
```

---

### UserService - FilterByParId

Filters the user list and returns only those with an **even ID**.

**Step by step:**
1. `rgUsersRepository.findAll()` — fetches all users from the database.
2. `.stream()` — converts the list into a stream for processing.
3. `.filter(u -> u.getRgUsersId() % 2 == 0)` — keeps only users whose ID is divisible by 2. The `%` operator returns the remainder of the division, so if it equals `0` the ID is even.
4. `.collect(Collectors.toList())` — converts the filtered stream back into a `List`.

---

### RgUsers Entity

Represents the `registered_users` table in the MySQL database.

**Annotations:**
- `@Serdeable` — enables automatic JSON serialization/deserialization.
- `@MappedEntity("registered_users")` — maps this class to the `registered_users` table.
- `@Id` — marks `rgUsersId` as the primary key.
- `@GeneratedValue` — tells the database to auto-increment the ID.

**Fields:**

| Field | Type | Description |
|-------|------|-------------|
| `rgUsersId` | `Integer` | Primary key, auto-generated |
| `rgUsersName` | `String` | User's first name |
| `rgUsersLastname` | `String` | User's last name |
| `rgUsersRole` | `String` | User's role |

**Example JSON response:**
```json
{
  "rgUsersId": 2,
  "rgUsersName": "John",
  "rgUsersLastname": "Doe",
  "rgUsersRole": "admin"
}
```

---

### RgUsersRepository

The data access layer for `RgUsers`. Handles all database operations without writing SQL manually.

**Annotations:**
- `@JdbcRepository(dialect = Dialect.MYSQL)` — generates a JDBC-based implementation using MySQL syntax at **compile time**.

**Inherited methods from `CrudRepository`:**

| Method | Description |
|--------|-------------|
| `findAll()` | Returns all users |
| `findById(Integer id)` | Finds a user by ID |
| `save(RgUsers entity)` | Inserts or updates a user |
| `deleteById(Integer id)` | Deletes a user by ID |
| `count()` | Returns the total number of users |
| `existsById(Integer id)` | Checks if a user exists |

> **Key concept:** Unlike Spring Data, Micronaut Data generates the repository implementation at **compile time**, not at runtime. This results in faster startup and lower memory usage.

---

## Configuration

Database connection is configured in `application.yml`:

```yaml
datasources:
  default:
    url: ${DB_URL}
    username: ${DB_USER}
    password: ${DB_PASSWORD}
    driver-class-name: com.mysql.cj.jdbc.Driver
    dialect: MYSQL
```

Environment variables are loaded from a `.env` file at the project root.

---

## Running the project

```bash
export $(cat .env | xargs) && ./gradlew run
```