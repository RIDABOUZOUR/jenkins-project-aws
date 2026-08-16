pipeline {
    agent { label 'docker-maven-trivy' }
    tools { 
        maven 'maven3'
    }
    environment {
        SONAR_IP = '172.31.15.133'
      }
    stages {

        // stage('Resolve Maven Dependencies') {
        //     steps {
        //         sh './mvnw dependency:resolve'
        //     }
        // }

        stage('Trivy FS Scan') {
            steps {
                sh 'trivy fs --exit-code 1 --severity HIGH,CRITICAL .'
            }
        }

        stage('Build & Sonar') {
            steps {
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')])  {
                    sh 'mvn clean verify sonar:sonar \
                    -Dsonar.projectKey=cwvj-devsecops-demo \
                    -Dsonar.host.url="http://${SONAR_IP}:9000" \
                    -Dsonar.token="${SONAR_TOKEN}" \
                    -Dsonar.qualitygate.wait=true'
                }
            }
        }
    }
}