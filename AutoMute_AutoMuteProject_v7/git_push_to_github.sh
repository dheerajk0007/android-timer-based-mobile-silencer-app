#!/usr/bin/env bash
if [ -z "$1" ]; then
  echo "Usage: git_push_to_github.sh <remote-url>"
  exit 1
fi
git init
git add .
git commit -m "AutoMute v7"
git branch -M main
git remote add origin "$1"
git push -u origin main
echo "Pushed to $1 - GitHub Actions will build the APK."
