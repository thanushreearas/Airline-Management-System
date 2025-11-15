@echo off
echo Starting Airline Management System Web Application...

REM Check if H2 JAR exists
if not exist "lib\h2-2.2.224.jar" (
    echo H2 Database JAR not found. Please run download-h2.bat first.
    pause
    exit /b 1
)

REM Check if classes are compiled
if not exist "AirlineManagementLauncher.class" (
    echo Classes not found. Please run compile-with-database.bat first.
    pause
    exit /b 1
)

echo Starting the application...
echo Choose option 2 for Web Application when prompted.
echo Then open your browser to: http://localhost:8080/frontend/
echo.

java -cp "lib/h2-2.2.224.jar;." AirlineManagementLauncher

pause
