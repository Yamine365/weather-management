import axios from 'axios';

const API_URL = 'http://localhost:5252/api';

// Configuration d'axios avec intercepteur pour le token JWT
const apiClient = axios.create({
  baseURL: API_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Intercepteur pour ajouter le token JWT à chaque requête
apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Intercepteur pour gérer les erreurs de réponse
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && error.response.status === 401) {
      // Token expiré ou invalide
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// Service pour les villes
export const cityService = {
  getAll: () => apiClient.get('/cities'),
  getById: (id) => apiClient.get(`/cities/${id}`),
  create: (data) => apiClient.post('/cities', data),
  update: (id, data) => apiClient.put(`/cities/${id}`, data),
  delete: (id) => apiClient.delete(`/cities/${id}`),
};

// Service pour l'historique météorologique
export const weatherHistoryService = {
  getAll: () => apiClient.get('/weather-history'),
  getById: (id) => apiClient.get(`/weather-history/${id}`),
  getByCityId: (cityId) => apiClient.get(`/weather-history/city/${cityId}`),
  create: (data) => apiClient.post('/weather-history', data),
  delete: (id) => apiClient.delete(`/weather-history/${id}`),
};

export default apiClient;

