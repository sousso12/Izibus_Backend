# Étape 1 : Build avec Maven + JDK 21
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Étape 2 : Exécuter avec JDK 21
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Port utilisé par Render (via variable d'environnement PORT)
ENV PORT=8080
EXPOSE 8080

# Commande de démarrage
CMD ["java", "-jar", "app.jar"]
