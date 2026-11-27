@echo off
echo ========================================================
echo       Building Jobbeku Android Release APK & AAB
echo ========================================================

set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot"
set "ANDROID_HOME=D:\android\sdk"

echo 1. Syncing Capacitor assets...
call npx cap sync android

echo 2. Compiling with Gradle...
cd android
call gradlew.bat assembleRelease bundleRelease

echo ========================================================
echo Build Finished!
echo APK location: android\app\build\outputs\apk\release\app-release.apk
echo AAB location: android\app\build\outputs\bundle\release\app-release.aab
echo ========================================================
pause

