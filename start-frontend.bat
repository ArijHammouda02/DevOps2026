@echo off
echo ========================================
echo   DevOps Task Manager - Frontend
echo ========================================
echo.
echo Starting Angular development server...
echo The app will open at http://localhost:4200
echo.
echo Press Ctrl+C to stop the server
echo.

cd /d "%~dp0devops_front"

REM Check if node_modules exists
if not exist "node_modules" (
    echo Installing dependencies...
    call npm install
    echo.
)

echo Starting frontend...
call npm start
