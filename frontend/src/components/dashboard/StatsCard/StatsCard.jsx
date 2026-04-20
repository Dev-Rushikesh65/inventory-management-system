import React from 'react';
import { Link } from 'react-router-dom';
import './StatsCard.css';

function StatsCard({ title, value, icon, color, link }) {
  return (
    <Link to={link} className="stats-card" style={{ borderColor: color }}>
      <div className="stats-icon" style={{ backgroundColor: `${color}20` }}>
        {icon}
      </div>
      <div className="stats-content">
        <span className="stats-title">{title}</span>
        <span className="stats-value">{value}</span>
      </div>
    </Link>
  );
}

export default StatsCard;
