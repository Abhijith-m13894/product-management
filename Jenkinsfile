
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
                bat 'docker --version'
                bat 'docker info'
            }
        }

        stage('Build') {
            steps {
                echo 'Source code checkout and environment checks completed.'
            }
        }
    }
}
