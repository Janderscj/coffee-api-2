# coffee-api-2

[![CI](https://github.com/Janderscj/coffee-api-2/actions/workflows/ci.yml/badge.svg)](https://github.com/Janderscj/coffee-api-2/actions/workflows/ci.yml)

A Spring Boot rebuild of my [Coffee-Api](https://github.com/Janderscj/Coffee-Api) (originally Express + MongoDB), built to compare the two frameworks side by side.

## Tech stack

- Java 25, Spring Boot 4
- Spring Data JPA with Postgres 17 in Docker
- H2 for tests
- Bean Validation for request checks
- Maven (wrapper included)

## Running it locally

Requires JDK 25 and Docker.

1. Create the `.env` and fill in values

    ``` cp .env.example .env ```
   
2. Start the database

   ``` docker compose up -d ```

3. Run the app 

   ``` ./mvnw spring-boot:run ```

The API runs at `http://localhost:8080`.

## Endpoints

| Method | Path             | Description         | Success |
| ------ | ---------------- | ------------------- | ------- |
| GET    | `/api/menu`      | Get all menu items  | 200     |
| GET    | `/api/menu/{id}` | Get one menu item   | 200     |
| POST   | `/api/menu`      | Create a menu item  | 201     |
| PUT    | `/api/menu/{id}` | Replace a menu item | 200     |
| DELETE | `/api/menu/{id}` | Delete a menu item  | 204     |

### Example request

```
curl -X POST http://localhost:8080/api/menu \
  -H "Content-Type: application/json" \
  -d '{"name":"Chai Latte","price":5.99,"category":"Hot"}'
```

`name`, `price`, and `category` are required. `isAvailable` defaults to `true` and `isSpecial` to `false`.

## Error responses

| Case              | Status | Body                                                      |
| ----------------- | ------ | --------------------------------------------------------- |
| Item not found    | 404    | `{"error":"Menu item 999 not found"}`                     |
| Validation failed | 400    | `{"name":"must not be blank","price":"must not be null"}` |

## Testing

Run tests with
```
./mvnw test
```
- Tests use MockMvc to test every endpoint.
- Uses H2 in-memory database, no Docker or .env needed.
- GitHub Actions runs them on every push and PR.
