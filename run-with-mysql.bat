@echo off
echo Starting Airline Management System with MySQL...

REM Check if MySQL JDBC driver exists
if not exist "lib\mysql-connector-j-8.2.0.jar" (
    echo MySQL JDBC driver not found. Please run download-mysql-driver.bat first.
    pause
    exit /b 1
)

REM Check if classes are compiled
if not exist "AirlineManagementLauncher.class" (
    echo Classes not found. Please run compile-with-mysql.bat first.
    pause
    exit /b 1
)

echo.
echo Make sure:
echo 1. MySQL is running on your system
echo 2. You have run mysql_schema.sql in MySQL Workbench
echo 3. Database password is correct in database/config.properties
echo.

echo Starting the application...
echo Choose option 2 for Web Application when prompted.
echo Then open your browser to: http://localhost:8080/frontend/
echo.

java -cp "lib/mysql-connector-j-8.2.0.jar;." AirlineManagementLauncher

pause
