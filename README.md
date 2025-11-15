# Airline Management System

A comprehensive airline management system with both console and web interfaces.

## Features

### Core Functionality
- **Airline Management**: Add, view, and delete airlines
- **Flight Management**: Manage flights with detailed information (departure/arrival times, capacity, pricing)
- **Passenger Management**: Handle passenger information including passport details
- **Booking System**: Create and manage flight bookings

### Dual Interface
- **Console Application**: Traditional command-line interface
- **Web Application**: Modern responsive web interface with REST API

## Project Structure

```
airline-management/
├── model/                  # Data models
│   ├── Airline.java
│   ├── Flight.java
│   ├── Passenger.java
│   └── Booking.java
├── service/               # Business logic
│   ├── AirlineService.java
│   ├── FlightService.java
│   ├── PassengerService.java
│   └── BookingService.java
├── controller/            # REST API controllers
│   └── AirlineController.java
├── server/               # HTTP server components
│   ├── HttpServer.java
│   └── StaticFileHandler.java
├── dao/                  # Data Access Objects
│   └── AirlineDAO.java
├── util/                 # Utility classes
│   ├── InputUtil.java
│   ├── JsonUtil.java
│   ├── DatabaseConnection.java
│   └── DatabaseInitializer.java
├── database/             # Database files
│   ├── schema.sql
│   ├── config.properties
│   └── airline_management.mv.db (created at runtime)
├── frontend/             # Web interface
│   ├── index.html
│   ├── styles.css
│   └── script.js
├── lib/                  # External libraries
│   └── h2-2.2.224.jar
├── Main.java             # Console application entry point
├── AirlineManagementLauncher.java  # Unified launcher
├── download-h2.bat       # Database setup script
├── compile-with-database.bat  # Compilation script
└── run-web-app.bat       # Run script
```

## How to Run

### Prerequisites
- Java 11 or higher
- Modern web browser (for web interface)
- Internet connection (for downloading H2 database JAR)

### Quick Setup (Windows)

#### Step 1: Download Database Driver
```batch
# Run the download script
download-h2.bat
```

#### Step 2: Compile with Database Support
```batch
# Compile all files with database support
compile-with-database.bat
```

#### Step 3: Run the Application
```batch
# Run the web application
run-web-app.bat
```

### Manual Setup

#### Step 1: Download H2 Database JAR
Download the H2 database JAR file and place it in the `lib/` directory:
```
lib/h2-2.2.224.jar
```

#### Step 2: Compilation
```bash
# Compile all Java files with H2 JAR in classpath
javac -cp "lib/h2-2.2.224.jar;." *.java model/*.java service/*.java controller/*.java server/*.java util/*.java dao/*.java
```

#### Step 3: Running the Application

##### Option 1: Unified Launcher (Recommended)
```bash
java -cp "lib/h2-2.2.224.jar;." AirlineManagementLauncher
```
Choose from:
1. Console Application only
2. Web Application only
3. Both applications simultaneously

##### Option 2: Console Application Only
```bash
java -cp "lib/h2-2.2.224.jar;." Main
```

##### Option 3: Web Application Only
```bash
java -cp "lib/h2-2.2.224.jar;." server.AirlineHttpServer
```
Then open your browser to: `http://localhost:8080/frontend/`

## Web Interface Features

### Dashboard
- Overview statistics for airlines, flights, passengers, and bookings
- Recent activity feed

### Airlines Management
- Add new airlines with name and code
- View all airlines in a table
- Delete airlines

### Flights Management
- Add flights with comprehensive details:
  - Flight number and airline
  - Origin and destination
  - Departure and arrival times
  - Capacity and pricing
- View all flights with route information
- Delete flights

### Passengers Management
- Add passengers with:
  - Full name and contact information
  - Email and phone number
  - Passport number
- View all passengers
- Delete passengers

### Bookings Management
- Create new bookings by selecting passenger and flight
- View all bookings with flight details
- Cancel bookings

## API Endpoints

The web application exposes REST API endpoints:

### Airlines
- `GET /api/airlines` - Get all airlines
- `GET /api/airlines/{id}` - Get airline by ID
- `POST /api/airlines` - Create new airline
- `DELETE /api/airlines/{id}` - Delete airline

### Future Endpoints (To be implemented)
- `/api/flights` - Flight management
- `/api/passengers` - Passenger management  
- `/api/bookings` - Booking management

## Technical Details

### Backend
- Pure Java implementation using built-in HTTP server
- JSON serialization without external dependencies
- CORS enabled for frontend communication
- RESTful API design

### Frontend
- Responsive HTML5/CSS3/JavaScript
- Modern UI with Font Awesome icons
- AJAX communication with backend
- Demo mode when backend is unavailable

### Data Storage
- **H2 Embedded Database**: Persistent storage with SQL support
- **Auto-initialization**: Database and tables created automatically
- **Sample Data**: Pre-loaded with airlines, flights, passengers, and bookings
- **ACID Transactions**: Reliable data consistency
- **Foreign Key Constraints**: Maintains data integrity
- **Configurable**: Support for MySQL, PostgreSQL, or H2

## Development Notes

### Adding New Features
1. Update model classes in `model/` package
2. Extend service classes in `service/` package
3. Create/update controllers in `controller/` package
4. Update frontend JavaScript in `frontend/script.js`

### Extending the API
- Follow the pattern established in `AirlineController.java`
- Add new controllers to `HttpServer.java`
- Update `JsonUtil.java` for new data types

## Browser Compatibility
- Chrome 60+
- Firefox 55+
- Safari 12+
- Edge 79+

## Future Enhancements
- Database persistence
- User authentication
- Flight search and filtering
- Booking confirmation emails
- Payment processing
- Seat selection
- Flight status updates

## License
This project is for educational purposes.
