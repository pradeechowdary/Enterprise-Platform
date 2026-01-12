FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests clean package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/telemetry-service-0.1.0-SNAPSHOT.jar /app/telemetry-service.jar
EXPOSE 8084
ENTRYPOINT ["java","-jar","/app/telemetry-service.jar"]