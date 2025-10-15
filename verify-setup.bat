@echo off
echo Mobile BDD Automation Framework - Setup Verification
echo ===================================================
echo.

echo 1. Checking Java version...
java -version
if %errorlevel% neq 0 (
    echo ERROR: Java not found. Please install Java 17+ and set JAVA_HOME
    pause
    exit /b 1
)
echo.

echo 2. Checking Gradle...
gradlew --version
if %errorlevel% neq 0 (
    echo ERROR: Gradle wrapper not working
    pause
    exit /b 1
)
echo.

echo 3. Checking Android SDK...
if not defined ANDROID_HOME (
    echo WARNING: ANDROID_HOME not set. Please set it to your Android SDK path
) else (
    echo ANDROID_HOME: %ANDROID_HOME%
)
echo.

echo 4. Checking ADB...
adb version
if %errorlevel% neq 0 (
    echo WARNING: ADB not found. Please add Android SDK platform-tools to PATH
) else (
    echo ADB is available
)
echo.

echo 5. Checking for connected devices...
adb devices
echo.

echo 6. Checking Appium...
appium --version
if %errorlevel% neq 0 (
    echo WARNING: Appium not found. Please install with: npm install -g appium
) else (
    echo Appium is available
)
echo.

echo Setup verification completed!
echo.
echo Next steps:
echo 1. Start an Android emulator or connect a device
echo 2. Start Appium server: appium
echo 3. Run tests: run-tests.bat
echo.
pause
