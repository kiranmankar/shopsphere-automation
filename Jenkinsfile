
pipeline {

    agent any

    options {

        timestamps()

        timeout(time: 30, unit: 'MINUTES')

        disableConcurrentBuilds()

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

                echo 'Checking Java, Maven and Git versions...'

                bat 'java -version'

                bat 'mvn -version'

                bat 'git --version'

            }

        }

        stage('Execute Automation Tests') {

            steps {

                echo 'Running ShopSphere Selenium regression suite in headless mode...'

                bat 'mvn -B -Dheadless=true clean test'

            }

        }

    }

    post {

        always {

            echo 'Publishing TestNG execution results...'

            junit(
                testResults: 'target/surefire-reports/TEST-*.xml',
                allowEmptyResults: true
            )

            echo 'Archiving ShopSphere test reports and Allure results...'

            archiveArtifacts(

                artifacts: 'target/surefire-reports/**, allure-results/**',

                allowEmptyArchive: true

            )

        }

        success {

            echo 'ShopSphere automation pipeline completed successfully!'

        }

        failure {

            echo 'ShopSphere automation pipeline failed. Check console output and archived test reports.'

        }

    }

}