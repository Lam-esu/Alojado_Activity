USE secure_inventory_db;

INSERT INTO users (username, password_hash, full_name, role)
VALUES
('admin', '$2a$12$EXRkfkdmXn2gzds2SSituO6etAMdGtP/YjgDRh1N2khQrDGPoBSKm', 'System Administrator', 'ADMIN')
ON DUPLICATE KEY UPDATE username = username;

INSERT INTO products (name, category, quantity, price)
VALUES
('Laptop', 'Electronics', 10, 35000.00),
('Mouse', 'Accessories', 50, 350.00),
('Keyboard', 'Accessories', 30, 850.00),
('Monitor', 'Electronics', 12, 6500.00)
ON DUPLICATE KEY UPDATE name = name;
