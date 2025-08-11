# json-vs-protobuf

This project demonstrates and benchmarks the differences between JSON and Protocol Buffers (protobuf) serialization in a Java/Spring Boot environment.

## Project Structure

- **client/**: Spring Boot application acting as the client, sending requests using both JSON and protobuf formats.
- **server/**: Spring Boot application acting as the server, receiving and processing requests in both formats.
- **proto/**: Protobuf definitions used to generate Java classes for both client and server.

## Technologies Used

- Java
- Spring Boot
- Google Protocol Buffers (protobuf)
- Gradle (multi-module)

## Getting Started

### Prerequisites
- Java 17 or later
- Gradle (or use the provided `gradlew` wrapper)

### Build the Project

From the project root directory, run:

```
./gradlew build
```

This will build both the client and server modules and generate protobuf classes.

### Run the Applications

In separate terminals, run:

```
./gradlew :server:bootRun
```

and

```
./gradlew :client:bootRun
```

- The server will start on port **8080**.
- The client will start on port **8081**.

## Configuration

- Application configuration files are located at:
  - `client/src/main/resources/application.yml`
  - `server/src/main/resources/application.yml`
- Protobuf definitions are in `src/main/proto/test_service.proto` in both modules.
