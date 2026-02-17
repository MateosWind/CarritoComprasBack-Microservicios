# Build stage
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# 1. Copiamos TODO el proyecto (el pom padre y todas las carpetas de los módulos)
COPY . .

# 2. -pl usa el artifactId del pom (minúsculas). La ruta del JAR usa la carpeta tal cual en GitHub (Linux es case-sensitive).
RUN mvn clean package -pl eureka-server -am -DskipTests -B -q

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# 3. Ruta exacta de la carpeta en el repo (E mayúscula)
ARG JAR_FILE=Eureka-server/target/eureka-server-0.0.1-SNAPSHOT.jar
COPY --from=build /app/${JAR_FILE} app.jar

EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]
