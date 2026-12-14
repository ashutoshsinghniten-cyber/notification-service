# notification-service

Customer notification dispatch for the ACME Order Platform.
Receives send requests from order-service and reads customer contact details from **customer-service** over REST.

- **Port:** 8083  **Schema:** `notification_db`  **Stack:** Spring Boot 3.2.5 / Java 17 / MySQL 8
- **API (v1):** `POST /api/v1/notifications/send`, `GET /{id}`, `GET /customer/{customerId}`

## Config
`CUSTOMER_SERVICE_URL` (default http://localhost:8081)

## Run
```bash
mvn spring-boot:run
```
