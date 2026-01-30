@echo off
echo ========================================
echo   DevOps Task Manager - Backend
echo ========================================
echo.
echo This script will start the Spring Boot backend.
echo Make sure PostgreSQL is running with database 'devops_db'
echo.
echo Press Ctrl+C to stop the server
echo.

cd /d "%~dp0"

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 21 or higher
    pause
    exit /b 1
)

echo Starting Spring Boot application...
echo.

REM Try to use downloaded Maven first
if exist "%TEMP%\maven\apache-maven-3.9.12\bin\mvn.cmd" (
    echo Using downloaded Maven...
    call "%TEMP%\maven\apache-maven-3.9.12\bin\mvn.cmd" spring-boot:run
    goto :end
)

REM Try to use Maven wrapper
if exist "mvnw.cmd" (
    echo Using Maven wrapper...
    call mvnw.cmd spring-boot:run
    goto :end
)

REM Try system Maven
mvn -version >nul 2>&1
if %errorlevel% equ 0 (
    echo Using system Maven...
    mvn spring-boot:run
    goto :end
)

REM If nothing works, show error
echo.
echo ERROR: Maven is not available.
echo.
echo Please run the backend using your IDE:
echo 1. Open this project in IntelliJ IDEA or Eclipse
echo 2. Find DevOpsApplication.java in src/main/java/com/example/DevOps/
echo 3. Right-click and select Run
echo.
pause
exit /b 1

:end
