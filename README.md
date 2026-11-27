# Employee Management System
Java 17, Spring Boot, Spring Data JPA, Hibernate, Bean Validation and MySQL REST API.

## Features
- Employee create, read, update and delete endpoints
- Controller, service, repository and entity layers
- Input validation and basic exception handling
- MySQL persistence

## Setup
1. Create database: `CREATE DATABASE employee_db;`
2. Set `DB_USERNAME` and `DB_PASSWORD` environment variables if needed.
3. Run `mvn spring-boot:run`.

Default URL: `jdbc:mysql://localhost:3306/employee_db`
API base: `http://localhost:8080/api/employees`

| Method | Endpoint | Action |
|---|---|---|
| POST | `/api/employees` | Create |
| GET | `/api/employees` | List |
| GET | `/api/employees/{id}` | Get one |
| PUT | `/api/employees/{id}` | Update |
| DELETE | `/api/employees/{id}` | Delete |

Example JSON: `{"name":"Asha Rao","email":"asha@example.com","department":"IT","salary":50000}`

Do not commit passwords. Test the endpoints locally and add your own screenshots/Postman collection before presenting this as completed work.
