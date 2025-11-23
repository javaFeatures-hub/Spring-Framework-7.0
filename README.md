# Payments Application

A Spring Boot 4.0.0 application for handling payments and transfers, featuring resilience patterns and OpenAPI documentation.

## Features

- **Payment Processing**: Manage payment transactions.
- **Transfer Service**: Handle fund transfers between accounts.
- **Resilience**: Configured with Spring Retry for robust error handling.
- **API Documentation**: Integrated with SpringDoc OpenAPI (Swagger UI).
- **Java 24**: Built using the latest Java LTS version.

## Technology Stack

- **Java**: 24
- **Spring Boot**: 4.0.0
- **Build Tool**: Gradle
- **Documentation**: SpringDoc OpenAPI 2.8.0

## Configuration

### Resilience
The application uses a `RetryTemplate` configured in `PaymentsResilienceConfig`.
- **Policy**: Retries on `HttpServerErrorException`.
- **Max Retries**: 3 attempts.
- **Backoff**: Exponential backoff with a 10ms initial delay and a 2.0 multiplier.

## Getting Started

### Prerequisites
- JDK 24 installed.

### Running the Application
```bash
./gradlew bootRun
```

### Accessing Documentation
Once the application is running, access the Swagger UI at:
`http://localhost:8080/swagger-ui.html` (Default path, may vary based on config)


