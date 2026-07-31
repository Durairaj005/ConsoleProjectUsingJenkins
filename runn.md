# 🚀 How to Run — Student Result Management System

> A complete step-by-step guide to run this Java Maven project locally, via tests, Docker, and Jenkins CI/CD.

---

## 📋 Table of Contents

- [Prerequisites](#prerequisites)
- [Method 1: Run via Maven (Terminal)](#method-1-run-via-maven-terminal)
- [Method 2: Run Tests Only](#method-2-run-tests-only)
- [Method 3: Run with VS Code](#method-3-run-with-vs-code)
- [Method 4: Run via Docker](#method-4-run-via-docker)
- [Method 5: Run via Jenkins CI/CD](#method-5-run-via-jenkins-cicd)
- [Runtime Input Guide](#runtime-input-guide)

---

## ✅ Prerequisites

Make sure the following tools are installed before running the project:

| Tool | Version | Check Command |
|------|---------|---------------|
| Java JDK | 8 or higher | `java -version` |
| Apache Maven | 3.6+ | `mvn -version` |
| Git | Any | `git --version` |
| Docker *(optional)* | Any | `docker --version` |

---

## Method 1: Run via Maven (Terminal)

### Step 1 — Clone the Repository

```bash
git clone https://github.com/Durairaj005/ConsoleProjectUsingJenkins.git
cd ConsoleProjectUsingJenkins
```

### Step 2 — Compile the Project

```bash
mvn compile
```

### Step 3 — Run the Application

```powershell
# PowerShell (VS Code terminal on Windows)
mvn exec:java "-Dexec.mainClass=com.example.Main"
```

```bash
# Bash / Linux / Git Bash
mvn exec:java -Dexec.mainClass="com.example.Main"
```

### Step 4 — Clean and Build (Full Build)

```bash
mvn clean install
```

---

## Method 2: Run Tests Only

### Run All Tests

```bash
mvn test
```

### Run a Specific Test Class

```powershell
# PowerShell (Windows)
mvn "-Dtest=GradeCalculatorTest" test
mvn "-Dtest=ResultServiceTest" test
```

```bash
# Bash / Git Bash
mvn -Dtest=GradeCalculatorTest test
mvn -Dtest=ResultServiceTest test
```

### Run Tests with Detailed Output

```powershell
mvn test -e
```

---

## Method 3: Run with VS Code

### Step 1 — Open Project in VS Code

```bash
code .
```

Or: **File → Open Folder** → select `StudentResult-CICD`

### Step 2 — Install Recommended Extensions

Open the Extensions panel (`Ctrl + Shift + X`) and install:

- ✅ **Extension Pack for Java** *(by Microsoft)*
- ✅ **Maven for Java** *(by Microsoft)*

### Step 3 — Open Terminal in VS Code

Press **Ctrl + `** (backtick) to open the integrated terminal.

### Step 4 — Run the Project

> ⚠️ **PowerShell Note:** Wrap `-D` arguments in quotes — PowerShell treats `-D` as a flag separator!

```powershell
mvn compile
mvn exec:java "-Dexec.mainClass=com.example.Main"
```

### Step 5 — Use the ▶ Run Button *(after installing extensions)*

- Open `src/main/java/com/example/Main.java`
- Click the **▶ Run Java** button at the top-right corner of VS Code
- The integrated terminal will open and the program will start asking for inputs

### Useful VS Code Keyboard Shortcuts

| Action | Shortcut |
|--------|----------|
| Open Terminal | `Ctrl + `` |
| Run Tests | `Ctrl + Shift + P` → `Java: Run Tests` |
| Stop Running Program | `Ctrl + C` in terminal |
| Format Code | `Shift + Alt + F` |

---

## Method 4: Run via Docker

### Step 1 — Build the Docker Image

```bash
docker build -t student-result-app .
```

### Step 2 — Run the Docker Container

```bash
docker run -it student-result-app
```

> ⚠️ The `-it` flag is required because this is an **interactive** console application that needs runtime input.

### Step 3 — Verify the Image was Created

```bash
docker images
```

### Step 4 — Stop and Remove the Container

```bash
# List running containers
docker ps

# Stop a container
docker stop <container-id>

# Remove the container
docker rm <container-id>
```

---

## Method 5: Run via Jenkins CI/CD

### Prerequisites for Jenkins

- Jenkins installed and running
- Docker installed on the Jenkins server
- GitHub webhook configured (or manual trigger)

### Step 1 — Create a New Pipeline Job in Jenkins

1. Open Jenkins → Click **New Item**
2. Name it `StudentResult-Pipeline`
3. Select **Pipeline** → Click **OK**

### Step 2 — Configure the Pipeline

Under **Pipeline** section:
- **Definition**: `Pipeline script from SCM`
- **SCM**: `Git`
- **Repository URL**: `https://github.com/Durairaj005/ConsoleProjectUsingJenkins.git`
- **Branch**: `*/main`
- **Script Path**: `Jenkinsfile`

### Step 3 — Run the Pipeline

Click **Build Now** — Jenkins will automatically:

```
Stage 1: Checkout   → Pulls latest code from GitHub
Stage 2: Build      → mvn compile
Stage 3: Test       → mvn test
Stage 4: Package    → mvn package -DskipTests
Stage 5: Docker     → docker build + docker run
```

### Step 4 — View Build Results

- Green ✅ = All stages passed
- Red ❌ = Check the **Console Output** for errors

---

## ⌨️ Runtime Input Guide

Once the application starts, it will prompt you interactively:

```
╔══════════════════════════════════════════╗
║   STUDENT RESULT MANAGEMENT SYSTEM       ║
╚══════════════════════════════════════════╝

Enter Student Name (or 'exit' to quit):   → Example: John
How many subjects? (1-10):                → Example: 3

  Subject 1 Name  :                       → Example: Maths
  Subject 1 Marks :                       → Example: 85

  Subject 2 Name  :                       → Example: Science
  Subject 2 Marks :                       → Example: 90

  Subject 3 Name  :                       → Example: English
  Subject 3 Marks :                       → Example: 78

Add another student? (yes/no):            → Type: yes or no
```

### Input Rules

| Input Prompt | Valid Values | Notes |
|---|---|---|
| Student Name | Any text | Type `exit` to quit the program |
| No. of Subjects | 1 to 10 | Must be a whole number |
| Subject Name | Any text | Leave blank → auto-named `Subject 1`, etc. |
| Marks | 0 to 100 | Must be a whole number |
| Another student? | `yes` / `y` or `no` / `n` | Case-insensitive |

### Expected Output After Input

```
╔══════════════════════════════════════════╗
║         STUDENT RESULT CARD              ║
╚══════════════════════════════════════════╝
  Student Name : John
  Maths        : 85
  Science      : 90
  English      : 78
  ──────────────────────────────────────
  Total Marks  : 253
  Average      : 84.33
  Grade        : A
  Status       : PASS
╚══════════════════════════════════════════╝
```

---

## 🗂️ Project Structure

```
StudentResult-CICD/
├── src/
│   ├── main/java/com/example/
│   │   ├── Main.java             ← Entry point (runtime input here)
│   │   ├── Student.java          ← Student data model
│   │   ├── GradeCalculator.java  ← Grade/average logic
│   │   └── ResultService.java    ← Result printing service
│   └── test/java/com/example/
│       ├── GradeCalculatorTest.java  ← Unit tests
│       └── ResultServiceTest.java    ← Unit tests
├── Dockerfile                    ← Docker build instructions
├── Jenkinsfile                   ← CI/CD pipeline definition
├── pom.xml                       ← Maven build configuration
└── runn.md                       ← ← You are here!
```

---

## ❓ Common Errors & Fixes

| Error | Cause | Fix |
|-------|-------|-----|
| `mvn: command not found` | Maven not installed | Install Maven & add to PATH |
| `java: command not found` | JDK not installed | Install JDK & set JAVA_HOME |
| `Cannot find main class` | Wrong class name | Use `com.example.Main` exactly |
| `BUILD FAILURE` in tests | Test assertion failed | Check test output with `mvn test -e` |
| `docker: command not found` | Docker not installed | Install Docker Desktop |

---

## 👨‍💻 Author

**Durairaj** — [GitHub Profile](https://github.com/Durairaj005)

---

*Last Updated: July 2026*
