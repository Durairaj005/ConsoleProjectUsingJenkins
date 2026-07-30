pipeline {

    agent any

    tools {
        maven 'Maven-3.9'
    }

    environment {
        APP_NAME    = 'student-result-cicd'
        JAR_NAME    = 'student-result-cicd.jar'
        DOCKER_IMAGE = 'student-result-app'
        DOCKER_TAG   = 'latest'
        CONTAINER_NAME = 'student-result-container'
    }

    stages {

        stage('Checkout') {
            steps {
                echo '🔄 Pulling latest code from GitHub...'
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                echo '⚙️  Compiling Java source code...'
                bat 'mvn compile'
            }
        }

        stage('Test') {
            steps {
                echo '🧪 Running JUnit 5 unit tests...'
                bat 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
                failure {
                    echo '❌ Tests FAILED! Stopping pipeline. No deployment will happen.'
                }
            }
        }

        stage('Package') {
            steps {
                echo '📦 Packaging application into JAR...'
                bat 'mvn package -DskipTests'
            }
        }

        stage('Archive Artifacts') {
            steps {
                echo '📂 Archiving build artifacts...'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        stage('Docker Build') {
            steps {
                echo '🐳 Building Docker image...'
                bat "docker build -t ${DOCKER_IMAGE}:${DOCKER_TAG} ."
            }
        }

        stage('Docker Run') {
            steps {
                echo '🚀 Running Docker container...'
                bat """
                    docker stop ${CONTAINER_NAME} 2>NUL || echo Container not running
                    docker rm   ${CONTAINER_NAME} 2>NUL || echo Container not found
                    docker run --name ${CONTAINER_NAME} ${DOCKER_IMAGE}:${DOCKER_TAG}
                """
            }
        }
    }

    post {
        success {
            echo '✅ Pipeline SUCCEEDED! Application deployed successfully.'
        }
        failure {
            echo '❌ Pipeline FAILED! Check the logs above for errors.'
        }
        always {
            echo '📋 Pipeline finished. Check Console Output for full details.'
        }
    }
}
