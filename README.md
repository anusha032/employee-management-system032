# Employee Management System
Spring Boot REST API + Spring Data JPA + MySQL + HTML/CSS/JavaScript + Bootstrap 5.

## Requirements
Java 21+, Maven (or Eclipse Maven integration), MySQL/XAMPP.

## Database
Create database `employee_db` in phpMyAdmin. Default properties expect `root` with blank password. Adjust `src/main/resources/application.properties` or environment variables DB_URL, DB_USERNAME, DB_PASSWORD.

## Run
Import this folder into Eclipse as Existing Maven Project, wait for Maven dependencies, run `EmployeeManagementApplication.java` as Spring Boot App. Open http://localhost:8080/

## API
- POST `/api/v1/employees` (201)
- GET `/api/v1/employees` (200)
- GET `/api/v1/employees/{empNo}` (200)
- PUT `/api/v1/employees/{empNo}` (200)
- DELETE `/api/v1/employees/{empNo}` (204)
- GET `/api/v1/employees/reports/prefix?letter=A`
- GET `/api/v1/employees/reports/experience?years=2`
- GET `/api/v1/employees/reports/salary?minSalary=25000`

## Notes
Don't commit real database passwords or credentials. Screenshots can be placed in `screenshots/`.
