# Build stage
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# 1. Copiamos TODO el proyecto (el pom padre y todas las carpetas de los módulos)
COPY . .

# 2. Compilamos SOLO el módulo "Api-gateway" (y sus dependencias internas si las tuviera)
RUN mvn clean package -pl Api-gateway -am -DskipTests -B -q

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# 3. JAR generado en Api-gateway/target
ARG JAR_FILE=Api-gateway/target/api-gateway-0.0.1-SNAPSHOT.jar
COPY --from=build /app/${JAR_FILE} app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
