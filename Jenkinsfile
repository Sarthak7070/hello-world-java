
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn -B clean verify'
            }
        }

        stage('Archive JAR') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }

        stage('Deploy to Application EC2') {
            steps {
                sshagent(credentials: ['app-ec2-ssh']) {
                    sh '''
                        scp -o BatchMode=yes \
                            target/hello-world-1.0.0.jar \
                            ubuntu@172.31.12.116:/opt/hello-world/app.jar

                        ssh -o BatchMode=yes \
                            ubuntu@172.31.12.116 \
                            "sudo -n /usr/bin/systemctl restart hello-world && sleep 5 && curl -fsS http://localhost:8080/"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Build and deployment completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check Console Output.'
        }
    }
}
