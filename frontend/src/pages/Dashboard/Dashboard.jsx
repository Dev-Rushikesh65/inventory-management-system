import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import productService from '../../services/productService';
import orderService from '../../services/orderService';
import inquiryService from '../../services/inquiryService';
import reportService from '../../services/reportService';
import { useAuth } from '../../context/AuthContext';
import { formatCurrency } from '../../utils/formatters';
import StatsCard from '../../components/dashboard/StatsCard';
import LowStockAlert from '../../components/dashboard/LowStockAlert';
import './Dashboard.css';

function Dashboard() {
  const { isAdmin } = useAuth();
  const [stats, setStats] = useState({
    totalProducts: 0,
    lowStockItems: 0,
    pendingOrders: 0,
    openInquiries: 0,
    totalInventoryValue: 0,
  });
  const [lowStockProducts, setLowStockProducts] = useState([]);
  const [recentOrders, setRecentOrders] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadDashboardData();
  }, []);

  const loadDashboardData = async () => {
    try {
      const dataPromises = [
        productService.getAll(),
        productService.getLowStock(),
        orderService.getAll(),
        inquiryService.getAll(),
      ];

      if (isAdmin) {
        dataPromises.push(reportService.getInventoryValue());
      }

      const results = await Promise.all(dataPromises);
      const products = results[0];
      const lowStock = results[1];
      const orders = results[2];
      const inquiries = results[3];
      const inventoryReport = isAdmin ? results[4] : { totalValue: 0 };

      setStats({
        totalProducts: products.length,
        lowStockItems: lowStock.length,
        pendingOrders: orders.filter((o) => o.status === 'PENDING' || o.status === 'PROCESSING').length,
        openInquiries: inquiries.filter((i) => i.status === 'OPEN').length,
        totalInventoryValue: inventoryReport.totalValue || 0,
      });

      setLowStockProducts(lowStock.slice(0, 5));
      setRecentOrders(orders.slice(0, 5).reverse());
    } catch (error) {
      console.error('Failed to load dashboard data:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="loading">
        <div className="spinner"></div>
      </div>
    );
  }

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <h1>Dashboard</h1>
        <p>Overview of your inventory and orders</p>
      </div>

      <div className="stats-grid">
        <StatsCard
          title="Total Products"
          value={stats.totalProducts}
          icon="📦"
          color="#1a73e8"
          link="/products"
        />
        <StatsCard
          title="Low Stock Items"
          value={stats.lowStockItems}
          icon="⚠️"
          color="#fbbc05"
          link="/inventory"
        />
        <StatsCard
          title="Pending Orders"
          value={stats.pendingOrders}
          icon="🛒"
          color="#34a853"
          link="/orders"
        />
        <StatsCard
          title="Open Inquiries"
          value={stats.openInquiries}
          icon="💬"
          color="#ea4335"
          link="/inquiries"
        />
      </div>

      {isAdmin && (
        <div className="inventory-value-card card">
          <h2>Total Inventory Value</h2>
          <p className="value">{formatCurrency(stats.totalInventoryValue || 0)}</p>
        </div>
      )}

      <div className="dashboard-grid">
        <div className="card low-stock-card">
          <div className="card-header">
            <h2>Low Stock Alert</h2>
            <Link to="/inventory" className="view-all">View All</Link>
          </div>
          {lowStockProducts.length > 0 ? (
            <LowStockAlert products={lowStockProducts} />
          ) : (
            <p className="no-data">All products are well stocked</p>
          )}
        </div>

        <div className="card recent-orders-card">
          <div className="card-header">
            <h2>Recent Orders</h2>
            <Link to="/orders" className="view-all">View All</Link>
          </div>
          {recentOrders.length > 0 ? (
            <table className="recent-orders-table">
              <thead>
                <tr>
                  <th>Order #</th>
                  <th>Customer</th>
                  <th>Total</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {recentOrders.map((order) => (
                  <tr key={order.id}>
                    <td>{order.orderNumber}</td>
                    <td>{order.customerName}</td>
                    <td>{formatCurrency(order.total || 0)}</td>
                    <td>
                      <span className={`badge badge-${getStatusColor(order.status)}`}>
                        {order.status}
                      </span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          ) : (
            <p className="no-data">No recent orders</p>
          )}
        </div>
      </div>
    </div>
  );
}

function getStatusColor(status) {
  switch (status) {
    case 'COMPLETED': return 'success';
    case 'PENDING': return 'warning';
    case 'PROCESSING': return 'info';
    case 'CANCELLED': return 'danger';
    default: return 'secondary';
  }
}

export default Dashboard;
