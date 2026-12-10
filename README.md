# Finance Tracker

A full-stack personal finance management application built with **Spring Boot, React, TypeScript, and PostgreSQL**. It brings day-to-day money management and longer-term financial planning into one place: track accounts and transactions, organise spending, manage budgets and goals, automate recurring entries, and monitor investments.

## Features

### Money Management

- **Account Management:** Manage bank, cash, credit-card, investment, and goal accounts.
- **Transaction Tracking:** Record income, expenses, and transfers, with category-based organisation.
- **Balance Management:** Calculate account balances from transaction history, including transfer and credit-card balance handling.

### Financial Planning

- **Budget Management:** Create and monitor spending limits.
- **Financial Goals:** Track progress towards financial targets.
- **Recurring Transactions:** Automate scheduled transactions with pause/resume and skip-next-occurrence functionality.

### Investments & Analytics

- **Investment Tracking:** Track holdings across supported investment types.
- **Monthly Financial Summary:** Review income, expenses, net savings, and savings rate.
- **Category-wise Spending:** Analyse spending patterns across categories.
- **Income vs. Expenses:** Review monthly income and expenditure trends.
- **Account Balance Analytics:** Monitor balances across accounts.

### Authentication & Security

- Email/password registration and login.
- Google and GitHub OAuth 2.0 authentication.
- Link and unlink Google and GitHub accounts.
- JWT-based API authentication using RSA keys and RS256 signatures.
- Access-token refresh flow with coordinated refresh handling for concurrent API requests.
- Protected API endpoints and user-scoped financial data.

## Technology Stack

| Layer               | Technologies                                                    |
| ------------------- | --------------------------------------------------------------- |
| Frontend            | React 19, TypeScript 6, Vite 8, React Router, Lucide            |
| Backend             | Java 25, Spring Boot 4.1.1, Spring Web MVC                      |
| Database            | PostgreSQL, Spring Data JPA, Hibernate                          |
| Database Migrations | Flyway                                                          |
| Authentication      | Spring Security, OAuth 2.0, JWT, RSA / RS256                    |
| Caching             | Redis, Spring Cache                                             |
| Testing             | JUnit 5, Spring Boot Test, Spring Security Test, Testcontainers |

## Architecture

The application is organised into two main modules:

```text
finance-tracker/
├── backend/
│   ├── src/main/java/com/kartik/finance_tracker/
│   │   ├── accounts/
│   │   ├── analytics/
│   │   ├── auth/
│   │   ├── budgets/
│   │   ├── categories/
│   │   ├── goals/
│   │   ├── investments/
│   │   ├── recurring/
│   │   ├── security/
│   │   ├── transactions/
│   │   └── users/
│   └── src/main/resources/
│       ├── application.properties
│       └── db/migration/
│
└── frontend/
    └── src/
        ├── api/
        ├── auth/
        ├── components/
        └── types/
```

The backend follows a layered Spring application structure, separating API handling, business logic, persistence, and security concerns.

The frontend is a React single-page application with route-based sections and dedicated API modules for communication with the backend.

## Engineering Highlights

- **Database Versioning:** Flyway migrations maintain an explicit, version-controlled database schema. Hibernate validates the schema instead of automatically modifying it.
- **Recurring Transaction Processing:** Scheduled transaction generation reuses the existing transaction service, maintaining consistent validation and transaction-handling logic.
- **Centralised Balance Calculations:** Analytics reuses account balance services rather than duplicating financial calculation rules.
- **Concurrent Token Refresh Handling:** Multiple API requests encountering an expired access token share an in-flight refresh operation, avoiding unnecessary parallel refresh requests.
- **Redis-backed Analytics Caching:** Monthly financial summaries use Redis caching with a 10-minute time-to-live.
- **Integration Testing Infrastructure:** Testcontainers and PostgreSQL test dependencies support database-backed integration testing.

## Getting Started

### Prerequisites

- Java 25
- Maven
- Node.js and npm
- PostgreSQL
- Redis
- Docker (required for Testcontainers-based integration tests)

### 1. Clone the Repository

```bash
git clone https://github.com/Kartik12082004/finance-tracker.git
cd finance-tracker
```

### 2. Configure PostgreSQL and Redis

Create a PostgreSQL database named `finance_tracker` and ensure PostgreSQL and Redis are running locally.

The default backend configuration expects:

| Service    | Address           |
| ---------- | ----------------- |
| PostgreSQL | `localhost:5432`  |
| Database   | `finance_tracker` |
| Redis      | `localhost:6379`  |

### 3. Configure Backend Properties

Open:

`backend/src/main/resources/application.properties`

Configure your database credentials and OAuth client credentials:

```properties
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.security.oauth2.client.registration.google.client-id=YOUR_GOOGLE_CLIENT_ID
spring.security.oauth2.client.registration.google.client-secret=YOUR_GOOGLE_CLIENT_SECRET

spring.security.oauth2.client.registration.github.client-id=YOUR_GITHUB_CLIENT_ID
spring.security.oauth2.client.registration.github.client-secret=YOUR_GITHUB_CLIENT_SECRET

jwt.private-key-path=/absolute/path/to/jwt-private.pem
```

Generate an RSA key pair for JWT signing and verification.

- Configure `jwt.private-key-path` (or the `JWT_PRIVATE_KEY_PATH` environment variable) to point to the private PEM file.
- Store the corresponding public key as `jwt-public.pem` alongside the private key.

Configure the Google and GitHub OAuth applications with callback URLs matching the backend OAuth configuration.

**Never commit OAuth secrets, database passwords, or JWT private keys to source control.**

Flyway automatically applies database migrations when the backend starts.

### 4. Run the Backend

From the `backend` directory:

```bash
mvn spring-boot:run "-Dspring-boot.run.profiles=local"
```

The backend is configured to run at:

`http://localhost:8080`

### 5. Run the Frontend

Open a separate terminal:

```bash
cd frontend
npm install
npm run dev
```

The frontend will be available at:

`http://localhost:5173`

## Running Tests

### Backend

From the `backend` directory:

```bash
mvn test
```

Database-backed integration tests use Testcontainers and require Docker.

### Frontend

From the `frontend` directory:

```bash
npm run lint
npm run build
```

## Future Improvements

Potential areas for further development include:

- Containerised application and infrastructure setup.
- Automated CI/CD workflows.
- Environment-based frontend API configuration.
- Cloud deployment and production infrastructure.
- Expanded monitoring and observability.

---

**Developed as a hands-on full-stack engineering project**, with an emphasis on backend domain logic, authentication, data integrity, and practical personal-finance workflows.
