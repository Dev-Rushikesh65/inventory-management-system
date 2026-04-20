import api from './api';

const quotationService = {
  async getAll() {
    const response = await api.get('/quotations');
    return response.data;
  },

  async getById(id) {
    const response = await api.get(`/quotations/${id}`);
    return response.data;
  },

  async getByStatus(status) {
    const response = await api.get(`/quotations/status/${status}`);
    return response.data;
  },

  async create(quotation) {
    const response = await api.post('/quotations', quotation);
    return response.data;
  },

  async update(id, quotation) {
    const response = await api.put(`/quotations/${id}`, quotation);
    return response.data;
  },

  async updateStatus(id, status) {
    const response = await api.patch(`/quotations/${id}/status`, null, {
      params: { status },
    });
    return response.data;
  },

  async delete(id) {
    const response = await api.delete(`/quotations/${id}`);
    return response.data;
  },

  async convertToOrder(quotationId) {
    const response = await api.post(`/orders/${quotationId}/from-quotation`);
    return response.data;
  },
};

export default quotationService;
