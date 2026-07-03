# RESTful API Design & Swagger

A layered Spring Boot REST API for managing customer records. The application stores data in Oracle Database XE and exposes OpenAPI documentation through Swagger UI.

## Technologies

- Java 21
- Spring Boot 3.5.16
- Spring Web
- Spring Data JPA
- Jakarta Bean Validation
- Oracle Database XE 21c
- Springdoc OpenAPI / Swagger UI
- Maven

## Architecture

The application follows a layered architecture:

- `CustomerController`: exposes REST endpoints.
- `CustomerService`: contains business logic and transaction boundaries.
- `CustomerRepository`: provides database access through Spring Data JPA.
- `CustomerRequest` and `CustomerResponse`: define the external API contract without exposing the JPA entity.
- `CustomerMapper`: converts between DTOs and the `Customer` entity.
- `GlobalExceptionHandler`: returns consistent validation, conflict, and not-found responses.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/customers` | Create a new customer |
| `GET` | `/api/customers/{id}` | Retrieve a customer by ID |
| `GET` | `/api/customers` | Retrieve all customers |
| `PUT` | `/api/customers/{id}` | Update an existing customer |
| `DELETE` | `/api/customers/{id}` | Delete a customer |

## Prerequisites

- Java 21 or later
- Maven 3.9 or later
- Docker
- An Oracle XE container available on port `1521`

The default database configuration is:

```text
URL: jdbc:oracle:thin:@//localhost:1521/XEPDB1
Username: telco_user
Password: telco_pass
```

The values can be overridden with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables.

## Running the Application

Start the existing Oracle XE container:

```bash
docker start oracle-xe-swagger
```

Run the application on port `8081`:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

Swagger UI will be available at:

```text
http://localhost:8081/swagger-ui.html
```

The OpenAPI document will be available at:

```text
http://localhost:8081/v3/api-docs
```

## Example Request

```json
{
  "firstName": "Ada",
  "lastName": "Lovelace",
  "email": "ada.lovelace@example.com",
  "phone": "+90 555 123 45 67"
}
```

## Validation and Error Handling

Customer names and email addresses are required, email values must be valid, and email addresses must be unique. Invalid requests return `400 Bad Request`, missing customers return `404 Not Found`, and duplicate email addresses return `409 Conflict`.

## Testing

Run the project tests with:

```bash
mvn test
```
