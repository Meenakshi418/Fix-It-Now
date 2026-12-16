# FixItNow – Service Management Backend

FixItNow is a role-based service management platform built using Java and Spring Boot. It connects customers who need services with businesses that manage technicians and handle service requests.

The project focuses on backend development, REST API design, authentication, database management and role-based access control.

## Features

### Authentication and Authorization
- JWT-based authentication.
- Role-based access for Customers, Businesses, Technicians and Admins.
- Password encryption using BCrypt.
- Stateless authentication using Spring Security.

### Customer Management
- Customer registration and login.
- View and manage customer profiles.
- Browse available businesses.
- Create and track service requests.

### Business Management
- Business registration and login.
- View pending service requests.
- Accept service requests.
- Register and manage technicians.
- Assign technicians to accepted requests.

### Technician Management
- Technician registration through a business account.
- Technician availability management.
- View assigned work.
- Update service request progress.

### Service Request Workflow

`PENDING → ACCEPTED → ASSIGNED → IN_PROGRESS → COMPLETED`

The workflow ensures that businesses can assign only their own technicians and technicians can update only requests assigned to them.

## Technology Stack

| Category | Technologies |
|---|---|
| Language | Java 17 |
| Backend | Spring Boot 3 |
| Security | Spring Security, JWT |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Build Tool | Maven |
| Testing | JUnit 5, Mockito |
| API Testing | Postman |

## Project Structure

```text
spring-learning/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/spring_learning/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── exception/
│   │   │       ├── repository/
│   │   │       ├── security/
│   │   │       └── service/
│   │   └── resources/
│   └── test/
├── Dockerfile
├── pom.xml
└── README.md
```

## Running Locally

### Prerequisites
- Java 17 or later
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd FixItNow
```

### 2. Configure environment variables

Set the following variables before running the application:

```text
DB_URL=jdbc:postgresql://localhost:5432/fixitnow
DB_USERNAME=postgres
DB_PASSWORD=your_database_password
JWT_SECRET=your_jwt_secret
```

### 3. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8080
```

## Testing

Run the automated tests using:

```powershell
.\mvnw.cmd test
```

The service layer includes tests for successful operations and invalid service-request workflows.

## API Documentation

REST APIs can be tested using Postman.

Interactive API documentation using Swagger/OpenAPI is planned.

## Deployment

The backend is being prepared for deployment using Render, with PostgreSQL hosted on Neon.

## Future Enhancements

- React-based user interface.
- Customer, Business and Technician dashboards.
- Service request image uploads.
- Improved API documentation.
- Additional service management features.

---

**Project Status:** Deloyed. Backend URL : https://fixitnow-api-xiqu.onrender.com
