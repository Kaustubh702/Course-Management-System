# Course Management System

The **Course Management System** is a full-stack web application designed to simplify the management of courses, students, and enrollments.  
It provides a user-friendly interface for students to register and log in, browse available courses, and enroll in them.  

- **Backend:** Developed using **Spring Boot** with **REST APIs**, integrated with **PostgreSQL** for persistent storage. The backend handles all business logic, including course management, student authentication, and enrollment processing.  
- **Frontend:** Built with **HTML, CSS, and JavaScript**, providing a clean and responsive interface that interacts with the backend APIs. Users can perform actions such as viewing courses, registering students, and enrolling in courses seamlessly.  

This project demonstrates a complete client-server architecture with database integration, making it ideal for learning **full-stack development, REST API design, and database operations**.

## Table of Contents
1. [Features](#features)
2. [Architecture](#architecture)
3. [API Endpoints](#api-endpoints)
4. [Screenshots](#screenshots)
5. [Installation](#installation)
---

## Features
- REST APIs for managing courses, students, and enrollments
- Frontend interface with basic HTML/CSS/JS
- PostgreSQL database integration
- Cross-Origin enabled for frontend-backend communication

---

## Architecture
The project follows a **layered architecture**:
- **Controller Layer:** Handles HTTP requests (CourseController, StudentController, EnrollementController)  
- **Service Layer:** Contains business logic (CourseService, StudentService, EnrollementService)  
- **Repository Layer:** Manages database operations (CourseRepo, StudentRepo, EnrollementRepo)  
- **Model Layer:** Represents database entities (Course, Student, Enrollement)  
- **Database:** PostgreSQL stores all persistent data  

This separation ensures clean, maintainable, and scalable code.


### Backend
- Spring Boot for REST APIs
- Controllers: CourseController, StudentController, EnrollementController
- Services: CourseService, StudentService, EnrollementService
- Repositories: CourseRepo, StudentRepo, EnrollementRepo
- Entities: Course, Student, Enrollement
- Database: PostgreSQL

### Frontend
- index.html, style.css, script.js
- Connects to backend REST APIs using fetch/AJAX

---

## API Endpoints
POST /course/create  
GET /course/allCourses  
GET /course/{name}  
POST /students/register  
POST /students/login  
POST /Enrollement/create  

## Screenshots

### Step 1: User Registration
User can register by providing name, email, and password.  
<img width="1920" height="535" alt="Course-1" src="https://github.com/user-attachments/assets/b8f3502b-1564-408c-9bd1-5152f5499cf8" />
<img width="1920" height="732" alt="Capture-2" src="https://github.com/user-attachments/assets/cc459412-58f7-4e93-abcc-766d2909124d" />

### Step 2: User Login
After registering, the user can log in using their email and password.  
<img width="1920" height="629" alt="Course-3" src="https://github.com/user-attachments/assets/c39137c6-57f0-43a9-89a8-4b86c4fe5c12" />

### Step 3: View Available Courses
After logging in, users can see the list of all available courses.
<img width="1788" height="858" alt="Capture -5" src="https://github.com/user-attachments/assets/fb8c41b1-a995-4037-86e2-7345a4612005" />

### Step 4: Search Courses by Name
Users can search for courses by entering the course name in the search field.
<img width="1913" height="808" alt="Capture-6" src="https://github.com/user-attachments/assets/8bb962b6-4d7c-4ede-a3b5-c30fd4af9229" />

### Step 5: View Enrolled Courses
After enrolling, users can see the courses they are enrolled in.  
<img width="1553" height="698" alt="Capture-7" src="https://github.com/user-attachments/assets/cb73ea56-a3ce-426c-bd10-b4afaa67ef93" />

## Installation

### Prerequisites
- Java 17+
- Maven
- PostgreSQL
- Browser to open frontend

### Steps
1. Clone the repository
```bash
git clone https://github.com/<username>/<repo-name>.git
