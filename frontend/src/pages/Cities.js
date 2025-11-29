import React, { useState, useEffect } from 'react';
import { cityService } from '../services/apiService';
import { useAuth } from '../context/AuthContext';

const Cities = () => {
  const [cities, setCities] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [showForm, setShowForm] = useState(false);
  const [editingCity, setEditingCity] = useState(null);
  const [formData, setFormData] = useState({ name: '', country: '' });
  const { isAdmin } = useAuth();

  useEffect(() => {
    fetchCities();
  }, []);

  const fetchCities = async () => {
    try {
      const response = await cityService.getAll();
      setCities(response.data);
    } catch (err) {
      setError('Erreur lors du chargement des villes');
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');

    try {
      if (editingCity) {
        await cityService.update(editingCity.id, formData);
        setSuccess('Ville mise à jour avec succès');
      } else {
        await cityService.create(formData);
        setSuccess('Ville créée avec succès');
      }
      setShowForm(false);
      setEditingCity(null);
      setFormData({ name: '', country: '' });
      fetchCities();
    } catch (err) {
      setError(err.response?.data?.message || 'Erreur lors de l\'opération');
    }
  };

  const handleEdit = (city) => {
    setEditingCity(city);
    setFormData({ name: city.name, country: city.country });
    setShowForm(true);
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Êtes-vous sûr de vouloir supprimer cette ville ?')) {
      return;
    }

    try {
      await cityService.delete(id);
      setSuccess('Ville supprimée avec succès');
      fetchCities();
    } catch (err) {
      setError('Erreur lors de la suppression');
    }
  };

  const handleCancel = () => {
    setShowForm(false);
    setEditingCity(null);
    setFormData({ name: '', country: '' });
  };

  if (loading) {
    return <div className="container">Chargement...</div>;
  }

  return (
    <div className="container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '20px' }}>
        <h1 style={{ color: 'white' }}>Gestion des Villes</h1>
        {isAdmin() && (
          <button className="btn btn-primary" onClick={() => setShowForm(true)}>
            + Ajouter une ville
          </button>
        )}
      </div>

      {error && <div className="alert alert-error">{error}</div>}
      {success && <div className="alert alert-success">{success}</div>}

      {showForm && isAdmin() && (
        <div className="card" style={{ marginBottom: '20px' }}>
          <h2>{editingCity ? 'Modifier la ville' : 'Nouvelle ville'}</h2>
          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label>Nom de la ville</label>
              <input
                type="text"
                value={formData.name}
                onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                required
              />
            </div>
            <div className="form-group">
              <label>Pays</label>
              <input
                type="text"
                value={formData.country}
                onChange={(e) => setFormData({ ...formData, country: e.target.value })}
                required
              />
            </div>
            <div style={{ display: 'flex', gap: '10px' }}>
              <button type="submit" className="btn btn-primary">
                {editingCity ? 'Modifier' : 'Créer'}
              </button>
              <button type="button" className="btn btn-secondary" onClick={handleCancel}>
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
              <th>Nom</th>
              <th>Pays</th>
              {isAdmin() && <th>Actions</th>}
            </tr>
          </thead>
          <tbody>
            {cities.length === 0 ? (
              <tr>
                <td colSpan={isAdmin() ? 4 : 3} style={{ textAlign: 'center' }}>
                  Aucune ville enregistrée
                </td>
              </tr>
            ) : (
              cities.map((city) => (
                <tr key={city.id}>
                  <td>{city.id}</td>
                  <td>{city.name}</td>
                  <td>{city.country}</td>
                  {isAdmin() && (
                    <td>
                      <button
                        className="btn btn-primary"
                        onClick={() => handleEdit(city)}
                        style={{ marginRight: '10px' }}
                      >
                        Modifier
                      </button>
                      <button className="btn btn-danger" onClick={() => handleDelete(city.id)}>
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

export default Cities;

