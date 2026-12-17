# 🚀 DevLearn – Developer Learning Platform

**DevLearn** is a full-stack web application designed to help developers learn, organize and track their technical learning journey. It provides a centralized platform for accessing courses, exploring topic-wise notes, attempting quizzes, bookmarking learning materials and tracking lesson progress.

The application uses **Spring Boot** for backend development, **React.js** for the frontend and **MySQL** for data storage, with secure authentication and authorization using Spring Security and JWT.

---

## ✨ Features

- **Course Management:** Explore and manage available learning courses.
- **Learning Content:** Access organized learning materials and topic-wise notes.
- **Quizzes:** Attempt quizzes to evaluate technical knowledge.
- **Bookmarks:** Save important learning content for quick access.
- **Progress Tracking:** Track lesson completion and learning progress.
- **Secure Authentication:** User authentication and authorization using Spring Security and JWT.
- **RESTful APIs:** Backend APIs for communication between frontend and backend.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend application development |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| Hibernate / JPA | ORM and database operations |
| MySQL | Relational database |
| React.js | Frontend development |
| REST APIs | Frontend-backend communication |

---

## 🏗️ Application Architecture

The application follows a layered backend structure to separate responsibilities and improve maintainability.

```text
              React.js Frontend
                     |
                     | HTTP Requests / JSON
                     |
              Spring Boot Backend
                     |
              Spring Security
                     |
                 Controller
                     |
                  Service
                     |
                 Repository
                     |
                Hibernate/JPA
                     |
                  MySQL
```

---

## 📂 Core Modules

| Module | Description |
|---|---|
| Course Module | Manages courses and learning content |
| Notes Module | Organizes topic-wise notes |
| Quiz Module | Supports knowledge assessment |
| Bookmark Module | Saves important learning resources |
| Progress Module | Tracks lesson completion |
| Authentication Module | Handles secure user access |

---

## ⚙️ Getting Started

### Prerequisites

Make sure you have the following installed:

- Java JDK
- Maven
- Node.js and npm
- MySQL
- Git

### 1. Clone the Repository

```bash
git clone <YOUR_REPOSITORY_URL>
cd DevLearn
```

### 2. Configure the Database

Create a MySQL database and configure the database connection in the Spring Boot application's `application.properties` file.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run the Backend

Navigate to the backend project directory and run:

```bash
mvn spring-boot:run
```

### 4. Run the Frontend

Navigate to the React frontend directory:

```bash
npm install
npm start
```

*Note: Update the commands and configuration according to your actual project structure and React setup.*

---

## 🔐 Security

DevLearn uses Spring Security and JSON Web Tokens (JWT) to support authentication and authorization, helping protect application resources and control access to secured APIs.

---

## 🎯 Project Objective

The objective of DevLearn is to provide developers with a structured learning environment where they can access technical resources, assess their knowledge and monitor their learning progress through a single platform.

---

## 👨‍💻 Developer

**Anshu Kumar**

- GitHub: [Your GitHub Profile](https://github.com/Ansh-Ks18)
---

⭐ If you find this project interesting, consider giving it a star!
