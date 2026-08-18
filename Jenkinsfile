pipeline {
    agent { label 'docker-maven-trivy' }
    tools { 
        maven 'maven3'
    }
    environment {
        SONAR_IP = '172.31.15.133'
        ECR_REGISTRY = '074770435138.dkr.ecr.eu-west-3.amazonaws.com'
        IMAGE_REPO = "${ECR_REGISTRY}/jenkins-project-aws"
      }

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {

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
        stage('ECR Login') {
            steps {
                sh 'aws ecr get-login-password --region eu-west-3 | docker login --username AWS --password-stdin $ECR_REGISTRY'
            }
        }

        stage('Build Image') {
            steps {
                sh 'export DOCKER_BUILDKIT=0 && docker build --platform linux/amd64 -t "$IMAGE_REPO:$BUILD_NUMBER" -t "$IMAGE_REPO:latest" .'
            }
        }

        stage('Trivy Image Scan') {
            steps {
                sh 'trivy image --exit-code 1 --severity HIGH,CRITICAL "$IMAGE_REPO:$BUILD_NUMBER"'
            }
        }

        stage('Push to ECR') {
            steps {
                sh 'docker push "$IMAGE_REPO:$BUILD_NUMBER"'
                sh 'docker push "$IMAGE_REPO:latest"'
            }
        }
    }
    post {
        success { echo "Build ${env.BUILD_NUMBER} succeeded" }
        failure { echo "Build ${env.BUILD_NUMBER} failed" }
        always  { echo "Build ${env.BUILD_NUMBER} finished" }
    }
}