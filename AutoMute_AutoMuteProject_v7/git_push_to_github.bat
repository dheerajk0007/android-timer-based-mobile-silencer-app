@echo off
if "%1"=="" (
  echo Usage: git_push_to_github.bat https://github.com/username/repo.git
  exit /b 1
)
git init
git add .
git commit -m "AutoMute v7"
git branch -M main
git remote add origin %1
git push -u origin main
echo "Pushed to %1 - trigger GitHub Actions to build APK."
