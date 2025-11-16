SignLog – User Signup & Login System (Java Full Stack)

A simple full-stack authentication system built using Spring Boot (Backend), MySQL (Database), and Bootstrap + HTML (Frontend).

This project allows users to:

✔ Register an account
✔ Login using email & password
✔ Communicate with backend using REST API

🚀 Features

User signup with username, email, password

User login with credential validation

JSON-based API communication

MySQL database integration

Bootstrap UI for clean frontend

REST API built using Spring Boot

Error response handling

🛠 Technologies Used
Backend

Java (JDK 24)

Spring Boot 3.3.4

Spring Web

Spring Data JPA

Hibernate

MySQL Database

Maven

Frontend

HTML

Bootstrap 5

JavaScript (Fetch API)

📁 Project Structure
signlog/                     ← Spring Boot backend
│
├── src/main/java/com/harizon/signlog/
│       ├── SignlogApplication.java
│       ├── controller/
│       │       └── AuthController.java
│       ├── model/
│       │       └── User.java
│       └── repository/
│               └── UserRepository.java
│
├── src/main/resources/
│       └── application.properties   (NOT uploaded for security)
│
└── pom.xml

frontend/                    ← HTML Bootstrap frontend
│
├── signup.html
└── login.html

🔌 API Endpoints
1. Signup

POST

/auth/signup


Body:

{
  "username": "harish",
  "email": "harish@gmail.com",
  "password": "1234"
}


Response:

Signup Successful!

2. Login

POST

/auth/login


Body:

{
  "email": "harish@gmail.com",
  "password": "1234"
}


Response:

Login Successful!

⚙️ How to Run the Backend
.\mvnw.cmd spring-boot:run


Backend runs on:

http://localhost:8080

🌐 How to Run the Frontend

Just open:

frontend/signup.html
frontend/login.html


in your browser.

🔒 Important Security Note

The file:

src/main/resources/application.properties


contains your database password and must not be uploaded to GitHub.

So it is added to .gitignore.

🙋‍♂️ Author

Harishraj
Full Stack Developer (Java)