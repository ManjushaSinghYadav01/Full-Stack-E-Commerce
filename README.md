# Full-Stack E-Commerce Microservices

A Spring Boot microservices project containing five independent services. Each service is a standalone Spring Boot application with its own JPA/H2 database and REST API.

## Services Overview

| Service | Port | Database | Responsibility |
| :--- | :---: | :--- | :--- |
| **User** | `8081` | `userdb` | Store user profiles |
| **Product** | `8082` | `productdb` | Manage products and inventory |
| **Cart** | `8083` | `cartdb` | Manage user cart items |
| **Order** | `8084` | `orderdb` | Checkout and store orders |
| **Auth** | `8085` | `authdb` | Registration and login |

## Architecture & Communication

* **Inter-Service Communication:** Services communicate synchronously using **Spring Cloud OpenFeign**.
* **Database Per Service:** Each microservice manages its own isolated **H2** database via **Spring Data JPA**.
* **Current Scope:** Implemented without an API Gateway, Eureka service discovery, Kafka event streaming, or distributed transactions.



### 1. Registration

`POST http://localhost:8085/api/auth/register`

The request flows through `AuthController` → `AuthServiceImpl`, which executes the following steps:

1. Checks whether the email already exists in `authdb`.
2. Calls `UserClient.createUser(...)` via OpenFeign, sending a `POST /api/users` request to the **User** service (`8081`).
3. Saves a BCrypt-encoded password in the **Auth** service credential table (`authdb`).
4. Returns a successful registration response.

> **Note:** No authentication token is issued during registration.

### 2. Login

`POST http://localhost:8085/api/auth/login`

The **Auth** service (`8085`) executes the following steps:

1. Searches for the credential record by email in `authdb`.
2. Validates the password using `BCryptPasswordEncoder.matches(...)`.
3. Returns `"Login successful"` along with the user's email.

> **Note:** The response returns only a confirmation message and email—no JWT or session token is generated yet.
### 3. Product Management

`GET / POST / PUT / DELETE http://localhost:8082/api/products`

The **Product** service (`8082`) provides full CRUD operations (create, list, retrieve, update, and delete) for catalog items.

* **Product Fields:**
  * `id`
  * `name`
  * `description`
  * `price`
  * `stock`
* **Inter-Service Usage:** The **Cart** service retrieves product details and validates stock through an OpenFeign call to this service.

* ### 4. Cart Management

`POST / PUT / GET / DELETE http://localhost:8083/api/cart`

When adding or updating items in the cart, the **Cart** service communicates synchronously with the **Product** service (`8082`) via OpenFeign to validate inventory and fetch current pricing:

* **Stock & Quantity Validation:**
  * Verifies that the requested quantity does not exceed available product stock.
  * Verifies that the combined quantity (existing cart quantity + newly requested quantity) does not exceed available stock.
  * Ensures any quantity used for cart updates is at least `1`.
* **Data Persistence vs. Dynamic Response:**
  * Persists only `userId`, `productId`, and `quantity` in `cartdb`.
  * Fetches the product name and unit price dynamically from the **Product** service (`8082`) to calculate item subtotals when building the API response.
 
* ### 5. Checkout

`POST http://localhost:8084/api/orders/checkout`

During checkout, the **Order** service executes the following steps:

1. Calls the **User** service (`8081`) via OpenFeign to verify that the user exists.
2. Calls the **Cart** service (`8083`) to retrieve the user's active cart.
3. Rejects the checkout request if the cart is empty.
4. Calculates the order total from the cart item subtotals.
5. Saves the order record in `orderdb` with status `CREATED`.
6. Calls the **Cart** service to clear the user's cart.

> **Current Limitations:** The checkout flow saves only the order summary (not individual order line items) and does not decrement product stock or process payments.
 
## API Documentation (Swagger / OpenAPI)

Each service uses **Springdoc OpenAPI** to auto-generate interactive Swagger UI documentation using controller-level annotations:

* `@Tag` — Groups endpoints by controller/domain in Swagger UI.
* `@Operation` / `@Operation(summary = ...)` — Provides short descriptions for individual API endpoints.

> **Note:** No global `OpenAPI` `@Bean` configuration is defined yet, so Swagger UI uses Springdoc's default top-level API title and version metadata. 
