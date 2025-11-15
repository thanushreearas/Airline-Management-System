@echo off
echo Compiling Airline Management System with Database Support...

REM Check if H2 JAR exists
if not exist "lib\h2-2.2.224.jar" (
    echo H2 Database JAR not found. Please run download-h2.bat first.
    pause
    exit /b 1
)

REM Compile all Java files with H2 JAR in classpath
echo Compiling Java files...
javac -cp "lib/h2-2.2.224.jar;." *.java model/*.java service/*.java controller/*.java server/*.java util/*.java dao/*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo To run the application:
    echo   Console only: java -cp "lib/h2-2.2.224.jar;." Main
    echo   Web app only: java -cp "lib/h2-2.2.224.jar;." server.AirlineHttpServer
    echo   Unified launcher: java -cp "lib/h2-2.2.224.jar;." AirlineManagementLauncher
    echo.
) else (
    echo Compilation failed. Please check the error messages above.
)

pause
