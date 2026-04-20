import React from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';
import './Header.css';

function Header({ onMenuToggle }) {
  const navigate = useNavigate();
  const { user, logout } = useAuth();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <header className="header">
      <div className="header-left">
        <button className="menu-toggle" onClick={onMenuToggle}>
          <span className="menu-icon">&#9776;</span>
        </button>
        <h1 className="header-title">Inventory Management</h1>
      </div>
      <div className="header-right">
        <div className="user-info">
          <span className="user-name">{user?.name}</span>
          <span className="user-role badge badge-info">{user?.role}</span>
        </div>
        <button className="btn btn-secondary logout-btn" onClick={handleLogout}>
          Logout
        </button>
      </div>
    </header>
  );
}

export default Header;
