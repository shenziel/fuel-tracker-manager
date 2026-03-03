# Fuel Tracker Frontend

A modern, responsive React application for tracking fuel expenses and managing vehicles.

## Features

- User authentication (login/register)
- Dashboard with statistics overview
- Vehicle management
- Fuel expense tracking
- Real-time consumption analytics
- Responsive design for all devices

## Tech Stack

- React 18
- React Router v6
- Axios for API calls
- Vite for fast development
- Modern CSS with animations

## Getting Started

### Prerequisites

- Node.js 16+ installed
- Backend API running on http://localhost:8080

### Installation

```bash
npm install
```

### Environment Variables

Create a `.env` file in the root directory:

```
VITE_API_URL=http://localhost:8080
```

### Development

```bash
npm run dev
```

The application will be available at http://localhost:5173

### Build for Production

```bash
npm run build
```

## Project Structure

```
src/
├── components/       # Reusable components
├── context/         # React context providers
├── pages/           # Page components
├── services/        # API service layer
├── App.jsx          # Main app component
└── main.jsx         # Entry point
```

## API Integration

The frontend connects to the Spring Boot backend API with JWT authentication.
