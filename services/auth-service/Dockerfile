## Build stage
FROM maven:3.9.6-eclipse-temurin-17 as builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests clean package

## Runtime stage
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/auth-service-0.1.0-SNAPSHOT.jar /app/auth-service.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/auth-service.jar"]