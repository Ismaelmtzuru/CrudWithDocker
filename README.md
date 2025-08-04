# User Management Fullstack App

This project is a fullstack user management application built with:
- **Backend:** Java Spring Boot
- **Frontend:** React (Vite)
- **Database:** MySQL
- **Containerization:** Docker & Docker Compose

---

## Features

- Register new users
- List all users
- Persistent data storage with MySQL
- Full containerized deployment

---

## Project Structure

```
asessment/
├── frontend/
│   └── user-management/      # React (Vite) frontend
├── src/                      # Java Spring Boot backend
├── Dockerfile-backend        # Dockerfile for backend
├── Dockerfile-frontend       # Dockerfile for frontend
├── docker-compose.yaml       # Docker Compose orchestration
└── README.md
```

---

## Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) or [Rancher Desktop](https://rancherdesktop.io/)
- [Maven](https://maven.apache.org/) (for local backend build)
- [Node.js & npm](https://nodejs.org/) (for local frontend build, optional)

---

## Quick Start (with Docker Compose)

1. **Build the backend JAR:**
   ```sh
   cd asessment
   mvn clean package -DskipTests
   ```

2. **Build and run all services:**
   ```sh
   docker compose up --build
   ```

3. **Access the application:**
   - Frontend: [http://localhost/](http://localhost/)
   - Backend API: [http://localhost:8080/](http://localhost:8080/)
   - MySQL: `localhost:3306` (user: `root`, password: `123456`, database: `users_db`)

---

## Development

### Backend (Spring Boot)
- Source code is in the root `src/` folder.
- To run locally:
  ```sh
  mvn spring-boot:run
  ```

### Frontend (React)
- Source code is in `frontend/user-management/`.
- To run locally:
  ```sh
  cd frontend/user-management
  npm install
  npm run dev
  ```

---

## Environment Variables

- Backend database connection is configured in `application.properties` and overridden by Docker Compose.
- Frontend API URLs are hardcoded as `http://localhost:8080/` for development.

---

## Docker Compose Details

- **MySQL** data is persisted in a Docker volume (`db_data`).
- CORS is enabled in the backend for local development.
- All services are networked together automatically.

---

## Cleaning Up

To stop and remove all containers (but keep database data):

```sh
docker compose down
```

To remove all containers and database data:

```sh
docker compose down -v
```

---

## Notes

- Do **not** commit `target/`, `node_modules/`, `dist/`, or Docker volumes to version control.
- See `.gitignore` for details.

---

## License

MIT