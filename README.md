# Slot Booking Management System

## 1. Project Overview

The Slot Booking Management System is a Spring Boot application that allows users to book available time slots and managers to manage slot availability.

The application uses JWT authentication and MongoDB for secure authentication and data storage.

## 2. Technologies Used

- Java 21
- Spring Boot 3.4.12
- Spring Security
- JWT Authentication
- MongoDB Atlas
- Maven
- Swagger UI
- REST API

## 3. User Roles

### USER
- Register and log in.
- View available slots.
- Book available slots.
- View personal booking history.
- Cancel their own bookings.

### MANAGER
- Log in.
- Create new slots.
- View all bookings.
- Block and unblock slots.

## 4. Main Features

- JWT-based authentication.
- Role-based authorization.
- Secure password encryption.
- MongoDB database integration.
- Slot availability management.
- Booking and cancellation.
- Prevention of overlapping slots.
- Prevention of duplicate confirmed bookings.
- REST API documentation using Swagger.

## 5. API Endpoints

### Authentication Controller

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | User login |

### Slot Controller

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/slots` | View available slots (logged in) |
| GET | `/api/slots/all` | View all slots, including blocked and booked (MANAGER) |
| POST | `/api/slots` | Create a slot (MANAGER) |
| PATCH | `/api/slots/{id}/availability` | Block or unblock a slot (MANAGER) |

### Booking Controller

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/bookings/{slotId}` | Book a slot (USER) |
| PATCH | `/api/bookings/{bookingId}/cancel` | Cancel own booking |
| GET | `/api/bookings` | View all bookings (MANAGER) |
| GET | `/api/bookings/my` | View personal booking history (USER) |

## 6. Database

Database: MongoDB Atlas

Main collections:
- users
- slots
- bookings

### users
| Field | Type | Notes |
|---|---|---|
| _id | ObjectId | Primary key |
| name | String | |
| email | String | Unique, lowercase |
| password | String | BCrypt hash |
| role | String | `USER` or `MANAGER` |

### slots
| Field | Type | Notes |
|---|---|---|
| _id | ObjectId | Primary key |
| title | String | |
| startTime | Date | |
| endTime | Date | Must be after startTime; slots cannot overlap |
| active | Boolean | `false` means blocked |
| createdBy | String | Manager's email |

### bookings
| Field | Type | Notes |
|---|---|---|
| _id | ObjectId | Primary key |
| slotId | String | References `slots._id` |
| userId | String | User's email (`users.email`) |
| bookedAt | Date | |
| status | String | `CONFIRMED` or `CANCELLED` |

A slot can have only one `CONFIRMED` booking.

Sensitive database credentials are configured using environment variables.

## 7. Project Structure

```text
backend/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/slotbooking/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── dto/
│       │       ├── exception/
│       │       ├── model/
│       │       ├── repository/
│       │       ├── security/
│       │       └── service/
│       └── resources/
│           └── application.properties
├── .gitignore
├── pom.xml
└── README.md
```

## 8. How to Run the Project

### Prerequisites
- Java 21
- Maven
- MongoDB Atlas account

### Step 1: Clone the repository

```bash
git clone https://github.com/Deepak-R-K-12/Slot-Booking-Management-System.git
```

### Step 2: Navigate to backend

```bash
cd Slot-Booking-Management-System/backend
```

### Step 3: Configure environment variables

Set the following variables before starting the application:

- `MONGODB_URI` – MongoDB Atlas connection string.
- `JWT_SECRET` – A secure random JWT signing secret.
- `MANAGER_EMAIL` and `MANAGER_PASSWORD` – create the first MANAGER account at startup.
- `FRONTEND_URL` – allowed frontend origin (optional; default `http://localhost:3000`).
- `APP_TIME_ZONE` – time zone for slot times (optional; default `Asia/Kolkata`).
- `JWT_EXPIRATION_MS` – JWT expiration time in milliseconds (optional; default is 86400000).

Do not upload database credentials or JWT secrets to GitHub.

### Step 4: Run the application

```bash
mvn clean install
mvn spring-boot:run
```

The backend runs on:

`http://localhost:8080`

## 9. Swagger API Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

Use Swagger UI to test registration, login, slot management, and booking APIs.

For protected endpoints, authorize using the JWT token returned by the login API.

## 10. Conclusion

The Slot Booking Management System provides a secure and efficient way to manage time slots and bookings. It uses Spring Boot, Spring Security, JWT, and MongoDB to provide authentication, role-based access, and reliable data persistence.

**Project Type:** Full Stack Development Assignment – Backend


## 11. Live Links

- **Backend API:** https://slot-booking-management-system.onrender.com
- **Swagger UI:** https://slot-booking-management-system.onrender.com/swagger-ui/index.html

The backend runs on Render's free plan, so the first request after idle time may take about a minute.
## 12. Live Links

- **Frontend:** https://slot-booking-management-frontend.vercel.app
- **Backend API:** https://slot-booking-management-system.onrender.com
- **Swagger UI:** https://slot-booking-management-system.onrender.com/swagger-ui/index.html

## 13. Repositories

- **Backend:** https://github.com/Deepak-R-K-12/Slot-Booking-Management-System
- **Frontend:** https://github.com/Deepak-R-K-12/Slot-Booking-Management-Frontend

The backend runs on a free plan, so the first request after idle time may take about a minute.