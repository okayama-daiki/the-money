alias ga='git add'
gcm() {
  if [ -z "$1" ]; then
    echo "Usage: gcm <commit message>"
    return 1
  fi
  git commit -m "$1"
}

test() {
  ./gradlew test --info
}
