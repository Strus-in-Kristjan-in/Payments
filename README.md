# Sports Hub — Payments Service

This is the **payments** microservice for **Sports Hub**, our web app for booking sports courts/facilities and signing up for trainer-led activities.

## What this service does

- Starts a payment for a reservation `HOLD` using an `Idempotency-Key` header so duplicate requests don't charge twice.
- Talks to a simulated external payment provider (checkout + webhook callback).
- Stores payment records in its own PostgreSQL database (`payments_db`).
- Returns RFC 9457 (`application/problem+json`) error responses.
- Publishes `PaymentSucceeded` and `PaymentFailed` events to RabbitMQ.

## Team & Services

| Service | Owner | Port | Database | Role |
| :--- | :--- | :--- | :--- | :--- |
| `facilities` | Luka | `:8081` | `facilities_db` | Venues, courts/halls, opening hours, and time slots |
| `reservations` | Luka | `:8082` | `reservations_db` | Slot holds, bookings, and cancellations |
| **`payments`** | **Rok** | **`:8083`** | **`payments_db`** | **Checkout, idempotency, webhooks, and payment events** |
| `notifications` | Rok | `:8084` | `notifications_db` | Alert subscriptions, in-app inbox, and emails |
| `users` | Kristjan | `:8085` | `users_db` | User profiles, roles, and notification settings |
| `activities` | Kristjan | `:8086` | `activities_db` | Trainer activities (max `N` spots) and applications |

## Docs

- [ADR-0001: Architecture & Stack](docs/adr/0001-architecture-and-stack.md)
- [C4 Context Diagram](docs/c4-context.md)

## Requirements

- **Java 25**
- **Maven Wrapper** (`./mvnw`, will be added with the Quarkus project)
- **Node.js / `npx`** (for Spectral and Prism)
- **Docker** (for PostgreSQL, RabbitMQ, and container builds)

## Build, Run & Test

```bash
# Build and run tests
./mvnw verify

# Run locally in dev mode (http://localhost:8083)
./mvnw quarkus:dev

# Lint the OpenAPI spec
npx @stoplight/spectral-cli lint openapi/openapi.yaml

# Run a local mock server on http://127.0.0.1:4010
npx @stoplight/prism-cli mock openapi/openapi.yaml
```
