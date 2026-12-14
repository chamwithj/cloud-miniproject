# Stage 1: Build
FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .
RUN for i in 1 2 3 4 5; do mvn dependency:go-offline -B && exit 0 || sleep 20; done; exit 1

COPY src ./src
RUN for i in 1 2 3 4 5; do mvn clean package -DskipTests -B && exit 0 || sleep 20; done; exit 1

# Stage 2: Runtime
FROM eclipse-temurin:21-jre-alpine AS runner

WORKDIR /app

COPY --from=builder /app/target/*.jar ./app.jar

EXPOSE 4002

ENTRYPOINT ["java", "-jar", "app.jar"]