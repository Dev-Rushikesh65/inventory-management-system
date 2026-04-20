import api from './api';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

const reportService = {
  async getInventoryValue() {
    const response = await api.get('/reports/inventory-value');
    return response.data;
  },

  async getLowStock() {
    const response = await api.get('/reports/low-stock');
    return response.data;
  },

  async getStockMovements(startDate, endDate, productId) {
    const params = new URLSearchParams({ startDate, endDate });
    if (productId) {
      params.append('productId', productId);
    }
    const response = await api.get(`/reports/stock-movements?${params}`);
    return response.data;
  },

  async getOrderSummary() {
    const response = await api.get('/reports/order-summary');
    return response.data;
  },

  // Export functions - these return blobs
  exportInventoryCsv() {
    return `${API_BASE_URL}/reports/export/inventory/csv`;
  },

  exportLowStockCsv() {
    return `${API_BASE_URL}/reports/export/low-stock/csv`;
  },

  exportMovementsCsv(startDate, endDate) {
    return `${API_BASE_URL}/reports/export/movements/csv?startDate=${startDate}&endDate=${endDate}`;
  },

  exportInventoryPdf() {
    return `${API_BASE_URL}/reports/export/inventory/pdf`;
  },

  exportLowStockPdf() {
    return `${API_BASE_URL}/reports/export/low-stock/pdf`;
  },
};

export default reportService;
