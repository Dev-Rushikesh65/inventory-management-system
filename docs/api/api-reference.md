# API Reference

Base URL: `http://localhost:8080/api`

## Authentication

All authenticated endpoints require a JWT token in the Authorization header:
```
Authorization: Bearer <token>
```

---

## Auth Endpoints

### POST /auth/login
Login user

**Body:**
```json
{
  "email": "admin@inventory.com",
  "password": "admin123"
}
```

**Response:**
```json
{
  "id": 1,
  "name": "System Admin",
  "email": "admin@inventory.com",
  "role": "ADMIN",
  "accessToken": "eyJhbG...",
  "refreshToken": "eyJhbG...",
  "tokenType": "Bearer"
}
```

### POST /auth/register
Register new user

**Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "STAFF"
}
```

### POST /auth/refresh
Refresh access token

**Body:** `<refresh_token>`

---

## Products Endpoints

### GET /products
Get all products

**Response:** `Product[]`

### GET /products/{id}
Get product by ID

### GET /products/sku/{sku}
Get product by SKU

### GET /products/search?keyword={keyword}
Search products

### GET /products/low-stock
Get low stock products

### POST /products
Create product

**Body:**
```json
{
  "name": "Product Name",
  "sku": "PROD-001",
  "price": 99.99,
  "quantity": 100,
  "category": "Electronics",
  "minStockLevel": 10
}
```

### PUT /products/{id}
Update product

### DELETE /products/{id}
Delete product

---

## Inventory Endpoints

### GET /inventory
Get all inventory

### GET /inventory/{id}
Get product inventory

### GET /inventory/low-stock
Get low stock items

### POST /inventory/{id}/add?quantity={qty}&notes={notes}
Add stock

### POST /inventory/{id}/remove?quantity={qty}&notes={notes}
Remove stock

### PUT /inventory/{id}/update?quantity={qty}&notes={notes}
Update stock quantity

---

## Inquiries Endpoints

### GET /inquiries
Get all inquiries

### GET /inquiries/{id}
Get inquiry by ID

### GET /inquiries/status/{status}
Get inquiries by status

### POST /inquiries
Create inquiry

**Body:**
```json
{
  "customerName": "ABC Corp",
  "customerEmail": "contact@abc.com",
  "customerPhone": "555-0100",
  "message": "Looking for bulk purchase"
}
```

### PUT /inquiries/{id}
Update inquiry

### PATCH /inquiries/{id}/status?status={status}
Update inquiry status

### DELETE /inquiries/{id}
Delete inquiry

---

## Quotations Endpoints

### GET /quotations
Get all quotations

### GET /quotations/{id}
Get quotation by ID

### GET /quotations/status/{status}
Get quotations by status

### POST /quotations
Create quotation

**Body:**
```json
{
  "customerName": "ABC Corp",
  "customerEmail": "contact@abc.com",
  "items": [
    {
      "productId": 1,
      "quantity": 10,
      "unitPrice": 99.99
    }
  ],
  "taxRate": 10.00,
  "notes": "Bulk discount applied",
  "validUntil": "2024-12-31"
}
```

### PUT /quotations/{id}
Update quotation

### PATCH /quotations/{id}/status?status={status}
Update quotation status

### DELETE /quotations/{id}
Delete quotation

---

## Orders Endpoints

### GET /orders
Get all orders

### GET /orders/{id}
Get order by ID

### GET /orders/status/{status}
Get orders by status

### POST /orders
Create order

**Body:**
```json
{
  "customerName": "ABC Corp",
  "customerEmail": "contact@abc.com",
  "items": [
    {
      "productId": 1,
      "quantity": 10,
      "unitPrice": 99.99
    }
  ],
  "taxRate": 10.00
}
```

### POST /orders/{quotationId}/from-quotation
Convert quotation to order

### PUT /orders/{id}
Update order

### PATCH /orders/{id}/status?status={status}
Update order status

### POST /orders/{id}/complete
Complete order

### DELETE /orders/{id}
Delete order

---

## Reports Endpoints

### GET /reports/inventory-value
Get inventory value report

**Response:**
```json
{
  "totalValue": 50000.00,
  "lowStockValue": 5000.00,
  "totalProducts": 100,
  "lowStockProducts": 10
}
```

### GET /reports/low-stock
Get low stock report

### GET /reports/stock-movements?startDate={date}&endDate={date}&productId={id}
Get stock movement report

### GET /reports/order-summary
Get order summary report

### GET /reports/export/inventory/csv
Export inventory to CSV

### GET /reports/export/inventory/pdf
Export inventory to PDF

### GET /reports/export/low-stock/csv
Export low stock to CSV

### GET /reports/export/movements/csv?startDate={date}&endDate={date}
Export stock movements to CSV

---

## Users Endpoints (Admin Only)

### GET /users
Get all users

### GET /users/{id}
Get user by ID

### POST /users
Create user

### PUT /users/{id}
Update user

### DELETE /users/{id}
Delete user

### PUT /users/{id}/password?oldPassword={old}&newPassword={new}
Update user password
