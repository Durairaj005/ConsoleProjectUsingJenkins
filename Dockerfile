# =====================================================
# Dockerfile — Student Result Management System
# =====================================================
# Stage: Single-stage build
# Base Image: eclipse-temurin (official OpenJDK)
# =====================================================

# Use official Java 17 JRE (slim = smaller image size)
FROM eclipse-temurin:17-jre-alpine

# Set working directory inside the container
WORKDIR /app

# Copy the built JAR from Maven target folder into the container
COPY target/student-result-cicd.jar app.jar

# Run the JAR when the container starts
CMD ["java", "-jar", "app.jar"]
