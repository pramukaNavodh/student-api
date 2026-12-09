# Student API

A Spring Boot REST API for managing student records. It uses Java 17, Spring Data JPA, PostgreSQL, and Docker.

## Project Files

| File | Purpose |
|---|---|
| `pom.xml` | Maven build configuration: Java 17, Spring Boot, JPA, PostgreSQL driver, Actuator, and JaCoCo test coverage for SonarCloud |
| `Student.java` | JPA entity mapped to the `students` table (`id`, `firstName`, `lastName`, `email`, `course`) |
| `StudentRepository.java` | Spring Data JPA repository interface that provides CRUD database operations |
| `StudentController.java` | REST endpoints for creating, listing, retrieving, updating, and deleting students |
| `StudentControllerTest.java` | Eight unit tests using a mocked repository, so no database is required |
| `application.yml` | Reads database settings from environment variables, enables SSL, and exposes `/actuator/health` |
| `Dockerfile` | Stage 1 builds the JAR with Maven; Stage 2 runs it on a minimal JRE as the non-root `spring` user |
| `.dockerignore`, `.gitignore` | Exclude build artifacts, secrets, environment files, and keys such as `*.pem` and `*.env` |

## API Endpoints

| Method | URL | Action |
|---|---|---|
| `POST` | `/api/students` | Create a student |
| `GET` | `/api/students` | List all students |
| `GET` | `/api/students/{id}` | Get a student by ID |
| `PUT` | `/api/students/{id}` | Update a student |
| `DELETE` | `/api/students/{id}` | Delete a student |
| `GET` | `/actuator/health` | Check application health, including database status |

## Configuration

Configure the database through environment variables:

- `DB_HOST`
- `DB_PORT`
- `DB_NAME`
- `DB_USERNAME`
- `DB_PASSWORD`

## Run Locally

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`.

## Run with Docker

```bash
docker build -t student-api .
docker run --rm -p 8080:8080 \
  -e DB_HOST=<host> \
  -e DB_PORT=<port> \
  -e DB_NAME=<database> \
  -e DB_USERNAME=<username> \
  -e DB_PASSWORD=<password> \
  student-api
```

## Tests and Coverage

Run the unit tests with:

```bash
mvn test
```
