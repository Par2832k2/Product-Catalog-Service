# Design

## Techs used
* Language - Kotlin
* Framework - Ktor
* Database - PostgreSQL
* ORM - Exposed
* Connection Pooling - HikariCP

## Sequence Flow diagram:
Client -> API request (GET Products or POST discount) -> Application.kt -> ProductRouting.kt -> ProductService -> ProductRepository -> Database (PostgreSQL) 

and the response flows back in the reverse order.

## Concurrency 
* Each write operation (POST "/product/{id}/discount") runs inside a database transaction.
* Uses HikariCP for efficient database connection pooling and concurrent access.


## Sequence Diagrams
1. GET "/products?country={country}"
```mermaid
sequenceDiagram
Client->>API: GET /products
API->>DB: Fetch products + discounts
DB-->>API: Rows
API-->>Client: Product list
```

2. POST "/product/{Id}/discount"
```mermaid
sequenceDiagram
Client->>API: PUT /products/{id}/discount
API->>DB: Tx + lock product
API->>DB: Insert discount (idempotent)
DB-->>API: Commit
API-->>Client: Success
```