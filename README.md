# 🏥 HealthConnect — Community Health Appointment System

A full-stack Spring Boot web application that allows patients to book free appointments at community clinics.

---

## 🚀 Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 17 + Spring Boot 3.2 |
| Security | Spring Security (BCrypt passwords) |
| Database | MySQL + Spring Data JPA (Hibernate) |
| Frontend | Thymeleaf + HTML/CSS |
| Build Tool | Maven |

---

## 📋 Prerequisites

Make sure these are installed:
- Java 17+  → `java -version`
- Maven 3.8+ → `mvn -version`
- MySQL 8.0+ → Running on port 3306

---


### 1. Build & Run
```bash
# Navigate to project folder
cd health-appointment

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### 4. Open in Browser
```
http://localhost:8080
```



---

## ✨ Features

### For Patients
- ✅ Register & Login securely
- ✅ Browse doctors by specialization
- ✅ Search doctors by specialty
- ✅ Book appointments with date/time/reason
- ✅ View all appointments with status
- ✅ Cancel pending/confirmed appointments
- ✅ Dashboard with stats

### For Admins
- ✅ View all appointments across the platform
- ✅ Confirm / Complete / Cancel any appointment
- ✅ Add new doctors to the system
- ✅ Deactivate doctors
- ✅ View all registered patients
- ✅ Dashboard with platform statistics

---


