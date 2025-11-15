
// Global variables and API integration
let airlines = [];
let flights = [];
let passengers = [];
let bookings = [];

const API_BASE_URL = 'http://localhost:8080/api';

// Initialize the application
document.addEventListener('DOMContentLoaded', function() {
    initializeNavigation();
    loadInitialData();
    setupFormHandlers();
});

// Navigation functionality
function initializeNavigation() {
    const navButtons = document.querySelectorAll('.nav-btn');
    const sections = document.querySelectorAll('.section');

    navButtons.forEach(button => {
        button.addEventListener('click', () => {
            const targetSection = button.getAttribute('data-section');
            
            // Update active nav button
            navButtons.forEach(btn => btn.classList.remove('active'));
            button.classList.add('active');
            
            // Update active section
            sections.forEach(section => section.classList.remove('active'));
            document.getElementById(targetSection).classList.add('active');
            
            // Load section-specific data
            loadSectionData(targetSection);
        });
    });
}

// Load initial data
async function loadInitialData() {
    console.log('Loading initial data from backend...');
    showMessage('Loading data from database...', 'info');

    try {
        // Test if backend is available
        const testResponse = await fetch(`${API_BASE_URL}/airlines`);

        if (testResponse.ok) {
            console.log('Backend is available, loading real data...');
            await Promise.all([
                loadAirlines(),
                loadFlights(),
                loadPassengers(),
                loadBookings()
            ]);
            updateDashboard();
            showMessage('Data loaded successfully from database!', 'success');
        } else {
            throw new Error('Backend not available');
        }
    } catch (error) {
        console.error('Backend not available, using demo data:', error);
        showMessage('Backend server not running. Using demo data. Start the server for full functionality.', 'info');
        loadDemoData();
    }
}

// Load demo data (for testing without backend)
function loadDemoData() {
    console.log('Loading demo data - backend not available');
    airlines = [
        { id: 1, name: 'Sky Airlines', code: 'SKY' },
        { id: 2, name: 'Blue Wings', code: 'BWG' },
        { id: 3, name: 'Air Express', code: 'AEX' }
    ];

    flights = [
        {
            id: 1,
            flightNumber: 'SKY101',
            airlineId: 1,
            origin: 'New York',
            destination: 'Los Angeles',
            departureTime: '2024-02-15T08:00',
            arrivalTime: '2024-02-15T11:30',
            capacity: 180,
            price: 299.99
        },
        {
            id: 2,
            flightNumber: 'BWG202',
            airlineId: 2,
            origin: 'Chicago',
            destination: 'Miami',
            departureTime: '2024-02-16T14:30',
            arrivalTime: '2024-02-16T18:45',
            capacity: 150,
            price: 249.99
        }
    ];

    passengers = [
        {
            id: 1,
            name: 'John Doe',
            email: 'john.doe@email.com',
            phone: '+1-555-0123',
            passportNumber: 'P123456789'
        },
        {
            id: 2,
            name: 'Jane Smith',
            email: 'jane.smith@email.com',
            phone: '+1-555-0456',
            passportNumber: 'P987654321'
        }
    ];

    bookings = [
        {
            id: 1,
            passengerId: 1,
            flightId: 1,
            bookingDate: '2024-02-10',
            status: 'CONFIRMED'
        }
    ];

    updateAllTables();
    updateDashboard();
    showMessage('Demo mode: Using sample data. Start the backend server for full functionality.', 'info');
}

// API functions (to be connected with Java backend)
async function loadAirlines() {
    try {
        console.log('Fetching airlines from:', `${API_BASE_URL}/airlines`);
        const response = await fetch(`${API_BASE_URL}/airlines`);
        if (response.ok) {
            airlines = await response.json();
            console.log('Loaded airlines:', airlines);
        } else {
            console.error('Failed to load airlines:', response.status, response.statusText);
            throw new Error(`HTTP ${response.status}`);
        }
    } catch (error) {
        console.error('Error loading airlines:', error);
        throw error;
    }
}

async function loadFlights() {
    try {
        console.log('Fetching flights from:', `${API_BASE_URL}/flights`);
        const response = await fetch(`${API_BASE_URL}/flights`);
        if (response.ok) {
            flights = await response.json();
            console.log('Loaded flights:', flights);
        } else {
            console.error('Failed to load flights:', response.status, response.statusText);
            // For now, use empty array if flights endpoint doesn't exist
            flights = [];
        }
    } catch (error) {
        console.error('Error loading flights:', error);
        flights = [];
    }
}

async function loadPassengers() {
    try {
        console.log('Fetching passengers from:', `${API_BASE_URL}/passengers`);
        const response = await fetch(`${API_BASE_URL}/passengers`);
        if (response.ok) {
            passengers = await response.json();
            console.log('Loaded passengers:', passengers);
        } else {
            console.error('Failed to load passengers:', response.status, response.statusText);
            // For now, use empty array if passengers endpoint doesn't exist
            passengers = [];
        }
    } catch (error) {
        console.error('Error loading passengers:', error);
        passengers = [];
    }
}

async function loadBookings() {
    try {
        console.log('Fetching bookings from:', `${API_BASE_URL}/bookings`);
        const response = await fetch(`${API_BASE_URL}/bookings`);
        if (response.ok) {
            bookings = await response.json();
            console.log('Loaded bookings:', bookings);
        } else {
            console.error('Failed to load bookings:', response.status, response.statusText);
            // For now, use empty array if bookings endpoint doesn't exist
            bookings = [];
        }
    } catch (error) {
        console.error('Error loading bookings:', error);
        bookings = [];
    }
}

// Section data loading
function loadSectionData(section) {
    switch (section) {
        case 'dashboard':
            updateDashboard();
            break;
        case 'airlines':
            updateAirlinesTable();
            break;
        case 'flights':
            updateFlightsTable();
            populateAirlineDropdown();
            break;
        case 'passengers':
            updatePassengersTable();
            break;
        case 'bookings':
            updateBookingsTable();
            populatePassengerDropdown();
            populateFlightDropdown();
            break;
    }
}

// Dashboard updates
async function updateDashboard() {
    try {
        console.log('Fetching dashboard data from:', `${API_BASE_URL}/dashboard`);
        const response = await fetch(`${API_BASE_URL}/dashboard`);
        if (response.ok) {
            const dashboardData = await response.json();
            console.log('Loaded dashboard data:', dashboardData);

            document.getElementById('total-airlines').textContent = dashboardData.totalAirlines;
            document.getElementById('total-flights').textContent = dashboardData.totalFlights;
            document.getElementById('total-passengers').textContent = dashboardData.totalPassengers;
            document.getElementById('total-bookings').textContent = dashboardData.totalBookings;
        } else {
            console.error('Failed to load dashboard data:', response.status, response.statusText);
            // Fallback to local data
            document.getElementById('total-airlines').textContent = airlines.length;
            document.getElementById('total-flights').textContent = flights.length;
            document.getElementById('total-passengers').textContent = passengers.length;
            document.getElementById('total-bookings').textContent = bookings.length;
        }
    } catch (error) {
        console.error('Error loading dashboard data:', error);
        // Fallback to local data
        document.getElementById('total-airlines').textContent = airlines.length;
        document.getElementById('total-flights').textContent = flights.length;
        document.getElementById('total-passengers').textContent = passengers.length;
        document.getElementById('total-bookings').textContent = bookings.length;
    }
    
    updateRecentActivity();
}

function updateRecentActivity() {
    const activityList = document.getElementById('activity-list');
    const activities = [
        'New booking created for Flight SKY101',
        'Passenger John Doe registered',
        'Flight BWG202 schedule updated',
        'New airline Sky Airlines added'
    ];
    
    activityList.innerHTML = activities.map(activity => 
        `<div class="activity-item">${activity}</div>`
    ).join('');
}

// Table update functions
function updateAllTables() {
    updateAirlinesTable();
    updateFlightsTable();
    updatePassengersTable();
    updateBookingsTable();
}

function updateAirlinesTable() {
    const tbody = document.getElementById('airlines-tbody');
    tbody.innerHTML = airlines.map(airline => `
        <tr>
            <td>${airline.id}</td>
            <td>${airline.name}</td>
            <td>${airline.code}</td>
            <td class="action-buttons">
                <button class="btn btn-danger" onclick="deleteAirline(${airline.id})">
                    <i class="fas fa-trash"></i> Delete
                </button>
            </td>
        </tr>
    `).join('');
}

function updateFlightsTable() {
    const tbody = document.getElementById('flights-tbody');
    tbody.innerHTML = flights.map(flight => {
        const airline = airlines.find(a => a.id === flight.airlineId);
        return `
            <tr>
                <td>${flight.flightNumber}</td>
                <td>${airline ? airline.name : 'Unknown'}</td>
                <td>${flight.origin} → ${flight.destination}</td>
                <td>${formatDateTime(flight.departureTime)}</td>
                <td>${formatDateTime(flight.arrivalTime)}</td>
                <td>${flight.capacity}</td>
                <td>$${flight.price}</td>
                <td class="action-buttons">
                    <button class="btn btn-danger" onclick="deleteFlight(${flight.id})">
                        <i class="fas fa-trash"></i> Delete
                    </button>
                </td>
            </tr>
        `;
    }).join('');
}

function updatePassengersTable() {
    const tbody = document.getElementById('passengers-tbody');
    tbody.innerHTML = passengers.map(passenger => `
        <tr>
            <td>${passenger.id}</td>
            <td>${passenger.name}</td>
            <td>${passenger.email}</td>
            <td>${passenger.phone}</td>
            <td>${passenger.passportNumber}</td>
            <td class="action-buttons">
                <button class="btn btn-danger" onclick="deletePassenger(${passenger.id})">
                    <i class="fas fa-trash"></i> Delete
                </button>
            </td>
        </tr>
    `).join('');
}

function updateBookingsTable() {
    const tbody = document.getElementById('bookings-tbody');
    tbody.innerHTML = bookings.map(booking => {
        const passenger = passengers.find(p => p.id === booking.passengerId);
        const flight = flights.find(f => f.id === booking.flightId);
        return `
            <tr>
                <td>${booking.id}</td>
                <td>${passenger ? passenger.name : 'Unknown'}</td>
                <td>${flight ? flight.flightNumber : 'Unknown'}</td>
                <td>${flight ? `${flight.origin} → ${flight.destination}` : 'Unknown'}</td>
                <td>${flight ? formatDateTime(flight.departureTime) : 'Unknown'}</td>
                <td><span class="status-badge status-${booking.status.toLowerCase()}">${booking.status}</span></td>
                <td class="action-buttons">
                    <button class="btn btn-danger" onclick="deleteBooking(${booking.id})">
                        <i class="fas fa-trash"></i> Cancel
                    </button>
                </td>
            </tr>
        `;
    }).join('');
}

// Dropdown population functions
function populateAirlineDropdown() {
    const select = document.getElementById('flight-airline');
    select.innerHTML = '<option value="">Select Airline</option>' +
        airlines.map(airline => `<option value="${airline.id}">${airline.name}</option>`).join('');
}

function populatePassengerDropdown() {
    const select = document.getElementById('booking-passenger');
    select.innerHTML = '<option value="">Select Passenger</option>' +
        passengers.map(passenger => `<option value="${passenger.id}">${passenger.name}</option>`).join('');
}

function populateFlightDropdown() {
    const select = document.getElementById('booking-flight');
    select.innerHTML = '<option value="">Select Flight</option>' +
        flights.map(flight => {
            const airline = airlines.find(a => a.id === flight.airlineId);
            return `<option value="${flight.id}">${flight.flightNumber} - ${flight.origin} to ${flight.destination}</option>`;
        }).join('');
}

// Form handling
function setupFormHandlers() {
    // Airline form
    document.getElementById('airline-form').addEventListener('submit', async (e) => {
        e.preventDefault();
        const formData = new FormData(e.target);
        const airline = {
            name: document.getElementById('airline-name').value,
            code: document.getElementById('airline-code').value.toUpperCase()
        };
        
        try {
            await addAirline(airline);
            hideAddAirlineForm();
            showMessage('Airline added successfully!', 'success');
        } catch (error) {
            showMessage('Error adding airline: ' + error.message, 'error');
        }
    });
    
    // Flight form
    document.getElementById('flight-form').addEventListener('submit', async (e) => {
        e.preventDefault();
        const flight = {
            flightNumber: document.getElementById('flight-number').value,
            airlineId: parseInt(document.getElementById('flight-airline').value),
            origin: document.getElementById('flight-origin').value,
            destination: document.getElementById('flight-destination').value,
            departureTime: document.getElementById('flight-departure').value,
            arrivalTime: document.getElementById('flight-arrival').value,
            capacity: parseInt(document.getElementById('flight-capacity').value),
            price: parseFloat(document.getElementById('flight-price').value)
        };
        
        try {
            await addFlight(flight);
            hideAddFlightForm();
            showMessage('Flight added successfully!', 'success');
        } catch (error) {
            showMessage('Error adding flight: ' + error.message, 'error');
        }
    });
    
    // Passenger form
    document.getElementById('passenger-form').addEventListener('submit', async (e) => {
        e.preventDefault();
        const passenger = {
            name: document.getElementById('passenger-name').value,
            email: document.getElementById('passenger-email').value,
            phone: document.getElementById('passenger-phone').value,
            passportNumber: document.getElementById('passenger-passport').value
        };
        
        try {
            await addPassenger(passenger);
            hideAddPassengerForm();
            showMessage('Passenger added successfully!', 'success');
        } catch (error) {
            showMessage('Error adding passenger: ' + error.message, 'error');
        }
    });
    
    // Booking form
    document.getElementById('booking-form').addEventListener('submit', async (e) => {
        e.preventDefault();
        const booking = {
            passengerId: parseInt(document.getElementById('booking-passenger').value),
            flightId: parseInt(document.getElementById('booking-flight').value),
            bookingDate: new Date().toISOString().split('T')[0],
            status: 'Confirmed'
        };
        
        try {
            await addBooking(booking);
            hideAddBookingForm();
            showMessage('Booking created successfully!', 'success');
        } catch (error) {
            showMessage('Error creating booking: ' + error.message, 'error');
        }
    });
}

// CRUD operations (to be connected with Java backend)
async function addAirline(airline) {
    try {
        console.log('Adding airline:', airline);
        const response = await fetch(`${API_BASE_URL}/airlines`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(airline)
        });

        if (response.ok) {
            const newAirline = await response.json();
            console.log('Airline added successfully:', newAirline);

            // Reload airlines from backend to get updated data
            await loadAirlines();
            updateAirlinesTable();
            updateDashboard();
            return newAirline;
        } else {
            const errorText = await response.text();
            console.error('Failed to add airline:', response.status, errorText);
            throw new Error(`Failed to add airline: ${response.status} ${errorText}`);
        }
    } catch (error) {
        console.error('Error adding airline:', error);

        // Demo mode fallback - add locally
        airline.id = Math.max(...airlines.map(a => a.id || 0), 0) + 1;
        airlines.push(airline);
        updateAirlinesTable();
        updateDashboard();
        throw error;
    }
}

async function addFlight(flight) {
    try {
        const response = await fetch(`${API_BASE_URL}/flights`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(flight)
        });
        
        if (response.ok) {
            const newFlight = await response.json();
            flights.push(newFlight);
        } else {
            // Demo mode - add locally
            flight.id = flights.length + 1;
            flights.push(flight);
        }
        updateFlightsTable();
        updateDashboard();
    } catch (error) {
        // Demo mode - add locally
        flight.id = flights.length + 1;
        flights.push(flight);
        updateFlightsTable();
        updateDashboard();
    }
}

async function addPassenger(passenger) {
    try {
        const response = await fetch(`${API_BASE_URL}/passengers`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(passenger)
        });
        
        if (response.ok) {
            const newPassenger = await response.json();
            passengers.push(newPassenger);
        } else {
            // Demo mode - add locally
            passenger.id = passengers.length + 1;
            passengers.push(passenger);
        }
        updatePassengersTable();
        updateDashboard();
    } catch (error) {
        // Demo mode - add locally
        passenger.id = passengers.length + 1;
        passengers.push(passenger);
        updatePassengersTable();
        updateDashboard();
    }
}

async function addBooking(booking) {
    try {
        const response = await fetch(`${API_BASE_URL}/bookings`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(booking)
        });

        if (response.ok) {
            const newBooking = await response.json();
            bookings.push(newBooking);
        } else {
            // Demo mode - add locally
            booking.id = bookings.length + 1;
            bookings.push(booking);
        }
        updateBookingsTable();
        updateDashboard();
    } catch (error) {
        // Demo mode - add locally
        booking.id = bookings.length + 1;
        bookings.push(booking);
        updateBookingsTable();
        updateDashboard();
    }
}

// Delete functions
async function deleteAirline(id) {
    if (confirm('Are you sure you want to delete this airline?')) {
        try {
            console.log('Deleting airline with ID:', id);
            const response = await fetch(`${API_BASE_URL}/airlines/${id}`, {
                method: 'DELETE'
            });

            if (response.ok) {
                console.log('Airline deleted successfully from backend');
                // Reload airlines from backend to get updated data
                await loadAirlines();
                updateAirlinesTable();
                updateDashboard();
                showMessage('Airline deleted successfully!', 'success');
            } else if (response.status === 404) {
                console.log('Airline not found on backend, removing from frontend');
                airlines = airlines.filter(airline => airline.id !== id);
                updateAirlinesTable();
                updateDashboard();
                showMessage('Airline deleted successfully!', 'success');
            } else {
                const errorText = await response.text();
                console.error('Failed to delete airline:', response.status, errorText);
                showMessage(`Failed to delete airline: ${errorText}`, 'error');
            }
        } catch (error) {
            console.error('Error deleting airline:', error);
            // Demo mode fallback - delete locally
            airlines = airlines.filter(airline => airline.id !== id);
            updateAirlinesTable();
            updateDashboard();
            showMessage('Airline deleted (demo mode)!', 'success');
        }
    }
}

async function deleteFlight(id) {
    if (confirm('Are you sure you want to delete this flight?')) {
        try {
            const response = await fetch(`${API_BASE_URL}/flights/${id}`, {
                method: 'DELETE'
            });

            if (response.ok || response.status === 404) {
                flights = flights.filter(flight => flight.id !== id);
                updateFlightsTable();
                updateDashboard();
                showMessage('Flight deleted successfully!', 'success');
            }
        } catch (error) {
            // Demo mode - delete locally
            flights = flights.filter(flight => flight.id !== id);
            updateFlightsTable();
            updateDashboard();
            showMessage('Flight deleted successfully!', 'success');
        }
    }
}

async function deletePassenger(id) {
    if (confirm('Are you sure you want to delete this passenger?')) {
        try {
            const response = await fetch(`${API_BASE_URL}/passengers/${id}`, {
                method: 'DELETE'
            });

            if (response.ok || response.status === 404) {
                passengers = passengers.filter(passenger => passenger.id !== id);
                updatePassengersTable();
                updateDashboard();
                showMessage('Passenger deleted successfully!', 'success');
            }
        } catch (error) {
            // Demo mode - delete locally
            passengers = passengers.filter(passenger => passenger.id !== id);
            updatePassengersTable();
            updateDashboard();
            showMessage('Passenger deleted successfully!', 'success');
        }
    }
}

async function deleteBooking(id) {
    if (confirm('Are you sure you want to cancel this booking?')) {
        try {
            const response = await fetch(`${API_BASE_URL}/bookings/${id}`, {
                method: 'DELETE'
            });

            if (response.ok || response.status === 404) {
                bookings = bookings.filter(booking => booking.id !== id);
                updateBookingsTable();
                updateDashboard();
                showMessage('Booking cancelled successfully!', 'success');
            }
        } catch (error) {
            // Demo mode - delete locally
            bookings = bookings.filter(booking => booking.id !== id);
            updateBookingsTable();
            updateDashboard();
            showMessage('Booking cancelled successfully!', 'success');
        }
    }
}

// Form show/hide functions
function showAddAirlineForm() {
    document.getElementById('airline-form-container').style.display = 'block';
    document.getElementById('airline-form').reset();
}

function hideAddAirlineForm() {
    document.getElementById('airline-form-container').style.display = 'none';
}

function showAddFlightForm() {
    document.getElementById('flight-form-container').style.display = 'block';
    document.getElementById('flight-form').reset();
    populateAirlineDropdown();
}

function hideAddFlightForm() {
    document.getElementById('flight-form-container').style.display = 'none';
}

function showAddPassengerForm() {
    document.getElementById('passenger-form-container').style.display = 'block';
    document.getElementById('passenger-form').reset();
}

function hideAddPassengerForm() {
    document.getElementById('passenger-form-container').style.display = 'none';
}

function showAddBookingForm() {
    document.getElementById('booking-form-container').style.display = 'block';
    document.getElementById('booking-form').reset();
    populatePassengerDropdown();
    populateFlightDropdown();
}

function hideAddBookingForm() {
    document.getElementById('booking-form-container').style.display = 'none';
}

// Utility functions
function formatDateTime(dateTimeString) {
    const date = new Date(dateTimeString);
    return date.toLocaleString();
}

function showMessage(message, type) {
    // Remove existing messages
    const existingMessages = document.querySelectorAll('.message');
    existingMessages.forEach(msg => msg.remove());

    // Create new message
    const messageDiv = document.createElement('div');
    messageDiv.className = `message ${type}`;
    messageDiv.textContent = message;

    // Insert at the top of main content
    const mainContent = document.querySelector('.main-content');
    mainContent.insertBefore(messageDiv, mainContent.firstChild);

    // Auto-remove after 5 seconds
    setTimeout(() => {
        messageDiv.remove();
    }, 5000);
}

