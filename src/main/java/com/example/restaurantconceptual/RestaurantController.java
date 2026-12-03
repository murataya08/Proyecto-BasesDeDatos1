package com.example.restaurantconceptual;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.sql.Timestamp;

public class RestaurantController {
    //Todos los elementos del fxml:
    //PESTAÑA 1:  ORDENES
    @FXML
    private TableView<Orden> tblOrdenes;
    @FXML
    private TableColumn<Orden, Integer> colOrdenId;
    @FXML
    private TableColumn<Orden, Timestamp> colOrdenFechaHora;
    @FXML
    private TableColumn<Orden, Integer> colOrdenMesa;
    @FXML
    private TableColumn<Orden, Integer> colOrdenStaff;
    @FXML
    private TableColumn<Orden, String> colOrdenEstado;
    @FXML
    private DatePicker dpOrdenFecha;
    @FXML
    private ComboBox<Integer> cbOrdenMesa;
    @FXML
    private ComboBox<Integer> cbOrdenStaff;
    @FXML
    private ComboBox<String> cbOrdenEstado;
    @FXML
    private Button btnGuardarOrden;
    @FXML
    private Button btnFiltrarOrden;
    @FXML
    private Button btnLimpiarOrden;
    @FXML
    private ComboBox<Integer> cbOrdenPlatillo;
    @FXML
    private Spinner<Integer> spOrdenCantidad;
    @FXML
    private TextField txtOrdenComentarios;
    @FXML
    private Button btnAgregarPlatilloOrden;
    @FXML
    private TableView<DetalleOrden> tblDetalleOrden;
    @FXML
    private TableColumn<DetalleOrden, Integer> colDetallePlatillo;
    @FXML
    private TableColumn<DetalleOrden, Integer> colDetalleCantidad;
    @FXML
    private TableColumn<DetalleOrden, String> colDetalleComentarios;

    //PESTAÑA 2: RESERVACIONES
    @FXML
    private TableView<Reservacion> tblReservaciones;
    @FXML
    private TableColumn<Reservacion, Integer> colReservaId;
    @FXML
    private TableColumn<Reservacion, Integer> colReservaCliente;
    @FXML
    private TableColumn<Reservacion, Integer> colReservaMesa;
    @FXML
    private TableColumn<Reservacion, Timestamp> colReservaFechaHora;
    @FXML
    private TableColumn<Reservacion, Integer> colReservaPersonas;
    @FXML
    private ComboBox<Integer> cbReservaCliente;
    @FXML
    private ComboBox<Integer> cbReservaMesa;
    @FXML
    private DatePicker dpReservaFecha;
    @FXML
    private Spinner<Integer> spReservaPersonas;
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
    private TableView<Mesa> tblMesas;
    @FXML
    private TableColumn<Mesa, Integer> colMesaNumero;
    @FXML
    private TableColumn<Mesa, String> colMesaDetalles;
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
    private TableView<Cliente> tblClientes;
    @FXML
    private TableColumn<Cliente, Integer> colClienteId;
    @FXML
    private TableColumn<Cliente, String> colClienteNombre;
    @FXML
    private TableColumn<Cliente, String> colClienteApellido;
    @FXML
    private TableColumn<Cliente, String> colClienteTelefono;
    @FXML
    private TableColumn<Cliente, String> colClienteCelular;
    @FXML
    private TableColumn<Cliente, String> colClienteCorreo;
    @FXML
    private TableColumn<Cliente, String> colClienteDetalles;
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
    private TableView<Staff> tblStaff;
    @FXML
    private TableColumn<Staff, Integer> colStaffId;
    @FXML
    private TableColumn<Staff, String> colStaffNombre;
    @FXML
    private TableColumn<Staff, String> colStaffApellido;
    @FXML
    private TableColumn<Staff, String> colStaffRol;
    @FXML
    private TextField txtStaffNombre;
    @FXML
    private TextField txtStaffApellido;
    @FXML
    private ComboBox<String> cbStaffRol;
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
    private TableView<StaffRol> tblRoles;
    @FXML
    private TableColumn<StaffRol, String> colRolCodigo;
    @FXML
    private TableColumn<StaffRol, String> colRolDescripcion;

    //PESTAÑA 6: MENU
    @FXML
    private DatePicker dpMenuFecha;
    @FXML
    private ComboBox<Integer> cbMenuSeleccionado;
    @FXML
    private Button btnGuardarMenu;
    @FXML
    private TableView<Platillo> tblPlatillos;
    @FXML
    private TableColumn<Platillo, Integer> colPlatilloId;
    @FXML
    private TableColumn<Platillo, String> colPlatilloDescripcion;
    @FXML
    private TableColumn<Platillo, Double> colPlatilloPrecio;
    @FXML
    private TableColumn<Platillo, Integer> colPlatilloMenuId;
    @FXML
    private TextField txtPlatilloDescripcion;
    @FXML
    private TextField txtPlatilloPrecio;
    @FXML
    private ComboBox<Integer> cbPlatilloMenu;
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
    private ComboBox<String> cbIngredienteTipo;
    @FXML
    private Button btnGuardarIngrediente;
    @FXML
    private Button btnEliminarIngrediente;
    @FXML
    private TableView<Ingrediente> tblIngredientes;
    @FXML
    private TableColumn<Ingrediente, Integer> colIngredienteId;
    @FXML
    private TableColumn<Ingrediente, String> colIngredienteNombre;
    @FXML
    private TableColumn<Ingrediente, String> colIngredienteTipo;
    @FXML
    private TextField txtRecetaCantidad;
    @FXML
    private ComboBox<String> cbRecetaPlatillo;
    @FXML
    private ComboBox<String> cbRecetaIngrediente;
    @FXML
    private Button btnAgregarReceta;
    @FXML
    private TableView<Receta> tblReceta;
    @FXML
    private TableColumn<Receta, String> colRecetaPlatillo;
    @FXML
    private TableColumn<Receta, String> colRecetaIngrediente;
    @FXML
    private TableColumn<Receta, Double> colRecetaCantidad;
    @FXML
    private TextField txtIngredienteTipoCodigo;
    @FXML
    private TextField txtIngredienteTipoDescripcion;
    @FXML
    private TableView<TipoIngrediente> tblIngredienteTipo;
    @FXML
    private TableColumn<TipoIngrediente, String> colIngredienteTipoCodigo;
    @FXML
    private TableColumn<TipoIngrediente, String> colIngredienteTipoDescripcion;


    private ConexionDB ordenes;
    private ConexionDB detallesOrdenes;
    private ConexionDB reservaciones;
    private ConexionDB mesas;
    private ConexionDB clientes;
    private ConexionDB staff;
    private ConexionDB roles;
    private ConexionDB platillos;
    private ConexionDB ingredientes;
    private ConexionDB tiposIngredientes;
    private ConexionDB recetas;

    @FXML
    public void initialize() {
        //Configurar de donde obtiene sus datos cada columna
        //(atributo al que mapea cada columna)
        colOrdenId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colOrdenStaff.setCellValueFactory(new PropertyValueFactory<>("idStaff"));
        colOrdenMesa.setCellValueFactory(new PropertyValueFactory<>("numeroMesa"));
        colOrdenFechaHora.setCellValueFactory(new PropertyValueFactory<>("fechaHora"));
        colOrdenEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colDetallePlatillo.setCellValueFactory(new PropertyValueFactory<>("idPlatillo"));
        colDetalleCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colDetalleComentarios.setCellValueFactory(new PropertyValueFactory<>("comentarios"));

        colReservaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colReservaFechaHora.setCellValueFactory(new PropertyValueFactory<>("fechaReservacion"));
        colReservaPersonas.setCellValueFactory(new PropertyValueFactory<>("cantidadPersonas"));
        colReservaMesa.setCellValueFactory(new PropertyValueFactory<>("numeroMesa"));
        colReservaCliente.setCellValueFactory(new PropertyValueFactory<>("idCliente"));

        colMesaNumero.setCellValueFactory(new PropertyValueFactory<>("numero"));
        colMesaDetalles.setCellValueFactory(new PropertyValueFactory<>("detalles"));

        colClienteId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colClienteNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colClienteApellido.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
        colClienteTelefono.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        colClienteCelular.setCellValueFactory(new PropertyValueFactory<>("cellphoneNumber"));
        colClienteCorreo.setCellValueFactory(new PropertyValueFactory<>("email"));
        colClienteDetalles.setCellValueFactory(new PropertyValueFactory<>("clienteDetalles"));

        colStaffId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colStaffRol.setCellValueFactory(new PropertyValueFactory<>("codigoRol"));
        colStaffNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colStaffApellido.setCellValueFactory(new PropertyValueFactory<>("apellidos"));

        colRolCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colRolDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));

        colPlatilloId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colPlatilloDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colPlatilloPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPlatilloMenuId.setCellValueFactory(new PropertyValueFactory<>("idMenu"));

        colIngredienteId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colIngredienteNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colIngredienteTipo.setCellValueFactory(new PropertyValueFactory<>("codigoTipo"));

        colIngredienteTipoCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colIngredienteTipoDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));

        colRecetaPlatillo.setCellValueFactory(new PropertyValueFactory<>("idPlatillo"));
        colRecetaIngrediente.setCellValueFactory(new PropertyValueFactory<>("idIngrediente"));
        colRecetaCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

        //Detectar cuando se selecciona una orden
        tblOrdenes.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    cargarDetalleOrden();
                })
        );

        cargarTodosDatos();
    }


    // PESTAÑA 1: ORDENES (customer_order + order_menu_item)

    private void cargarTblOrdenes() {
        ordenes = new ConexionDB();
        try {
            ObservableList<Orden> listaOrdenes = FXCollections.observableArrayList(ordenes.getOrdenes());
            tblOrdenes.setItems(listaOrdenes);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    private void cargarDetalleOrden() {
        detallesOrdenes = new ConexionDB();
        Orden orden = tblOrdenes.getSelectionModel().getSelectedItem();

        if (orden != null) {
            int idOrden = orden.getId();
            try {
                ObservableList<DetalleOrden> listaDetallesOrdenes = FXCollections.observableArrayList(detallesOrdenes.getDetallesOrdenes(idOrden));
                tblDetalleOrden.setItems(listaDetallesOrdenes);

            } catch (SQLException e) {
                e.printStackTrace();
                mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
            }
        }
    }
    
    @FXML
    private void guardarOrden() {
        // TODO: insertar una nueva orden en customer_order y refrescar tablaOrdenes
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
    private void agregarPlatilloOrden() {
        // TODO: agregar un menu_item con cantidad y comentarios a la orden actual (order_menu_item)
    }


    // PESTAÑA 2: RESERVACIONES (booking)

    private void cargarTblReservaciones() {
        reservaciones = new ConexionDB();
        try {
            ObservableList<Reservacion> listaReservaciones = FXCollections.observableArrayList(reservaciones.getReservaciones());
            tblReservaciones.setItems(listaReservaciones);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }
    @FXML
    private void guardarReservacion() {
        // TODO: registrar una reservación en booking (cliente, mesa, fecha/hora, personas)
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

    private void cargarTblMesas() {
        mesas = new ConexionDB();
        try {
            ObservableList<Mesa> listaMesas = FXCollections.observableArrayList(mesas.getMesas());
            tblMesas.setItems(listaMesas);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }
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

    private void cargarTblClientes() {
        clientes = new ConexionDB();
        try {
            ObservableList<Cliente> listaClientes = FXCollections.observableArrayList(clientes.getClientes());
            tblClientes.setItems(listaClientes);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }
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
    private void cargarTblStaff() {
        staff = new ConexionDB();
        try {
            ObservableList<Staff> listaStaff = FXCollections.observableArrayList(staff.getStaff());
            tblStaff.setItems(listaStaff);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }
    private void cargarTblRoles() {
        roles = new ConexionDB();
        try {
            ObservableList<StaffRol> listaRoles = FXCollections.observableArrayList(roles.getRoles());
            tblRoles.setItems(listaRoles);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }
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

    private void cargarTblPlatillos() {
        platillos = new ConexionDB();
        try {
            ObservableList<Platillo> listaPlatillos = FXCollections.observableArrayList(platillos.getPlatillos());
            tblPlatillos.setItems(listaPlatillos);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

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

    private void cargarTblIngredientes() {
        ingredientes = new ConexionDB();
        try {
            ObservableList<Ingrediente> listaIngredientes = FXCollections.observableArrayList(ingredientes.getIngredientes());
            tblIngredientes.setItems(listaIngredientes);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    private void cargarTblTipoIngredientes() {
        tiposIngredientes = new ConexionDB();
        try {
            ObservableList<TipoIngrediente> listaTiposIngredientes = FXCollections.observableArrayList(tiposIngredientes.getTiposIngredientes());
            tblIngredienteTipo.setItems(listaTiposIngredientes);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    private void cargarTblRecetas() {
        recetas = new ConexionDB();
        try {
            ObservableList<Receta> listaRecetas = FXCollections.observableArrayList(recetas.getRecetas());
            tblReceta.setItems(listaRecetas);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los datos desde la base de datos", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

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

    private void cargarTodosDatos(){
        cargarTblOrdenes();
        cargarTblReservaciones();
        cargarTblMesas();
        cargarTblClientes();
        cargarTblStaff();
        cargarTblRoles();
        cargarTblPlatillos();
        cargarTblIngredientes();
        cargarTblTipoIngredientes();
        cargarTblRecetas();
    }

    private void mostrarAlerta(String mensaje, String titulo, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        //Obtener la ventana principal
        Stage stage = null;


        alerta.initOwner(stage); //Establece la ventana principal como propietaria de la alerta

        alerta.showAndWait();
    }
}