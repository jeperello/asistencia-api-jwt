# ETAPA 1: Construcción (Usando Eclipse Temurin)
FROM maven:3.8.7-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# ETAPA 2: Ejecución (Usando JRE ligero de Eclipse Temurin)
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
# Copiamos el jar generado. El asterisco ayuda si el nombre tiene versiones.
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
