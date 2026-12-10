
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY order-service/target/order-service-1.0.0.jar app.jar

RUN groupadd --system spring && \
    useradd --system --gid spring spring

USER spring

EXPOSE 8083

ENTRYPOINT ["java", "-jar", "app.jar"]
