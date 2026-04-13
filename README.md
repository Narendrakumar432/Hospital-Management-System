# 🏥 Hospital Management System

A complete, secure **RESTful backend API** built with **Java Spring Boot**, supporting operations such as managing **patients, doctors, appointments**, and **users** with **role-based access control**, **JWT authentication**, and **email notifications**.

---

## 📌 Project Overview

The Hospital Management System (HMS) is a backend web application that allows admins and users to manage hospital operations efficiently. It is built with industry-standard technologies and follows clean architecture principles.

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────┐
│                  Postman / Client                    │
└─────────────────────┬───────────────────────────────┘
                      │ HTTP Request
┌─────────────────────▼───────────────────────────────┐
│         Spring Security + JWT Filter                 │
│         (Validates Bearer Token)                     │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────┐
│                Controller Layer                      │
│   AuthController | PatientController                 │
│   DoctorController | AppointmentController           │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────┐
│                 Service Layer                        │
│   AuthService | PatientService | DoctorService       │
│   AppointmentService | EmailService                  │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────┐
│               Repository Layer                       │
│   UserRepo | PatientRepo | DoctorRepo                │
│   AppointmentRepo (Spring Data JPA)                  │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────┐
│            MySQL Database (hospital_db)              │
│   users | patients | doctors | appointments          │
└─────────────────────────────────────────────────────┘
```

---

## ✨ Features

### 🔐 Authentication & Security
- JWT (JSON Web Token) based authentication
- Role-based access control (ADMIN, DOCTOR, USER)
- Password encryption using BCrypt
- Protected endpoints with Spring Security

### 👤 Patient Management
- Create, Read, Update, Delete patients
- Search patients by name
- Filter patients by disease
- Welcome email on registration

### 👨‍⚕️ Doctor Management
- Create, Read, Update, Delete doctors
- Filter by specialty
- View available doctors
- Welcome email on registration

### 📅 Appointment Management
- Book appointments between patients and doctors
- Cancel and complete appointments
- View appointments by patient or doctor
- View appointments by date
- Duplicate slot detection
- Email confirmation on booking
- Email notification on cancellation

### 📧 Email Notifications
- Welcome email for new patients
- Welcome email for new doctors
- Appointment confirmation email
- Appointment cancellation email

### ⚠️ Exception Handling
- Global exception handler
- Custom exceptions (ResourceNotFoundException, DuplicateEmailException)
- Clean JSON error responses with status and timestamp

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.3.5 | Application framework |
| Spring Security | Authentication & authorization |
| Spring Data JPA | Database ORM |
| Hibernate | JPA implementation |
| MySQL | Relational database |
| JWT (jjwt 0.11.5) | Token-based authentication |
| Java Mail Sender | Email notifications |
| Maven | Build tool |
| Postman | API testing |

---

## 📁 Project Structure

```
hospital-management-system/
├── src/main/java/com/hospital/
│   ├── config/
│   │   ├── SecurityConfig.java
│   │   ├── JwtService.java
│   │   ├── JwtFilter.java
│   │   └── CustomUserDetailsService.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── PatientController.java
│   │   ├── DoctorController.java
│   │   └── AppointmentController.java
│   ├── service/
│   │   ├── AuthService.java
│   │   ├── PatientService.java
│   │   ├── DoctorService.java
│   │   ├── AppointmentService.java
│   │   └── EmailService.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── PatientRepository.java
│   │   ├── DoctorRepository.java
│   │   └── AppointmentRepository.java
│   ├── entity/
│   │   ├── User.java
│   │   ├── Patient.java
│   │   ├── Doctor.java
│   │   └── Appointment.java
│   ├── dto/
│   │   ├── AuthRequest.java
│   │   ├── AuthResponse.java
│   │   ├── PatientRequest.java
│   │   ├── PatientResponse.java
│   │   ├── DoctorRequest.java
│   │   ├── DoctorResponse.java
│   │   ├── AppointmentRequest.java
│   │   └── AppointmentResponse.java
│   ├── enums/
│   │   ├── Role.java
│   │   ├── Disease.java
│   │   ├── Specialty.java
│   │   └── AppointmentStatus.java
│   └── exception/
│       ├── GlobalExceptionHandler.java
│       ├── ResourceNotFoundException.java
│       ├── DuplicateEmailException.java
│       └── ErrorResponse.java
└── src/main/resources/
    └── application.properties
```

---

## 🗄️ Database Schema

### Tables Created Automatically by Hibernate:

**users**
```sql
id | name | email | password | role
```

**patients**
```sql
id | name | email | phone | address | date_of_birth | disease
```

**doctors**
```sql
id | name | email | phone | specialty | experience_years | available
```

**appointments**
```sql
id | patient_id | doctor_id | appointment_date | appointment_time | status | reason | notes
```

### Relationships:
- `appointments.patient_id` → `patients.id` (ManyToOne)
- `appointments.doctor_id` → `doctors.id` (ManyToOne)

---

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+
- Git

### Installation

**1. Clone the repository:**
```bash
git clone https://github.com/YOUR_USERNAME/hospital-management-system.git
cd hospital-management-system
```

**2. Create MySQL database:**
```sql
CREATE DATABASE hospital_db;
```

**3. Configure `application.properties`:**
```properties
spring.application.name=hospital-management-system
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=YOUR_EMAIL@gmail.com
spring.mail.password=YOUR_APP_PASSWORD
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

**4. Run the application:**
```bash
mvn spring-boot:run
```

**5. App runs on:** `http://localhost:8080`

---

## 📋 API Endpoints

### 🔐 Authentication APIs

| Method | URL | Description | Auth Required |
|---|---|---|---|
| POST | `/api/auth/register/admin` | Register as Admin | No |
| POST | `/api/auth/register/user` | Register as User | No |
| POST | `/api/auth/register/doctor` | Register as Doctor | No |
| POST | `/api/auth/login` | Login and get JWT token | No |

### 👤 Patient APIs

| Method | URL | Description | Auth Required |
|---|---|---|---|
| POST | `/api/patients` | Create new patient | Yes |
| GET | `/api/patients` | Get all patients | Yes |
| GET | `/api/patients/{id}` | Get patient by ID | Yes |
| PUT | `/api/patients/{id}` | Update patient | Yes |
| DELETE | `/api/patients/{id}` | Delete patient | Yes |
| GET | `/api/patients/disease/{disease}` | Get patients by disease | Yes |
| GET | `/api/patients/search?name=` | Search patients by name | Yes |

### 👨‍⚕️ Doctor APIs

| Method | URL | Description | Auth Required |
|---|---|---|---|
| POST | `/api/doctors` | Create new doctor | Yes |
| GET | `/api/doctors` | Get all doctors | Yes |
| GET | `/api/doctors/{id}` | Get doctor by ID | Yes |
| PUT | `/api/doctors/{id}` | Update doctor | Yes |
| DELETE | `/api/doctors/{id}` | Delete doctor | Yes |
| GET | `/api/doctors/available` | Get available doctors | Yes |
| GET | `/api/doctors/specialty/{specialty}` | Get doctors by specialty | Yes |

### 📅 Appointment APIs

| Method | URL | Description | Auth Required |
|---|---|---|---|
| POST | `/api/appointments` | Book appointment | Yes |
| GET | `/api/appointments` | Get all appointments | Yes |
| GET | `/api/appointments/{id}` | Get appointment by ID | Yes |
| GET | `/api/appointments/patient/{id}` | Get appointments by patient | Yes |
| GET | `/api/appointments/doctor/{id}` | Get appointments by doctor | Yes |
| GET | `/api/appointments/date/{date}` | Get appointments by date | Yes |
| PUT | `/api/appointments/{id}/cancel` | Cancel appointment | Yes |
| PUT | `/api/appointments/{id}/complete` | Complete appointment | Yes |

---

## 🧪 API Testing with Postman

### Step 1 — Register and Login
```json
POST /api/auth/register/admin
{
    "email": "admin@hospital.com",
    "password": "admin123"
}
```

Response:
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "email": "admin@hospital.com",
    "role": "ROLE_ADMIN"
}
```

### Step 2 — Use Token in All Requests
```
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

### Step 3 — Create Patient
```json
POST /api/patients
{
    "name": "Narendra Kumar",
    "email": "narendra@gmail.com",
    "phone": "9999999999",
    "address": "Bhimavaram, AP",
    "dateOfBirth": "2000-01-15",
    "disease": "DIABETES"
}
```

### Step 4 — Book Appointment
```json
POST /api/appointments
{
    "patientId": 1,
    "doctorId": 1,
    "appointmentDate": "2026-04-20",
    "appointmentTime": "10:00:00",
    "reason": "Regular checkup",
    "notes": "First visit"
}
```

---

## 📧 Email Notifications

Emails are sent automatically for:

| Event | Email Sent To |
|---|---|
| New patient created | Patient email |
| New doctor created | Doctor email |
| Appointment booked | Patient email |
| Appointment cancelled | Patient email |

---

## ⚠️ Error Handling

All errors return clean JSON responses:

```json
{
    "status": 404,
    "message": "Patient not found with id: 99",
    "timestamp": "2026-04-13T09:30:00"
}
```

| Status Code | Meaning |
|---|---|
| 200 | Success |
| 201 | Created |
| 400 | Validation error |
| 403 | Forbidden (no/invalid token) |
| 404 | Resource not found |
| 409 | Duplicate email |
| 500 | Internal server error |

---

## 🔒 Security Flow

```
1. User sends POST /api/auth/login with email + password
2. Server validates credentials
3. Server generates JWT token (valid 24 hours)
4. User includes token in all subsequent requests:
   Authorization: Bearer <token>
5. JWT Filter validates token on every request
6. If valid → request proceeds
7. If invalid → 403 Forbidden
```

---

## 🌟 Enums Used

**Disease:** `CANCER | DIABETES | HYPERTENSION | ASTHMA | HEART_DISEASE | KIDNEY_DISEASE | TUBERCULOSIS | COVID_19 | GENERAL`

**Specialty:** `CARDIOLOGY | NEUROLOGY | PEDIATRICS | ORTHOPEDICS | DERMATOLOGY | INTERNAL_MEDICINE | GENERAL_SURGERY | PSYCHIATRY | GYNECOLOGY | ONCOLOGY`

**Role:** `ROLE_ADMIN | ROLE_USER | ROLE_DOCTOR`

**AppointmentStatus:** `PENDING | CONFIRMED | CANCELLED | COMPLETED`

---

## 👨‍💻 Developer

**Narendra Kumar Panasakarla**
- 🌐 LinkedIn: [linkedin.com/in/narendra-kumar]([https://linkedin.com/in/narendra-kumar](https://www.linkedin.com/in/panasakarla-narendra-kumar-java-developer/))
- 📧 Email: narendrapanasakarla99@gmail.com
- 🐙 GitHub: [github.com/narendra](https://github.com/narendra)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 🙏 Acknowledgements

- Spring Boot Documentation
- Daily Code Buffer YouTube Channel
- Spring Security JWT Implementation Guide
