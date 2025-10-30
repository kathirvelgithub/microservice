Docker quickstart for this microservices workspace

Overview
- Each microservice (eureka-server, api-gateway, customer, order) has a simple multi-stage Dockerfile that builds the jar with Maven and runs it on a lightweight JRE image.
- A `docker-compose.yml` at the repo root builds and starts all services on a single Docker network.

Prerequisites
- Docker Desktop (Windows) or Docker Engine
- At least 6-8GB free disk space and 4GB RAM available for Docker

Build & run with Docker Compose (recommended)
1. From the workspace root (where `docker-compose.yml` is located):

   # Build images and start containers
   docker compose up --build

2. Verify services:
   - Eureka UI: http://localhost:8761
   - API Gateway: http://localhost:8080
   - Customer service (direct): http://localhost:8082
   - Order service (direct): http://localhost:8081

Stopping and removing:
   docker compose down

Notes & tips
- The Dockerfiles perform a Maven build inside the container (multi-stage). That keeps your local environment clean but means builds may take longer the first time.
- Environment variables in `docker-compose.yml` set the Eureka server URL so services register with the containerized Eureka.
- If you prefer to build jars locally first (faster Docker builds), run `.
  mvnw.cmd -DskipTests package` inside each module and modify the Dockerfile to COPY the pre-built `target/*.jar` instead of doing a Maven build inside the image. I can update the Dockerfiles to this approach if you prefer.
