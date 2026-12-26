# Event Management System

A REST API for creating and listing events, built with Spring Boot and MongoDB.

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.1-6DB33F?logo=springboot&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-47A248?logo=mongodb&logoColor=white)
![Docker Compose](https://img.shields.io/badge/Docker%20Compose-2496ED?logo=docker&logoColor=white)
![MapStruct](https://img.shields.io/badge/MapStruct-1.6.3-red)
![Lombok](https://img.shields.io/badge/Lombok-BC4521)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)

## Overview

Event Management System is a small Spring Boot backend that stores events in MongoDB. An event has a title, description, location, city, category, status, date and capacity, and holds a list of participants and comments. The code is layered into controller, service, repository and mapper packages. Request bodies are validated with Jakarta Bean Validation, and MapStruct converts between DTOs and MongoDB documents.

## Features

- Create an event with `POST /event/add`. The API returns `201 Created` with the saved event.
- List all stored events with `GET /event/getAll`. If there are none, it returns an empty list.
- Bean Validation (`@NotNull`) on every field of the event request body, enabled with `@Valid`.
- Event categories: `CONCERT`, `MEETUP`, `SPORT`, `WORKSHOP`.
- Event statuses: `DRAFT`, `PUBLISHED`, `CANCELLED`, `FINISHED`.
- Participants (join date) and comments (text and a 1-5 rating) are modelled inside each event.
- MapStruct mappers for events, participants and comments, generated as Spring beans.
- A MongoDB container defined in a Docker Compose file for local development.

## Tech stack

| Area        | Technology                                          |
|-------------|-----------------------------------------------------|
| Language    | Java 17                                             |
| Framework   | Spring Boot 4.0.1 (Web MVC, Data MongoDB, Validation) |
| Database    | MongoDB                                             |
| Mapping     | MapStruct 1.6.3                                     |
| Boilerplate | Lombok                                              |
| Build       | Maven (Maven Wrapper included)                      |
| Local infra | Docker Compose                                      |
| Testing     | JUnit 5, Spring Boot Test                           |

## Architecture

A request goes to the REST controller, which hands it to the service layer. The service uses MapStruct to turn the incoming DTO into an `Event` document, saves it through a Spring Data `MongoRepository`, and maps the result back to a response DTO.

```mermaid
flowchart LR
    Client["HTTP client"] --> Controller["RestEventControllerImpl"]
    Controller --> Service["EventServiceImpl"]
    Service --> Mapper["EventMapper (MapStruct)"]
    Service --> Repo["EventRepository"]
    Repo --> Mongo[("MongoDB")]
```

## Project structure

```text
src/main/java/com/oglcnkrty
├── controller          # IRestEventController + impl (REST endpoints)
├── dto                 # Response DTOs and DtoIU* request DTOs
├── entity              # MongoDB documents: Event, Participant, Comment, BaseModel
├── enums               # EventCategory, EventStatus
├── mapper              # MapStruct mappers
├── repository          # EventRepository (MongoRepository)
├── service             # IEventService + impl
└── starter             # Application (Spring Boot entry point)
src/main/resources
├── application.properties
└── docker-compose.yml  # MongoDB container
```

## API endpoints

Base path: `/event`

| Method | Path            | Description                                          |
|--------|-----------------|------------------------------------------------------|
| POST   | `/event/add`    | Validates and saves a new event. Returns `201 Created`. |
| GET    | `/event/getAll` | Returns all events.                                  |

Example request body for `POST /event/add`:

```json
{
  "title": "Spring Meetup",
  "description": "Monthly Spring Boot community meetup",
  "location": "Tech Hub, Hall A",
  "city": "Istanbul",
  "category": "MEETUP",
  "status": "PUBLISHED",
  "eventDate": "2026-03-15T19:00:00",
  "capacity": 120,
  "participantsId": [],
  "commentsId": []
}
```

## Getting started

### Prerequisites

- JDK 17 or newer
- Docker with Docker Compose

### 1. Start MongoDB

The Compose file is in `src/main/resources`:

```bash
docker compose -f src/main/resources/docker-compose.yml up -d
```

This starts a `mongo` container on port `27017`.

### 2. Configuration

The application reads these keys from `src/main/resources/application.properties`:

| Key                           | Purpose                     |
|-------------------------------|-----------------------------|
| `spring.application.name`     | Application name            |
| `spring.data.mongodb.uri`     | MongoDB connection URI      |
| `spring.data.mongodb.database`| Database name               |

The defaults point to a local MongoDB without authentication. You can override them with environment variables, for example `SPRING_DATA_MONGODB_URI`.

### 3. Run the application

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API listens on `http://localhost:8080`.

### 4. Try it

```bash
curl http://localhost:8080/event/getAll
```

### Run the tests

```bash
./mvnw test
```

---

Developed by [Oğulcan Kırtay](https://github.com/ogulcankirtay)
