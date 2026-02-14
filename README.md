# Smartroottechnologies Backend

This is a Spring Boot backend application for managing client data and sending emails. The project is structured using standard Maven conventions and follows a layered architecture (Controller, Service, DAO, Entity).

## Features

- RESTful API for client management
- Email sending functionality
- Configurable via `application.properties`
- Maven-based build

## Project Structure

```
src/
  main/
    java/
      com/example/demo/
        ClientController.java         # REST API endpoints
        SmartroottechnologiesApplication.java  # Main Spring Boot app
        WebConfig.java               # Web configuration
        dao/
          ClientRepository.java      # Spring Data repository
          IClientRepository.java     # Custom repository interface
        entities/
          Client.java                # Client entity
        service/
          EmailService.java          # Email sending service
    resources/
      application.properties         # App configuration
  test/
    java/
      com/example/demo/
        SmartroottechnologiesApplicationTests.java
```

## Getting Started

### Prerequisites

- Java 17 or later
- Maven 3.6+

### Build & Run

1. **Clone the repository**
2. **Build the project:**
   ```sh
   ./mvnw clean install
   ```
3. **Run the application:**
   ```sh
   ./mvnw spring-boot:run
   ```

### Configuration

Edit `src/main/resources/application.properties` to set up database, email, and other properties as needed.

## API Endpoints

- `/clients` - Manage client data (CRUD)
- `/send-email` - Send emails (see `EmailService`)

## Testing

Run tests with:

```sh
./mvnw test
```

## License

This project is for demonstration purposes. Add your license as needed.
