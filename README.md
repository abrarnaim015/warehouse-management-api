# Warehouse Management API

RESTful backend API for a simple warehouse management system. It manages items, their variants, inventory levels, and order processing while preventing sales when stock is insufficient.

## Technology Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- PostgreSQL
- Lombok
- MapStruct
- Spring Validation
- Springdoc OpenAPI (Swagger)

## Architecture

Simplified Clean Architecture layering:

Controller → Service → Repository → Database

DTOs + MapStruct mappers are used so controllers never return entities directly.

## How to Run (Local)

1) Install PostgreSQL locally.

2) Create a database named `warehouse_db` (example):

```bash
createdb warehouse_db
```

3) Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Application runs on `http://localhost:8080`.

Swagger UI is available at `http://localhost:8080/swagger-ui.html`.

## API Overview

Base path: `/api`

### Items

- `POST /api/items` Create item
- `GET /api/items` List items
- `GET /api/items/{id}` Get item
- `PUT /api/items/{id}` Update item
- `DELETE /api/items/{id}` Delete item

### Variants

- `POST /api/variants` Create variant
- `GET /api/variants` List variants
- `GET /api/variants/{id}` Get variant
- `PUT /api/variants/{id}` Update variant
- `DELETE /api/variants/{id}` Delete variant

### Inventory

- `GET /api/inventory/{variantId}` Get inventory for a variant
- `PUT /api/inventory/{variantId}` Update inventory stock

### Orders

- `POST /api/orders` Create order (validates and reduces inventory stock)
- `GET /api/orders` List orders
- `GET /api/orders/{id}` Get order details

## Example Requests

Create an item:

```bash
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{"name":"T-Shirt","description":"Basic tee"}'
```

Create a variant (creates inventory with stock `0`):

```bash
curl -X POST http://localhost:8080/api/variants \
  -H "Content-Type: application/json" \
  -d '{"itemId":1,"name":"Size M","sku":"TSHIRT-M","price":100.00}'
```

Set inventory stock:

```bash
curl -X PUT http://localhost:8080/api/inventory/1 \
  -H "Content-Type: application/json" \
  -d '{"stockQuantity":10}'
```

Create an order:

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"items":[{"variantId":1,"quantity":2}]}'
```

## Design Decisions

- Order creation is `@Transactional` so inventory reduction and order persistence are consistent.
- Variant creation automatically creates an inventory record with stock `0` (stock updates happen via the inventory API).
- Structured JSON error responses are returned from a global `@ControllerAdvice`.

## Assumptions

- Java 17 is installed and available on `PATH`.
- `spring.jpa.hibernate.ddl-auto=update` is enabled for quick startup without manual migrations.
- An out-of-stock attempt returns HTTP `409 Conflict`.
