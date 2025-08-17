
# Clothing Backend - Starter

This is a Spring Boot starter backend for the clothing shop. It includes:
- Product API (list, add, delete)
- Simple Cart model stored in database (demo)
- Checkout endpoints that integrate with PayPal (server-side create/capture using WebClient)
- PostgreSQL configuration (edit application.yml or set env vars)

## Run locally
1. Ensure PostgreSQL is running and create a database.
2. Set environment variables or edit `src/main/resources/application.yml`.
3. Build & run:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```

## PayPal sandbox
Set `PAYPAL_CLIENT_ID` and `PAYPAL_CLIENT_SECRET` env vars (or edit application.yml) for sandbox testing.
