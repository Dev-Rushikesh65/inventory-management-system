-- Seed Data for Inventory Management System

-- Insert Admin User (password: admin123)
INSERT INTO users (name, email, password, role) VALUES
('System Admin', 'admin@inventory.com', '$2a$10$YVTdjFtgsj9NwPVm4mhY6.vJmCFyl5GySrrQJE8khzd3rn06GZsB.', 'ADMIN');

-- Insert Staff User (password: staff123)
INSERT INTO users (name, email, password, role) VALUES
('John Staff', 'staff@inventory.com', '$2a$10$48zY7Rca2GUd/B50tX8S/uFIds7HeCaC9ZhWihus6YLb7R9ecAQiu', 'STAFF');

-- Insert Sample Products
INSERT INTO products (name, sku, price, quantity, category, min_stock_level) VALUES
('Laptop Pro 15', 'ELEC-001', 1299.99, 50, 'Electronics', 10),
('Wireless Mouse', 'ELEC-002', 49.99, 200, 'Electronics', 25),
('Mechanical Keyboard', 'ELEC-003', 149.99, 75, 'Electronics', 15),
('USB-C Hub', 'ELEC-004', 79.99, 100, 'Electronics', 20),
('Monitor 27" 4K', 'ELEC-005', 499.99, 30, 'Electronics', 5),
('Office Chair', 'FURN-001', 299.99, 25, 'Furniture', 5),
('Standing Desk', 'FURN-002', 599.99, 15, 'Furniture', 3),
('Desk Lamp LED', 'FURN-003', 49.99, 60, 'Furniture', 10),
('Notebook A4', 'STAT-001', 5.99, 500, 'Stationery', 100),
('Pen Set', 'STAT-002', 12.99, 300, 'Stationery', 50),
('Stapler', 'STAT-003', 8.99, 150, 'Stationery', 25),
('Paper Clips Box', 'STAT-004', 2.99, 1000, 'Stationery', 200),
('Webcam HD', 'ELEC-006', 89.99, 40, 'Electronics', 10),
('Headphones', 'ELEC-007', 199.99, 35, 'Electronics', 10),
('Filing Cabinet', 'FURN-004', 179.99, 8, 'Furniture', 5);

-- Insert Sample Inquiries
INSERT INTO inquiries (customer_name, customer_email, customer_phone, message, status, notes) VALUES
('ABC Corporation', 'contact@abc.com', '555-0101', 'Looking for bulk laptop purchase for office setup', 'OPEN', NULL),
('XYZ Ltd', 'info@xyz.com', '555-0102', 'Need quotation for office furniture - 20 desks and chairs', 'IN_PROGRESS', 'Follow up next week'),
('John Doe', 'john.doe@email.com', '555-0103', 'Interested in wireless mouse and keyboard combo', 'CLOSED', 'Converted to quotation QT-20240101-0001');

-- Insert Sample Quotations
INSERT INTO quotations (quotation_number, customer_name, customer_email, subtotal, tax_rate, tax_amount, total, status, notes, valid_until) VALUES
('QT-20240101-0001', 'John Doe', 'john.doe@email.com', 199.98, 10.00, 19.998, 219.978, 'APPROVED', 'Regular customer discount applied', '2024-02-01'),
('QT-20240101-0002', 'ABC Corporation', 'contact@abc.com', 12999.90, 10.00, 1299.99, 14299.89, 'SENT', 'Bulk discount 10% applied', '2024-02-15'),
('QT-20240101-0003', 'Startup Inc', 'hello@startup.com', 5999.85, 10.00, 599.985, 6599.835, 'DRAFT', 'Waiting for customer confirmation', '2024-02-20');

-- Insert Quotation Items
INSERT INTO quotation_items (quotation_id, product_id, quantity, unit_price, total_price) VALUES
(1, 2, 2, 49.99, 99.98),
(1, 3, 1, 149.99, 149.99),
(2, 1, 10, 1299.99, 12999.90),
(3, 6, 10, 299.99, 2999.90),
(3, 7, 5, 599.99, 2999.95);

-- Insert Sample Orders
INSERT INTO orders (order_number, quotation_id, customer_name, customer_email, subtotal, tax_rate, tax_amount, total, status, notes) VALUES
('ORD-20240101-0001', 1, 'John Doe', 'john.doe@email.com', 199.98, 10.00, 19.998, 219.978, 'COMPLETED', 'Delivered successfully'),
('ORD-20240101-0002', NULL, 'Walk-in Customer', 'walkin@email.com', 49.99, 10.00, 4.999, 54.989, 'PROCESSING', NULL);

-- Insert Order Items
INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price) VALUES
(1, 2, 2, 49.99, 99.98),
(1, 3, 1, 149.99, 149.99),
(2, 2, 1, 49.99, 49.99);

-- Insert Stock Movements
INSERT INTO stock_movements (product_id, movement_type, quantity, previous_quantity, new_quantity, reference_type, reference_id, notes) VALUES
(2, 'IN', 200, 0, 200, 'INITIAL', NULL, 'Initial stock'),
(3, 'IN', 75, 0, 75, 'INITIAL', NULL, 'Initial stock'),
(2, 'OUT', 2, 200, 198, 'ORDER', 1, 'Stock reduced for order ORD-20240101-0001'),
(2, 'OUT', 1, 198, 197, 'ORDER', 2, 'Stock reduced for order ORD-20240101-0002'),
(1, 'IN', 50, 0, 50, 'INITIAL', NULL, 'Initial stock'),
(4, 'IN', 100, 0, 100, 'INITIAL', NULL, 'Initial stock');
