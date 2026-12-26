FROM eclipse-temurin:17-jre

WORKDIR /app

# Créer le dossier de stockage
RUN mkdir -p /app/data

# Copier le JAR
COPY target/REST_API_Devoir-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]