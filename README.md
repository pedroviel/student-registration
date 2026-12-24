# Student Registration

A REST API developed as a simple CRUD application, allowing you to create students, assigning their course, 
and each one has an ID, generated when created.

## Technologies

- Java
- Spring / Spring Boot
- H2 Database
- Lombok
- Maven

## How to execute

This project uses an in-memory H2 Database, so no external database is needed.

**Requirements:** JDK 25

1. Clone the repository and enter its folder:
   ```bash
   git clone https://github.com/pedroviel/student-registration.git
   cd student-registration
   ```
2. Run the application:
   ```bash
   # Linux / macOS
   ./mvnw spring-boot:run

   # Windows (PowerShell)
   .\mvnw spring-boot:run
   ```

Alternatively, run `StudentRegistrationApplication.java` from your IDE.

The API will be available at http://localhost:8080/students.

## Endpoints

You can test all the endpoints by opening the Swagger UI at http://localhost:8080/swagger-ui/index.html, or by using a tool like Postman

* `POST /students` Create a new student.
* `GET /students?course={course}` List students by course.
* `GET /students/{uuid}` Find a student by ID.
* `PUT /students/{uuid}?course={course}` Update student's course.
* `DELETE /students?id={uuid}`  Delete a student by ID.

## Payload example for POST

````
{"name": "Pedro", "course": "Computer Engineering"}
````