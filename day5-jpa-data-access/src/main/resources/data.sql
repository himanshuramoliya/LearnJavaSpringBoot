-- Initial data for H2 database
-- C# Equivalent: Seed data in DbContext.OnModelCreating or migrations

INSERT INTO products (name, price, stock) VALUES 
('Laptop', 999.99, 10),
('Mouse', 29.99, 50),
('Keyboard', 79.99, 30),
('Monitor', 299.99, 15),
('Headphones', 149.99, 25);

