import React, { useState, useEffect } from 'react';
import reportService from '../../services/reportService';
import { formatCurrency } from '../../utils/formatters';
import './Reports.css';

function Reports() {
  const [activeTab, setActiveTab] = useState('inventory');
  const [reportData, setReportData] = useState(null);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    loadReport();
  }, [activeTab]);

  const loadReport = async () => {
    setLoading(true);
    try {
      let data;
      switch (activeTab) {
        case 'inventory':
          data = await reportService.getInventoryValue();
          break;
        case 'low-stock':
          data = await reportService.getLowStock();
          break;
        case 'orders':
          data = await reportService.getOrderSummary();
          break;
        default:
          data = null;
      }
      setReportData(data);
    } catch (error) {
      console.error('Failed to load report:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleExport = (type) => {
    const url = type === 'csv' ? reportService.exportInventoryCsv() : reportService.exportInventoryPdf();
    window.open(url, '_blank');
  };

  if (loading) {
    return <div className="loading"><div className="spinner"></div></div>;
  }

  return (
    <div className="reports-page">
      <div className="page-header">
        <h1>Reports</h1>
      </div>

      <div className="tabs">
        <button
          className={`tab ${activeTab === 'inventory' ? 'active' : ''}`}
          onClick={() => setActiveTab('inventory')}
        >
          Inventory Value
        </button>
        <button
          className={`tab ${activeTab === 'low-stock' ? 'active' : ''}`}
          onClick={() => setActiveTab('low-stock')}
        >
          Low Stock
        </button>
        <button
          className={`tab ${activeTab === 'orders' ? 'active' : ''}`}
          onClick={() => setActiveTab('orders')}
        >
          Order Summary
        </button>
      </div>

      <div className="card report-card">
        <div className="report-header">
          <h2>{activeTab.charAt(0).toUpperCase() + activeTab.slice(1)} Report</h2>
          <div className="export-buttons">
            <button className="btn btn-secondary" onClick={() => handleExport('csv')}>Export CSV</button>
            <button className="btn btn-secondary" onClick={() => handleExport('pdf')}>Export PDF</button>
          </div>
        </div>

        <div className="report-content">
          {activeTab === 'inventory' && reportData && (
            <div className="inventory-summary">
              <div className="summary-item">
                <span className="label">Total Products</span>
                <span className="value">{reportData.totalProducts}</span>
              </div>
              <div className="summary-item">
                <span className="label">Total Value</span>
                <span className="value">{formatCurrency(reportData.totalValue || 0)}</span>
              </div>
              <div className="summary-item">
                <span className="label">Low Stock Items</span>
                <span className="value">{reportData.lowStockProducts}</span>
              </div>
            </div>
          )}

          {activeTab === 'low-stock' && reportData && (
            <div className="low-stock-list">
              {reportData.products?.length > 0 ? (
                <table>
                  <thead>
                    <tr>
                      <th>Product</th>
                      <th>SKU</th>
                      <th>Current Stock</th>
                      <th>Min Level</th>
                      <th>Shortage</th>
                    </tr>
                  </thead>
                  <tbody>
                    {reportData.products.map((p) => (
                      <tr key={p.id}>
                        <td>{p.name}</td>
                        <td>{p.sku}</td>
                        <td>{p.quantity}</td>
                        <td>{p.minStockLevel}</td>
                        <td>{p.minStockLevel - p.quantity}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              ) : (
                <p>No low stock items</p>
              )}
            </div>
          )}

          {activeTab === 'orders' && reportData && (
            <div className="order-summary">
              <div className="summary-item">
                <span className="label">Total Orders</span>
                <span className="value">{reportData.totalOrders}</span>
              </div>
              <div className="summary-item">
                <span className="label">Total Revenue</span>
                <span className="value">{formatCurrency(reportData.totalRevenue || 0)}</span>
              </div>
              <div className="summary-item">
                <span className="label">Pending Orders</span>
                <span className="value">{reportData.pendingOrders}</span>
              </div>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default Reports;
