package com.example.restaurantconceptual;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RestaurantController {


    // PESTAÑA 1: ORDENES (customer_order + order_menu_item)

    @FXML
    private TextField ordenesIdText;
    @FXML
    private TextField ordenesFechayhoraText;
    @FXML
    private TextField ordenesMesaText;
    @FXML
    private TextField ordenesStaffText;
    @FXML
    private ChoiceBox<?> ordenesEstadoChoiceBox;
    @FXML
    private TableView<?> tablaOrdenes;
    @FXML
    private Button ordenesActualizarBoton;
    @FXML
    private Button ordenesFiltrarBoton;
    @FXML
    private Button ordenesLimpiarBoton;

    // Todo esta sujeto a cambios, solo es para quitar los errores XD
    @FXML
    private void guardarOrden() {
        // TODO: insertar una nueva orden en customer_order y refrescar tablaOrdenes
    }

    @FXML
    private void actualizarOrden() {
        // TODO: actualizar los datos (por ejemplo estado, mesa, staff o fecha) de la orden seleccionada
    }

    @FXML
    private void filtrarOrdenes() {
        // TODO: filtrar tablaOrdenes según número de mesa y/o estado elegido
    }

    @FXML
    private void limpiarOrden() {
        // TODO: limpiar campos de captura y quitar filtros para mostrar todas las órdenes
    }

    @FXML
    private void seleccionarOrden() {
        // TODO: cargar la orden seleccionada en el formulario y mostrar sus platillos en el detalle (order_menu_item)
    }

    @FXML
    private void agregarPlatilloOrden() {
        // TODO: agregar un menu_item con cantidad y comentarios a la orden actual (order_menu_item)
    }


    // PESTAÑA 2: RESERVACIONES (booking)

    @FXML
    private void guardarReservacion() {
        // TODO: registrar una reservación en booking (cliente, mesa, fecha/hora, personas)
    }

    @FXML
    private void actualizarReservacion() {
        // TODO: modificar la reservación seleccionada en booking
    }

    @FXML
    private void eliminarReservacion() {
        // TODO: eliminar la reservación seleccionada de booking
    }

    @FXML
    private void limpiarReservacion() {
        // TODO: limpiar los campos del formulario de reservaciones
    }

    @FXML
    private void seleccionarReservacion() {
        // TODO: pasar los datos de la fila seleccionada al formulario de reservaciones
    }

    // PESTAÑA 3: MESAS (restaurant_table)

    @FXML
    private void guardarMesa() {
        // TODO: registrar una nueva mesa en restaurant_table (table_number y table_details)
    }

    @FXML
    private void actualizarMesa() {
        // TODO: actualizar los detalles de la mesa seleccionada
    }

    @FXML
    private void eliminarMesa() {
        // TODO: eliminar la mesa seleccionada si no tiene órdenes o reservas asociadas
    }

    @FXML
    private void limpiarMesa() {
        // TODO: limpiar los campos del formulario de mesas
    }

    @FXML
    private void seleccionarMesa() {
        // TODO: cargar los datos de la mesa seleccionada al formulario
    }


    // PESTAÑA 4: CLIENTES (customer)

    @FXML
    private void guardarCliente() {
        // TODO: guardar un cliente nuevo en customer (getNombre, apellido, celular, teléfono, correo, detalles)
    }

    @FXML
    private void actualizarCliente() {
        // TODO: actualizar los datos del cliente seleccionado
    }

    @FXML
    private void eliminarCliente() {
        // TODO: eliminar el cliente seleccionado si no tiene reservaciones asociadas
    }

    @FXML
    private void limpiarCliente() {
        // TODO: limpiar los campos del formulario de clientes
    }

    @FXML
    private void seleccionarCliente() {
        // TODO: rellenar el formulario de clientes con la fila elegida en la tabla
    }


    // PESTAÑA 5: STAFF (staff + staff_role)

    @FXML
    private void guardarStaff() {
        // TODO: registrar un empleado en staff asignándole un staff_role_code
    }

    @FXML
    private void actualizarStaff() {
        // TODO: actualizar getNombre, apellido o rol del empleado seleccionado
    }

    @FXML
    private void eliminarStaff() {
        // TODO: eliminar el registro de staff seleccionado si no tiene órdenes asignadas
    }

    @FXML
    private void limpiarStaff() {
        // TODO: limpiar los campos del formulario de staff
    }

    @FXML
    private void seleccionarStaff() {
        // TODO: cargar los datos del empleado seleccionado al formulario
    }

    @FXML
    private void guardarRol() {
        // TODO: agregar un nuevo puesto/rol en staff_role y actualizar el ComboBox de roles
    }


    // PESTAÑA 6: MENU (menu + menu_item)

    @FXML
    private void guardarMenu() {
        // TODO: crear un encabezado de menú por fecha en menu y refrescar selectores de menú
    }

    @FXML
    private void guardarPlatillo() {
        // TODO: registrar un platillo en menu_item (descripción, precio y menu_id)
    }

    @FXML
    private void actualizarPlatillo() {
        // TODO: actualizar descripción, precio o menú del platillo seleccionado
    }

    @FXML
    private void eliminarPlatillo() {
        // TODO: eliminar el platillo seleccionado de menu_item
    }

    @FXML
    private void limpiarPlatillo() {
        // TODO: limpiar los campos del formulario de platillos
    }

    @FXML
    private void seleccionarPlatillo() {
        // TODO: pasar los datos del platillo seleccionado al formulario
    }


    // PESTAÑA 7: INGREDIENTES (ingredients + menu_item_ingredient)

    @FXML
    private void guardarIngrediente() {
        // TODO: registrar un ingrediente en ingredients con su ingredient_type_code
    }

    @FXML
    private void eliminarIngrediente() {
        // TODO: eliminar el ingrediente seleccionado de ingredients
    }

    @FXML
    private void seleccionarIngrediente() {
        // TODO: cargar el ingrediente seleccionado para editar o eliminar
    }

    @FXML
    private void agregarIngredientePlatillo() {
        // TODO: relacionar platillo, ingrediente y cantidad (item_quantity) en menu_item_ingredient
    }
}