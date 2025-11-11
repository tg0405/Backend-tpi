FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY tpi_backend/billing_service/target/billing-service.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
