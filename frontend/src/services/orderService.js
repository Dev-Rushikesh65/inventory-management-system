import api from './api';

const orderService = {
  async getAll() {
    const response = await api.get('/orders');
    return response.data;
  },

  async getById(id) {
    const response = await api.get(`/orders/${id}`);
    return response.data;
  },

  async getByStatus(status) {
    const response = await api.get(`/orders/status/${status}`);
    return response.data;
  },

  async create(order) {
    const response = await api.post('/orders', order);
    return response.data;
  },

  async createFromQuotation(quotationId) {
    const response = await api.post(`/orders/${quotationId}/from-quotation`);
    return response.data;
  },

  async update(id, order) {
    const response = await api.put(`/orders/${id}`, order);
    return response.data;
  },

  async updateStatus(id, status) {
    const response = await api.patch(`/orders/${id}/status`, null, {
      params: { status },
    });
    return response.data;
  },

  async complete(id) {
    const response = await api.post(`/orders/${id}/complete`);
    return response.data;
  },

  async delete(id) {
    const response = await api.delete(`/orders/${id}`);
    return response.data;
  },
};

export default orderService;
