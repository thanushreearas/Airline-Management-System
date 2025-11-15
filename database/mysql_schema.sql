
-- Create database
CREATE DATABASE IF NOT EXISTS airline_management;
USE airline_management;

-- Create tables and insert sample data
-- (Full script in database/mysql_schema.sql)

-- Set database connection properties
db.url=jdbc:mysql://localhost:3306/airline_management
db.username=root;
db.password=Thanu@1234;

SELECT * FROM airlines ORDER BY id DESC LIMIT 1;

SELECT * FROM airlines ORDER BY id DESC LIMIT 1;





