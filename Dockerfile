# Use Java 17 official image
FROM eclipse-temurin:17-jdk-jammy

# Copy built jar
COPY target/productapi-0.0.1-SNAPSHOT.jar app.jar

# Run application (CORRECT ENTRYPOINT)
ENTRYPOINT ["java","-jar","app.jar"]