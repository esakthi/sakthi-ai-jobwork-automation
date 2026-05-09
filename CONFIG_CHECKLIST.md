# Configuration Checklist

## Database Configuration
- [ ] `SPRING_DATASOURCE_URL`: PostgreSQL JDBC URL (default: `jdbc:postgresql://localhost:5432/sakthi_jobwork`).
- [ ] `SPRING_DATASOURCE_USERNAME`: Database username.
- [ ] `SPRING_DATASOURCE_PASSWORD`: Database password.

## Security Configuration
- [ ] `JWT_SECRET`: 64-character hex string for signing tokens.
- [ ] `JWT_EXPIRATION`: Token validity in milliseconds (default: `86400000`).

## Port Configuration
- [ ] Backend Port: `8080`.
- [ ] Frontend Port: `3000` (Docker) or `5173` (Vite dev).

## API Configuration
- [ ] `VITE_API_URL`: Frontend environment variable pointing to the backend API.

## Environment Variables (Docker)
- [ ] `POSTGRES_DB`: Name of the database to create.
- [ ] `POSTGRES_USER`: Admin user for PostgreSQL.
- [ ] `POSTGRES_PASSWORD`: Admin password for PostgreSQL.
