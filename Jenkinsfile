
pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
    }

    environment {
        CHROMEDRIVER_PATH = 'C:\\Users\\ASUS\\.cache\\selenium\\chromedriver\\win64\\158.0.8127.107\\chromedriver.exe'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out ShopSphere source code...'
                checkout scm
            }
        }

        stage('Environment Check') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
                bat 'git --version'
            }
        }

        stage('Execute Automation Tests') {
            steps {
                echo 'Running ShopSphere Selenium regression suite...'
                bat 'mvn -B clean test'
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: true

            archiveArtifacts(
                artifacts: 'target/surefire-reports/**, target/allure-results/**',
                allowEmptyArchive: true
            )
        }

        success {
            echo 'ShopSphere automation pipeline completed successfully!'
        }

        failure {
            echo 'ShopSphere automation pipeline failed. Check console output and test reports.'
        }
    }
}
