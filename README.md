# Learning Fullstack Spring

This is a small Spring Boot project for learning backend API development. It currently exposes a simple greeting API, includes CORS configuration for frontend access, and is configured for PostgreSQL using Spring Data JDBC/JPA.

## Tech Stack

- Java
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JDBC
- Spring Data JPA
- PostgreSQL
- Springdoc OpenAPI / Swagger UI
- Maven

## Project Structure

```text
src/main/java/com/unnathy/learning_fullstack/
  LearningFullstackApplication.java  # Main Spring Boot application class
  GreetingController.java            # REST API endpoint for greetings
  WebConfig.java                      # CORS configuration

src/main/resources/
  application.properties             # Server, database, and JPA settings
```

## Main Application

`LearningFullstackApplication.java` starts the Spring Boot application:

```java
SpringApplication.run(LearningFullstackApplication.class, args);
```

When the app runs, Spring scans the package, creates the needed beans, and starts the web server.

## Greeting API

`GreetingController.java` defines one REST endpoint:

```http
GET /api/greeting
```

By default, it returns:

```text
Hello, World!
```

You can pass a `name` query parameter:

```http
GET /api/greeting?name=Shiva
```

Response:

```text
Hello, Shiva!
```

The controller method is:

```java
@GetMapping("/api/greeting")
public String greet(@RequestParam(defaultValue = "World") String name) {
    return "Hello, " + name + "!";
}
```

`@RestController` tells Spring that this class handles API requests, and `@GetMapping` maps the method to an HTTP GET route.

## Add Numbers API

`GreetingController.java` also includes an endpoint that adds two numbers:

```http
GET /api/add?firstNumber=10&secondNumber=5
```

Response:

```text
15
```

The controller method is:

```java
@GetMapping("/api/add")
public int add(@RequestParam int firstNumber, @RequestParam int secondNumber) {
    return firstNumber + secondNumber;
}
```

`firstNumber` and `secondNumber` are required query parameters. Spring converts them from the URL into `int` values.

## CORS Configuration

`WebConfig.java` allows frontend applications to call API routes under `/api/**`:

```java
registry.addMapping("/api/**")
        .allowedOrigins("*")
        .allowedMethods("GET", "POST", "PUT", "DELETE");
```

This is useful during development when a frontend may run on a different port, such as `http://localhost:3000` or `http://localhost:5173`.

## Database Configuration

The project is configured to use PostgreSQL through `application.properties`.

Important settings include:

- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`
- `spring.jpa.hibernate.ddl-auto=validate`
- `server.port=8080`

For real projects, avoid committing database passwords directly. Prefer environment variables or a local-only configuration file.

## Run the Project

From the project root:

```bash
mvn spring-boot:run
```

The app starts on:

```text
http://localhost:8080
```

Test the greeting endpoint:

```bash
curl "http://localhost:8080/api/greeting?name=Shiva"
```

Expected response:

```text
Hello, Shiva!
```

Test the add endpoint:

```bash
curl "http://localhost:8080/api/add?firstNumber=10&secondNumber=5"
```

Expected response:

```text
15
```

## API Documentation

Springdoc OpenAPI is included. When the app is running, Swagger UI should be available at:

```text
http://localhost:8080/swagger-ui/index.html
```

## Run Tests

```bash
mvn test
```

## Notes

- The current API is intentionally simple and useful for learning controller basics.
- Database dependencies are already present, but there are no entity or repository classes yet.
