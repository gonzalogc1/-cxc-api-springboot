# ETAPA 1: Construcción con Maven
# Usamos una imagen que contiene Maven y JDK para compilar el proyecto.
# Usamos Java 21 para que coincida con el pom.xml
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Establecemos el directorio de trabajo
WORKDIR /app

# Copiamos los archivos de definición del proyecto para descargar dependencias
# Esto aprovecha el cache de Docker. Solo se re-descargan si el pom.xml cambia.
COPY pom.xml .
RUN mvn dependency:go-offline

# Copiamos el resto del código fuente y construimos el JAR
# Forzar rebuild sin caché
ARG CACHEBUST=1
RUN mvn clean package -DskipTests

# ETAPA 2: Ejecución
# Usamos una imagen base ligera, solo con el JRE necesario para ejecutar.
# Usamos Java 21 para ser consistentes.
FROM eclipse-temurin:21-jre-jammy

# Establecemos el directorio de trabajo
WORKDIR /app

# Copiamos solo el JAR construido de la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Exponemos el puerto de la aplicación
EXPOSE 8084

# Comando para iniciar la aplicación
CMD ["sh", "-c", "java -jar /app/app.jar --server.port=$PORT"]
