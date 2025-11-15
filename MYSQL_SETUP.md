# MySQL Integration Setup Guide

## 🎯 Goal
Connect your frontend to MySQL Workbench so that:
- Data you add in MySQL Workbench appears in the frontend
- Data you add in the frontend is saved to MySQL database

## 📋 Prerequisites
- MySQL Server installed and running
- MySQL Workbench installed
- Java 11 or higher

## 🚀 Step-by-Step Setup

### Step 1: Download MySQL JDBC Driver
```batch
download-mysql-driver.bat
```

### Step 2: Setup MySQL Database

1. **Open MySQL Workbench**
2. **Connect to your MySQL server** (usually localhost:3306)
3. **Run the schema script**:
   - Open `database/mysql_schema.sql` in MySQL Workbench
   - Execute the entire script (Ctrl+Shift+Enter)
   - This will create the `airline_management` database with sample data

### Step 3: Configure Database Connection

1. **Edit `database/config.properties`**
2. **Update the password** (if your MySQL root user has a password):
   ```properties
   db.password=your_mysql_password
   ```
3. **Save the file**

### Step 4: Compile and Run

```batch
# Compile with MySQL support
compile-with-mysql.bat

# Run the application
run-with-mysql.bat
```

### Step 5: Test the Connection

1. **Choose option 2** (Web Application) when prompted
2. **Open browser** to: `http://localhost:8080/frontend/`
3. **Check the dashboard** - you should see:
   - 5 Total Airlines
   - 5 Total Flights  
   - 5 Total Passengers
   - 5 Total Bookings

## 🔧 Troubleshooting

### Problem: "Access denied for user 'root'"
**Solution**: Update the password in `database/config.properties`

### Problem: "Communications link failure"
**Solution**: Make sure MySQL server is running

### Problem: "Unknown database 'airline_management'"
**Solution**: Run the `mysql_schema.sql` script in MySQL Workbench

### Problem: Frontend shows 0 for all counts
**Solution**: 
1. Check MySQL connection
2. Verify database has data: `SELECT * FROM airlines;`
3. Check console for error messages

## 📊 Verify Data Sync

### Test 1: MySQL → Frontend
1. **In MySQL Workbench**, run:
   ```sql
   INSERT INTO airlines (name, code) VALUES ('Test Airline', 'TEST');
   ```
2. **Refresh the frontend** - you should see 6 airlines

### Test 2: Frontend → MySQL
1. **In the frontend**, go to Airlines section
2. **Add a new airline** with name "Frontend Airline" and code "FRONT"
3. **In MySQL Workbench**, run:
   ```sql
   SELECT * FROM airlines WHERE code = 'FRONT';
   ```
4. **You should see the new airline**

## 🗄️ Database Schema

The system creates these tables:
- **airlines**: Airline companies
- **passengers**: Customer information
- **flights**: Flight schedules and details
- **bookings**: Flight reservations

## 📈 Sample Data Included

- **5 Airlines**: Sky Airlines, Blue Wings, Air Express, Global Airways, Swift Air
- **5 Passengers**: John Doe, Jane Smith, Mike Johnson, Sarah Wilson, David Brown
- **5 Flights**: Various routes with different airlines
- **5 Bookings**: Sample reservations

## 🔄 Real-time Sync

Once connected:
- ✅ **Add/Delete airlines** in frontend → Saved to MySQL
- ✅ **Add data in MySQL** → Visible in frontend (after refresh)
- ✅ **All CRUD operations** are persistent
- ✅ **Data survives** application restarts

## 🎉 Success Indicators

You'll know it's working when:
1. **Dashboard shows real numbers** (not all zeros)
2. **Airlines section** shows the 5 sample airlines
3. **Adding new airlines** persists after page refresh
4. **MySQL Workbench** shows the same data as frontend

## 📞 Support

If you encounter issues:
1. Check MySQL server is running
2. Verify database credentials
3. Check console output for error messages
4. Use the test page: `http://localhost:8080/frontend/test-api.html`
