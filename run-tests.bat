@echo off
setlocal ENABLEDELAYEDEXPANSION

rem Usage: run-tests.bat [device-serial]
set DEVICE=%1
if "%DEVICE%"=="" (
  set DEVICE=emulator-5554
)

echo Running tests on device %DEVICE% ...
call gradlew.bat :app:test -Ddevice.name=%DEVICE%
exit /b %ERRORLEVEL%
