import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

const Navbar = () => {
  const { user, logout, isAdmin } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="navbar-content">
        <Link to="/dashboard" className="navbar-brand">
          🌤️ Weather Management
        </Link>
        {user && (
          <div className="navbar-links">
            <Link to="/dashboard">Dashboard</Link>
            <Link to="/cities">Villes</Link>
            <Link to="/weather">Météo</Link>
            <span style={{ color: 'white', marginRight: '10px' }}>
              {user.username} ({user.role})
            </span>
            <button onClick={handleLogout} className="btn btn-secondary" style={{ margin: 0 }}>
              Déconnexion
            </button>
          </div>
        )}
      </div>
    </nav>
  );
};

export default Navbar;

