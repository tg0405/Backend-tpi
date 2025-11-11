FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY tpi_backend/tracking_service/target/tracking_service.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
