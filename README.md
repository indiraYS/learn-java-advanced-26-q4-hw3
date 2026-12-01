# learn-java-advanced-26-q4-hw3

A Spring Boot (WebFlux / R2DBC) homework project that:

- On startup, loads products from the public [dummyjson.com](https://dummyjson.com/products) API and persists them into an in-memory H2 database via R2DBC.
- Exposes a reactive REST API for managing "sports" (`/api/v1/sport`).

## Prerequisites

- JDK 17+
- Maven 3.9+ (no Maven Wrapper is bundled, so a local `mvn` install is required)
- Internet access on startup (the app calls `https://dummyjson.com/products` to seed the `product` table)

## Build

```bash
mvn clean compile
```

Run tests:

```bash
mvn test
```

Package a runnable jar:

```bash
mvn clean package
```

## Run

Using the Spring Boot Maven plugin:

```bash
mvn spring-boot:run
```

Or, after packaging:

```bash
java -jar target/learn-0.0.1-SNAPSHOT.jar
```

The app starts on port `8080` by default (configurable, see below). On startup it will:

1. Execute `src/main/resources/schema.sql` against the in-memory H2 database (`product`, `sports` tables).
2. Call `https://dummyjson.com/products` and insert the returned products into the `product` table.

### Running on a different port

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8099"
```

or with the packaged jar:

```bash
java -jar target/learn-0.0.1-SNAPSHOT.jar --server.port=8099
```

## Configuration

Key settings in `src/main/resources/application.properties`:

| Property | Default | Description |
|---|---|---|
| `server.port` | `8080` | HTTP port |
| `spring.r2dbc.url` | `r2dbc:h2:mem:///testdb;DB_CLOSE_DELAY=-1;CASE_INSENSITIVE_IDENTIFIERS=TRUE` | In-memory H2 database (data is lost on shutdown) |
| `spring.sql.init.mode` | `always` | Runs `schema.sql` on every startup |

## API

### Sports

| Method | Path | Description |
|---|---|---|
| `POST` | `/api/v1/sport/{sportname}` | Creates a new sport. Returns `201 Created`, `400` for a blank name, `409` if it already exists. |
| `GET` | `/api/v1/sport?q=term` | Lists sports, optionally filtered (case-insensitive, partial match) by `q`. Omit `q` to list all. |

Example:

```bash
curl -X POST http://localhost:8080/api/v1/sport/football
curl "http://localhost:8080/api/v1/sport?q=foot"
```

## Project Layout

```
src/main/java/indira/yessimova/learn/
├── HomeTask3.java                  # Spring Boot entry point
├── ApplicationStartupRunner.java   # Kicks off product loading on startup
├── config/SportRouterConfig.java   # Functional router for the Sport API
├── handler/SportHandler.java       # Sport request handlers
├── service/
│   ├── LoadProductsService.java    # Fetches & persists products from dummyjson.com
│   └── SportService.java
├── db/
│   ├── entity/                     # Product, Sport (R2DBC entities)
│   └── repo/                       # ProductRepository, SportRepository
└── model/                          # DTOs (ProductDto, ProductsPageDto, SportDto, ...)
src/main/resources/
├── application.properties
└── schema.sql                      # DDL for product & sports tables
```
