# 🛒 SpringBoot4 DEMO REST Client
Product Service & REST Client is a Spring Boot 4 application suite. product-service provides REST APIs 
to manage products with CRUD operations and H2 database support. product-rest-client demonstrates the 
new Spring @HttpExchange client for consuming these APIs, replacing traditional RestTemplate with modern, 
type-safe HTTP calls.

[![Java](https://img.shields.io/badge/Java-21+-blue.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4-green.svg)](https://spring.io/projects/spring-boot)

This repository contains two Spring Boot 4 projects:

1. **product-service** – A RESTful service managing products.
2. **product-rest-client** – A Spring WebService client using Spring `@HttpExchange` annotations to interact with `product-service`.

---

## Table of Contents

- [Technologies](#technologies)
- [Modules](#modules)
- [Running the Projects](#running-the-projects)
- [API Endpoints](#api-endpoints)
- [H2 Database Console](#h2-database-console)
- [Usage Examples](#usage-examples)
- [Architecture Diagram](#architecture-diagram)
- [Notes](#notes)

---

## Technologies

- Java 21+
- Spring Boot 4
- Spring Data JPA
- H2 in-memory database (development)
- Lombok
- Maven

---

## Modules

### 1. Product Service (`product-service`)

- **Entity:** `Product`
- **Repository:** `ProductRepository`
- **Service:** `ProductService`
- **Controller:** `ProductController`

**Features:**

- Add multiple products
- Fetch all products
- Fetch products by category

**Sample Product:**

```json
{
  "id": 1,
  "name": "Terracotta Plant Pot",
  "description": "Eco-friendly clay pot",
  "price": 985.55,
  "category": "Home & Garden"
}
````

---

### 2. Product REST Client (`product-rest-client`)

* **Client Interface:** `ProductClient`
* **Controller:** `ProductClientController`
* **Configuration:** `HttpClientsConfig`

**Features:**

* Calls `product-service` endpoints without `RestTemplate`
* Supports POST, GET, and category-specific GET requests
* Uses **records** for DTOs

---

## Running the Projects

### Prerequisites

* JDK 21+
* Maven
* (Optional) Postman or curl for testing APIs

### Steps

1. Start **product-service**:

```bash
cd product-service
mvn spring-boot:run
```

* Default port: `9090`

2. Start **product-rest-client**:

```bash
cd product-rest-client
mvn spring-boot:run
```

* Default port: `8080`

---

## API Endpoints

### Product Service

| Method | Endpoint               | Description              |
| ------ | ---------------------- | ------------------------ |
| POST   | `/products`            | Add multiple products    |
| GET    | `/products`            | Get all products         |
| GET    | `/products/{category}` | Get products by category |

### Product REST Client

| Method | Endpoint                      | Description                         |
| ------ | ----------------------------- | ----------------------------------- |
| POST   | `/products/client`            | Add multiple products via client    |
| GET    | `/products/client`            | Get all products via client         |
| GET    | `/products/client/{category}` | Get products by category via client |

---

## H2 Database Console

* **URL:** `http://localhost:9090/h2-console`
* **JDBC URL:** `jdbc:h2:mem:testdb`
* **Username:** `sa`
* **Password:** *(empty)*

---

## Usage Examples

### Add Products

```bash
POST http://localhost:8080/products/client
Content-Type: application/json

[
  {
    "id": 11,
    "name": "Nexus",
    "description": "New Book by Yuval Noval Harari",
    "price": 400.00,
    "category": "Book"
  },
  {
    "id": 12,
    "name": "Reynolds Pen",
    "description": "Pen for writing fast",
    "price": 100.00,
    "category": "Pen"
  }
]
```

### Get All Products

```bash
GET http://localhost:8080/products/client
```

### Get Products By Category

```bash
GET http://localhost:8080/products/client/Pen
```

---

## Architecture Diagram

```text
+--------------------+        HTTP        +----------------------+
|                    | ----------------> |                      |
|  product-rest-client|                   |   product-service    |
|  (8080)             | <---------------- |   (9090)             |
|                    |        JSON       |                      |
+--------------------+                   +----------------------+
```

---

## Notes

* The REST client uses Spring 4 `@HttpExchange` style interfaces instead of `RestTemplate`.
* `Product` DTO in client is implemented as a **Java record** for immutability.
* H2 in-memory database is used for simplicity. For production, configure MySQL or another RDBMS.
* Lombok annotations (`@Data`, `@Builder`, etc.) are used to reduce boilerplate code.
