@echo off
echo Compiling Airline Management System with MySQL Support...

REM Check if MySQL JDBC driver exists
if not exist "lib\mysql-connector-j-8.2.0.jar" (
    echo MySQL JDBC driver not found. Please run download-mysql-driver.bat first.
    pause
    exit /b 1
)

REM Compile all Java files with MySQL JDBC driver in classpath
echo Compiling Java files...
javac -cp "lib/mysql-connector-j-8.2.0.jar;." *.java model/*.java service/*.java controller/*.java server/*.java util/*.java dao/*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Before running the application:
    echo 1. Make sure MySQL is running
    echo 2. Run mysql_schema.sql in MySQL Workbench to create the database
    echo 3. Update database password in database/config.properties if needed
    echo.
    echo To run the application:
    echo   Console only: java -cp "lib/mysql-connector-j-8.2.0.jar;." Main
    echo   Web app only: java -cp "lib/mysql-connector-j-8.2.0.jar;." server.AirlineHttpServer
    echo   Unified launcher: java -cp "lib/mysql-connector-j-8.2.0.jar;." AirlineManagementLauncher
    echo.
) else (
    echo Compilation failed. Please check the error messages above.
)

pause
