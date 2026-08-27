pipeline {
    agent any

    stages {
        stage('Test') {
            steps {
                sh 'chmod +x mvnw'
                sh './mvnw clean test'
            }
        }
    }
}