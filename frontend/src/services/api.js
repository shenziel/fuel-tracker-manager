import axios from 'axios';

const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080';

const api = axios.create({
  baseURL: API_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

export const authAPI = {
  login: (username, password) => api.post('/auth/login', { username, password }),
  register: (username, password) => api.post('/auth/register', { username, password }),
  logout: () => api.post('/auth/logout'),
};

export const vehicleAPI = {
  getAll: () => api.get('/api/vehicle'),
  getById: (id) => api.get(`/api/vehicle/${id}`),
  getByPlate: (licensePlate) => api.get(`/api/vehicle/plate/${licensePlate}`),
  getWithExpenses: () => api.get('/api/vehicle/expenses'),
  create: (vehicle) => api.post('/api/vehicle', vehicle),
  delete: (id) => api.delete(`/api/vehicle/${id}`),
};

export const fuelAPI = {
  getAll: () => api.get('/api/fuel'),
  create: (expense) => api.post('/api/fuel', expense),
  getAverageConsumption: () => api.get('/api/fuel/consumption'),
  getLastRefuelStats: () => api.get('/api/fuel/consumption/last-refuel'),
};

export default api;
