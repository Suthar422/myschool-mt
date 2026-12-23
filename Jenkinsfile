pipeline {

    agent any

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
        timestamps()
    }

    environment {
        DOCKERHUB_USERNAME = 'suthar422'
        IMAGE_NAME = 'myschool'
        DOCKERHUB_CREDENTIALS = 'dockerhub-credentials'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out MySchool source code...'

                checkout scm

                sh '''
                    echo "Current Git commit:"
                    git log -1 --oneline
                '''
            }
        }

        stage('Verify Tools') {
            steps {
                echo 'Verifying Java, Maven and Docker...'

                sh '''
                    java -version
                    mvn -version
                    docker version
                '''
            }
        }

        stage('Maven Build') {
            steps {
                echo 'Building MySchool application...'

                sh '''
                    mvn -B clean package -DskipTests
                '''
            }
        }

        stage('Verify JAR') {
            steps {
                echo 'Verifying generated Spring Boot JAR...'

                sh '''
                    test -f target/school-0.0.1-SNAPSHOT.jar
                    ls -lh target/school-0.0.1-SNAPSHOT.jar
                '''
            }
        }

        stage('Prepare Docker Image') {
            steps {
                script {
                    def shortCommit = sh(
                        script: 'git rev-parse --short=7 HEAD',
                        returnStdout: true
                    ).trim()

                    env.IMAGE_TAG =
                        "${env.BUILD_NUMBER}-${shortCommit}"

                    env.FULL_IMAGE =
                        "${env.DOCKERHUB_USERNAME}/${env.IMAGE_NAME}:${env.IMAGE_TAG}"

                    echo "Docker image: ${env.FULL_IMAGE}"
                }
            }
        }

        stage('Docker Build') {
            steps {
                script {
                    echo 'Building Docker image...'

                    docker.build(env.FULL_IMAGE)

                    echo "Docker image created: ${env.FULL_IMAGE}"
                }
            }
        }

        stage('Docker Hub Push') {
            steps {
                script {
                    echo 'Pushing image to Docker Hub...'

                    docker.withRegistry(
                        'https://index.docker.io/v1/',
                        env.DOCKERHUB_CREDENTIALS
                    ) {
                        docker.image(env.FULL_IMAGE).push()
                    }

                    echo "Image published: ${env.FULL_IMAGE}"
                }
            }
        }
    }

    post {

        success {
            echo 'MySchool CI/CD pipeline completed successfully!'
            echo "Published image: ${env.FULL_IMAGE}"
        }

        failure {
            echo 'MySchool CI/CD pipeline failed.'
            echo 'Check Jenkins Console Output for details.'
        }

        always {
            echo "Build number: ${env.BUILD_NUMBER}"
            echo "Build result: ${currentBuild.currentResult}"
        }
    }
}
