FROM mysql:8.0

COPY ./src/basedatos/optica.sql /docker-entrypoint-initdb.d/01-optica.sql


FROM eclipse-temurin:8-jre

WORKDIR /app

# Ejecutable principal
COPY dist/SistemaExperto.jar ./SistemaExperto.jar

# Dependencias externas
COPY dist/lib/ ./lib/

# Directorio para recursos de la aplicación
COPY src/basededatos/ ./basededatos/

# Configuración de conexión
ENV DB_HOST=mysql
ENV DB_PORT=3306
ENV DB_NAME=optica

# Ejecutar aplicación
CMD ["java", "-jar", "SistemaExperto.jar"]
