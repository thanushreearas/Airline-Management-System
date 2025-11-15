@echo off
echo Downloading H2 Database JAR file...

REM Create lib directory if it doesn't exist
if not exist "lib" mkdir lib

REM Download H2 JAR file using PowerShell
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar' -OutFile 'lib/h2-2.2.224.jar'}"

if exist "lib\h2-2.2.224.jar" (
    echo H2 Database JAR downloaded successfully to lib/h2-2.2.224.jar
    echo You can now compile and run the application with database support.
) else (
    echo Failed to download H2 Database JAR file.
    echo Please download it manually from: https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar
    echo And place it in the lib/ directory
)

pause
