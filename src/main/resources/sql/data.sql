-- Nettoyage préalable pour éviter les doublons lors de tes tests
TRUNCATE dish_ingredient, stock_movement, dish, ingredient CASCADE;

-- 1. INSERT DISH (Correction : pas de NULL si check > 0)
INSERT INTO dish (id, name, dish_type, selling_price) VALUES 
(1, 'Salade fraîche', 'STARTER', 3500.0),
(2, 'Poulet grillé', 'MAIN', 12000.0),
(3, 'Riz aux légumes', 'MAIN', 4500.0),
(4, 'Gâteau au chocolat', 'DESSERT', 8000.0),
(5, 'Salade de fruits', 'DESSERT', 3000.0);

-- 2. INSERT INGREDIENT
INSERT INTO ingredient (id, name, category, price) VALUES 
(1, 'Laitue', 'VEGETABLE', 800.0),
(2, 'Tomate', 'VEGETABLE', 600.0),
(3, 'Poulet', 'ANIMAL', 4500.0),
(4, 'Chocolat', 'OTHER', 3000.0),
(5, 'Beurre', 'DAIRY', 2500.0);

-- 3. UPDATE (Correction du nom de colonne : selling_price)
UPDATE dish SET selling_price = 2000.0 WHERE id = 1;
UPDATE dish SET selling_price = 6000.0 WHERE id = 2;

-- 4. INSERT STOCK_MOVEMENT
INSERT INTO stock_movement(id, id_ingredient, quantity, type, unit, creation_datetime) VALUES 
(1, 1, 5.0, 'IN', 'KG', '2024-01-05 08:00'),
(2, 1, 0.2, 'OUT', 'KG', '2024-01-06 12:00'),
(3, 2, 4.0, 'IN', 'KG', '2024-01-05 08:00'),
(4, 2, 0.15, 'OUT', 'KG', '2024-01-06 12:00'),
(5, 3, 10.0, 'IN', 'KG', '2024-01-04 09:00'),
(6, 3, 1.0, 'OUT', 'KG', '2024-01-06 13:00'),
(7, 4, 3.0, 'IN', 'KG', '2024-01-05 10:00'),
(8, 4, 0.3, 'OUT', 'KG', '2024-01-06 14:00'),
(9, 5, 2.5, 'IN', 'KG', '2024-01-05 10:00'),
(10, 5, 0.2, 'OUT', 'KG', '2024-01-06 14:00');

-- 5. INSERT DISH_INGREDIENT
INSERT INTO dish_ingredient (id, id_dish, id_ingredient, required_quantity, unit) VALUES 
(1, 1, 1, 0.2, 'KG'),
(2, 1, 2, 0.15, 'KG'),
(3, 2, 3, 1.0, 'KG'),
(4, 4, 4, 0.3, 'KG'),
(5, 4, 5, 0.2, 'KG');

-- IMPORTANT : Resynchroniser les séquences pour que l'ID suivant soit 6 (et non 1)
SELECT setval('dish_id_seq', (SELECT max(id) FROM dish));
SELECT setval('ingredient_id_seq', (SELECT max(id) FROM ingredient));
SELECT setval('stock_movement_id_seq', (SELECT max(id) FROM stock_movement));
SELECT setval('dish_ingredient_id_seq', (SELECT max(id) FROM dish_ingredient));