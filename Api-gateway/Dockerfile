# Build stage
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# 1. Copiamos TODO el proyecto (el pom padre y todas las carpetas de los módulos)
COPY . .

# 2. -pl usa el artifactId (minúsculas). JAR path = carpeta exacta en GitHub.
RUN mvn clean package -pl api-gateway -am -DskipTests -B -q

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# 3. Ruta exacta de la carpeta en el repo
ARG JAR_FILE=Api-gateway/target/api-gateway-0.0.1-SNAPSHOT.jar
COPY --from=build /app/${JAR_FILE} app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
