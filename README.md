# Sakthi AI Jobwork Automation

Modernized office automation tool for generic jobwork outsourcing (Automobile, Textile, etc.), designed for multi-tenancy and AI readiness.

## Tech Stack

### Backend
- **Java 21**
- **Spring Boot 3.5.11**
- **Spring Security with JWT**
- **PostgreSQL with JSONB** for flexible product attributes.
- **Gradle** for build automation.

### Frontend
- **React 19**
- **Vite**
- **TypeScript**
- **TailwindCSS**
- **React Query** for state management.
- **React Router v7**

## Project Structure
- `backend/`: Spring Boot application.
- `frontend/`: React application.
- `docker-compose.yml`: Local development environment setup.

## Setup Instructions

### Local Development
1. Ensure Docker and Docker Compose are installed.
2. Run `docker-compose up --build`.
3. The frontend will be available at `http://localhost:3000`.
4. The backend API will be available at `http://localhost:8080`.

### Manual Backend Setup
1. Requires JDK 21, Gradle 8.14+, and PostgreSQL.
2. Update `backend/src/main/resources/application.properties` with your DB credentials.
3. Run `./gradlew bootRun` in the `backend` directory.
4. Set the `JWT_SECRET` environment variable (e.g., `export JWT_SECRET=your_secret_key`).

### Manual Frontend Setup
1. Requires Node.js 22+.
2. Run `npm install` in the `frontend` directory.
3. Run `npm run dev`.

## Key Features
- **Multi-Tenant Architecture**: Securely isolated data for different organizations.
- **Generic Product Model**: Use JSONB attributes to support any industry.
- **Office Automation**: Integrated Employee, Salary Slip, and Asset management.
- **Financial Integrity**: All monetary calculations use `BigDecimal` to ensure precision.
- **AI-Ready**: API-first design for easy integration with Python-based AI inspection services.
