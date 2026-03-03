import { useState, useEffect } from 'react';
import { fuelAPI, vehicleAPI } from '../services/api';
import { Link } from 'react-router-dom';
import './Dashboard.css';

const Dashboard = () => {
  const [stats, setStats] = useState(null);
  const [vehicles, setVehicles] = useState([]);
  const [expenses, setExpenses] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadDashboardData();
  }, []);

  const loadDashboardData = async () => {
    try {
      const [statsRes, vehiclesRes, expensesRes] = await Promise.all([
        fuelAPI.getLastRefuelStats(),
        vehicleAPI.getAll(),
        fuelAPI.getAll(),
      ]);

      setStats(statsRes.data);
      setVehicles(vehiclesRes.data);
      setExpenses(expensesRes.data);
    } catch (error) {
      console.error('Error loading dashboard:', error);
    } finally {
      setLoading(false);
    }
  };

  const totalSpent = expenses.reduce((sum, exp) => sum + exp.totalCost, 0);
  const recentExpenses = expenses.slice(0, 5);

  if (loading) {
    return (
      <div className="loading-container">
        <div className="spinner"></div>
      </div>
    );
  }

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <h1>Dashboard</h1>
        <p>Overview of your fuel tracking</p>
      </div>

      <div className="stats-grid">
        <div className="stat-card">
          <div className="stat-icon vehicles">🚗</div>
          <div className="stat-content">
            <div className="stat-value">{vehicles.length}</div>
            <div className="stat-label">Vehicles</div>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon expenses">⛽</div>
          <div className="stat-content">
            <div className="stat-value">{expenses.length}</div>
            <div className="stat-label">Total Refuels</div>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon consumption">📊</div>
          <div className="stat-content">
            <div className="stat-value">
              {stats?.avgConsumption ? stats.avgConsumption.toFixed(2) : '0.00'}
            </div>
            <div className="stat-label">km/L (Avg)</div>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon cost">💰</div>
          <div className="stat-content">
            <div className="stat-value">${totalSpent.toFixed(2)}</div>
            <div className="stat-label">Total Spent</div>
          </div>
        </div>
      </div>

      <div className="dashboard-sections">
        <div className="dashboard-section">
          <div className="section-header">
            <h2>Recent Expenses</h2>
            <Link to="/expenses" className="section-link">View All</Link>
          </div>

          {recentExpenses.length > 0 ? (
            <div className="expense-list">
              {recentExpenses.map((expense, index) => (
                <div key={index} className="expense-item">
                  <div className="expense-info">
                    <div className="expense-vehicle">{expense.licensePlate}</div>
                    <div className="expense-date">{expense.date}</div>
                  </div>
                  <div className="expense-details">
                    <div className="expense-amount">{expense.amount}L</div>
                    <div className="expense-cost">${expense.totalCost.toFixed(2)}</div>
                  </div>
                </div>
              ))}
            </div>
          ) : (
            <div className="empty-state">
              <p>No expenses yet</p>
              <Link to="/expenses" className="btn-primary">Add First Expense</Link>
            </div>
          )}
        </div>

        <div className="dashboard-section">
          <div className="section-header">
            <h2>My Vehicles</h2>
            <Link to="/vehicles" className="section-link">Manage</Link>
          </div>

          {vehicles.length > 0 ? (
            <div className="vehicle-list">
              {vehicles.map((vehicle) => (
                <div key={vehicle.id} className="vehicle-item">
                  <div className="vehicle-icon">🚗</div>
                  <div className="vehicle-info">
                    <div className="vehicle-name">{vehicle.make} {vehicle.model}</div>
                    <div className="vehicle-plate">{vehicle.licensePlate}</div>
                  </div>
                  <div className="vehicle-mileage">{vehicle.kilometrage.toFixed(0)} km</div>
                </div>
              ))}
            </div>
          ) : (
            <div className="empty-state">
              <p>No vehicles added</p>
              <Link to="/vehicles" className="btn-primary">Add Vehicle</Link>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
