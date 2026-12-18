# 🚀 DevLearn – Developer Learning Platform

**DevLearn** is a full-stack web application designed to help developers learn, organize and track their technical learning journey. It provides a centralized platform for accessing courses, exploring topic-wise notes, attempting quizzes, bookmarking learning materials and tracking lesson progress.

The application uses **Spring Boot** for backend development, **React.js** for the frontend and **MySQL** for data storage, with secure authentication and authorization using Spring Security and JWT.

---
Sign Up Page
<img width="930" height="431" alt="Screenshot 2026-12-17 200546" src="https://github.com/user-attachments/assets/64ebfede-5946-45d5-8d03-5e025a212f15" />

Home Page
<img width="944" height="425" alt="Screenshot 2026-12-17 200156" src="https://github.com/user-attachments/assets/d8837637-7c0f-40ad-baeb-80ba295cd322" />

Course Page
<img width="925" height="418" alt="Screenshot 2026-12-17 200226" src="https://github.com/user-attachments/assets/0ea33c00-fee7-4c97-a70e-ac14ad60057c" />

Learning Tracker Page
<img width="937" height="431" alt="Screenshot 2026-12-17 200245" src="https://github.com/user-attachments/assets/4aa2567a-569e-477f-bd2c-667b9a87da28" />

Quiz Page
<img width="844" height="434" alt="Screenshot 2026-12-17 200440" src="https://github.com/user-attachments/assets/6d180aaf-5c07-40a2-a208-645baf195cdc" />

Quiz History Page
<img width="944" height="434" alt="Screenshot 2026-12-17 200514" src="https://github.com/user-attachments/assets/0bff88af-ca56-4b43-a824-df33db76fbd3" />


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

- GitHub: [GitHub Profile](https://github.com/Ansh-Ks18)
---

⭐ If you find this project interesting, consider giving it a star!
