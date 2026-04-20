import React from 'react';
import { Link } from 'react-router-dom';
import './LowStockAlert.css';

function LowStockAlert({ products }) {
  return (
    <div className="low-stock-list">
      {products.map((product) => (
        <div key={product.id} className="low-stock-item">
          <div className="product-info">
            <span className="product-name">{product.name}</span>
            <span className="product-sku">{product.sku}</span>
          </div>
          <div className="stock-info">
            <span className={`stock-quantity ${product.quantity <= 5 ? 'critical' : 'warning'}`}>
              {product.quantity} left
            </span>
            <span className="min-level">Min: {product.minStockLevel}</span>
          </div>
        </div>
      ))}
    </div>
  );
}

export default LowStockAlert;
