pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    stages {

        stage('Clone Code') {
            steps {
                git url: 'https://github.com/sanika52/Cipher-Algos.git', branch: 'main'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Unit Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('API Test') {
            steps {
                bat 'echo API Test Stage'
            }
        }
    }

    post {
        success {
            echo 'Build Successful'
            script {
                if (env.BUILD_NOTIFICATION_EMAIL?.trim()) {
                    emailext(
                        subject: "SUCCESS: ${env.JOB_NAME}",
                        body: "Build Passed Successfully",
                        to: "${env.BUILD_NOTIFICATION_EMAIL}"
                    )
                }
            }
        }

        failure {
            echo 'Build Failed'
            script {
                if (env.BUILD_NOTIFICATION_EMAIL?.trim()) {
                    emailext(
                        subject: "FAILED: ${env.JOB_NAME}",
                        body: "Build Failed",
                        to: "${env.BUILD_NOTIFICATION_EMAIL}"
                    )
                }
            }
        }
    }
}
