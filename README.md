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

## ⚙️ Setup Instructions

### 1. Create the Database
```sql
CREATE DATABASE health_db;
```

### 2. Configure Database Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/health_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 3. Build & Run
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

## 🔑 Default Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@health.com | admin123 |
| Patient | Register yourself | Your choice |

> The DataSeeder class auto-creates these on first run!

---

## 📄 Pages & URLs

| Page | URL | Access |
|------|-----|--------|
| Home | `/` | Public |
| Register | `/register` | Public |
| Login | `/login` | Public |
| Patient Dashboard | `/dashboard` | Logged-in patients |
| Find Doctors | `/doctors` | Logged-in patients |
| Book Appointment | `/book/{doctorId}` | Logged-in patients |
| My Appointments | `/my-appointments` | Logged-in patients |
| Admin Dashboard | `/admin` | Admin only |
| Admin - Appointments | `/admin/appointments` | Admin only |
| Admin - Doctors | `/admin/doctors` | Admin only |
| Admin - Patients | `/admin/patients` | Admin only |

---

## 🗂️ Project Structure

```
src/main/java/com/health/
├── HealthApplication.java       ← Entry point
├── config/
│   ├── SecurityConfig.java      ← Spring Security setup
│   └── DataSeeder.java          ← Auto-creates admin + sample doctors
├── model/
│   ├── Patient.java             ← Patient entity
│   ├── Doctor.java              ← Doctor entity
│   └── Appointment.java         ← Appointment entity
├── repository/
│   ├── PatientRepository.java
│   ├── DoctorRepository.java
│   └── AppointmentRepository.java
├── service/
│   ├── PatientService.java
│   ├── DoctorService.java
│   ├── AppointmentService.java
│   └── CustomUserDetailsService.java
└── controller/
    ├── HomeController.java       ← Public pages (home, login, register)
    ├── PatientController.java    ← Patient features
    └── AdminController.java      ← Admin features

src/main/resources/
├── templates/
│   ├── index.html               ← Landing page
│   ├── auth/login.html
│   ├── auth/register.html
│   ├── patient/dashboard.html
│   ├── patient/doctors.html
│   ├── patient/book.html
│   ├── patient/my-appointments.html
│   ├── admin/dashboard.html
│   ├── admin/appointments.html
│   ├── admin/doctors.html
│   └── admin/patients.html
├── static/css/style.css
└── application.properties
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

## 🎯 Resume Description

> *"Developed a full-stack Community Health Appointment System using Java Spring Boot, MySQL, and Thymeleaf. Implemented role-based authentication with Spring Security and BCrypt encryption. Features include patient registration, doctor browsing with search, appointment booking, admin dashboard for managing doctors/appointments, and real-time status tracking. Followed MVC architecture with layered design (Controller → Service → Repository)."*

---

## 🔮 Future Improvements (to stand out more!)

- [ ] Email notifications on appointment confirmation
- [ ] SMS reminders using Twilio API
- [ ] Doctor availability time-slot management
- [ ] PDF appointment receipt download
- [ ] Patient medical history tracking
- [ ] REST API endpoints (for mobile app integration)
- [ ] Deploy on AWS / Heroku

---

Made with ❤️ for community healthcare access.
