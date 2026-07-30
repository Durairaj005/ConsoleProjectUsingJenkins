# 📚 Student Result Management System — CI/CD Pipeline

> A complete, beginner-friendly CI/CD project using **Java 17 · Maven · JUnit 5 · Jenkins · Docker**
> This README explains **every step**, **why it happens**, and **real-life examples** so anyone can understand.

---

## 🗂️ Table of Contents

1. [What is This Project?](#-what-is-this-project)
2. [What is CI/CD?](#-what-is-cicd)
3. [Tech Stack Overview](#-tech-stack-overview)
4. [Project Structure](#-project-structure)
5. [The Source Code — What the App Does](#-the-source-code--what-the-app-does)
6. [pom.xml — The Maven Blueprint](#-pomxml--the-maven-blueprint)
7. [The CI/CD Pipeline — Jenkinsfile](#-the-cicd-pipeline--jenkinsfile)
8. [The Dockerfile — Packaging for the World](#-the-dockerfile--packaging-for-the-world)
9. [How to Run Locally](#-how-to-run-locally)
10. [End-to-End Flow Diagram](#-end-to-end-flow-diagram)
11. [Common Interview Questions](#-common-interview-questions)

---

## 🎯 What is This Project?

This is a **Student Result Management System** — a Java console application that:
- Accepts a student's name and marks for multiple subjects
- Calculates average, grade, and result (Pass/Fail)
- Prints a formatted result card

**But the real purpose is to demonstrate a complete CI/CD pipeline.**
Every time you push code to GitHub, Jenkins automatically:
1. Pulls the new code
2. Compiles it
3. Runs all automated tests
4. Packages it into a JAR file
5. Saves the JAR as a build artifact
6. Builds a Docker image
7. Runs the application inside a Docker container

**Real-world analogy:** Think of this like a car factory assembly line. Instead of workers building cars manually, machines automatically check quality, assemble parts, and deliver the finished car — every single time, without human error.

---

## 🔄 What is CI/CD?

### CI — Continuous Integration
> **"Continuously merge and verify code changes automatically."**

Whenever a developer pushes code:
- It is automatically compiled → tests are run → if tests fail, the team is notified immediately

**Real Example:** At Amazon, hundreds of developers push code daily. Without CI, merging all their code at the end of the month would cause thousands of conflicts and bugs. With CI, each push is tested immediately — problems are caught within minutes, not months.

### CD — Continuous Delivery / Deployment
> **"Continuously deliver tested, working software to users automatically."**

After CI succeeds:
- The app is packaged, containerized, and deployed automatically
- No manual steps, no human error

**Real Example:** Netflix deploys code changes **hundreds of times per day** using CI/CD. You watch a movie, and in the background Netflix is continuously improving the app without you ever noticing downtime.

---

## 🛠️ Tech Stack Overview

| Tool | Role | Real-World Analogy |
|------|------|--------------------|
| **Java 17** | Application language | The language the recipe is written in |
| **Maven** | Build automation tool | The kitchen appliance that follows the recipe |
| **JUnit 5** | Unit testing framework | Quality inspector checking each part before assembly |
| **Jenkins** | CI/CD automation server | The factory manager who runs the whole assembly line |
| **Docker** | Containerization platform | A shipping container — the app runs the same everywhere |
| **Git/GitHub** | Source code repository | The master blueprint stored safely in the cloud |

---

## 📁 Project Structure

```
StudentResult-CICD/
│
├── src/
│   ├── main/java/com/example/         ← Application source code
│   │   ├── Main.java                  ← Entry point (main menu, user input)
│   │   ├── Student.java               ← Student data model
│   │   ├── GradeCalculator.java       ← Grade & average logic
│   │   └── ResultService.java         ← Prints the formatted result
│   │
│   └── test/java/com/example/        ← Automated test code
│       ├── GradeCalculatorTest.java   ← Tests for grade logic
│       └── ResultServiceTest.java     ← Tests for result formatting
│
├── pom.xml                            ← Maven project config (the blueprint)
├── Dockerfile                         ← Instructions to build Docker image
├── Jenkinsfile                        ← CI/CD pipeline definition
├── .gitignore                         ← Files Git should ignore
└── README.md                          ← This file
```

---

## 💻 The Source Code — What the App Does

### `Student.java` — The Data Model
Holds a student's name and their subject-marks pairs.

**Real-world analogy:** Like a student's physical mark sheet form — a blank form with name and space to fill marks.

### `GradeCalculator.java` — The Brain
Calculates the average and returns a grade:

| Marks | Grade | Result |
|-------|-------|--------|
| 90–100 | A+ | Pass |
| 80–89 | A | Pass |
| 70–79 | B | Pass |
| 60–69 | C | Pass |
| 50–59 | D | Pass |
| 0–49 | F | Fail |

**Real-world analogy:** Like the teacher who calculates and grades papers.

### `ResultService.java` — The Printer
Takes a Student object and prints a formatted result card to the console.

**Real-world analogy:** Like the school office that prints and issues the report card.

### `Main.java` — The Entry Point
- Runs the interactive menu loop
- Accepts student name and marks from the user
- Calls `ResultService` to display results
- Asks if you want to add another student

**Real-world analogy:** Like the receptionist who takes input from parents/students, processes it, and hands back the result.

---

## 📄 pom.xml — The Maven Blueprint

> `pom.xml` = **Project Object Model**. It is the **heart of every Maven project**.
> Jenkins reads this file to know how to compile, test, and package your application.

**Real-world analogy:** Like a recipe card in a restaurant kitchen. The chef (Maven) reads the recipe (pom.xml) to know what ingredients to buy, how to prepare them, and how to serve the final dish.

### Key Sections Explained

#### 1. Project Coordinates — The Identity Tag

```xml
<groupId>com.studentresult</groupId>
<artifactId>student-result-cicd</artifactId>
<version>1.0-SNAPSHOT</version>
```

| Tag | Meaning | Example |
|-----|---------|---------|
| `groupId` | Your organization/company | `com.google`, `org.apache` |
| `artifactId` | This specific project name | `gmail`, `tomcat` |
| `version` | Current version | `1.0-SNAPSHOT` (in development) |

- Together these 3 form a **globally unique identifier** for your project in the Maven world.
- **`-SNAPSHOT`** means "still in development, not a final release." Maven always downloads the latest SNAPSHOT. Release versions (e.g., `1.0`) are permanent and cannot be overwritten.

**Real-world analogy:** Like a product barcode — `com.studentresult:student-result-cicd:1.0` uniquely identifies this software product worldwide.

#### 2. Properties — Configuration Variables

```xml
<properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <junit.version>5.10.1</junit.version>
</properties>
```

**Why?** Define versions once, use them everywhere. If JUnit releases version `5.11.0`, you update it in **one place** instead of hunting through 10 lines.

**Real-world analogy:** Like a settings file in your phone. Change the font size in one place, it applies everywhere — you don't change each app individually.

**`UTF-8` encoding** prevents "works on my machine" bugs:
- Your Windows machine uses `Windows-1252` encoding by default
- Jenkins typically runs on Linux which uses `UTF-8`
- Without this setting, special characters (é, ñ, ₹) could look broken on Jenkins
- This setting forces both to use UTF-8 — consistent everywhere

#### 3. Dependencies — External Libraries

```xml
<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter-api</artifactId>
        <version>${junit.version}</version>
        <scope>test</scope>
    </dependency>
    <!-- junit-jupiter-engine, junit-jupiter-params -->
</dependencies>
```

**What is a dependency?** Code written by someone else that you reuse in your project. Instead of writing a testing framework from scratch, you use JUnit.

**What is `scope: test`?** This dependency is ONLY used during testing — it is NOT included in the final JAR. This keeps the production JAR small and clean.

**Real-world analogy:** A construction company uses a crane (JUnit) only while building a house. Once the house is complete (the JAR), the crane is removed — it doesn't become part of the house.

| JUnit 5 Module | Purpose |
|----------------|---------|
| `junit-jupiter-api` | Provides `@Test`, `@BeforeEach`, `assertEquals` annotations — what you write tests WITH |
| `junit-jupiter-engine` | The engine that actually RUNS the tests — think of it as the motor |
| `junit-jupiter-params` | Enables `@ParameterizedTest` — run the same test with different input values |

**Analogy for API vs Engine:**
> API = the steering wheel and pedals (what the driver interacts with)
> Engine = the motor under the hood (what actually does the work)

#### 4. Build Plugins — Maven's Power Tools

```xml
<build>
    <plugins>
        <!-- Plugin 1: Surefire — runs tests -->
        <!-- Plugin 2: Compiler — compiles Java -->
        <!-- Plugin 3: JAR — creates executable JAR -->
    </plugins>
</build>
```

**Difference between Dependency and Plugin:**
- **Dependency** → library your APPLICATION uses (e.g., JUnit for tests)
- **Plugin** → tool that MAVEN uses during the build process (e.g., Surefire to run tests)

**Analogy:** Ingredients (dependencies) go INTO the cake. The oven (plugin) is used TO BAKE the cake. The oven doesn't end up in the cake.

##### Plugin 1: Maven Surefire Plugin

```xml
<artifactId>maven-surefire-plugin</artifactId>
<version>3.2.2</version>
```

**Purpose:** Runs all your JUnit tests automatically during `mvn test`.

**Why do we need to configure it explicitly?**
Maven's built-in test runner only supports JUnit 4 by default. Without Surefire 3.x configured, JUnit 5 tests are **silently skipped** — zero tests run, the build passes, but your code is untested. This is extremely dangerous in CI/CD.

**Real-world analogy:** Like a quality inspector at a factory. Without the right inspector, defective products ship to customers undetected. Surefire is the correct inspector for JUnit 5 products.

##### Plugin 2: Maven Compiler Plugin

```xml
<artifactId>maven-compiler-plugin</artifactId>
<version>3.11.0</version>
<!-- Enforces Java 17 syntax -->
```

**Purpose:** Tells Maven to compile your code using Java 17 syntax. Without this, old compiler rules apply and modern Java features (records, text blocks, sealed classes) may fail.

##### Plugin 3: Maven JAR Plugin

```xml
<artifactId>maven-jar-plugin</artifactId>
<!-- Sets main class and final JAR name -->
<mainClass>com.example.Main</mainClass>
<finalName>student-result-cicd</finalName>
```

**Purpose:**
- `mainClass` → tells Java which class to run when you execute `java -jar app.jar`. Without this, you get: `no main manifest attribute, in student-result-cicd.jar` error.
- `finalName` → gives the JAR a consistent name (`student-result-cicd.jar`) instead of a version-dependent name (`student-result-cicd-1.0-SNAPSHOT.jar`). This means the Dockerfile never needs updating when the version changes.

---

## 🚀 The CI/CD Pipeline — Jenkinsfile

> The `Jenkinsfile` defines your CI/CD pipeline as **code**.
> Jenkins reads this file and automatically runs all stages in order whenever you push code.

**Real-world analogy:** Like an automated factory assembly line. Each stage is a station on the line. The product (your code) moves through each station automatically — no human touches it between stations.

### Pipeline Configuration

```groovy
agent any       // Run on any available Jenkins agent/worker
tools {
    maven 'Maven-3.9'   // Use Maven 3.9 (pre-configured in Jenkins)
}
environment {
    APP_NAME       = 'student-result-cicd'
    DOCKER_IMAGE   = 'student-result-app'
    CONTAINER_NAME = 'student-result-container'
}
```

**`agent any`** — Jenkins can have multiple worker machines (agents). `agent any` means "run this pipeline on whichever worker is free right now."

**`environment`** — Variables defined once, used throughout. If you rename the app, change it in one place.

---

### Stage 1: Checkout 🔄

```groovy
stage('Checkout') {
    steps {
        checkout scm
    }
}
```

**What happens:** Jenkins pulls the latest code from GitHub (or whatever source control you're using — `scm` = Source Control Management).

**Why it happens:** Jenkins needs a fresh copy of your code. It doesn't assume what's already on the server is current — it always fetches the exact version that triggered the build.

**Real-world analogy:** Imagine you're a baker. Every morning before baking, you go to the pantry and pull out the freshest ingredients. You don't use yesterday's leftover dough. Jenkins does the same — it always starts with the latest code from the repository.

**What if skipped?** Jenkins might build old, stale code. A developer's bug fix would not be tested, and broken code could reach production.

---

### Stage 2: Compile ⚙️

```groovy
stage('Compile') {
    steps {
        bat 'mvn compile'
    }
}
```

**What happens:** Maven reads your `.java` files and converts them to `.class` (bytecode) files that the Java Virtual Machine (JVM) can execute. Output goes to `target/classes/`.

**Why it happens:** Computers cannot run `.java` source files directly. Java source must be translated (compiled) into bytecode first. This also catches **syntax errors** immediately.

**Real-world analogy:** Writing a recipe in English. Before the robot chef can cook it, you must translate it into robot language. Compilation is that translation step.

**What `mvn compile` does internally:**
1. Reads `pom.xml` to learn the Java version (17) and encoding (UTF-8)
2. Downloads the Maven Compiler Plugin if not cached
3. Compiles `src/main/java/**/*.java` → `target/classes/`
4. If any file has a syntax error (missing semicolon, wrong method name), it **STOPS here** with an error message

**What if it fails?** A typo or syntax error (e.g., `Systemm.out.println` instead of `System.out.println`) will be caught here. The rest of the pipeline won't run. The developer is notified immediately.

---

### Stage 3: Test 🧪

```groovy
stage('Test') {
    steps {
        bat 'mvn test'
    }
    post {
        always {
            junit 'target/surefire-reports/*.xml'  // Publish test report to Jenkins dashboard
        }
        failure {
            echo '❌ Tests FAILED! Stopping pipeline. No deployment will happen.'
        }
    }
}
```

**What happens:** Maven runs all JUnit 5 test classes in `src/test/java/`. Surefire plugin executes every method annotated with `@Test` and reports pass/fail. Test results are saved as XML files in `target/surefire-reports/`.

**Why it happens:** This is the **Quality Gate** — the most critical stage of CI/CD. Tests verify that your code behaves correctly. If any test fails, the pipeline STOPS. No broken code ever gets packaged or deployed.

**Real-world analogy:** Before a car leaves the factory, it goes through quality control. Engineers check brakes, engine, lights. If the brakes fail the test, the car is not shipped. JUnit tests are your software's brakes check.

**What our tests verify:**

| Test Class | What it Tests | Example |
|-----------|---------------|---------|
| `GradeCalculatorTest` | Grade calculation logic | `marks=95` → grade should be `A+` |
| `ResultServiceTest` | Result formatting | Student with marks 50-100 → should print Pass |

**Example of a JUnit test:**
```java
@Test
void testGradeForExcellentMarks() {
    // Given: a student scored 95
    // When: we calculate the grade
    String grade = calculator.calculateGrade(95);
    // Then: the grade should be A+
    assertEquals("A+", grade);
}
```

**`post { always { junit '...' } }`** — Even if tests fail, Jenkins still reads the XML reports and shows a test summary dashboard. This helps you see WHICH tests failed, not just "something broke."

**What if tests fail?** The pipeline stops immediately. Docker Build and Docker Run stages are skipped. No broken application is deployed. The team is notified. This is the **entire point of CI/CD** — fail fast, fail early.

---

### Stage 4: Package 📦

```groovy
stage('Package') {
    steps {
        bat 'mvn package -DskipTests'
    }
}
```

**What happens:** Maven compiles all classes (again, to be sure) and bundles them into a single executable JAR file: `target/student-result-cicd.jar`

**Why `-DskipTests`?** Tests already ran in Stage 3. Running them again would waste time. `-DskipTests` tells Maven: "skip testing, I already did that."

**Why a JAR?** A JAR (Java ARchive) is a single, self-contained file that bundles:
- All your compiled `.class` files
- `META-INF/MANIFEST.MF` (tells Java which class has the `main()` method)
- Any resource files

**Real-world analogy:** Think of packaging like putting your baked cookies into a box. The cookie (app) was made in earlier stages. This stage just puts it in a neat, transportable box (JAR) that can be shipped anywhere.

**Why `-DskipTests` is safe here:** Tests were already run in Stage 3. If they passed, we know the code is good. Running them again serves no purpose and just adds build time.

**Output:** `target/student-result-cicd.jar` — a self-contained JAR ready to run on any machine with Java 17.

---

### Stage 5: Archive Artifacts 📂

```groovy
stage('Archive Artifacts') {
    steps {
        archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
    }
}
```

**What happens:** Jenkins saves a copy of the JAR file permanently in its build history. You can download it from the Jenkins dashboard at any time. `fingerprint: true` creates an MD5 hash of the file for tracking.

**Why it happens:**
- **Traceability:** You can see exactly which JAR was produced from which commit
- **Rollback:** If the new version has a bug in production, you can download the last good JAR from Jenkins and re-deploy it manually
- **Audit:** Compliance requirements often demand proof of exactly what was deployed

**Real-world analogy:** Like a company keeping copies of every contract signed. If there's ever a dispute about what was agreed upon, you can pull the exact document. Jenkins keeps the exact JAR that was deployed — no guessing.

**`fingerprint: true`** creates a unique hash (like a DNA fingerprint) of the JAR. If someone asks "is this the JAR from build #42?", Jenkins can verify it by comparing hashes.

---

### Stage 6: Docker Build 🐳

```groovy
stage('Docker Build') {
    steps {
        bat "docker build -t student-result-app:latest ."
    }
}
```

**What happens:** Docker reads the `Dockerfile` in the project root and builds a Docker image named `student-result-app:latest`. This image contains:
- A minimal Java 17 runtime (Alpine Linux based — only ~80MB)
- Your application JAR
- Instructions to run the JAR on startup

**Why Docker?**

**Problem without Docker:**
- Works on developer's Windows machine (Java 17, correct settings)
- Fails on colleague's Mac (Java 11, different settings)
- Fails on Linux production server (different OS, missing dependencies)
- Classic "works on my machine" problem

**Solution with Docker:**
- Package the app AND its environment together
- The same Docker image runs identically on Windows, Mac, Linux, AWS, Azure — everywhere

**Real-world analogy:** Imagine shipping a piece of IKEA furniture:
- **Without Docker:** You send the furniture parts (JAR) and hope the customer has the right screwdriver and instructions. They might not.
- **With Docker:** You send the furniture pre-assembled in a sealed box. It arrives ready to use, no tools required.

**The Dockerfile explained:**
```dockerfile
FROM eclipse-temurin:17-jre-alpine   # Start with a minimal Java 17 environment
WORKDIR /app                          # Create and enter the /app directory inside container
COPY target/student-result-cicd.jar app.jar  # Copy our JAR into the container
CMD ["java", "-jar", "app.jar"]       # Run the JAR when container starts
```

**Why `alpine`?** Alpine Linux is an ultra-minimal Linux distribution. The `eclipse-temurin:17-jre-alpine` base image is ~80MB vs ~300MB for the regular version. Smaller = faster to download and deploy.

**Why `jre` not `jdk`?** JDK (Java Development Kit) includes compiler tools needed for development. JRE (Java Runtime Environment) only includes what's needed to RUN Java. Since the JAR is already compiled, we only need JRE — smaller and more secure.

---

### Stage 7: Docker Run 🚀

```groovy
stage('Docker Run') {
    steps {
        bat """
            docker stop student-result-container 2>NUL || echo Container not running
            docker rm   student-result-container 2>NUL || echo Container not found
            docker run --name student-result-container student-result-app:latest
        """
    }
}
```

**What happens (in 3 sub-steps):**

**Sub-step 1: `docker stop`**
- Gracefully stops the old running container (if any)
- `2>NUL || echo Container not running` — suppresses the error if no container is running. This makes the pipeline robust — it won't fail just because there's nothing to stop.

**Sub-step 2: `docker rm`**
- Removes the stopped container completely
- Why? Docker doesn't let you create a new container with the same name if the old one still exists. Clean up first.

**Sub-step 3: `docker run`**
- Creates and starts a **fresh** container from the new image
- `--name student-result-container` → gives it a predictable name for future stop/rm operations

**Why stop → rm → run instead of just restarting?**
- We want to guarantee the container is running the **latest** image, not a cached old version
- This pattern is standard in CI/CD: always deploy fresh from the newly built image

**Real-world analogy:** Like replacing a traffic signal:
1. Turn off the old signal (`docker stop`)
2. Remove the old signal from the pole (`docker rm`)
3. Install and turn on the new signal (`docker run`)

You can't install the new signal while the old one is still on the pole.

---

### Post-Pipeline Notifications

```groovy
post {
    success { echo '✅ Pipeline SUCCEEDED! Application deployed successfully.' }
    failure { echo '❌ Pipeline FAILED! Check the logs above for errors.' }
    always  { echo '📋 Pipeline finished. Check Console Output for full details.' }
}
```

**`always`** — Runs no matter what (success or failure). Good for cleanup tasks.
**`success`** — Only runs when all stages passed. Used to notify team of successful deployment.
**`failure`** — Only runs when any stage failed. Used to alert the team to investigate.

**Real-world use:** Teams configure this to send Slack messages or emails: "Build #147 FAILED in Test stage — John's commit broke the grade calculator!"

---

## 🐳 The Dockerfile — Packaging for the World

```dockerfile
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/student-result-cicd.jar app.jar
CMD ["java", "-jar", "app.jar"]
```

### Line-by-Line Explanation

| Line | Command | Purpose | Analogy |
|------|---------|---------|---------|
| 1 | `FROM eclipse-temurin:17-jre-alpine` | Use Java 17 Alpine as the base | Rent a furnished studio apartment (OS + Java already there) |
| 2 | `WORKDIR /app` | Set working directory inside container | Go to the living room, that's where work happens |
| 3 | `COPY target/student-result-cicd.jar app.jar` | Copy JAR into container | Move your belongings into the apartment |
| 4 | `CMD ["java", "-jar", "app.jar"]` | Command to run when container starts | The "on switch" — what runs when you open the door |

**Why `eclipse-temurin`?** It is the official, OpenJDK-based Java distribution maintained by the Eclipse Foundation. It is the recommended Java runtime for production Docker images.

---

## ▶️ How to Run Locally

### Prerequisites
- Java 17 installed (`java -version`)
- Maven installed (`mvn -version`)
- Docker Desktop installed and running (for Docker stages)

### Run with Maven

```bash
# Step 1: Compile source code
mvn compile

# Step 2: Run all unit tests
mvn test

# Step 3: Package into JAR (skipping tests, already done)
mvn package -DskipTests

# Step 4: Run the JAR directly
java -jar target/student-result-cicd.jar
```

### Run with Docker

```bash
# Step 1: Build the Docker image
docker build -t student-result-app .

# Step 2: Run the container interactively (needed for console input)
docker run -it student-result-app

# Step 3: Stop and remove container when done
docker stop student-result-container
docker rm student-result-container
```

### Run the Full Jenkins Pipeline

1. Open Jenkins in your browser (`http://localhost:8080`)
2. Create a new **Pipeline** job
3. Set **Pipeline script from SCM** → Git → your repository URL
4. Click **Build Now**
5. Watch all 7 stages turn green ✅

---

## 🔁 End-to-End Flow Diagram

```
Developer pushes code to GitHub
            │
            ▼
    Jenkins detects push
    (via webhook or poll)
            │
            ▼
  ┌─────────────────────┐
  │  Stage 1: Checkout  │  ← Pull latest code from GitHub
  └─────────┬───────────┘
            │
            ▼
  ┌─────────────────────┐
  │  Stage 2: Compile   │  ← mvn compile → .java → .class
  └─────────┬───────────┘
            │
            ▼
  ┌─────────────────────┐
  │   Stage 3: Test     │  ← mvn test → JUnit 5 → Pass/Fail
  └─────────┬───────────┘
       FAIL ↓              PASS ↓
  Pipeline STOPS    ┌──────────────────────┐
  Team notified     │  Stage 4: Package    │  ← mvn package → .jar
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │ Stage 5: Archive     │  ← Save JAR in Jenkins
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │ Stage 6: Docker      │  ← docker build → image
                    │         Build        │
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │ Stage 7: Docker Run  │  ← docker run → live app
                    └──────────┬───────────┘
                               │
                               ▼
                    ✅ Application is LIVE!
```

---

## ❓ Common Interview Questions

### Maven
| Question | Answer |
|----------|--------|
| What is `pom.xml`? | Project Object Model — Maven's configuration file that defines dependencies, plugins, and build settings |
| What is SNAPSHOT? | A development version. Maven always fetches the latest SNAPSHOT. Release versions are immutable. |
| Difference between dependency and plugin? | Dependency = library your app uses; Plugin = tool Maven uses during build |
| What is Maven scope `test`? | Dependency only available during test phase; not included in final JAR |
| What does `mvn package` do? | Compiles code, runs tests, and creates a JAR file in the `target/` directory |

### JUnit 5
| Question | Answer |
|----------|--------|
| JUnit 4 vs JUnit 5? | JUnit 5 = Platform + Jupiter + Vintage. Supports Java 8+, parameterized tests, better exception handling |
| What is `@ParameterizedTest`? | Runs same test method multiple times with different input values — reduces duplication |
| What does Surefire plugin do? | Runs JUnit tests during `mvn test` and generates XML reports for Jenkins |

### Docker
| Question | Answer |
|----------|--------|
| What is a Docker image vs container? | Image = blueprint (like a class); Container = running instance (like an object) |
| Why Alpine? | Ultra-minimal Linux (~5MB). Smaller images = faster downloads, smaller attack surface |
| Why JRE not JDK in Docker? | JRE only runs Java. JDK compiles + runs. Production only needs to run, not compile. |
| What is `WORKDIR`? | Sets the working directory inside the container for subsequent commands |

### Jenkins / CI/CD
| Question | Answer |
|----------|--------|
| What is a Jenkinsfile? | A text file defining the CI/CD pipeline as code, checked into version control |
| What is `agent any`? | Run the pipeline on any available Jenkins worker/agent |
| Why stop → rm → run? | Ensures the container always uses the freshest image; avoids name conflicts |
| What is `post { always }`? | Block that runs regardless of pipeline success or failure; used for cleanup/notifications |
| Why skip tests in Package stage? | Tests already ran in the Test stage; running twice wastes time without adding value |

---

## 👨‍💻 Author

**Student Result Management System — CI/CD Demo Project**
Built to demonstrate industry-standard CI/CD practices with Java, Maven, JUnit 5, Jenkins, and Docker.

> 💡 **Tip:** If you're learning CI/CD, trace through each stage in the `Jenkinsfile`, then read the corresponding section in this README. Each stage is a building block — understand one, and the next becomes clear.
