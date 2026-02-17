# Build stage
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# 1. Copiamos TODO el proyecto (el pom padre y todas las carpetas de los módulos)
COPY . .

# 2. Compilamos SOLO el módulo "Carrito-C" (y sus dependencias internas si las tuviera)
RUN mvn clean package -pl Carrito-C -am -DskipTests -B -q

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# 3. JAR generado en Carrito-C/target
ARG JAR_FILE=Carrito-C/target/carrito-c-0.0.1-SNAPSHOT.jar
COPY --from=build /app/${JAR_FILE} app.jar

EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
