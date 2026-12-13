# Slot Booking Management System — Backend

Backend-only starter built with Java 21, Spring Boot, Spring Security, JWT, MongoDB and Swagger UI. Frontend is intentionally not included.

## Requirements
- JDK 21
- Maven 3.9+ (or an IDE with Maven support)
- MongoDB running locally, or a MongoDB connection string

## Configuration
Set environment variables before running:
- `MONGODB_URI` — defaults to `mongodb://localhost:27017/slot_booking_db`
- `JWT_SECRET` — replace the development default with a strong secret of at least 32 bytes
- `JWT_EXPIRATION_MS` — defaults to `86400000`

## Run
```bash
mvn spring-boot:run
```
Swagger UI: http://localhost:8080/swagger-ui/index.html
OpenAPI JSON: http://localhost:8080/v3/api-docs

## API overview
| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public; creates USER account |
| POST | `/api/auth/login` | Public |
| GET | `/api/slots` | Public; lists future active slots |
| POST | `/api/slots` | MANAGER |
| PATCH | `/api/slots/{id}/availability?active=true` | MANAGER |
| POST | `/api/bookings/{slotId}` | Authenticated user |
| GET | `/api/bookings/my` | Authenticated user |
| PATCH | `/api/bookings/{bookingId}/cancel` | Booking owner |

## Swagger testing
1. Start the application and open Swagger UI.
2. Register a user through `/api/auth/register`.
3. Copy the returned JWT.
4. Select **Authorize** and enter `Bearer <your-token>` (if the UI asks for the raw token, paste only the token).
5. Use the secured endpoints. Public registration always assigns `USER`; never accept a role from the public registration payload.

## Manager account
There is deliberately no public manager self-registration endpoint. Create/promote a manager through a controlled administrative process in MongoDB or a future admin-only provisioning feature. Do not expose manager promotion to ordinary users.

## Git branches
This project is prepared for three branches: `main`, `development`, and `features`. Use `features` for feature work, merge into `development` after testing, then merge tested releases into `main`.

## Important implementation note
This is an initial working scaffold, not yet production-hardened. The booking service checks slot occupancy and a user's overlapping bookings, but concurrent requests can still race without an atomic reservation strategy/transaction or database-level locking. Add concurrency-safe booking before production deployment. Add integration tests, audit logging, pagination, and stronger error responses before final submission.
