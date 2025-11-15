@echo off
echo Downloading MySQL JDBC Driver...

REM Create lib directory if it doesn't exist
if not exist "lib" mkdir lib

REM Download MySQL JDBC driver using PowerShell
echo Downloading MySQL Connector/J...
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar' -OutFile 'lib/mysql-connector-java-8.0.33.jar'}"

if exist "lib\mysql-connector-java-8.0.33.jar" (
    echo MySQL JDBC driver downloaded successfully to lib/mysql-connector-java-8.0.33.jar
    echo.
    echo Next steps:
    echo 1. Make sure MySQL is running on your system
    echo 2. Run the mysql_schema.sql script in MySQL Workbench
    echo 3. Update the database password in database/config.properties
    echo 4. Compile and run the application
) else (
    echo Failed to download MySQL JDBC driver.
    echo Please download it manually from: https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar
    echo And place it in the lib/ directory
)

pause
