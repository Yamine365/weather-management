import React, { useState, useEffect } from 'react';
import { weatherHistoryService, cityService } from '../services/apiService';
import { useAuth } from '../context/AuthContext';

const WeatherHistory = () => {
  const [weatherHistory, setWeatherHistory] = useState([]);
  const [cities, setCities] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [showForm, setShowForm] = useState(false);
  const [selectedCityId, setSelectedCityId] = useState('');
  const [formData, setFormData] = useState({
    temperature: '',
    humidity: '',
    description: '',
    cityId: '',
  });
  const { isAdmin } = useAuth();

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const [weatherRes, citiesRes] = await Promise.all([
        weatherHistoryService.getAll(),
        cityService.getAll(),
      ]);
      setWeatherHistory(weatherRes.data);
      setCities(citiesRes.data);
      if (citiesRes.data.length > 0 && !selectedCityId) {
        setSelectedCityId(citiesRes.data[0].id);
      }
    } catch (err) {
      setError('Erreur lors du chargement des données');
    } finally {
      setLoading(false);
    }
  };

  

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');

    const data = {
      ...formData,
      cityId: parseInt(formData.cityId),
      temperature: parseFloat(formData.temperature),
      humidity: parseFloat(formData.humidity),
      date: new Date().toISOString(),
    };

    try {
      await weatherHistoryService.create(data);
      setSuccess('Historique météorologique créé avec succès');
      setShowForm(false);
      setFormData({ temperature: '', humidity: '', description: '', cityId: '' });
      fetchData();
    } catch (err) {
      setError(err.response?.data?.message || 'Erreur lors de la création');
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Êtes-vous sûr de vouloir supprimer cet historique ?')) {
      return;
    }

    try {
      await weatherHistoryService.delete(id);
      setSuccess('Historique supprimé avec succès');
      fetchData();
    } catch (err) {
      setError('Erreur lors de la suppression');
    }
  };

  const handleFilter = async (cityId) => {
    setSelectedCityId(cityId);
    setLoading(true);
    try {
      if (cityId === 'all') {
        const response = await weatherHistoryService.getAll();
        setWeatherHistory(response.data);
      } else {
        const response = await weatherHistoryService.getByCityId(cityId);
        setWeatherHistory(response.data);
      }
    } catch (err) {
      setError('Erreur lors du filtrage');
    } finally {
      setLoading(false);
    }
  };

  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleString('fr-FR');
  };

  if (loading) {
    return <div className="container">Chargement...</div>;
  }

  return (
    <div className="container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '20px' }}>
        <h1 style={{ color: 'white' }}>Historique Météorologique</h1>
        {isAdmin() && (
          <button className="btn btn-primary" onClick={() => setShowForm(true)}>
            + Ajouter un historique
          </button>
        )}
      </div>

      {error && <div className="alert alert-error">{error}</div>}
      {success && <div className="alert alert-success">{success}</div>}

      <div className="card" style={{ marginBottom: '20px' }}>
        <div className="form-group">
          <label>Filtrer par ville</label>
          <select
            value={selectedCityId}
            onChange={(e) => handleFilter(e.target.value)}
            style={{ width: '300px' }}
          >
            <option value="all">Toutes les villes</option>
            {cities.map((city) => (
              <option key={city.id} value={city.id}>
                {city.name}, {city.country}
              </option>
            ))}
          </select>
          
        </div>
      </div>

      {showForm && isAdmin() && (
        <div className="card" style={{ marginBottom: '20px' }}>
          <h2>Nouvel historique météorologique</h2>
          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label>Ville</label>
              <select
                value={formData.cityId}
                onChange={(e) => setFormData({ ...formData, cityId: e.target.value })}
                required
              >
                <option value="">Sélectionner une ville</option>
                {cities.map((city) => (
                  <option key={city.id} value={city.id}>
                    {city.name}, {city.country}
                  </option>
                ))}
              </select>
            </div>
            <div className="form-group">
              <label>Température (°C)</label>
              <input
                type="number"
                step="0.1"
                value={formData.temperature}
                onChange={(e) => setFormData({ ...formData, temperature: e.target.value })}
                required
              />
            </div>
            <div className="form-group">
              <label>Humidité (%)</label>
              <input
                type="number"
                step="0.1"
                min="0"
                max="100"
                value={formData.humidity}
                onChange={(e) => setFormData({ ...formData, humidity: e.target.value })}
                required
              />
            </div>
            <div className="form-group">
              <label>Description</label>
              <textarea
                value={formData.description}
                onChange={(e) => setFormData({ ...formData, description: e.target.value })}
                rows="3"
                required
              />
            </div>
            <div style={{ display: 'flex', gap: '10px' }}>
              <button type="submit" className="btn btn-primary">
                Créer
              </button>
              <button
                type="button"
                className="btn btn-secondary"
                onClick={() => {
                  setShowForm(false);
                  setFormData({ temperature: '', humidity: '', description: '', cityId: '' });
                }}
              >
                Annuler
              </button>
            </div>
          </form>
        </div>
      )}

      <div className="card">
        <table className="table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Ville</th>
              <th>Température (°C)</th>
              <th>Humidité (%)</th>
              <th>Description</th>
              <th>Date</th>
              {isAdmin() && <th>Actions</th>}
            </tr>
          </thead>
          <tbody>
            {weatherHistory.length === 0 ? (
              <tr>
                <td colSpan={isAdmin() ? 7 : 6} style={{ textAlign: 'center' }}>
                  Aucun historique enregistré
                </td>
              </tr>
            ) : (
              weatherHistory.map((weather) => (
                <tr key={weather.id}>
                  <td>{weather.id}</td>
                  <td>{weather.cityName}</td>
                  <td>{weather.temperature}</td>
                  <td>{weather.humidity}</td>
                  <td>{weather.description}</td>
                  <td>{formatDate(weather.date)}</td>
                  {isAdmin() && (
                    <td>
                      <button className="btn btn-danger" onClick={() => handleDelete(weather.id)}>
                        Supprimer
                      </button>
                    </td>
                  )}
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default WeatherHistory;

