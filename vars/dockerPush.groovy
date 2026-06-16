def call(imageName) {

    sh """
    docker push \
        ${imageName}:${BUILD_NUMBER}
    """
}