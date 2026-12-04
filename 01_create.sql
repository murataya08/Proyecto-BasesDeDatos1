CREATE DATABASE restaurant;
USE restaurant;

--Tabla Staff_Role
CREATE TABLE IF NOT EXISTS Staff_Role ( 
staff_role_code VARCHAR(10) PRIMARY KEY NOT NULL,
staff_role_description VARCHAR(100) NOT NULL
);

--Tabla Staff
CREATE TABLE IF NOT EXISTS Staff ( 
staff_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
staff_role_code VARCHAR(10) NOT NULL,
staff_first_name VARCHAR (50) NOT NULL,
staff_last_name VARCHAR(50) NOT NULL,
FOREIGN KEY (staff_role_code) REFERENCES Staff_Role(staff_role_code)
);

--Tabla Restaurant_Table
CREATE TABLE IF NOT EXISTS Restaurant_Table ( 
table_number INT PRIMARY KEY CHECK (table_number > 0),
table_details VARCHAR(150) NOT NULL
);

--Tabla Menu
CREATE TABLE IF NOT EXISTS Menu ( 
menu_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
date_of_menu TIMESTAMP NOT NULL
);

--Tabla Customer
CREATE TABLE IF NOT EXISTS Customer ( 
customer_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
customer_first_name VARCHAR(50) NOT NULL,
customer_surname VARCHAR (50) NOT NULL,
phone_number VARCHAR(20) NULL,
cellphone_number VARCHAR(20) Not NUll,
email_address VARCHAR(100) NULL,
other_customer_details Text NULL
);

--Tabla Booking
CREATE TABLE IF NOT EXISTS Booking ( 
booking_id INT GENERATED ALWAYS AS IDENTITY  PRIMARY KEY,
date_of_booking TIMESTAMP NOT NULL,
number_in_party INT NOT NULL CHECK (number_in_party > 0),
table_number INT NOT NULL,
customer_id INT NOT NULL,
FOREIGN KEY (table_number) REFERENCES Restaurant_Table(table_number),
FOREIGN KEY (customer_id) REFERENCES Customer(customer_id)
);

--Tabla Customer_Order
CREATE TABLE IF NOT EXISTS Customer_Order ( 
order_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
staff_id INT NOT NULL,
table_number INT NOT NULL,
order_date_time TIMESTAMP NOT NULL,
status VARCHAR(20) NOT NULL DEFAULT 'pendiente' CHECK (status IN ('pendiente', 'cancelado', 'completado')),
FOREIGN KEY (table_number) REFERENCES Restaurant_Table(table_number),
FOREIGN KEY (staff_id) REFERENCES Staff(staff_id)
);

--Tabla Menu_Item
CREATE TABLE IF NOT EXISTS Menu_Item ( 
menu_item_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
menu_item_description VARCHAR(255) NOT NULL,
menu_item_price DECIMAL(10,2) NOT NULL CHECK (menu_item_price > 0),
menu_id INT NOT NULL,
FOREIGN KEY (menu_id) REFERENCES Menu(menu_id)
);

--Tabla Order_Menu_Item
CREATE TABLE IF NOT EXISTS Order_Menu_Item ( 
order_menu_item_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
menu_item_id INT NOT NULL,
order_id INT NOT NULL,
order_menu_item_quantity INT NOT NULL CHECK (order_menu_item_quantity > 0),
order_menu_item_comments VARCHAR(255) NULL,

FOREIGN KEY (menu_item_id) REFERENCES Menu_Item(menu_item_id),
FOREIGN KEY (order_id) REFERENCES Customer_Order(order_id)
);

--Tabla Ingredient_Type
CREATE TABLE IF NOT EXISTS Ingredient_Type ( 
ingredient_type_code VARCHAR(10) PRIMARY KEY NOT NULL,
ingredient_type_description VARCHAR(100) NOT NULL
);

--Tabla Ingredients
CREATE TABLE IF NOT EXISTS Ingredients ( 
ingredient_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
ingredient_type_code VARCHAR(10) NOT NULL,
ingredient_name VARCHAR (50) NOT NULL,
FOREIGN KEY (ingredient_type_code) REFERENCES Ingredient_Type(ingredient_type_code)
);

--Tabla Menu_Item_Ingredient
CREATE TABLE IF NOT EXISTS Menu_Item_Ingredient ( 
menu_item_ingredient_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
menu_item_id INT NOT NULL,
ingredient_id INT NOT NULL,
item_quantity DECIMAL(10,2) NOT NULL CHECK (item_quantity > 0),
FOREIGN KEY (menu_item_id) REFERENCES Menu_Item(menu_item_id),
FOREIGN KEY (ingredient_id) REFERENCES Ingredients(ingredient_id)
);
