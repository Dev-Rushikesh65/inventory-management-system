import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';
import './Login.css';

function Login() {
  const navigate = useNavigate();
  const { login } = useAuth();
  const [formData, setFormData] = useState({ email: '', password: '' });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      await login(formData.email, formData.password);
      navigate('/dashboard');
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed. Please check your credentials.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="login-container">
      <div className="login-background-blobs">
        <div className="blob blob-1"></div>
        <div className="blob blob-2"></div>
      </div>
      
      <div className="login-card">
        <div className="login-header">
          <Link to="/" className="back-link">← Back to Home</Link>
          <div className="logo-wrapper">
            <span className="login-logo">📦</span>
          </div>
          <h1>Welcome Back</h1>
          <p>Sign in to manage your inventory and orders</p>
        </div>

        {error && <div className="alert alert-error">{error}</div>}

        <form onSubmit={handleSubmit} className="login-form">
          <div className="form-group">
            <label htmlFor="email">Email Address</label>
            <input
              type="email"
              id="email"
              className="form-control"
              value={formData.email}
              onChange={(e) => setFormData({ ...formData, email: e.target.value })}
              placeholder="admin@inventory.com"
              required
            />
          </div>

          <div className="form-group">
            <label htmlFor="password">Password</label>
            <input
              type="password"
              id="password"
              className="form-control"
              value={formData.password}
              onChange={(e) => setFormData({ ...formData, password: e.target.value })}
              placeholder="••••••••"
              required
            />
          </div>

          <button type="submit" className="btn btn-primary login-btn" disabled={loading}>
            {loading ? (
              <span className="btn-content">
                <span className="spinner-small"></span> Signing in...
              </span>
            ) : 'Sign In'}
          </button>
        </form>

        <div className="login-footer">
          <div className="demo-credentials-box">
            <h4>Demo Access</h4>
            <div className="credential-item">
              <span>Admin:</span> <code>admin@inventory.com</code> / <code>admin123</code>
            </div>
            <div className="credential-item">
              <span>Staff:</span> <code>staff@inventory.com</code> / <code>staff123</code>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Login;
