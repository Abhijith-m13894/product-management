
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Environment Check') {
            steps {
                echo 'Checking Java'
                bat 'java -version'

                echo 'Checking Docker'
                bat '"C:\\Users\\abhij\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" --version'

                bat '"C:\\Users\\abhij\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" info'

                echo 'Checking Maven'
                bat '"C:\\Development\\apache-maven\\bin\\mvn.cmd" -version'
            }
        }

        stage('Build & Test') {
            steps {
                echo 'Building and testing the application using Maven'

                bat '"C:\\Development\\apache-maven\\bin\\mvn.cmd" clean verify'
            }
        }

        stage('Docker Image Build') {
            steps {
                echo 'Building Docker image'

                bat '"C:\\Users\\abhij\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" build -t product-management-api:1.0 .'
            }
        }

        stage('Docker Compose Deployment') {
            steps {
                echo 'Deploying application using Docker Compose'

                withCredentials([
                    string(
                        credentialsId: 'DB_PASSWORD',
                        variable: 'DB_PASSWORD'
                    )
                ]) {
                    bat '"C:\\Users\\abhij\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" --config "C:\\Users\\abhij\\.docker" compose up -d'

                    bat '"C:\\Users\\abhij\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" --config "C:\\Users\\abhij\\.docker" compose ps'
                }
            }
        }
    }
}
