# Spring Boot to Render – Deployment Demo

A beginner-friendly Spring Boot REST API prepared from the supplied classroom practical.

## Endpoints
- `GET /` → `Welcome to Spring Boot Deployment Demo!`
- `GET /hello` → `Hello Students! Your application is deployed.`

## Stack
- Java 17
- Spring Boot 3.4.5
- Maven
- Spring Web
- Docker (multi-stage build)
- Render Docker Web Service

## Run locally
From this folder:

```bash
mvn spring-boot:run
```

Open:
- http://localhost:8080/
- http://localhost:8080/hello

## Build and run the JAR

```bash
mvn clean package -DskipTests
java -jar target/deploymentdemo-0.0.1-SNAPSHOT.jar
```

## Build and run with Docker (optional)

```bash
docker build -t deploymentdemo .
docker run --rm -p 8080:8080 -e PORT=8080 deploymentdemo
```

Then open http://localhost:8080/hello.

## Deploy on Render
1. Push this project to a GitHub repository.
2. In Render, create **New > Web Service** and connect the repository.
3. Select **Docker** as the runtime/environment.
4. Set Dockerfile Path to `./Dockerfile`.
5. If Docker Build Context is shown, use `.`.
6. Leave the Start Command blank; the Dockerfile ENTRYPOINT starts the JAR.
7. Deploy and test the Render URL at `/` and `/hello`.

The app reads the platform-provided `PORT` environment variable and falls back to `8080` for local use.

This is a learning demo. It does not include a database, login, or frontend.
