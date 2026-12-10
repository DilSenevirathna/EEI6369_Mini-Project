
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY gateway/target/gateway-1.0.0.jar app.jar

RUN groupadd --system spring && \
    useradd --system --gid spring spring

USER spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
