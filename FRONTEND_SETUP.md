# Fuel Tracker Frontend - Setup Complete

## What Was Created

A complete React frontend application that connects to your Spring Boot API with the following features:

### Pages Created:
1. **Login Page** - User authentication with JWT tokens
2. **Register Page** - New user registration
3. **Dashboard** - Overview with statistics and recent activity
4. **Vehicles Page** - Add, view, and manage vehicles
5. **Expenses Page** - Log and track fuel expenses

### Key Features:
- Modern UI with gradient purple theme
- Responsive design for mobile/tablet/desktop
- Protected routes with authentication
- Real-time statistics and analytics
- Smooth animations and transitions
- Error handling and validation

### Technical Implementation:
- React 18 with Hooks
- React Router v6 for navigation
- Axios for API calls with interceptors
- Context API for state management
- JWT token-based authentication
- Automatic token refresh
- Loading states and error handling

## How to Run

1. **Start the Backend API** (Spring Boot on port 8080)
   ```bash
   cd /path/to/backend
   ./gradlew bootRun
   ```

2. **Start the Frontend** (Already running on port 5173)
   ```bash
   cd frontend
   npm run dev
   ```

3. **Access the Application**
   Open your browser and go to: http://localhost:5173

## First Time Usage Flow

1. Navigate to http://localhost:5173
2. You'll be redirected to the login page
3. Click "Sign up" to create a new account
4. After registering, log in with your credentials
5. You'll see the dashboard (empty at first)
6. Add your first vehicle
7. Start logging fuel expenses

## Application Structure

```
Frontend (React)                    Backend (Spring Boot)
http://localhost:5173               http://localhost:8080
        |                                   |
        |------- Authentication ----------->|
        |       /auth/login                 |
        |       /auth/register              |
        |                                   |
        |------- Vehicle API -------------->|
        |       /api/vehicle                |
        |       GET, POST, DELETE           |
        |                                   |
        |------- Fuel API ---------------->|
        |       /api/fuel                   |
        |       GET, POST                   |
        |       /api/fuel/consumption       |
        |                                   |
```

## Environment Configuration

The frontend is configured to connect to:
- API URL: http://localhost:8080 (via .env file)

Make sure your backend application.properties allows CORS from:
- Origin: http://localhost:5173

## Features Available

### Dashboard
- Total vehicles count
- Total refuels count
- Average consumption (km/L)
- Total money spent
- Recent expenses list
- Quick access to all sections

### Vehicles Management
- Add new vehicles with details (make, model, year, type, license plate, mileage)
- View all your vehicles in a grid layout
- Delete vehicles
- Automatic mileage tracking

### Expenses Tracking
- Log fuel purchases
- Select vehicle from dropdown
- Enter fuel amount, price per liter
- Track distance traveled
- Mark full tank refills
- View all expenses in a table
- Automatic cost calculation
- Statistics summary

## Design System

The application uses a professional design with:
- Primary gradient: Purple (#667eea to #764ba2)
- Clean white cards with shadows
- Smooth hover effects and transitions
- Consistent spacing (8px system)
- Responsive breakpoints
- Accessible color contrast

## API Integration

All API calls include:
- Automatic JWT token injection
- Error handling
- Loading states
- Token expiration handling
- Automatic redirect on 401

The frontend automatically handles:
- Token storage in localStorage
- Token refresh on page reload
- Logout on token expiration
- CORS headers
