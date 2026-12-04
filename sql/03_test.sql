--1. Clave Primaria: no permite roles duplicados

INSERT INTO Staff_Role VALUES ('GERENTE', 'Duplicado');

--SQL state: 23505
--Detail: Ya existe la llave (staff_role_code)=(GERENTE).

--2. NOT NULL: la descripcion del rol es obligatoria

INSERT INTO Staff_Role VALUES ('PRUEBA');

--SQL state: 23502
--Detail: La fila que falla contiene (PRUEBA, null).

--3. Clave foranea: el rol debe existir

INSERT INTO Staff (staff_role_code, staff_first_name, staff_last_name)
VALUES ('NO_EXISTE', 'Empleado', 'Prueba');

--SQL state: 23503
--Detail: La llave (staff_role_code)=(NO_EXISTE) no está presente en la tabla «staff_role».

--4. Check: una reservacion debe tener al menos una persona

INSERT INTO Booking (date_of_booking, number_in_party, table_number, customer_id)
VALUES (CURRENT_TIMESTAMP, 0, 1, 1);

--SQL state: 23514
--Detail: La fila que falla contiene (4, 2026-12-03 23:49:13.41456, 0, 1, 1).

--5. Check: el estado de la orden debe existir

INSERT INTO Customer_Order (staff_id, table_number, order_date_time, status)
VALUES (2, 1, CURRENT_TIMESTAMP, 'invalido')

--SQL state: 23514
--Detail: La fila que falla contiene (4, 2, 1, 2026-12-03 23:50:15.074227, invalido).

--6. Check: el precio del platillo debe ser mayor que cero.

INSERT INTO Menu_Item (menu_item_description, menu_item_price, menu_id)
VALUES ('Platillo de prueba', -10.00, 1);

--SQL state: 23514
--Detail: La fila que falla contiene (8, Platillo de prueba, -10.00, 1).

--7. Clave primaria: no permite numero de mesas duplicadas
INSERT INTO Restaurant_Table (table_number, table_details)
VALUES (1, 'Mesa duplicada.');

--SQL state: 23505
--Detail: Ya existe la llave (table_number)=(1).

--8. Clave foranea: el cliente debe existir

INSERT INTO Booking (date_of_booking, number_in_party, table_number, customer_id)
VALUES (CURRENT_TIMESTAMP, 2, 1, 999999);

--SQL state: 23503
--Detail: La llave (customer_id)=(999999) no está presente en la tabla «customer».

--9. NOT NULL: el telefono movil del cliente es obligatorio

INSERT INTO Customer (customer_first_name, customer_surname, phone_number,
cellphone_number, email_address, other_customer_details)  
VALUES ('Cliente', 'Prueba', NULL, NULL, NULL, NULL);

--SQL state: 23502
--Detail: La fila que falla contiene (5, Cliente, Prueba, null, null, null, null).

--10. CHECK: el estado de una orden debe permitirse

INSERT INTO Customer_Order (staff_id, table_number, order_date_time, status)
VALUES (2, 1, CURRENT_TIMESTAMP, 'en_proceso');

--SQL state: 23514
--Detail: La fila que falla contiene (5, 2, 1, 2026-12-03 23:58:59.403431, en_proceso).

