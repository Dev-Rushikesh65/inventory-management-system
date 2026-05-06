import React from 'react';
import { useNavigate } from 'react-router-dom';
import './Welcome.css';

function Welcome() {
  const navigate = useNavigate();

  const features = [
    {
      title: 'Global Stock Control',
      description: 'Manage multiple warehouses with precision and automated reordering logic.',
      icon: '🌐'
    },
    {
      title: 'AI-Powered Quotes',
      description: 'Generate accurate customer quotations instantly based on live market pricing.',
      icon: '⚡'
    },
    {
      title: 'Compliance & Tax',
      description: 'Built-in GST and VAT compliance with automatic invoice generation.',
      icon: '⚖️'
    },
    {
      title: 'Enterprise Security',
      description: 'Bank-grade encryption and granular role-based access for your entire team.',
      icon: '🛡️'
    },
    {
      title: 'Real-time CRM',
      description: 'Keep track of customer interactions and order history in one unified dashboard.',
      icon: '🤝'
    },
    {
      title: 'Predictive Insights',
      description: 'Identify trends and potential stockouts before they happen with big data.',
      icon: '🔮'
    }
  ];

  return (
    <div className="welcome-container">
      <nav className="welcome-nav">
        <div className="logo">
          <span className="logo-icon">📦</span>
          <span className="logo-text">SmartInventory</span>
        </div>
        <button className="btn btn-primary" onClick={() => navigate('/login')}>
          Login
        </button>
      </nav>

      <header className="hero-section">
        <div className="hero-content">
          <div className="hero-text">
            <span className="badge-new">Version 2.0 Now Live</span>
            <h1>Optimize Your Supply Chain with <span className="text-gradient">IMS Enterprise</span></h1>
            <p>Empower your business with real-time tracking, automated quotations, and predictive analytics. Scalable for any industry.</p>
            <div className="hero-actions">
              <button className="btn btn-large btn-primary" onClick={() => navigate('/login')}>
                Get Started Free
              </button>
              <button className="btn btn-large btn-outline">
                Watch Demo
              </button>
            </div>
          </div>
          <div className="hero-image">
            <img src="/hero_ims_business.png" alt="Smart Inventory Management" className="main-hero-img" />
            
          </div>
        </div>
      </header>

      <section className="stats-strip">
        <div className="stat-item">
          <span className="stat-value">99.9%</span>
          <span className="stat-label">Stock Accuracy</span>
        </div>
        <div className="stat-item">
          <span className="stat-value">25%</span>
          <span className="stat-label">Cost Reduction</span>
        </div>
        <div className="stat-item">
          <span className="stat-value">10k+</span>
          <span className="stat-label">Active Users</span>
        </div>
      </section>

      <section className="features-section">
        <div className="section-header">
          <h2>Business-Critical Features</h2>
          <p>Everything you need to manage a modern warehouse and sales pipeline.</p>
        </div>
        <div className="features-grid">
          {features.map((feature, index) => (
            <div key={index} className="feature-card">
              <div className="feature-icon">{feature.icon}</div>
              <h3>{feature.title}</h3>
              <p>{feature.description}</p>
            </div>
          ))}
        </div>
      </section>

      <footer className="welcome-footer">
        <p>&copy; 2024 SmartInventory System. All rights reserved.</p>
      </footer>
    </div>
  );
}

export default Welcome;
