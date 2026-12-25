@echo off
set "ROOT_DIR=%~dp0"
set "ANDROID_DIR=%ROOT_DIR%src\crates\capcraft-android\android"
call "%ANDROID_DIR%\gradlew.bat" -p "%ANDROID_DIR%" %*
