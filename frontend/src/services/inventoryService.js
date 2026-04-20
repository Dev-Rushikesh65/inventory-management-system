import api from './api';

const inventoryService = {
  async getAll() {
    const response = await api.get('/inventory');
    return response.data;
  },

  async getById(id) {
    const response = await api.get(`/inventory/${id}`);
    return response.data;
  },

  async getLowStock() {
    const response = await api.get('/inventory/low-stock');
    return response.data;
  },

  async addStock(id, quantity, notes) {
    const response = await api.post(`/inventory/${id}/add`, null, {
      params: { quantity, notes },
    });
    return response.data;
  },

  async removeStock(id, quantity, notes) {
    const response = await api.post(`/inventory/${id}/remove`, null, {
      params: { quantity, notes },
    });
    return response.data;
  },

  async updateStock(id, quantity, notes) {
    const response = await api.put(`/inventory/${id}/update`, null, {
      params: { quantity, notes },
    });
    return response.data;
  },

  async syncStock(id, actualQuantity, notes) {
    const response = await api.post(`/inventory/${id}/sync`, null, {
      params: { actualQuantity: actualQuantity, notes },
    });
    return response.data;
  },

  async getMovements(productId) {
    const response = await api.get(`/inventory/movements/${productId}`);
    return response.data;
  },
};

export default inventoryService;
