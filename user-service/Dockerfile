
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY user-service/target/user-service-1.0.0.jar app.jar

RUN groupadd --system spring && \
    useradd --system --gid spring spring

USER spring

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]
