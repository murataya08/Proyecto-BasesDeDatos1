-- Staff_Role

INSERT INTO Staff_Role (staff_role_code, staff_role_description) VALUES
('GERENTE', 'Gerente del restaurante'),
('MESERO', 'Atiende a los clientes y registra sus ordenes'),
('COCINA', 'Prepara los platillos y bebidas'),
('CAJA', 'Realiza cobros y administra pagos');


-- Staff

INSERT INTO Staff (staff_id, staff_role_code, staff_first_name, staff_last_name)
OVERRIDING SYSTEM VALUE VALUES
(1, 'GERENTE', 'Ana', 'Torres'),
(2, 'MESERO', 'Luis', 'Ramirez'),
(3, 'COCINA', 'Sofia', 'Morales'),
(4, 'CAJA', 'Diego', 'Herrera'),
(5, 'MESERO', 'Mariana', 'Lopez');


-- Restaurant_Table

INSERT INTO Restaurant_Table (table_number, table_details) VALUES
(1, 'Mesa para dos personas, junto a la ventana'),
(2, 'Mesa para cuatro personas, zona central'),
(3, 'Mesa para cuatro personas, cerca de la entrada');


-- Menú

INSERT INTO Menu (menu_id, date_of_menu) OVERRIDING SYSTEM VALUE VALUES
(1, '2026-11-29 08:00:00'),
(2, '2026-11-29 08:00:00');


-- Customer

INSERT INTO Customer (
    customer_id, customer_first_name, customer_surname,
    phone_number, cellphone_number, email_address, other_customer_details
) OVERRIDING SYSTEM VALUE VALUES
(1, 'Valeria', 'Ruiz', '6622101001', '6623101001', 'valeriaruiz@gmail.com', 'Prefiere mesas cerca de la ventana.'),
(2, 'Miguel', 'Soto', NULL, '6623101002', 'miguelsoto@gmail.com', NULL),
(3, 'Daniela', 'Cruz', '6622101003', '6623101003', NULL, 'Evita alimentos muy picantes.'),
(4, 'Jorge', 'Navarro', NULL, '6623101004', 'jorgenavarro@gmail.com', NULL);
-- Booking

INSERT INTO Booking (
    booking_id, date_of_booking, number_in_party, table_number, customer_id
) OVERRIDING SYSTEM VALUE VALUES
(1, '2026-12-01 14:00:00', 2, 1, 1),
(2, '2026-12-01 15:00:00', 4, 2, 2),
(3, '2026-12-02 13:30:00', 3, 3, 3);


-- Customer_Order

INSERT INTO Customer_Order (
    order_id, staff_id, table_number, order_date_time, status
) OVERRIDING SYSTEM VALUE VALUES
(1, 2, 1, '2026-11-28 13:05:00', 'completado'),
(2, 5, 2, '2026-11-28 13:20:00', 'cancelado'),
(3, 2, 3, '2026-11-28 14:10:00', 'pendiente');


-- Menu_Item

INSERT INTO Menu_Item (
    menu_item_id, menu_item_description, menu_item_price, menu_id
) OVERRIDING SYSTEM VALUE VALUES
(1, 'Hamburguesa', 125.00, 1),
(2, 'Ensalada de pollo', 115.00, 1),
(3, 'Tacos de pollo (orden de tres)', 95.00, 1),
(4, 'Quesadillas', 85.00, 1),
(5, 'Sopa de verduras', 75.00, 1),
(6, 'Sandwich de carne de res', 110.00, 2),
(7, 'Agua fresca de jamaica', 35.00, 2);


-- Order_Menu_Item

INSERT INTO Order_Menu_Item (
    order_menu_item_id, menu_item_id, order_id,
    order_menu_item_quantity, order_menu_item_comments
) OVERRIDING SYSTEM VALUE VALUES
(1, 1, 1, 2, 'Sin cebolla.'),
(2, 7, 1, 2, 'Aguas sin hielo.'),
(3, 2, 2, 1, 'Orden cancelada.'),
(4, 4, 2, 2, NULL),
(5, 3, 3, 3, 'Salsa aparte.'),
(6, 7, 3, 3, NULL);


-- Ingredient_Type

INSERT INTO Ingredient_Type (ingredient_type_code, ingredient_type_description) VALUES
('CARNE', 'Carnes y productos de origen animal'),
('VERDURA', 'Verduras y hortalizas'),
('LACTEO', 'Leche y productos lacteos'),
('CEREAL', 'Cereales y productos derivados'),
('CONDIMENTO', 'Condimentos y endulzantes');


-- Ingredients

INSERT INTO Ingredients (ingredient_id, ingredient_type_code, ingredient_name)
OVERRIDING SYSTEM VALUE VALUES
(1, 'CEREAL', 'Pan'),
(2, 'CARNE', 'Carne de res'),
(3, 'VERDURA', 'Lechuga'),
(4, 'VERDURA', 'Jitomate'),
(5, 'LACTEO', 'Queso'),
(6, 'CARNE', 'Pechuga de pollo'),
(7, 'CEREAL', 'Tortilla de maiz'),
(8, 'VERDURA', 'Aguacate'),
(9, 'LACTEO', 'Crema'),
(10, 'CONDIMENTO', 'Sal'),
(11, 'VERDURA', 'Zanahoria'),
(12, 'VERDURA', 'Calabaza'),
(13, 'CONDIMENTO', 'Flor de jamaica'),
(14, 'CONDIMENTO', 'Azucar'),
(15, 'LACTEO', 'Leche');


-- Menu_Item_Ingredient

INSERT INTO Menu_Item_Ingredient (
    menu_item_ingredient_id, menu_item_id, ingredient_id, item_quantity
) OVERRIDING SYSTEM VALUE VALUES
-- Hamburguesa (menu_item_id = 1)
(1, 1, 1, 1.00),
(2, 1, 2, 0.15),
(3, 1, 3, 0.03),
(4, 1, 4, 0.04),
(5, 1, 5, 0.02),
-- Ensalada de pollo (menu_item_id = 2)
(6, 2, 3, 0.08),
(7, 2, 4, 0.06),
(8, 2, 6, 0.12),
(9, 2, 8, 0.05),
(10, 2, 10, 0.01),
-- Tacos de pollo (menu_item_id = 3)
(11, 3, 6, 0.12),
(12, 3, 7, 3.00),
(13, 3, 8, 0.04),
(14, 3, 10, 0.01),
-- Quesadillas (menu_item_id = 4)
(15, 4, 7, 3.00),
(16, 4, 5, 0.08),
(17, 4, 9, 0.03),
-- Sopa de verduras (menu_item_id = 5)
(18, 5, 11, 0.05),
(19, 5, 12, 0.06),
(20, 5, 10, 0.01),
-- Sandwich de carne de res (menu_item_id = 6)
(21, 6, 1, 2.00),
(22, 6, 2, 0.12),
(23, 6, 3, 0.03),
(24, 6, 4, 0.04),
-- Agua de jamaica (menu_item_id = 7)
(25, 7, 13, 0.02),
(26, 7, 14, 0.03);
