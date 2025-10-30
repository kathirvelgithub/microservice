### Multi-stage Dockerfile: build with Maven, run with Eclipse Temurin JRE
FROM maven:3.8.8-eclipse-temurin-17 AS build
WORKDIR /workspace

# Copy only what we need for a single-module build
COPY pom.xml ./
COPY src ./src

# Build the jar (skip tests to keep it fast)
RUN mvn -DskipTests package

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /workspace/target/*.jar app.jar

EXPOSE 8761
ENTRYPOINT ["java","-jar","/app/app.jar"]
