import { useState, useEffect } from 'react';
import { vehicleAPI } from '../services/api';
import './Vehicles.css';

const Vehicles = () => {
  const [vehicles, setVehicles] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showModal, setShowModal] = useState(false);
  const [error, setError] = useState('');
  const [formData, setFormData] = useState({
    make: '',
    model: '',
    year: new Date().getFullYear(),
    type: 'sedan',
    licensePlate: '',
    kilometrage: 0,
  });

  useEffect(() => {
    loadVehicles();
  }, []);

  const loadVehicles = async () => {
    try {
      const response = await vehicleAPI.getAll();
      setVehicles(response.data);
    } catch (error) {
      console.error('Error loading vehicles:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    try {
      await vehicleAPI.create(formData);
      setShowModal(false);
      setFormData({
        make: '',
        model: '',
        year: new Date().getFullYear(),
        type: 'sedan',
        licensePlate: '',
        kilometrage: 0,
      });
      loadVehicles();
    } catch (error) {
      setError(error.response?.data?.error || 'Failed to add vehicle');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this vehicle?')) {
      try {
        await vehicleAPI.delete(id);
        loadVehicles();
      } catch (error) {
        console.error('Error deleting vehicle:', error);
      }
    }
  };

  if (loading) {
    return (
      <div className="loading-container">
        <div className="spinner"></div>
      </div>
    );
  }

  return (
    <div className="vehicles-page">
      <div className="page-header">
        <div>
          <h1>My Vehicles</h1>
          <p>Manage your vehicle fleet</p>
        </div>
        <button onClick={() => setShowModal(true)} className="btn-add">
          + Add Vehicle
        </button>
      </div>

      {vehicles.length > 0 ? (
        <div className="vehicles-grid">
          {vehicles.map((vehicle) => (
            <div key={vehicle.id} className="vehicle-card">
              <div className="vehicle-card-icon">🚗</div>
              <div className="vehicle-card-content">
                <h3>{vehicle.make} {vehicle.model}</h3>
                <div className="vehicle-details">
                  <div className="detail-row">
                    <span className="detail-label">License Plate:</span>
                    <span className="detail-value">{vehicle.licensePlate}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Year:</span>
                    <span className="detail-value">{vehicle.year}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Type:</span>
                    <span className="detail-value">{vehicle.type}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Mileage:</span>
                    <span className="detail-value">{vehicle.kilometrage.toFixed(0)} km</span>
                  </div>
                </div>
              </div>
              <button
                onClick={() => handleDelete(vehicle.id)}
                className="btn-delete"
                title="Delete vehicle"
              >
                🗑️
              </button>
            </div>
          ))}
        </div>
      ) : (
        <div className="empty-state-large">
          <div className="empty-icon">🚗</div>
          <h2>No vehicles yet</h2>
          <p>Add your first vehicle to start tracking fuel expenses</p>
          <button onClick={() => setShowModal(true)} className="btn-primary">
            Add Your First Vehicle
          </button>
        </div>
      )}

      {showModal && (
        <div className="modal-overlay" onClick={() => setShowModal(false)}>
          <div className="modal" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header">
              <h2>Add New Vehicle</h2>
              <button onClick={() => setShowModal(false)} className="modal-close">×</button>
            </div>

            <form onSubmit={handleSubmit}>
              {error && <div className="error-message">{error}</div>}

              <div className="form-row">
                <div className="form-group">
                  <label>Make</label>
                  <input
                    type="text"
                    value={formData.make}
                    onChange={(e) => setFormData({ ...formData, make: e.target.value })}
                    placeholder="e.g., Toyota"
                    required
                  />
                </div>

                <div className="form-group">
                  <label>Model</label>
                  <input
                    type="text"
                    value={formData.model}
                    onChange={(e) => setFormData({ ...formData, model: e.target.value })}
                    placeholder="e.g., Camry"
                    required
                  />
                </div>
              </div>

              <div className="form-row">
                <div className="form-group">
                  <label>Year</label>
                  <input
                    type="number"
                    value={formData.year}
                    onChange={(e) => setFormData({ ...formData, year: parseInt(e.target.value) })}
                    min="1900"
                    max={new Date().getFullYear() + 1}
                    required
                  />
                </div>

                <div className="form-group">
                  <label>Type</label>
                  <select
                    value={formData.type}
                    onChange={(e) => setFormData({ ...formData, type: e.target.value })}
                    required
                  >
                    <option value="sedan">Sedan</option>
                    <option value="suv">SUV</option>
                    <option value="truck">Truck</option>
                    <option value="van">Van</option>
                    <option value="coupe">Coupe</option>
                    <option value="hatchback">Hatchback</option>
                  </select>
                </div>
              </div>

              <div className="form-group">
                <label>License Plate</label>
                <input
                  type="text"
                  value={formData.licensePlate}
                  onChange={(e) => setFormData({ ...formData, licensePlate: e.target.value.toUpperCase() })}
                  placeholder="e.g., ABC123"
                  required
                />
              </div>

              <div className="form-group">
                <label>Current Mileage (km)</label>
                <input
                  type="number"
                  value={formData.kilometrage}
                  onChange={(e) => setFormData({ ...formData, kilometrage: parseFloat(e.target.value) })}
                  min="0"
                  step="0.1"
                  required
                />
              </div>

              <div className="modal-actions">
                <button type="button" onClick={() => setShowModal(false)} className="btn-secondary">
                  Cancel
                </button>
                <button type="submit" className="btn-primary">
                  Add Vehicle
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default Vehicles;
