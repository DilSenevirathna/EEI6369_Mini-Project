
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY inventory-service/target/inventory-service-1.0.0.jar app.jar

RUN groupadd --system spring && \
    useradd --system --gid spring spring

USER spring

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]
