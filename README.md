# 📅 Online Appointment Booking API

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.8-red.svg)](https://maven.apache.org/)

A robust and professional RESTful API for managing online appointment bookings. Built with **Spring Boot 3**, **Spring Data JPA**, and **MySQL**, this project demonstrates clean architecture, comprehensive exception handling, and industry-standard coding practices.

---

## 🚀 Features

*   **CRUD Operations**: Create, Read, Update, and Delete appointments.
*   **Data Validation**: Robust validation using Jakarta Validation API (e.g., future dates, required fields).
*   **Global Exception Handling**: Centralized error handling with `@ControllerAdvice` for consistent JSON error responses.
*   **DTO Pattern**: Separation of concerns using Data Transfer Objects.
*   **JPA/Hibernate**: Efficient database interaction using Spring Data JPA.
*   **JavaDocs**: Fully documented code for better maintainability.

---

## 🛠️ Tech Stack

*   **Language**: Java 17+
*   **Framework**: Spring Boot 3.2.3
*   **Database**: MySQL
*   **Persistence**: Spring Data JPA (Hibernate)
*   **Build Tool**: Maven
*   **Utilities**: Lombok (for boilerplate reduction), Spring Boot DevTools

---

## 📂 Project Structure

```text
src/main/java/com/example/appointment/
├── controller/          # REST Controllers (API Layer)
├── service/             # Business Logic Layer
│   └── impl/            # Service Implementation
├── repository/          # Data Access Layer (JPA Repositories)
├── model/               # JPA Entities
├── dto/                 # Data Transfer Objects
├── exception/           # Custom Exceptions & Global Handler
└── config/              # Configuration classes
```

---

## ⚙️ Getting Started

### Prerequisites

*   **Java Development Kit (JDK) 17** or higher
*   **Maven** 3.8+
*   **MySQL Server**

### Database Setup

1.  Open your MySQL client/terminal.
2.  Create the database:
    ```sql
    CREATE DATABASE appointment_db;
    ```

### Configuration

1.  Navigate to `src/main/resources/application.properties`.
2.  Update the database credentials if yours differ from the defaults:

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/appointment_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    spring.datasource.username=YOUR_USERNAME  # Default: root
    spring.datasource.password=YOUR_PASSWORD  # Default: root
    ```

### Installation & Running

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/yourusername/appointment-booking-api.git
    cd appointment-booking-api
    ```

2.  **Build the project:**
    ```bash
    mvn clean install
    ```

3.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```

The API will be available at `http://localhost:8080`.

---

## 📖 API Documentation

### Base URL: `/api/appointments`

#### 1. Create a New Appointment
*   **Endpoint:** `POST /api/appointments`
*   **Description:** Schedules a new appointment.
*   **Request Body:**
    ```json
    {
      "customerName": "Alice Smith",
      "serviceType": "General Consultation",
      "appointmentDate": "2026-12-15T14:30:00",
      "notes": "First time patient"
    }
    ```
*   **Response (201 Created):**
    ```json
    {
      "id": 1,
      "customerName": "Alice Smith",
      "serviceType": "General Consultation",
      "appointmentDate": "2026-12-15T14:30:00",
      "status": "Scheduled",
      "notes": "First time patient"
    }
    ```

#### 2. Get All Appointments
*   **Endpoint:** `GET /api/appointments`
*   **Description:** Retrieves a list of all appointments.
*   **Response (200 OK):**
    ```json
    [
      {
        "id": 1,
        "customerName": "Alice Smith",
        ...
      },
      {
        "id": 2,
        "customerName": "Bob Jones",
        ...
      }
    ]
    ```

#### 3. Get Appointment by ID
*   **Endpoint:** `GET /api/appointments/{id}`
*   **Description:** Retrieves details of a specific appointment.
*   **Response (200 OK):**
    ```json
    {
      "id": 1,
      "customerName": "Alice Smith",
      "serviceType": "General Consultation",
      "appointmentDate": "2026-12-15T14:30:00",
      "status": "Scheduled",
      "notes": "First time patient"
    }
    ```
*   **Error Response (404 Not Found):**
    ```json
    {
      "timestamp": "2026-03-06T10:00:00",
      "message": "Appointment not found with id: 99",
      "details": "uri=/api/appointments/99"
    }
    ```

#### 4. Update Appointment
*   **Endpoint:** `PUT /api/appointments/{id}`
*   **Description:** Updates details of an existing appointment.
*   **Request Body:**
    ```json
    {
      "customerName": "Alice Smith",
      "serviceType": "Follow-up",
      "appointmentDate": "2026-12-20T09:00:00",
      "status": "Rescheduled",
      "notes": "Changed from consultation to follow-up"
    }
    ```
*   **Response (200 OK):** Returns the updated appointment object.

#### 5. Cancel/Delete Appointment
*   **Endpoint:** `DELETE /api/appointments/{id}`
*   **Description:** Removes an appointment from the system.
*   **Response (204 No Content):** Empty body.

---

## 🧪 Testing

To run the unit and integration tests (if added in the future):

```bash
mvn test
```

---

## 🤝 Contributing

1.  Fork the project.
2.  Create your feature branch (`git checkout -b feature/AmazingFeature`).
3.  Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4.  Push to the branch (`git push origin feature/AmazingFeature`).
5.  Open a Pull Request.

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

---

**Author:** [Your Name]
