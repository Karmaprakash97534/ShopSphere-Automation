pipeline {
    agent any
    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }
    options { timestamps(); disableConcurrentBuilds() }
    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Verify tools') {
            steps { script {
                if (isUnix()) { sh 'java -version'; sh 'mvn -version' }
                else { bat 'java -version'; bat 'mvn -version' }
            } }
        }
        stage('Automated tests') {
            steps { script { if (isUnix()) { sh 'mvn -B clean test' } else { bat 'mvn -B clean test' } } }
        }
        stage('Allure report') {
            steps { script { if (isUnix()) { sh 'mvn -B io.qameta.allure:allure-maven:2.15.0:report' } else { bat 'mvn -B io.qameta.allure:allure-maven:2.15.0:report' } } }
        }
    }
    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts allowEmptyArchive: true, artifacts: 'target/surefire-reports/**, target/allure-results/**, target/site/allure-maven-plugin/**, target/screenshots/**'
        }
    }
}
