# Student Result Management System — CI/CD with Jenkins

A complete CI/CD demonstration project using Java 17, Maven, JUnit 5, Jenkins, and Docker.

## Tech Stack
- Java 17 | Maven | JUnit 5 | Jenkins | Docker

## Project Structure
```
StudentResult-CICD/
├── src/main/java/com/example/    ← Application code
├── src/test/java/com/example/    ← JUnit 5 tests
├── pom.xml                       ← Maven build config
├── Dockerfile                    ← Container definition
├── Jenkinsfile                   ← CI/CD pipeline
└── README.md
```

## How to Run Locally

```bash
# Compile and test
mvn test

# Build JAR
mvn package

# Run the JAR
java -jar target/student-result-cicd.jar

# Docker
docker build -t student-result-app .
docker run student-result-app
```

## CI/CD Pipeline Stages
1. Checkout → 2. Compile → 3. Test → 4. Package → 5. Archive → 6. Docker Build → 7. Docker Run
