# 🔹 Etapa 1: construir el JAR
FROM maven:3.9.8-eclipse-temurin-21 AS build

WORKDIR /app

# Copiar pom.xml y descargar dependencias en cache
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar el proyecto completo y construir
COPY . .
RUN mvn clean package -DskipTests

# -------------------------------
# 🔹 Etapa 2: imagen final ligera
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copiar el jar generado de la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Exponer puerto
EXPOSE 8080

# Ejecutar la API
ENTRYPOINT ["java", "-jar", "app.jar"]
