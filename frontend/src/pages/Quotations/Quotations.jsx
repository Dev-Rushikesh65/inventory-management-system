import React, { useState, useEffect } from 'react';
import quotationService from '../../services/quotationService';
import { formatCurrency } from '../../utils/formatters';
import './Quotations.css';

function Quotations() {
  const [quotations, setQuotations] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadQuotations();
  }, []);

  const loadQuotations = async () => {
    try {
      const data = await quotationService.getAll();
      setQuotations(data);
    } catch (error) {
      console.error('Failed to load quotations:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="loading"><div className="spinner"></div></div>;
  }

  return (
    <div className="quotations-page">
      <div className="page-header">
        <h1>Quotations</h1>
        <button className="btn btn-primary">+ New Quotation</button>
      </div>

      <div className="card">
        <div className="table-container">
          <table>
            <thead>
              <tr>
                <th>Quotation #</th>
                <th>Customer</th>
                <th>Total</th>
                <th>Status</th>
                <th>Valid Until</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {quotations.map((q) => (
                <tr key={q.id}>
                  <td>{q.quotationNumber}</td>
                  <td>{q.customerName}</td>
                  <td>{formatCurrency(q.total || 0)}</td>
                  <td>
                    <span className={`badge badge-${getStatusColor(q.status)}`}>
                      {q.status}
                    </span>
                  </td>
                  <td>{q.validUntil ? new Date(q.validUntil).toLocaleDateString() : '-'}</td>
                  <td>
                    <button className="btn btn-secondary btn-sm">View</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

function getStatusColor(status) {
  switch (status) {
    case 'DRAFT': return 'secondary';
    case 'SENT': return 'info';
    case 'APPROVED': return 'success';
    case 'REJECTED': return 'danger';
    default: return 'secondary';
  }
}

export default Quotations;
