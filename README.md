# CineBook Pro 🎬

A full-stack movie ticket booking application built with Spring Boot (backend) and vanilla HTML/CSS/JS (frontend).

---

## 📁 Project Structure

```
cinebook/
├── pom.xml
└── src/
    └── main/
        ├── java/com/cinebook/
        │   ├── CineBookApplication.java       ← Main entry point
        │   ├── model/
        │   │   ├── Movie.java
        │   │   └── Booking.java
        │   ├── repository/
        │   │   ├── MovieRepository.java
        │   │   └── BookingRepository.java
        │   ├── service/
        │   │   ├── MovieService.java
        │   │   └── BookingService.java
        │   └── controller/
        │       ├── MovieController.java
        │       └── BookingController.java
        └── resources/
            ├── application.properties
            └── static/
                └── index.html                 ← Frontend
```

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps

1. **Navigate to project folder:**
   ```bash
   cd cinebook
   ```

2. **Build & Run:**
   ```bash
   mvn spring-boot:run
   ```

3. **Open in browser:**
   ```
   http://localhost:8080
   ```

4. **H2 Database Console** (optional):
   ```
   http://localhost:8080/h2-console
   JDBC URL: jdbc:h2:mem:cinebookdb
   Username: sa
   Password: (leave empty)
   ```

---

## 🎯 Features

- **Login** — username, password, and mobile number
- **Movie Listing** — filter by language (Tamil, Hindi, English, Malayalam, Telugu)
- **Search** — search movies by title
- **Seat Selection** — interactive seat map (5 rows × 8 seats)
- **Payment Gateway** — validate entered amount against ticket total
- **Ticket Generation** — barcode, seat details, movie info
- **Download Ticket** — saves as PNG via html2canvas
- **WhatsApp Share** — share booking summary via WhatsApp

---

## 💳 Payment Flow

1. Select a movie → Choose seats → Click **Proceed to Payment**
2. Enter an amount:
   - **Amount ≥ Total** → ✅ Payment confirmed → Ticket generated
   - **Amount < Total** → ❌ Shows remaining amount

---

## 🔌 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/movies` | Get all movies |
| GET | `/api/movies/lang/{lang}` | Filter by language |
| GET | `/api/movies/search?title=X` | Search by title |
| POST | `/api/movies` | Add a movie |
| POST | `/api/bookings` | Create a booking |
| POST | `/api/bookings/{id}/payment` | Process payment |
| GET | `/api/bookings/{id}` | Get booking by ID |

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Spring Boot 3.2, Spring Data JPA |
| Database | H2 (in-memory) |
| Frontend | HTML5, CSS3, Vanilla JS |
| Icons | Font Awesome 6 |
| Ticket Download | html2canvas |
