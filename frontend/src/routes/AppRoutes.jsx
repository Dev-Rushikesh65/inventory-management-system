import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import MainLayout from '../components/layout/MainLayout';
import Dashboard from '../pages/Dashboard';
import Products from '../pages/Products';
import Inventory from '../pages/Inventory';
import Inquiries from '../pages/Inquiries';
import Quotations from '../pages/Quotations';
import Orders from '../pages/Orders';
import Reports from '../pages/Reports';
import Users from '../pages/Users';
import NotFound from '../pages/NotFound';

import { useAuth } from '../context/AuthContext';

function AppRoutes() {
  const { isAdmin } = useAuth();

  return (
    <MainLayout>
      <Routes>
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/products" element={<Products />} />
        <Route path="/inventory" element={<Inventory />} />
        <Route path="/inquiries" element={<Inquiries />} />
        <Route path="/quotations" element={<Quotations />} />
        <Route path="/orders" element={<Orders />} />
        <Route path="/reports" element={isAdmin ? <Reports /> : <Navigate to="/dashboard" />} />
        <Route path="/users" element={isAdmin ? <Users /> : <Navigate to="/dashboard" />} />
        <Route path="*" element={<NotFound />} />
      </Routes>
    </MainLayout>
  );
}

export default AppRoutes;
