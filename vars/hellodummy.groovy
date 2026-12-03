def call(Map params) {
  node() {
     stage('Python Version') {
        println "Hello ${params.username}!"
        def pythonHome = tool name: 'py3'
        withEnv(["PATH=${pythonHome}/bin:${env.PATH}"]) {
            sh 'python3 --version'
        }
    }
  }
}
