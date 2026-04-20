import * as yup from 'yup';

export const productSchema = yup.object({
  name: yup.string().required('Name is required'),
  sku: yup.string().required('SKU is required'),
  price: yup.number().positive('Price must be positive').required('Price is required'),
  quantity: yup.number().integer().min(0).required('Quantity is required'),
  category: yup.string(),
  minStockLevel: yup.number().integer().min(0).default(10),
});

export const inquirySchema = yup.object({
  customerName: yup.string().required('Customer name is required'),
  customerEmail: yup.string().email('Invalid email'),
  customerPhone: yup.string(),
  message: yup.string().required('Message is required'),
});

export const loginSchema = yup.object({
  email: yup.string().email('Invalid email').required('Email is required'),
  password: yup.string().required('Password is required'),
});
