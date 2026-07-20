

# Student CRUD Spring Boot Application FRO SWAGGER UI

## Overview

This project is a RESTful CRUD API built using Spring Boot.
It provides APIs to create, read, update, and delete student records.

Swagger UI is integrated for API testing and documentation.

---

## Technologies Used

- Java 17
- Spring Boot 3
- Spring Web
- SpringDoc OpenAPI (Swagger UI)
- Maven
- VS Code

---

## Application Information

Application Name:

```

studentcrud

```

Server Port:

```

8899

```

Swagger Documentation:

```

[http://localhost:8899/swagger-ui/index.html](http://localhost:8899/swagger-ui/index.html)

```

---

# Project Structure

```

studentcrud
│
├── src/main/java/com/example/studentcrud
│
│   ├── StudentcrudApplication.java
│   │
│   ├── controller
│   │      └── StudentController.java
│   │
│   ├── service
│   │      └── StudentService.java
│   │
│   ├── repository
│   │      └── StudentRepository.java
│   │
│   └── model
│          └── Student.java
│
├── src/main/resources
│       └── application.properties
│
├── pom.xml
└── README.md

```

---

# How to Run the Application

## 1. Clone Project

```

git clone <repository-url>

```

---

## 2. Open Project

Open the project using VS Code:

```

File → Open Folder → studentcrud

```

---

## 3. Run Application

Using Maven:

```

mvn spring-boot:run

```

Application starts:

```

[http://localhost:8899](http://localhost:8899)

```

---

# Swagger UI

Open browser:

```

[http://localhost:8899/swagger-ui/index.html](http://localhost:8899/swagger-ui/index.html)

```

Swagger provides a graphical interface to test all APIs.

---

# REST API Endpoints

## Create Student

### POST

```

/students

````

Request:

```json
{
    "id":1,
    "name":"John"
}
````

---

## Get All Students

### GET

```
/students
```

Response:

```json
[
    {
        "id":1,
        "name":"John"
    }
]
```

---

## Get Student By ID

### GET

```
/students/{id}
```

Example:

```
/students/1
```

---

## Update Student

### PUT

```
/students/{id}
```

Request:

```json
{
    "id":1,
    "name":"David"
}
```

---

## Delete Student

### DELETE

```
/students/{id}
```

Example:

```
/students/1
```

---

# Configuration

File:

```
src/main/resources/application.properties
```

Configuration:

```properties
spring.application.name=studentcrud
server.port=8899
```

---

# Future Improvements

* Add MySQL database
* Add Spring Data JPA
* Add user authentication with JWT
* Add validation
* Add exception handling
* Add unit testing
* Deploy using Docker

````

---

