# Gamebox Web Application

A full-stack web application with Angular frontend, Java Spring Boot backend, and MySQL database, containerized with Docker.

## Project Structure

- `frontend/`: Angular application
- `backend/`: Spring Boot application
- `docker-compose.yml`: Docker Compose configuration

## Getting Started

1. Ensure Docker and Docker Compose are installed.
2. Run `docker-compose up --build` to build and start the application.
3. Access the frontend at http://localhost:4200
4. Backend API at http://localhost:8080

## Development

- Frontend: `cd frontend && npm start`
- Backend: `cd backend && ./mvnw spring-boot:run`

## Database

- MySQL runs on port 3306
- Database: gamebox
- User: gameboxuser
- Password: gameboxpass