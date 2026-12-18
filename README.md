# Feature Request Management System (FSD-14)

Simple full-stack starter project:
- Backend: Java 21, Spring Boot, Spring Data MongoDB, Swagger/OpenAPI
- Frontend: HTML, CSS, JavaScript
- Database: MongoDB Atlas or local MongoDB

## 1. Configure MongoDB
Open `backend/src/main/resources/application.properties` and replace the MongoDB connection string.
For Atlas, use your own connection string and database username/password. Do not upload real credentials to GitHub.

## 2. Run backend
Open a terminal in `backend` and run:
```powershell
mvn spring-boot:run
```
Backend: http://localhost:8080
Swagger UI: http://localhost:8080/swagger-ui/index.html

## 3. Run frontend
Open `frontend/index.html` in your browser. If browser requests are blocked, use VS Code Live Server.
The frontend calls `http://localhost:8080/api/requests`.

## API endpoints
- `POST /api/requests` — create request
- `GET /api/requests` — list all requests
- `GET /api/requests/{id}` — get one request
- `PUT /api/requests/{id}` — edit title/description/category
- `PATCH /api/requests/{id}/status` — update status (PENDING, APPROVED, REJECTED)
- `DELETE /api/requests/{id}` — delete request

This is a simple starter version without login/role security. Add authentication if your assignment rubric requires it.
