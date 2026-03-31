-- 1. ENUMS (Doivent être créés avant les tables)
CREATE TYPE dish_type AS ENUM ('STARTER', 'MAIN', 'DESSERT');
CREATE TYPE ingredient_category AS ENUM ('VEGETABLE', 'ANIMAL', 'MARINE', 'DAIRY', 'OTHER');
CREATE TYPE unit AS ENUM ('PCS', 'KG', 'L');
CREATE TYPE movement_type AS ENUM ('IN', 'OUT');
CREATE TYPE order_type AS ENUM ('EAT_IN', 'TAKE_AWAY');
CREATE TYPE order_status AS ENUM ('CREATED', 'READY', 'DELIVERED');

-- 2. TABLES
CREATE TABLE dish (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL,
    dish_type dish_type,
    selling_price NUMERIC(10, 2) CHECK (selling_price > 0)
);

CREATE TABLE ingredient (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price NUMERIC(10, 2),
    category ingredient_category,
    initial_stock NUMERIC(10, 2) DEFAULT 0
);

CREATE TABLE dish_ingredient (
    id SERIAL PRIMARY KEY,
    id_ingredient INT REFERENCES ingredient(id),
    id_dish INT REFERENCES dish(id),
    required_quantity NUMERIC(10, 2) CHECK (required_quantity > 0),
    unit unit
);

CREATE TABLE stock_movement (
    id SERIAL PRIMARY KEY,
    id_ingredient INT REFERENCES ingredient(id),
    quantity NUMERIC(10, 2) CHECK (quantity > 0),
    unit unit,
    type movement_type,
    creation_datetime TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE "order" (
    id SERIAL PRIMARY KEY,
    reference VARCHAR(255) UNIQUE NOT NULL,
    creation_datetime TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    order_type order_type,
    order_status order_status
);

CREATE TABLE dish_order (
    id SERIAL PRIMARY KEY,
    id_order INT REFERENCES "order"(id),
    id_dish INT REFERENCES dish(id),
    quantity INT CHECK (quantity > 0)
);

-- 3. INDEX
CREATE INDEX idx_stock_movement_date ON stock_movement(id_ingredient, creation_datetime);

-- 4. INSERTIONS DE TEST
INSERT INTO ingredient (name, category, price, initial_stock) VALUES ('Tomate', 'VEGETABLE', 600.0, 10);
INSERT INTO dish (name, dish_type, selling_price) VALUES ('Salade de Tomates', 'STARTER', 1500.0);