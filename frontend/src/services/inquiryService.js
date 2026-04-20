import api from './api';

const inquiryService = {
  async getAll() {
    const response = await api.get('/inquiries');
    return response.data;
  },

  async getById(id) {
    const response = await api.get(`/inquiries/${id}`);
    return response.data;
  },

  async getByStatus(status) {
    const response = await api.get(`/inquiries/status/${status}`);
    return response.data;
  },

  async create(inquiry) {
    const response = await api.post('/inquiries', inquiry);
    return response.data;
  },

  async update(id, inquiry) {
    const response = await api.put(`/inquiries/${id}`, inquiry);
    return response.data;
  },

  async updateStatus(id, status) {
    const response = await api.patch(`/inquiries/${id}/status`, null, {
      params: { status },
    });
    return response.data;
  },

  async addNotes(id, notes) {
    const response = await api.patch(`/inquiries/${id}/notes`, null, {
      params: { notes },
    });
    return response.data;
  },

  async delete(id) {
    const response = await api.delete(`/inquiries/${id}`);
    return response.data;
  },
};

export default inquiryService;
