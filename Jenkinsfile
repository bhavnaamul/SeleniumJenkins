pipeline {

    agent any

    stages {

        stage('Build') {

            steps {

                echo 'Building Framework'

                sh 'mvn clean compile'
            }
        }

        stage('Execute Tests') {

            steps {

                echo 'Running Automation'

                sh 'mvn test'
            }
        }

    }

    post {

        success {

            echo 'Execution Successful'
        }

        failure {

            echo 'Execution Failed'
        }
    }
}