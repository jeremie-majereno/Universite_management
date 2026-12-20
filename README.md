# 🎓 University Management System – Backend

A University Management System designed to simplify and centralize academic administration through a digital platform.

This repository contains the **backend application**, developed with Java and Spring Boot. It provides the foundation for managing students, professors, faculties, classes, courses, academic schedules, examinations, and communication within a university.

## 📌 Project Overview

The system is designed around three main user roles:

- **Student:** Access academic information, follow courses, consult grades and schedules, and communicate with professors.
- **Professor:** Manage assigned classes, share educational resources, manage student grades, and communicate with students.
- **Administrator:** Manage the university's academic structure, users, courses, schedules, and examinations.

The goal is to provide a centralized system that improves academic management and facilitates communication between students, professors, and university administration.

## ✨ Main Features

### 👨‍🎓 1. Student Management

- View personal and academic information.
- Access enrolled courses.
- Consult course descriptions and educational resources.
- View grades and academic performance.
- Check class schedules and examination dates.
- Communicate with professors.
- Manage account settings and notification preferences.

### 👨‍🏫 2. Professor Management

- View assigned classes and courses.
- Access student lists.
- Upload, update, and manage educational resources.
- Enter and update student grades.
- Communicate with students individually or by class.
- View teaching schedules.
- Receive academic notifications.

### 🛠️ 3. Administration Management

- Create and manage student accounts.
- Create and manage professor accounts.
- Manage administrator accounts.
- Create and manage faculties.
- Create and manage academic promotions and classes.
- Create and assign courses.
- Assign professors to courses.
- Enroll students in promotions.
- Create and manage academic schedules.
- Manage classrooms and examination schedules.
- Manage user access and permissions.

### 📚 4. Academic Management

- Course management.
- Faculty and promotion management.
- Student enrollment.
- Professor assignments.
- Academic timetable management.
- Examination scheduling.
- Grade management.
- Academic performance tracking.

### 💬 5. Communication System

- Student-professor messaging.
- Class group communication.
- Conversation history.
- Academic notifications and announcements.

## 🧰 Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming language |
| Spring Boot | Backend application framework |
| Spring Data JPA | Database persistence |
| Maven | Dependency management and build automation |
| PostgreSQL / Other database | To be configured according to the project setup |

*The technology list should be adjusted to match the dependencies actually implemented in the repository.*

## 🏗️ Project Structure

The backend is organized around the main responsibilities of the university management system.

The main functional areas include:

- Student Management
- Professor Management
- Administrator Management
- Faculty Management
- Class and Promotion Management
- Course Management
- Schedule Management
- Examination Management
- Grade Management
- Messaging and Notifications

## ⚙️ Getting Started

### Prerequisites

Before running the application, make sure you have installed:

- Java (version compatible with the project configuration).
- Maven.
- A configured database.
- Git.

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/universite_management.git
```

### 2. Navigate to the project directory

```bash
cd universite_management
```

### 3. Configure the database

Configure your database connection in the Spring Boot application configuration file.

For example, update:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/university_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 4. Run the application

Using Maven:

```bash
mvn spring-boot:run
```

Or, if the Maven Wrapper is included:

```bash
./mvnw spring-boot:run
```

The application will start using the configured Spring Boot server settings.

## 🔐 Security

The platform is designed to support role-based access according to the three main user categories:

- STUDENT
- PROFESSOR
- ADMIN

Each role has access to functionalities according to its responsibilities within the university.

## 🎯 Project Objectives

This project aims to:

- Digitize university administrative processes.
- Centralize academic information.
- Simplify student and professor management.
- Improve communication within the university.
- Facilitate academic monitoring and evaluation.
- Provide a structured backend foundation for a university management platform.

## 🚀 Future Improvements

Potential improvements include:

- API documentation using Swagger / OpenAPI.
- Automated testing.
- Enhanced authentication and authorization.
- Notification improvements.
- Performance optimization.
- Deployment and containerization.

## 👨‍💻 Developer

**Backend Development**

Technologies: Java, Spring Boot, and database technologies.

GitHub: [YOUR_GITHUB_USERNAME](https://github.com/YOUR_GITHUB_USERNAME)

---

⭐ If you find this project interesting, feel free to explore the repository and follow its development.

**Note:** This repository contains the backend part of the University Management System. The frontend is not included.