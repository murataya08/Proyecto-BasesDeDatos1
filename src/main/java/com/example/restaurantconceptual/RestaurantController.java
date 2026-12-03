package com.example.restaurantconceptual;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RestaurantController {
    //Todos los elementos del fxml:
    //PESTAÑA 1:  ORDENES
    @FXML
    private TableView tblOrdenes;
    @FXML
    private TableColumn colOrdenId;
    @FXML
    private TableColumn colOrdenFechaHora;
    @FXML
    private TableColumn colOrdenMesa;
    @FXML
    private TableColumn colOrdenStaff;
    @FXML
    private TableColumn colOrdenEstado;
    @FXML
    private DatePicker dpOrdenFecha;
    @FXML
    private ComboBox cbOrdenMesa;
    @FXML
    private ComboBox cbOrdenStaff;
    @FXML
    private ComboBox cbOrdenEstado;
    @FXML
    private Button btnGuardarOrden;
    @FXML
    private Button btnFiltrarOrden;
    @FXML
    private Button btnLimpiarOrden;
    @FXML
    private ComboBox cbOrdenPlatillo;
    @FXML
    private Spinner spOrdenCantidad;
    @FXML
    private TextField txtOrdenComentarios;
    @FXML
    private Button btnAgregarPlatilloOrden;
    @FXML
    private TableView tblDetalleOrden;
    @FXML
    private TableColumn colDetallePlatillo;
    @FXML
    private TableColumn colDetalleCantidad;
    @FXML
    private TableColumn colDetalleComentarios;

    //PESTAÑA 2: RESERVACIONES
    @FXML
    private TableView tblReservaciones;
    @FXML
    private TableColumn colReservaId;
    @FXML
    private TableColumn colReservaCliente;
    @FXML
    private TableColumn colReservaMesa;
    @FXML
    private TableColumn colReservaFechaHora;
    @FXML
    private TableColumn colReservaPersonas;
    @FXML
    private ComboBox cbReservaCliente;
    @FXML
    private ComboBox cbReservaMesa;
    @FXML
    private DatePicker dpReservaFecha;
    @FXML
    private Spinner spReservaPersonas;
    @FXML
    private TextField txtReservaHora;
    @FXML
    private Button btnGuardarReserva;
    @FXML
    private Button btnEliminarReserva;
    @FXML
    private Button btnLimpiarReserva;

    // PESTAÑA 3: MESAS
    @FXML
    private TableView tblMesas;
    @FXML
    private TableColumn colMesaNumero;
    @FXML
    private TableColumn colMesaDetalles;
    @FXML
    private TextField txtMesaNumero;
    @FXML
    private TextField txtMesaDetalles;
    @FXML
    private Button btnGuardarMesa;
    @FXML
    private Button btnEliminarMesa;
    @FXML
    private Button btnLimpiarMesa;

    //PESTAÑA 4: CLIENTES
    @FXML
    private TableView tblClientes;
    @FXML
    private TableColumn colClienteId;
    @FXML
    private TableColumn colClienteNombre;
    @FXML
    private TableColumn colClienteApellido;
    @FXML
    private TableColumn colClienteTelefono;
    @FXML
    private TableColumn colClienteCelular;
    @FXML
    private TableColumn colClienteCorreo;
    @FXML
    private TableColumn colClienteDetalles;
    @FXML
    private TextField txtClienteNombre;
    @FXML
    private TextField txtClienteApellido;
    @FXML
    private TextField txtClienteTelefono;
    @FXML
    private TextField txtClienteCelular;
    @FXML
    private TextField txtClienteCorreo;
    @FXML
    private TextField txtClienteDetalles;
    @FXML
    private Button btnGuardarCliente;
    @FXML
    private Button btnEliminarCliente;
    @FXML
    private Button btnLimpiarCliente;

    //PESTAÑA 5: STAFF
    @FXML
    private TableView tblStaff;
    @FXML
    private TableColumn colStaffId;
    @FXML
    private TableColumn colStaffNombre;
    @FXML
    private TableColumn colStaffApellido;
    @FXML
    private TableColumn colStaffRol;
    @FXML
    private TextField txtStaffNombre;
    @FXML
    private TextField txtStaffApellido;
    @FXML
    private ComboBox cbStaffRol;
    @FXML
    private Button btnGuardarStaff;
    @FXML
    private Button btnEliminarStaff;
    @FXML
    private Button btnLimpiarStaff;
    @FXML
    private TextField txtRolCodigo;
    @FXML
    private TextField txtRolDescripcion;
    @FXML
    private Button btnGuardarRol;
    @FXML
    private TableView tblRoles;
    @FXML
    private TableColumn colRolCodigo;
    @FXML
    private TableColumn colRolDescripcion;

    //PESTAÑA 6: MENU
    @FXML
    private DatePicker dpMenuFecha;
    @FXML
    private ComboBox cbMenuSeleccionado;
    @FXML
    private Button btnGuardarMenu;
    @FXML
    private TableView tblPlatillos;
    @FXML
    private TableColumn colPlatilloId;
    @FXML
    private TableColumn colPlatilloDescripcion;
    @FXML
    private TableColumn colPlatilloPrecio;
    @FXML
    private TableColumn colPlatilloMenuId;
    @FXML
    private TextField txtPlatilloDescripcion;
    @FXML
    private TextField txtPlatilloPrecio;
    @FXML
    private ComboBox cbPlatilloMenu;
    @FXML
    private Button btnGuardarPlatillo;
    @FXML
    private Button btnEliminarPlatillo;
    @FXML
    private Button btnLimpiarPlatillo;

    //PESTAÑA 7: INGREDIENTES
    @FXML
    private TextField txtIngredienteNombre;
    @FXML
    private ComboBox cbIngredienteTipo;
    @FXML
    private Button btnGuardarIngrediente;
    @FXML
    private Button btnEliminarIngrediente;
    @FXML
    private TableView tblIngredientes;
    @FXML
    private TableColumn colIngredienteId;
    @FXML
    private TableColumn colIngredienteNombre;
    @FXML
    private TableColumn colIngredienteTipo;
    @FXML
    private TextField txtRecetaCantidad;
    @FXML
    private ComboBox cbRecetaPlatillo;
    @FXML
    private ComboBox cbRecetaIngrediente;
    @FXML
    private Button btnAgregarReceta;
    @FXML
    private TableView tblReceta;
    @FXML
    private TableColumn colRecetaPlatillo;
    @FXML
    private TableColumn colRecetaIngrediente;
    @FXML
    private TableColumn colRecetaCantidad;
    @FXML
    private TextField txtIngredienteTipoCodigo;
    @FXML
    private TextField txtIngredienteTipoDescripcion;
    @FXML
    private TableView tblIngredienteTipo;
    @FXML
    private TableColumn colIngredienteTipoCodigo;
    @FXML
    private TableColumn colIngredienteTipoDescripcion;


    // PESTAÑA 1: ORDENES (customer_order + order_menu_item)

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