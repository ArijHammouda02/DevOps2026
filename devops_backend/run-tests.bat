@echo off
echo ========================================
echo   Running DevOps Backend Tests
echo ========================================
echo.

cd /d "%~dp0"

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo Running all tests...
echo.

REM Try to use downloaded Maven first
if exist "%TEMP%\maven\apache-maven-3.9.12\bin\mvn.cmd" (
    echo Using downloaded Maven...
    call "%TEMP%\maven\apache-maven-3.9.12\bin\mvn.cmd" test
    goto :end
)

REM Try to use Maven wrapper
if exist "mvnw.cmd" (
    echo Using Maven wrapper...
    call mvnw.cmd test
    goto :end
)

REM Try system Maven
mvn -version >nul 2>&1
if %errorlevel% equ 0 (
    echo Using system Maven...
    mvn test
    goto :end
)

REM If nothing works, show error
echo.
echo ERROR: Maven is not available.
echo.
echo Please run tests using your IDE:
echo 1. Open TaskServiceTest.java
echo 2. Right-click and select "Run as JUnit Test"
echo.
pause
exit /b 1

:end
echo.
echo ========================================
echo   Tests Complete!
echo ========================================
pause
