import React, { useState, useEffect } from 'react';
import { cityService, weatherHistoryService } from '../services/apiService';
import { useAuth } from '../context/AuthContext';

const Dashboard = () => {
  const [stats, setStats] = useState({
    cities: 0,
    weatherRecords: 0,
  });
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const { user } = useAuth();

  useEffect(() => {
    fetchStats();
  }, []);

  const fetchStats = async () => {
    try {
      const [citiesRes, weatherRes] = await Promise.all([
        cityService.getAll(),
        weatherHistoryService.getAll(),
      ]);
      setStats({
        cities: citiesRes.data.length,
        weatherRecords: weatherRes.data.length,
      });
    } catch (err) {
      setError('Erreur lors du chargement des statistiques');
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="container">Chargement...</div>;
  }

  return (
    <div className="container">
      <h1 style={{ color: 'white', marginBottom: '20px' }}>Dashboard</h1>
      {error && <div className="alert alert-error">{error}</div>}
      <div className="grid">
        <div className="card">
          <h2>Bienvenue, {user.username}!</h2>
          <p>Rôle: <span className={`badge badge-${user.role.toLowerCase()}`}>{user.role}</span></p>
        </div>
        <div className="card">
          <h2>Statistiques</h2>
          <p><strong>Nombre de villes:</strong> {stats.cities}</p>
          <p><strong>Nombre d'enregistrements météo:</strong> {stats.weatherRecords}</p>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;

