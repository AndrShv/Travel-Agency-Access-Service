FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

COPY target/travel-agency-access-service-1.0-SNAPSHOT.jar app.jar
EXPOSE 8085

ENTRYPOINT ["java", "-jar", "app.jar"]
