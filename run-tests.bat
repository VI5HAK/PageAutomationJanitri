@echo off
echo ========================================
echo Janitri Dashboard Automation Tests
echo ========================================
echo.

echo Checking Java installation...
java -version
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo.
echo Checking Maven installation...
mvn -version
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    pause
    exit /b 1
)

echo.
echo Running tests...
echo ========================================
mvn clean test

echo.
echo ========================================
echo Test execution completed!
echo ========================================
pause 