# Event Management System

A full-stack Event Management System starter project.

## Technology
- Backend: Java 17, Spring Boot 3.4.5, Spring Data JPA, Hibernate, PostgreSQL, Maven, Lombok, Validation, Springdoc OpenAPI.
- Frontend: HTML, CSS, JavaScript, TypeScript, React, Vite.
- The frontend uses the native Fetch API and custom CSS. It does not use Bootstrap, Tailwind, Axios, or UI component libraries.

## Database setup
Create the PostgreSQL database:

```sql
CREATE DATABASE event_management;
```

Update `backend/src/main/resources/application.properties` or set environment variables:
- `DB_URL` (default `jdbc:postgresql://localhost:5432/event_management`)
- `DB_USERNAME` (default `postgres`)
- `DB_PASSWORD` (replace `YOUR_PASSWORD`)

`ddl-auto=update` is intended for local development. Use Flyway or Liquibase migrations for production.

## Run backend
Requirements: JDK 17+, Maven, PostgreSQL.

```bash
cd backend
mvn spring-boot:run
```

Backend: http://localhost:8080  
Swagger UI: http://localhost:8080/swagger-ui/index.html

## Run frontend
Requirements: Node.js 18+.

```bash
cd frontend
npm install
npm run dev
```

Frontend: http://localhost:5173

Optional frontend API base URL: create `frontend/.env` with:

```env
VITE_API_BASE_URL=http://localhost:8080/api
```

## Main API routes
- `/api/events`
- `/api/venues`
- `/api/organizers`
- `/api/attendees`

Pagination:
- `/api/events/pagination?page=0&size=10&sortBy=eventDate&direction=asc`
- `/api/organizers/pagination?page=0&size=10&sortBy=name&direction=asc`
- `/api/attendees/pagination?page=0&size=10&sortBy=name&direction=asc`

Associate an attendee with a venue:
`POST /api/attendees/{attendeeId}/venues/{venueId}`

## Relationship note
Attendees are linked to Venues, not directly to Events. Therefore, event attendee queries return attendees linked to that event's venue. If event-specific registration is required, add a separate Event–Attendee relationship.

## Current implementation scope
The backend includes CRUD methods requested for all entities, DTO mapping, pagination, validation, global exception handling, CORS, and Swagger. The initial frontend provides dashboard counts and create/list/delete workflows. Edit forms, full pagination controls, and advanced detail views can be added as the next UI iteration.
