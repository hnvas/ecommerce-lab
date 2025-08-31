# E-commerce Platform

A modern, distributed backend for an e-commerce platform built with reactive programming principles.

## Project Overview

This project aims to build a modern, distributed backend for an e-commerce platform, focusing on:

- Microservices-based architecture
- Reactive programming with Project Reactor
- Security with OAuth2 and JWT
- Observability using Prometheus, Grafana, and distributed tracing
- Asynchronous communication using Kafka or RabbitMQ

## Objectives & Success Criteria

- Implement services with at least 90% unit test coverage
- Each service must handle 100 concurrent requests with latency < 300ms
- Metrics and logging dashboards available from the first deployed service

## Architecture

The platform consists of the following microservices:

- **user-management-service**: Authentication, authorization, and user profile management
- **product-catalog-service**: Product information and inventory management
- **order-service**: Order processing and management
- **payment-service**: Payment processing (simulated)
- **notification-service**: User notifications via email, SMS, etc.

### Tech Stack

- **Languages**: Java (main), Kotlin (for build scripts)
- **Framework**: Spring Boot, Spring WebFlux
- **Reactive**: Project Reactor
- **Build Tool**: Gradle with Kotlin DSL
- **Messaging**: Kafka/RabbitMQ
- **Security**: OAuth2, JWT
- **Persistence**: MongoDB (Reactive) / PostgreSQL (R2DBC)
- **Observability**: Prometheus, Grafana, Micrometer, Spring Cloud Sleuth

## Milestones

| Phase                       | Target Date | Status |
| --------------------------- | ----------- | ------ |
| Project structure ready     | YYYY-MM-DD  | ⬜️     |
| User management MVP done    | YYYY-MM-DD  | ⬜️     |
| Catalog + Orders functional | YYYY-MM-DD  | ⬜️     |
| Kafka async integration     | YYYY-MM-DD  | ⬜️     |
| Observability MVP complete  | YYYY-MM-DD  | ⬜️     |

## Project Structure

- `ecommerce-platform/` (root project, common configs)
- `user-management-service/`
- `product-catalog-service/`
- `order-service/`
- `payment-service/` (optional)
- `notification-service/` (optional)

## Getting Started

### Prerequisites

- JDK 17+
- Docker and Docker Compose
- Gradle 8.x+

### Setup Instructions

1. Clone the repository
    ```bash
    git clone https://github.com/yourusername/ecommerce-platform.git
    cd ecommerce-platform
    ```
2. Start required services using Docker Compose
    ```bash
    docker-compose up -d
    ```
3. Build and run microservices using Gradle
    ```bash
    ./gradlew build
    ./gradlew :user-management-service:bootRun
    # Repeat for other services
    ```

## Out of Scope

This project will **not include**:

- Frontend implementation (web or mobile)
- Real payment gateway integrations (mocked only)
- Recommendation engines, advanced search, or analytics
- Marketplace functionality (no `SELLER` role)

## Project Assumptions

1. The team has autonomy for technical and architectural decisions
2. Load testing using tools like JMeter or Gatling is feasible
3. Development environment will run locally using Docker
4. OAuth2 server will be implemented as a separate (mockable) service

## Project Constraints

- **Project Start Date**: 07/27/2025
- **Go-Live Date**: N/A (study project)
- **Project End Date**: Open
- **Budget**: none
- **Quality**: min. 90% test coverage, latency < 300ms
- **Equipment/Staff**: 1 developer (Henrique)
- **Regulatory**: none

## Documentation

All architecture diagrams, ADRs, and sprint notes are maintained in the `/docs` folder.

---

For more details, see the project plan and documentation in `/docs`.
