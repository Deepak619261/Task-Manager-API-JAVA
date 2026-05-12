# Task Manager API

A simple REST API built with Java 21 and Spring Boot 3. Supports creating, listing, fetching, and deleting tasks, backed by an H2 in-memory database.

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.2 |
| Database | H2 (in-memory) |
| ORM | Spring Data JPA / Hibernate |
| Testing | JUnit 5 + Mockito |
| Build | Maven |

## Getting Started

**Prerequisites:** Java 21, Maven 3.9+

```bash
git clone https://github.com/Deepak619261/Task-Manager-API-JAVA.git
cd Task-Manager-API-JAVA
mvn spring-boot:run
```

API will be available at `http://localhost:8080`

## Endpoints

| Method | URL | Description | Status |
|---|---|---|---|
| GET | `/tasks` | List all tasks | 200 |
| GET | `/tasks/{id}` | Get task by ID | 200 / 404 |
| POST | `/tasks` | Create a task | 201 |
| DELETE | `/tasks/{id}` | Delete a task | 204 / 404 |

### Example — Create a task

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Fix login bug","description":"Users cant login on mobile","status":"TODO"}'
```

### Example — List all tasks

```bash
curl http://localhost:8080/tasks
```

## Interactive API Docs (Swagger)

Open `http://localhost:8080/swagger-ui/index.html` while the app is running.

## H2 Database Console

Open `http://localhost:8080/h2-console` while the app is running.

- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: *(leave blank)*

## Running Tests

```bash
mvn test
```

3 unit tests covering the service layer using Mockito.

## Project Structure

```
src/
├── main/java/com/taskmanager/
│   ├── TaskManagerApplication.java   # entry point
│   ├── controller/TaskController.java
│   ├── service/TaskService.java
│   ├── repository/TaskRepository.java
│   ├── entity/Task.java
│   └── exception/TaskNotFoundException.java
└── test/java/com/taskmanager/
    └── TaskServiceTest.java
```
