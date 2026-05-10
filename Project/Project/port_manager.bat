@echo off
REM =====================================================
REM Port 8080 Management Script for PDF Generator
REM =====================================================

echo PDF Generator Port Management Script
echo =====================================
echo.

REM Check what's listening on port 8080
echo Checking port 8080...
netstat -ano | findstr :8080
echo.

REM Get the process ID using port 8080
for /f "tokens=5" %%a in ('netstat -ano ^| findstr :8080 ^| findstr LISTENING') do set PID=%%a

if defined PID (
    echo Process ID %PID% is using port 8080
    echo.

    REM Get process details
    echo Process details:
    tasklist /FI "PID eq %PID%"
    echo.

    REM Ask user what to do
    echo Choose an option:
    echo 1. Stop the process on port 8080
    echo 2. Change application port to 8089
    echo 3. Show current application.properties
    echo 4. Exit
    echo.

    set /p choice="Enter your choice (1-4): "

    if "%choice%"=="1" (
        echo Stopping process %PID%...
        taskkill /PID %PID% /F
        echo Process stopped. Port 8080 should now be free.
    ) else if "%choice%"=="2" (
        echo Changing application port to 8089...
        REM Backup current properties
        copy "src\main\resources\application.properties" "src\main\resources\application.properties.backup"
        REM Change port
        powershell -Command "(Get-Content 'src\main\resources\application.properties') -replace 'server.port=8080', 'server.port=8089' | Set-Content 'src\main\resources\application.properties'"
        echo Port changed to 8089. You can now run the application.
    ) else if "%choice%"=="3" (
        echo Current application.properties:
        type "src\main\resources\application.properties"
    ) else if "%choice%"=="4" (
        echo Exiting...
        goto :eof
    ) else (
        echo Invalid choice. Exiting...
    )
) else (
    echo No process found listening on port 8080.
    echo The port appears to be free.
    echo.
    echo Current application configuration:
    type "src\main\resources\application.properties" | findstr "server.port"
)

echo.
echo Script completed.
pause