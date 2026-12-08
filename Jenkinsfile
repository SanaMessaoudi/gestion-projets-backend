pipeline {
    agent any

    environment {
        IMAGE_LOCAL  = 'backend-app:latest'
        IMAGE_REMOTE = 'sanamss/backend-app:latest'
        NETWORK      = 'devops-net'
        DB_NAME      = 'test_db'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test Maven') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t ${IMAGE_LOCAL} .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'REG_USER',
                        passwordVariable: 'REG_PASS')]) {
                    sh '''
                        echo "$REG_PASS" | docker login -u "$REG_USER" --password-stdin
                        docker tag ${IMAGE_LOCAL} ${IMAGE_REMOTE}
                        docker push ${IMAGE_REMOTE}
                    '''
                }
            }
        }

        stage('Deploy with Docker Compose') {
            steps {
                sh 'docker-compose up -d'
            }
        }

        stage('Verification') {
            steps {
                sh '''
                    for i in $(seq 1 20); do
                        docker logs backend-app 2>&1 | grep -q "Started BackendApplication" && break
                        sleep 3
                    done

                    docker ps
                    docker logs backend-app

                    docker logs backend-app 2>&1 | grep -q "Started BackendApplication"
                '''
            }
        }
    }
}