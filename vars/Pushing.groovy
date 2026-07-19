def call(String credentialid ,namevariable,usertag){
   withCredentials([usernamePassword(credentialsId: "${credentialid}",usernameVariable: "docker_username",passwordVariable: "docker_password" )]){
                    sh " docker login -u $docker_username -p $docker_password"
                    sh " docker tag  ${namevariable}:${usertag} $docker_username/ ${namevariable}:${usertag}"
                    sh "docker push  $docker_username/ ${namevariable}:${usertag}  "
                }
}
