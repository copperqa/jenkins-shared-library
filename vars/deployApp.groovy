def call() {

    echo "Deploying Application"

    sh '''
       cp target/jenkins-demo-1.0.jar /opt/deployment/
    '''
}