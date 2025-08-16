def call(String repoUrl, String branchName = 'main', String credentialsId = 'github') {
    echo "Checking out repo: ${repoUrl}, branch: ${branchName}"
    
    git url: repoUrl,
        branch: branchName,
        credentialsId: credentialsId
}
