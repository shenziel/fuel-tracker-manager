import { useState, useEffect } from 'react';
import { fuelAPI, vehicleAPI } from '../services/api';
import './Expenses.css';

const Expenses = () => {
  const [expenses, setExpenses] = useState([]);
  const [vehicles, setVehicles] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showModal, setShowModal] = useState(false);
  const [error, setError] = useState('');
  const [formData, setFormData] = useState({
    licensePlate: '',
    amount: '',
    pricePerLiter: '',
    distance: '',
    fullTank: false,
    date: new Date().toISOString().split('T')[0],
  });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      const [expensesRes, vehiclesRes] = await Promise.all([
        fuelAPI.getAll(),
        vehicleAPI.getAll(),
      ]);
      setExpenses(expensesRes.data);
      setVehicles(vehiclesRes.data);
    } catch (error) {
      console.error('Error loading data:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    try {
      await fuelAPI.create({
        ...formData,
        amount: parseFloat(formData.amount),
        pricePerLiter: parseFloat(formData.pricePerLiter),
        distance: parseFloat(formData.distance),
      });
      setShowModal(false);
      setFormData({
        licensePlate: '',
        amount: '',
        pricePerLiter: '',
        distance: '',
        fullTank: false,
        date: new Date().toISOString().split('T')[0],
      });
      loadData();
    } catch (error) {
      setError(error.response?.data?.error || 'Failed to add expense');
    }
  };

  const totalSpent = expenses.reduce((sum, exp) => sum + exp.totalCost, 0);
  const totalLiters = expenses.reduce((sum, exp) => sum + exp.amount, 0);
  const totalDistance = expenses.reduce((sum, exp) => sum + exp.distance, 0);

  if (loading) {
    return (
      <div className="loading-container">
        <div className="spinner"></div>
      </div>
    );
  }

  return (
    <div className="expenses-page">
      <div className="page-header">
        <div>
          <h1>Fuel Expenses</h1>
          <p>Track and manage your fuel spending</p>
        </div>
        <button
          onClick={() => setShowModal(true)}
          className="btn-add"
          disabled={vehicles.length === 0}
        >
          + Add Expense
        </button>
      </div>

      {vehicles.length === 0 && (
        <div className="info-banner">
          You need to add a vehicle first before logging expenses
        </div>
      )}

      <div className="stats-summary">
        <div className="summary-card">
          <div className="summary-label">Total Spent</div>
          <div className="summary-value">${totalSpent.toFixed(2)}</div>
        </div>
        <div className="summary-card">
          <div className="summary-label">Total Liters</div>
          <div className="summary-value">{totalLiters.toFixed(2)}L</div>
        </div>
        <div className="summary-card">
          <div className="summary-label">Total Distance</div>
          <div className="summary-value">{totalDistance.toFixed(0)} km</div>
        </div>
        <div className="summary-card">
          <div className="summary-label">Avg Consumption</div>
          <div className="summary-value">
            {totalLiters > 0 ? (totalDistance / totalLiters).toFixed(2) : '0.00'} km/L
          </div>
        </div>
      </div>

      {expenses.length > 0 ? (
        <div className="expenses-table-container">
          <table className="expenses-table">
            <thead>
              <tr>
                <th>Date</th>
                <th>Vehicle</th>
                <th>Amount</th>
                <th>Price/L</th>
                <th>Distance</th>
                <th>Consumption</th>
                <th>Total Cost</th>
                <th>Full Tank</th>
              </tr>
            </thead>
            <tbody>
              {expenses.map((expense, index) => (
                <tr key={index}>
                  <td>{expense.date}</td>
                  <td className="vehicle-cell">{expense.licensePlate}</td>
                  <td>{expense.amount.toFixed(2)}L</td>
                  <td>${expense.pricePerLiter.toFixed(2)}</td>
                  <td>{expense.distance.toFixed(1)} km</td>
                  <td>
                    {expense.amount > 0 && expense.distance > 0
                      ? (expense.distance / expense.amount).toFixed(2)
                      : '-'} km/L
                  </td>
                  <td className="cost-cell">${expense.totalCost.toFixed(2)}</td>
                  <td>{expense.fullTank ? '✓' : '-'}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      ) : (
        <div className="empty-state-large">
          <div className="empty-icon">⛽</div>
          <h2>No expenses yet</h2>
          <p>Start tracking your fuel expenses to see insights</p>
          {vehicles.length > 0 && (
            <button onClick={() => setShowModal(true)} className="btn-primary">
              Add First Expense
            </button>
          )}
        </div>
      )}

      {showModal && (
        <div className="modal-overlay" onClick={() => setShowModal(false)}>
          <div className="modal" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header">
              <h2>Add Fuel Expense</h2>
              <button onClick={() => setShowModal(false)} className="modal-close">×</button>
            </div>

            <form onSubmit={handleSubmit}>
              {error && <div className="error-message">{error}</div>}

              <div className="form-group">
                <label>Vehicle</label>
                <select
                  value={formData.licensePlate}
                  onChange={(e) => setFormData({ ...formData, licensePlate: e.target.value })}
                  required
                >
                  <option value="">Select a vehicle</option>
                  {vehicles.map((vehicle) => (
                    <option key={vehicle.id} value={vehicle.licensePlate}>
                      {vehicle.make} {vehicle.model} - {vehicle.licensePlate}
                    </option>
                  ))}
                </select>
              </div>

              <div className="form-row">
                <div className="form-group">
                  <label>Fuel Amount (Liters)</label>
                  <input
                    type="number"
                    value={formData.amount}
                    onChange={(e) => setFormData({ ...formData, amount: e.target.value })}
                    placeholder="e.g., 45.5"
                    step="0.01"
                    min="0"
                    required
                  />
                </div>

                <div className="form-group">
                  <label>Price per Liter ($)</label>
                  <input
                    type="number"
                    value={formData.pricePerLiter}
                    onChange={(e) => setFormData({ ...formData, pricePerLiter: e.target.value })}
                    placeholder="e.g., 1.45"
                    step="0.01"
                    min="0"
                    required
                  />
                </div>
              </div>

              <div className="form-row">
                <div className="form-group">
                  <label>Distance Traveled (km)</label>
                  <input
                    type="number"
                    value={formData.distance}
                    onChange={(e) => setFormData({ ...formData, distance: e.target.value })}
                    placeholder="e.g., 450"
                    step="0.1"
                    min="0"
                    required
                  />
                </div>

                <div className="form-group">
                  <label>Date</label>
                  <input
                    type="date"
                    value={formData.date}
                    onChange={(e) => setFormData({ ...formData, date: e.target.value })}
                    required
                  />
                </div>
              </div>

              <div className="form-group checkbox-group">
                <label className="checkbox-label">
                  <input
                    type="checkbox"
                    checked={formData.fullTank}
                    onChange={(e) => setFormData({ ...formData, fullTank: e.target.checked })}
                  />
                  <span>Full Tank</span>
                </label>
              </div>

              {formData.amount && formData.pricePerLiter && (
                <div className="calculation-preview">
                  <strong>Total Cost:</strong> ${(parseFloat(formData.amount) * parseFloat(formData.pricePerLiter)).toFixed(2)}
                </div>
              )}

              <div className="modal-actions">
                <button type="button" onClick={() => setShowModal(false)} className="btn-secondary">
                  Cancel
                </button>
                <button type="submit" className="btn-primary">
                  Add Expense
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default Expenses;
