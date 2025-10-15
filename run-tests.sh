#!/bin/bash
echo "Starting Mobile BDD Automation Framework Test Execution"
echo

echo "Checking prerequisites..."
java -version
echo

echo "Running tests..."
./gradlew :app:test -Denv=local -Ddevice.name=emulator-5554 -Dapp.package=com.example -Dapp.activity=.MainActivity

echo
echo "Test execution completed. Check reports at: app/target/cucumber-reports.html"
