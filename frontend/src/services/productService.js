import api from './api';

const productService = {
  async getAll() {
    const response = await api.get('/products');
    return response.data;
  },

  async getById(id) {
    const response = await api.get(`/products/${id}`);
    return response.data;
  },

  async getBySku(sku) {
    const response = await api.get(`/products/sku/${sku}`);
    return response.data;
  },

  async search(keyword) {
    const response = await api.get(`/products/search?keyword=${encodeURIComponent(keyword)}`);
    return response.data;
  },

  async getLowStock() {
    const response = await api.get('/products/low-stock');
    return response.data;
  },

  async create(product) {
    const response = await api.post('/products', product);
    return response.data;
  },

  async update(id, product) {
    const response = await api.put(`/products/${id}`, product);
    return response.data;
  },

  async delete(id) {
    const response = await api.delete(`/products/${id}`);
    return response.data;
  },
};

export default productService;
