FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests clean package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/order-service-0.1.0-SNAPSHOT.jar /app/order-service.jar
EXPOSE 8083
ENTRYPOINT ["java","-jar","/app/order-service.jar"]