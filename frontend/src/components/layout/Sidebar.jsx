import React from 'react';
import { NavLink } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';
import './Sidebar.css';

function Sidebar({ open }) {
  const { isAdmin } = useAuth();

  const menuItems = [
    { path: '/dashboard', label: 'Dashboard', icon: '📊' },
    { path: '/products', label: 'Products', icon: '📦' },
    { path: '/inventory', label: 'Inventory', icon: '📋' },
    { path: '/inquiries', label: 'Inquiries', icon: '💬' },
    { path: '/quotations', label: 'Quotations', icon: '📝' },
    { path: '/orders', label: 'Orders', icon: '🛒' },
  ];

  if (isAdmin) {
    menuItems.push({ path: '/reports', label: 'Reports', icon: '📈' });
    menuItems.push({ path: '/users', label: 'Users', icon: '👥' });
  }

  return (
    <aside className={`sidebar ${open ? 'open' : 'closed'}`}>
      <div className="sidebar-header">
        <span className="logo">📦 IMS</span>
      </div>
      <nav className="sidebar-nav">
        {menuItems.map((item) => (
          <NavLink
            key={item.path}
            to={item.path}
            className={({ isActive }) => `nav-item ${isActive ? 'active' : ''}`}
          >
            <span className="nav-icon">{item.icon}</span>
            <span className="nav-label">{item.label}</span>
          </NavLink>
        ))}
      </nav>
    </aside>
  );
}

export default Sidebar;
