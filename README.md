# Spring Boot Revision Project

A hands-on project for revisiting Spring Boot features through small, focused examples. It currently covers dependency injection, Spring bean scopes, REST controllers, STOMP over WebSocket, and basic application configuration.

## Requirements

- Java 25
- Maven (or use the included Maven Wrapper)
- MySQL for the configured runtime datasource

## Run the application

The application is configured to use port `80`, which usually requires elevated privileges. For local development, override it with port `8080`:

```bash
SERVER_PORT=8080 ./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
$env:SERVER_PORT = "8080"
./mvnw.cmd spring-boot:run
```

The runtime datasource can be configured with environment variables:

```bash
DB_URL=jdbc:mysql://localhost:3306/practice \
DB_USERNAME=your-user \
DB_PASSWORD=your-password \
SERVER_PORT=8080 \
./mvnw spring-boot:run
```

The project currently has no JPA entity classes. The `OrderRepository` examples are simple in-memory demonstrations and do not write to MySQL.

## Examples

### Dependency injection

Three order examples show constructor, field, and setter injection:

| Style | Endpoint |
| --- | --- |
| Constructor injection | `POST /api/ioc/controller-injection/orders` |
| Field injection | `POST /api/ioc/field-injection/orders` |
| Setter injection | `POST /api/ioc/setter-injection/orders` |

Example request:

```bash
curl -X POST http://localhost:8080/api/ioc/setter-injection/orders
```

The setter example also demonstrates selecting `CardPaymentService` with `@Primary`.

### Bean scopes

| Scope | Example | Endpoint |
| --- | --- | --- |
| Singleton | `UserService` | No dedicated endpoint yet |
| Prototype | `ReportService` | No dedicated endpoint yet |
| Request | `RequestData` | `GET /api/scope/requestScope/id` |
| Session | `ShoppingCart` | `GET /api/scope/sessionScope` and `POST /api/scope/sessionScope/add?product=Book` |
| Application | `ApplicationData` | `GET /api/scope/applicationScope/count` |
| WebSocket | `WebSocketUserState` | STOMP endpoint `/ws` |

The session-scope example needs the same HTTP session cookie for subsequent requests. For example:

```bash
curl -c cookies.txt -b cookies.txt -X POST \
  "http://localhost:8080/api/scope/sessionScope/add?product=Book"
curl -c cookies.txt -b cookies.txt \
  http://localhost:8080/api/scope/sessionScope
```

### WebSocket chat

Start the application on port `8080`, then open [`socket.html`](socket.html) in a browser. Connect, enter a username and message, then send. The page uses STOMP over the `/ws` WebSocket endpoint, publishes to `/app/chat`, and subscribes to `/user/queue/replies`.

## Build and tests

```bash
./mvnw compile
./mvnw test
```

Tests use an in-memory H2 database configured in `src/test/resources/application.properties`; this does not replace the runtime MySQL datasource.

## Suggested revision path

1. Compare constructor, field, and setter injection and note why constructor injection is generally easiest to test.
2. Call each scope endpoint repeatedly and observe which values persist across calls, requests, and sessions.
3. Trace the WebSocket flow from the browser destination through `@MessageMapping` to the user queue response.
4. Add a JPA entity and repository, then replace the demonstration repositories with database-backed persistence.
5. Add validation, error handling, and tests as the examples grow.
