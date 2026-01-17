# --- Stage 1: Build the JAR ---
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Skip tests to speed up the build in Docker
RUN mvn clean package -DskipTests

# --- Stage 2: Run the Application ---
# SWITCHED: Using the standard JRE image which supports Apple Silicon (ARM64)
FROM eclipse-temurin:17-jre
WORKDIR /app
# Copy only the built JAR from the previous stage
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]