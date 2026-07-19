def call(String url, String branch) {
  echo "this is for cloning repo"
   git url: "${url}" , branch: "${branch}"
}
