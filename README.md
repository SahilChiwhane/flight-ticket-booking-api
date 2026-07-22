# Flight Ticket Booking API

A lightweight, thread-safe Spring Boot REST API for flight ticket bookings with in-memory storage, built following RESTful principles and modern Java 21 features.

---

## 🚀 How to Run the Service

### Prerequisites
* Java 21 or higher
* Maven (or use the included wrapper `./mvnw`)

### Build & Run
1. Open a terminal in the project root directory.
2. Build and run the application:
   ```bash
   ./mvnw clean spring-boot:run
   ```

The server will start on http://localhost:8080.




## 📡 API Endpoints & Example Requests
Base Path: /api/v1

### 1. Get All Available Flights
HTTP Method: GET

URL: /api/v1/flights

Response (200 OK):
```json
[
  {
    "flightNumber": "FL-101",
    "availableSeats": 10,
    "totalSeats": 10
  }
]
```

### 2. Get Flight Details by Flight Number
HTTP Method: GET

URL: /api/v1/flights/FL-101

Response (200 OK):
```json
{
  "flightNumber": "FL-101",
  "availableSeats": 10,
  "totalSeats": 10
}
```

### 3. Create a Booking
HTTP Method: POST

URL: /api/v1/bookings

Header: Content-Type: application/json

Request Body:
```json
{
  "flightNumber": "FL-101",
  "passengerName": "Alice Smith",
  "seatCount": 2
}
```

Response (201 Created):
```json
{
  "bookingId": "b1a2c3d4-...",
  "flightNumber": "FL-101",
  "passengerName": "Alice Smith",
  "seatCount": 2,
  "bookingTime": "2026-05-15T10:30:00"
}
```

## Key HTTP Error Codes
### 400 Bad Request: 
Validation errors or requesting more seats than available.

### 404 Not Found: 
Flight number does not exist.

### 409 Conflict: 
High concurrency seat exhaustion or overbooking prevention trigger.

## 🛠️ Manual Refinements & Fixes (Step 2 Implementation)
The following improvements were applied over the initial AI-generated code:

### Thread Safety & Overbooking Prevention:
Ensured atomic seat availability checks and updates using ConcurrentHashMap combined with explicit synchronized blocks / atomic mutations on individual flight entities to prevent race conditions during concurrent booking requests.

### API Versioning: 
Refactored resource paths to strictly follow /api/v1/* conventions.

### Global Exception Handling: 
Implemented @RestControllerAdvice to convert internal exceptions into structured JSON responses with appropriate HTTP status codes (e.g., 400, 404, 409).

### Integration & Concurrency Testing: 
Added multi-threaded test cases utilizing CountDownLatch to simulate simultaneous bookings and verify that overbooking is strictly prevented under heavy concurrent load.

## 🔮 What Would Be Improved with More Time
### Database Persistence & Locking:
1. Replace in-memory storage with PostgreSQL and Spring Data JPA.
2. Implement Pessimistic or Optimistic Locking (@Version) at the database level to maintain strict consistency across multiple service instances.

### Distributed Locks:
1. Use Redis / Redisson distributed locks to handle concurrency scaling beyond a single application node.

### Idempotency:
1. Implement idempotent API design via X-Idempotency-Key headers to safely retry failed booking network requests without duplicate seat reservations.

### OpenAPI / Swagger Documentation:
1. Integrate springdoc-openapi-starter-webmvc-ui for automatically generated, interactive API documentation.
