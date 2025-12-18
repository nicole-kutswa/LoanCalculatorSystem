# Incognito Digital Bank - Loan Processing System

A Component-Based Software Engineering (CBSE) implementation of a modular loan calculation engine. This project demonstrates software reusability by serving a single core logic component to both a **Web Portal** and a **Desktop GUI**.

##  System Architecture
- **Core Component:** Java-based Loan Calculator with Amortization Logic.
- **Web Layer:** Spring Boot REST API (v1).
- **Desktop Layer:** JavaFX GUI.
- **Models:** Decoupled Data Transfer Objects (DTOs) for cross-platform compatibility.

##  Getting Started

### Prerequisites
- JDK 17 or higher
- Maven 3.6+
- JavaFX SDK (for Desktop module)

### Running the Web API
1. Navigate to the project root.
2. Run `./mvnw spring-boot:run`
3. Access the health check at: `http://localhost:8080/api/v1/loan/health`

### Running the Desktop GUI
1. Ensure the JavaFX SDK is linked in your IDE.
2. Add VM Options:
   `--module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml`
3. Run `Main.java` from the Desktop module.

##  API Endpoints
- `GET /api/v1/loan/health` - Check system status.
- `POST /api/v1/loan/calculate` - Get monthly payment summary.
- `POST /api/v1/loan/calculate-with-schedule` - Get full amortization table.

##  License
Academic Project - Any part of this project may be freely edited and distributed.