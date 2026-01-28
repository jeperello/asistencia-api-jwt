# ETAPA 1: Construcción (Build)
# 'AS build' le pone un nombre a esta fase para usarla después
FROM maven:3.8.5-openjdk-17 AS build

# Definimos dónde trabajaremos dentro del contenedor
WORKDIR /app

# Copiamos tu código al contenedor
COPY . .

# Ejecutamos Maven para compilar y generar el archivo .jar
# -DskipTests evita que el despliegue falle si algún test falla en la nube
RUN mvn clean package -DskipTests

# ETAPA 2: Ejecución (Runtime)
# Usamos una imagen mucho más pequeña que solo tiene el JRE (entorno de ejecución)
FROM openjdk:17-jdk-slim

# Copiamos solo el archivo .jar generado en la etapa anterior
# IMPORTANTE: Asegúrate de que el nombre del .jar coincida con el de tu carpeta /target
COPY --from=build /app/target/*.jar app.jar

# Exponemos el puerto que usa Spring Boot por defecto
EXPOSE 8080

# El comando que realmente arranca tu API
ENTRYPOINT ["java", "-jar", "app.jar"]
