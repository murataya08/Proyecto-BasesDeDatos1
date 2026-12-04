package com.example.restaurantconceptual;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.sql.Timestamp;

import java.io.File;
import java.io.IOException;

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
    private ComboBox<Integer> cbRecetaPlatillo;
    @FXML
    private ComboBox<Integer> cbRecetaIngrediente;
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

    private Orden ordenSeleccionada;
    private Reservacion reservacionSeleccionada;
    private Mesa mesaSeleccionada;
    private Cliente clienteSeleccionado;
    private Staff staffSeleccionado;
    private Platillo platilloSeleccionado;
    private Ingrediente ingredienteSeleccionado;
    private TipoIngrediente tipoIngredienteSeleccionado;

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

        cbOrdenEstado.setItems(FXCollections.observableArrayList("pendiente", "cancelado", "completado"));
        spOrdenCantidad.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));
        spReservaPersonas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 50, 2));

        tblOrdenes.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    cargarDetalleOrden();
                })
        );
        tblReservaciones.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarReservacion(newValue);
                })
        );
        tblMesas.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarMesa(newValue);
                })
        );
        tblClientes.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarCliente(newValue);
                })
        );
        tblStaff.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarStaff(newValue);
                })
        );
        tblPlatillos.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarPlatillo(newValue);
                })
        );
        tblIngredientes.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarIngrediente(newValue);
                })
        );

        tblIngredienteTipo.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarTipoIngrediente(newValue);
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

    private void cargarCombosOrden() {
        ConexionDB db = new ConexionDB();
        try {
            cbOrdenMesa.setItems(FXCollections.observableArrayList(db.getNumerosMesa()));
            cbOrdenStaff.setItems(FXCollections.observableArrayList(db.getIdsStaff()));
            cbOrdenPlatillo.setItems(FXCollections.observableArrayList(db.getIdsPlatillos()));
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los catálogos de órdenes", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    private void seleccionarOrden(Orden orden) {
        ordenSeleccionada = orden;
        if (orden == null) {
            return;
        }

        if (orden.getFechaHora() != null) {
            dpOrdenFecha.setValue(orden.getFechaHora().toLocalDateTime().toLocalDate());
        }
        cbOrdenMesa.setValue(orden.getNumeroMesa());
        cbOrdenStaff.setValue(orden.getIdStaff());
        cbOrdenEstado.setValue(orden.getEstado());
    }

    @FXML
    private void guardarOrden() {
        try {
            if (dpOrdenFecha.getValue() == null) {
                mostrarAlerta("Debe seleccionar una fecha", "Dato requerido", Alert.AlertType.WARNING);
                dpOrdenFecha.requestFocus();
                return;
            }
            if (cbOrdenMesa.getValue() == null) {
                mostrarAlerta("Debe seleccionar un número de mesa", "Dato requerido", Alert.AlertType.WARNING);
                cbOrdenMesa.requestFocus();
                return;
            }
            if (cbOrdenStaff.getValue() == null) {
                mostrarAlerta("Debe seleccionar el staff asignado", "Dato requerido", Alert.AlertType.WARNING);
                cbOrdenStaff.requestFocus();
                return;
            }

            String estado = cbOrdenEstado.getValue();
            if (estado == null || estado.isBlank()) {
                estado = "pendiente";
            }

            // Si ya había una orden seleccionada, conserva su hora original; si es nueva, usa la hora actual
            java.time.LocalTime hora = (ordenSeleccionada != null && ordenSeleccionada.getFechaHora() != null)
                    ? ordenSeleccionada.getFechaHora().toLocalDateTime().toLocalTime()
                    : java.time.LocalTime.now();

            Timestamp fechaHora = Timestamp.valueOf(dpOrdenFecha.getValue().atTime(hora));
            int numeroMesa = cbOrdenMesa.getValue();
            int idStaff = cbOrdenStaff.getValue();

            ConexionDB db = new ConexionDB();
            int resultado;

            if (ordenSeleccionada == null) {
                Orden nuevaOrden = new Orden(0, idStaff, numeroMesa, fechaHora, estado);
                resultado = db.insertarOrden(nuevaOrden);
            } else {
                Orden ordenActualizada = new Orden(ordenSeleccionada.getId(), idStaff, numeroMesa, fechaHora, estado);
                resultado = db.actualizarOrden(ordenActualizada);
            }

            if (resultado > 0) {
                cargarTblOrdenes();
                limpiarOrden();
                mostrarAlerta("Orden guardada correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar la orden: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        } catch (IllegalArgumentException e) {
            mostrarAlerta(e.getMessage(), "Dato no válido", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void filtrarOrdenes() {
        try {
            Integer numeroMesa = cbOrdenMesa.getValue();
            Integer idStaff = cbOrdenStaff.getValue();
            String estado = cbOrdenEstado.getValue();

            if (estado != null && estado.isBlank()) {
                estado = null;
            }

            ConexionDB db = new ConexionDB();
            ObservableList<Orden> filtradas = FXCollections.observableArrayList(
                    db.filtrarOrdenes(numeroMesa, idStaff, estado)
            );
            tblOrdenes.setItems(filtradas);
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron filtrar las órdenes", "Error al filtrar", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiarOrden() {
        ordenSeleccionada = null;
        dpOrdenFecha.setValue(null);
        cbOrdenMesa.setValue(null);
        cbOrdenStaff.setValue(null);
        cbOrdenEstado.setValue(null);
        tblOrdenes.getSelectionModel().clearSelection();

        cbOrdenPlatillo.setValue(null);
        if (spOrdenCantidad.getValueFactory() != null) {
            spOrdenCantidad.getValueFactory().setValue(1);
        }
        txtOrdenComentarios.clear();
        tblDetalleOrden.setItems(FXCollections.observableArrayList());

        cargarTblOrdenes();
}

    @FXML
    private void agregarPlatilloOrden() {
        Orden ordenSeleccionada = tblOrdenes.getSelectionModel().getSelectedItem();
        if (ordenSeleccionada == null) {
            mostrarAlerta("Seleccione primero una orden de la tabla superior", "Orden no seleccionada", Alert.AlertType.WARNING);
            return;
        }

        if (cbOrdenPlatillo.getValue() == null) {
            mostrarAlerta("Debe seleccionar un platillo", "Dato requerido", Alert.AlertType.WARNING);
            cbOrdenPlatillo.requestFocus();
            return;
        }

        int cantidad = (spOrdenCantidad.getValue() != null) ? spOrdenCantidad.getValue() : 0;
        if (cantidad <= 0) { // CHECK (order_menu_item_quantity > 0)
            mostrarAlerta("La cantidad debe ser mayor a 0", "Dato no válido", Alert.AlertType.WARNING);
            spOrdenCantidad.requestFocus();
            return;
        }

        String comentarios = txtOrdenComentarios.getText().trim();
        if (comentarios.isEmpty()) {
            comentarios = null;
        }

        try {
            DetalleOrden detalle = new DetalleOrden(
                    0,
                    cbOrdenPlatillo.getValue(),
                    ordenSeleccionada.getId(),
                    cantidad,
                    comentarios
            );

            ConexionDB db = new ConexionDB();
            int filasInsertadas = db.insertarDetalleOrden(detalle);

            if (filasInsertadas > 0) {
                cargarDetalleOrden();
                cbOrdenPlatillo.setValue(null);
                if (spOrdenCantidad.getValueFactory() != null) {
                    spOrdenCantidad.getValueFactory().setValue(1);
                }
                txtOrdenComentarios.clear();
                mostrarAlerta("Platillo agregado a la orden", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al agregar el platillo a la orden: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarPlatilloOrden() {
        DetalleOrden detalleSeleccionado = tblDetalleOrden.getSelectionModel().getSelectedItem();
        if (detalleSeleccionado == null) {
            mostrarAlerta("Seleccione un platillo de la tabla de detalles para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarDetalleOrden(detalleSeleccionado.getId());

            if (filasEliminadas > 0) {
                cargarDetalleOrden();
                mostrarAlerta("Platillo eliminado de la orden", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al eliminar el platillo de la orden: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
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
    private void cargarCombosReservacion() {
        ConexionDB db = new ConexionDB();
        try {
            cbReservaCliente.setItems(FXCollections.observableArrayList(db.getIdsClientes()));
            cbReservaMesa.setItems(FXCollections.observableArrayList(db.getNumerosMesa()));
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los catálogos de reservaciones", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void guardarReservacion() {
        try {
            if (cbReservaCliente.getValue() == null) {
                mostrarAlerta("Debe seleccionar un cliente", "Dato requerido", Alert.AlertType.WARNING);
                cbReservaCliente.requestFocus();
                return;
            }
            if (cbReservaMesa.getValue() == null) {
                mostrarAlerta("Debe seleccionar un número de mesa", "Dato requerido", Alert.AlertType.WARNING);
                cbReservaMesa.requestFocus();
                return;
            }
            if (dpReservaFecha.getValue() == null) {
                mostrarAlerta("Debe seleccionar una fecha", "Dato requerido", Alert.AlertType.WARNING);
                dpReservaFecha.requestFocus();
                return;
            }

            String horaTexto = txtReservaHora.getText().trim();
            if (horaTexto.isEmpty()) {
                mostrarAlerta("Debe ingresar una hora en formato HH:mm (ej. 19:30)", "Dato requerido", Alert.AlertType.WARNING);
                txtReservaHora.requestFocus();
                return;
            }

            java.time.LocalTime hora = java.time.LocalTime.parse(horaTexto, java.time.format.DateTimeFormatter.ofPattern("H:mm"));
            Timestamp fechaHora = Timestamp.valueOf(dpReservaFecha.getValue().atTime(hora));

            int personas = (spReservaPersonas.getValue() != null) ? spReservaPersonas.getValue() : 0;
            if (personas <= 0) {
                mostrarAlerta("La cantidad de personas debe ser mayor a 0", "Dato no válido", Alert.AlertType.WARNING);
                spReservaPersonas.requestFocus();
                return;
            }

            int idCliente = cbReservaCliente.getValue();
            int numeroMesa = cbReservaMesa.getValue();

            ConexionDB db = new ConexionDB();
            int resultado;

            if (reservacionSeleccionada == null) {
                Reservacion nueva = new Reservacion(0, fechaHora, personas, numeroMesa, idCliente);
                resultado = db.insertarReservacion(nueva);
            } else {
                Reservacion actualizada = new Reservacion(reservacionSeleccionada.getId(), fechaHora, personas, numeroMesa, idCliente);
                resultado = db.actualizarReservacion(actualizada);
            }

            if (resultado > 0) {
                cargarTblReservaciones();
                limpiarReservacion();
                mostrarAlerta("Reservación guardada correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (java.time.format.DateTimeParseException e) {
            mostrarAlerta("La hora debe tener el formato HH:mm (por ejemplo, 19:30)", "Formato de hora inválido", Alert.AlertType.WARNING);
            txtReservaHora.requestFocus();
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar la reservación: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarReservacion() {
        Reservacion seleccionada = (reservacionSeleccionada != null)
                ? reservacionSeleccionada
                : tblReservaciones.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarAlerta("Seleccione una reservación de la tabla para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarReservacion(seleccionada.getId());

            if (filasEliminadas > 0) {
                cargarTblReservaciones();
                limpiarReservacion();
                mostrarAlerta("Reservación eliminada correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al eliminar la reservación: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiarReservacion() {
        reservacionSeleccionada = null;
        cbReservaCliente.setValue(null);
        cbReservaMesa.setValue(null);
        dpReservaFecha.setValue(null);
        txtReservaHora.clear();
        if (spReservaPersonas.getValueFactory() != null) {
            spReservaPersonas.getValueFactory().setValue(2);
        }
        tblReservaciones.getSelectionModel().clearSelection();
    }

    private void seleccionarReservacion(Reservacion reservacion) {
        reservacionSeleccionada = reservacion;

        if (reservacion == null) {
            return;
        }

        cbReservaCliente.setValue(reservacion.getIdCliente());
        cbReservaMesa.setValue(reservacion.getNumeroMesa());

        if (reservacion.getFechaReservacion() != null) {
            java.time.LocalDateTime ldt = reservacion.getFechaReservacion().toLocalDateTime();
            dpReservaFecha.setValue(ldt.toLocalDate());
            txtReservaHora.setText(String.format("%02d:%02d", ldt.getHour(), ldt.getMinute()));
        }

        if (spReservaPersonas.getValueFactory() != null) {
            spReservaPersonas.getValueFactory().setValue(reservacion.getCantidadPersonas());
        }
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
        try {
            String numeroTexto = txtMesaNumero.getText().trim();
            String detalles = txtMesaDetalles.getText().trim();

            if (numeroTexto.isEmpty()) {
                mostrarAlerta("Debe ingresar un número de mesa", "Dato requerido", Alert.AlertType.WARNING);
                txtMesaNumero.requestFocus();
                return;
            }
            if (detalles.isEmpty()) {
                mostrarAlerta("Debe ingresar los detalles de la mesa", "Dato requerido", Alert.AlertType.WARNING);
                txtMesaDetalles.requestFocus();
                return;
            }

            int numero = Integer.parseInt(numeroTexto);
            if (numero <= 0) { // CHECK (table_number > 0)
                mostrarAlerta("El número de mesa debe ser mayor a 0", "Dato no válido", Alert.AlertType.WARNING);
                txtMesaNumero.requestFocus();
                return;
            }

            ConexionDB db = new ConexionDB();
            int resultado;

            if (mesaSeleccionada == null) {
                Mesa nuevaMesa = new Mesa(numero, detalles);
                resultado = db.insertarMesa(nuevaMesa);
            } else {
                Mesa mesaActualizada = new Mesa(mesaSeleccionada.getNumero(), detalles);
                resultado = db.actualizarMesa(mesaActualizada);
            }

            if (resultado > 0) {
                cargarTblMesas();
                cargarCombosOrden();
                cargarCombosReservacion();
                limpiarMesa();
                mostrarAlerta("Mesa guardada correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("El número de mesa debe ser un valor entero válido", "Dato no válido", Alert.AlertType.WARNING);
            txtMesaNumero.requestFocus();
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar la mesa: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarMesa() {
        Mesa seleccionada = (mesaSeleccionada != null)
                ? mesaSeleccionada
                : tblMesas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarAlerta("Seleccione una mesa de la tabla para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarMesa(seleccionada.getNumero());

            if (filasEliminadas > 0) {
                cargarTblMesas();
                cargarCombosOrden();
                cargarCombosReservacion();
                limpiarMesa();
                mostrarAlerta("Mesa eliminada correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se puede eliminar la mesa (puede tener órdenes o reservaciones asociadas): " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }    }

    @FXML
    private void limpiarMesa() {
        mesaSeleccionada = null;
        txtMesaNumero.clear();
        txtMesaNumero.setDisable(false);
        txtMesaDetalles.clear();
        tblMesas.getSelectionModel().clearSelection();    }

    private void seleccionarMesa(Mesa mesa) {
        mesaSeleccionada = mesa;

        if (mesa == null) {
            return;
        }

        txtMesaNumero.setText(String.valueOf(mesa.getNumero()));
        txtMesaNumero.setDisable(true); // table_number es PK; para crear otra mesa se usa Limpiar
        txtMesaDetalles.setText(mesa.getDetalles());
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
        try {
            String nombre = txtClienteNombre.getText().trim();
            String apellido = txtClienteApellido.getText().trim();
            String celular = txtClienteCelular.getText().trim();
            String telefono = txtClienteTelefono.getText().trim();
            String correo = txtClienteCorreo.getText().trim();
            String detalles = txtClienteDetalles.getText().trim();

            if (nombre.isEmpty()) {
                mostrarAlerta("Debe ingresar el nombre del cliente", "Dato requerido", Alert.AlertType.WARNING);
                txtClienteNombre.requestFocus();
                return;
            }
            if (apellido.isEmpty()) {
                mostrarAlerta("Debe ingresar el apellido del cliente", "Dato requerido", Alert.AlertType.WARNING);
                txtClienteApellido.requestFocus();
                return;
            }
            if (celular.isEmpty()) {
                mostrarAlerta("Debe ingresar el celular del cliente", "Dato requerido", Alert.AlertType.WARNING);
                txtClienteCelular.requestFocus();
                return;
            }

            // Campos opcionales en BD: si vienen vacíos, se guardan como null
            String telefonoFinal = telefono.isEmpty() ? null : telefono;
            String correoFinal = correo.isEmpty() ? null : correo;
            String detallesFinal = detalles.isEmpty() ? null : detalles;

            ConexionDB db = new ConexionDB();
            int resultado;

            if (clienteSeleccionado == null) {
                Cliente nuevoCliente = new Cliente(0, nombre, apellido, telefonoFinal, celular, correoFinal, detallesFinal);
                resultado = db.insertarCliente(nuevoCliente);
            } else {
                Cliente clienteActualizado = new Cliente(clienteSeleccionado.getId(), nombre, apellido, telefonoFinal, celular, correoFinal, detallesFinal);
                resultado = db.actualizarCliente(clienteActualizado);
            }

            if (resultado > 0) {
                cargarTblClientes();
                cargarCombosReservacion();
                limpiarCliente();
                mostrarAlerta("Cliente guardado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el cliente: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarCliente() {
        Cliente seleccionado = (clienteSeleccionado != null)
                ? clienteSeleccionado
                : tblClientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Seleccione un cliente de la tabla para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarCliente(seleccionado.getId());

            if (filasEliminadas > 0) {
                cargarTblClientes();
                cargarCombosReservacion();
                limpiarCliente();
                mostrarAlerta("Cliente eliminado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se puede eliminar el cliente (puede tener reservaciones asociadas): " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiarCliente() {
        clienteSeleccionado = null;
        txtClienteNombre.clear();
        txtClienteApellido.clear();
        txtClienteTelefono.clear();
        txtClienteCelular.clear();
        txtClienteCorreo.clear();
        txtClienteDetalles.clear();
        tblClientes.getSelectionModel().clearSelection();    }

    private void seleccionarCliente(Cliente cliente) {
        clienteSeleccionado = cliente;

        if (cliente == null) {
            return;
        }

        txtClienteNombre.setText(cliente.getNombre() != null ? cliente.getNombre() : "");
        txtClienteApellido.setText(cliente.getApellidos() != null ? cliente.getApellidos() : "");
        txtClienteTelefono.setText(cliente.getPhoneNumber() != null ? cliente.getPhoneNumber() : "");
        txtClienteCelular.setText(cliente.getCellphoneNumber() != null ? cliente.getCellphoneNumber() : "");
        txtClienteCorreo.setText(cliente.getEmail() != null ? cliente.getEmail() : "");
        txtClienteDetalles.setText(cliente.getClienteDetalles() != null ? cliente.getClienteDetalles() : "");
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

    private void cargarCombosStaff() {
        ConexionDB db = new ConexionDB();
        try {
            cbStaffRol.setItems(FXCollections.observableArrayList(db.getCodigosRoles()));
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los roles de staff", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void guardarStaff() {
        try {
            String nombre = txtStaffNombre.getText().trim();
            String apellido = txtStaffApellido.getText().trim();
            String codigoRol = cbStaffRol.getValue();

            if (nombre.isEmpty()) {
                mostrarAlerta("Debe ingresar el nombre del empleado", "Dato requerido", Alert.AlertType.WARNING);
                txtStaffNombre.requestFocus();
                return;
            }
            if (apellido.isEmpty()) {
                mostrarAlerta("Debe ingresar el apellido del empleado", "Dato requerido", Alert.AlertType.WARNING);
                txtStaffApellido.requestFocus();
                return;
            }
            if (codigoRol == null || codigoRol.isBlank()) {
                mostrarAlerta("Debe seleccionar un rol", "Dato requerido", Alert.AlertType.WARNING);
                cbStaffRol.requestFocus();
                return;
            }

            ConexionDB db = new ConexionDB();
            int resultado;

            if (staffSeleccionado == null) {
                Staff nuevoEmpleado = new Staff(0, codigoRol, nombre, apellido);
                resultado = db.insertarStaff(nuevoEmpleado);
            } else {
                Staff empleadoActualizado = new Staff(staffSeleccionado.getId(), codigoRol, nombre, apellido);
                resultado = db.actualizarStaff(empleadoActualizado);
            }

            if (resultado > 0) {
                cargarTblStaff();
                cargarCombosOrden();
                limpiarStaff();
                mostrarAlerta("Empleado guardado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el empleado: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarStaff() {
        Staff seleccionado = (staffSeleccionado != null)
                ? staffSeleccionado
                : tblStaff.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Seleccione un empleado de la tabla para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarStaff(seleccionado.getId());

            if (filasEliminadas > 0) {
                cargarTblStaff();
                cargarCombosOrden();
                limpiarStaff();
                mostrarAlerta("Empleado eliminado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se puede eliminar el empleado (puede tener órdenes asignadas): " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiarStaff() {
        staffSeleccionado = null;
        txtStaffNombre.clear();
        txtStaffApellido.clear();
        cbStaffRol.setValue(null);
        tblStaff.getSelectionModel().clearSelection();
    }

    private void seleccionarStaff(Staff empleado) {
        staffSeleccionado = empleado;

        if (empleado == null) {
            return;
        }

        txtStaffNombre.setText(empleado.getNombre() != null ? empleado.getNombre() : "");
        txtStaffApellido.setText(empleado.getApellidos() != null ? empleado.getApellidos() : "");
        cbStaffRol.setValue(empleado.getCodigoRol());    }

    @FXML
    private void guardarRol() {
        try {
            String codigo = txtRolCodigo.getText().trim();
            String descripcion = txtRolDescripcion.getText().trim();

            if (codigo.isEmpty()) {
                mostrarAlerta("Debe ingresar el código del rol", "Dato requerido", Alert.AlertType.WARNING);
                txtRolCodigo.requestFocus();
                return;
            }
            if (codigo.length() > 10) {
                mostrarAlerta("El código del rol no puede exceder 10 caracteres", "Dato no válido", Alert.AlertType.WARNING);
                txtRolCodigo.requestFocus();
                return;
            }
            if (descripcion.isEmpty()) {
                mostrarAlerta("Debe ingresar la descripción del rol", "Dato requerido", Alert.AlertType.WARNING);
                txtRolDescripcion.requestFocus();
                return;
            }

            StaffRol nuevoRol = new StaffRol(codigo, descripcion);
            ConexionDB db = new ConexionDB();
            int filasInsertadas = db.insertarRol(nuevoRol);

            if (filasInsertadas > 0) {
                cargarTblRoles();
                cargarCombosStaff();
                cbStaffRol.setValue(codigo);
                txtRolCodigo.clear();
                txtRolDescripcion.clear();
                mostrarAlerta("Rol agregado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el rol: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarRol() {
        StaffRol seleccionado = tblRoles.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Seleccione un rol de la tabla para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarRol(seleccionado.getCodigo());

            if (filasEliminadas > 0) {
                cargarTblRoles();
                cargarCombosStaff();
                txtRolCodigo.clear();
                txtRolDescripcion.clear();
                tblRoles.getSelectionModel().clearSelection();
                mostrarAlerta("Rol eliminado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se puede eliminar el rol (puede tener empleados asignados): " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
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

    private void cargarCombosMenu() {
        ConexionDB db = new ConexionDB();
        try {
            ObservableList<Integer> idsMenus = FXCollections.observableArrayList(db.getIdsMenus());
            cbMenuSeleccionado.setItems(idsMenus);
            cbPlatilloMenu.setItems(idsMenus);
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los menús", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void guardarMenu() {
        try {
            if (dpMenuFecha.getValue() == null) {
                mostrarAlerta("Debe seleccionar una fecha para el menú", "Dato requerido", Alert.AlertType.WARNING);
                dpMenuFecha.requestFocus();
                return;
            }

            Timestamp fechaMenu = Timestamp.valueOf(dpMenuFecha.getValue().atTime(java.time.LocalTime.now()));
            Menu nuevoMenu = new Menu(0, fechaMenu);

            ConexionDB db = new ConexionDB();
            int filasInsertadas = db.insertarMenu(nuevoMenu);

            if (filasInsertadas > 0) {
                cargarCombosMenu();
                dpMenuFecha.setValue(null);
                mostrarAlerta("Menú creado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al crear el menú: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void guardarPlatillo() {
        try {
            String descripcion = txtPlatilloDescripcion.getText().trim();
            String precioTexto = txtPlatilloPrecio.getText().trim();
            Integer idMenu = cbPlatilloMenu.getValue();

            if (descripcion.isEmpty()) {
                mostrarAlerta("Debe ingresar la descripción del platillo", "Dato requerido", Alert.AlertType.WARNING);
                txtPlatilloDescripcion.requestFocus();
                return;
            }
            if (precioTexto.isEmpty()) {
                mostrarAlerta("Debe ingresar el precio del platillo", "Dato requerido", Alert.AlertType.WARNING);
                txtPlatilloPrecio.requestFocus();
                return;
            }
            if (idMenu == null) {
                mostrarAlerta("Debe seleccionar el menú al que pertenece el platillo", "Dato requerido", Alert.AlertType.WARNING);
                cbPlatilloMenu.requestFocus();
                return;
            }

            double precio = Double.parseDouble(precioTexto);
            if (precio <= 0) { // CHECK (menu_item_price > 0)
                mostrarAlerta("El precio debe ser mayor a 0", "Dato no válido", Alert.AlertType.WARNING);
                txtPlatilloPrecio.requestFocus();
                return;
            }

            ConexionDB db = new ConexionDB();
            int resultado;

            if (platilloSeleccionado == null) {
                Platillo nuevoPlatillo = new Platillo(0, descripcion, precio, idMenu);
                resultado = db.insertarPlatillo(nuevoPlatillo);
            } else {
                Platillo platilloActualizado = new Platillo(platilloSeleccionado.getId(), descripcion, precio, idMenu);
                resultado = db.actualizarPlatillo(platilloActualizado);
            }

            if (resultado > 0) {
                cargarTblPlatillos();
                cargarCombosOrden();
                limpiarPlatillo();
                mostrarAlerta("Platillo guardado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("El precio debe ser un valor numérico válido", "Dato no válido", Alert.AlertType.WARNING);
            txtPlatilloPrecio.requestFocus();
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el platillo: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarPlatillo() {
        Platillo seleccionado = (platilloSeleccionado != null)
                ? platilloSeleccionado
                : tblPlatillos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Seleccione un platillo de la tabla para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarPlatillo(seleccionado.getId());

            if (filasEliminadas > 0) {
                cargarTblPlatillos();
                cargarCombosOrden();
                limpiarPlatillo();
                mostrarAlerta("Platillo eliminado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se puede eliminar el platillo (puede estar en órdenes o recetas): " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiarPlatillo() {
        platilloSeleccionado = null;
        txtPlatilloDescripcion.clear();
        txtPlatilloPrecio.clear();
        cbPlatilloMenu.setValue(null);
        tblPlatillos.getSelectionModel().clearSelection();    }

    private void seleccionarPlatillo(Platillo platillo) {
        platilloSeleccionado = platillo;

        if (platillo == null) {
            return;
        }

        txtPlatilloDescripcion.setText(platillo.getDescripcion() != null ? platillo.getDescripcion() : "");
        txtPlatilloPrecio.setText(platillo.getPrecio() != null ? String.valueOf(platillo.getPrecio()) : "");
        cbPlatilloMenu.setValue(platillo.getIdMenu());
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

    private void cargarCombosIngredientes() {
        ConexionDB db = new ConexionDB();
        try {
            cbIngredienteTipo.setItems(FXCollections.observableArrayList(db.getCodigosTiposIngredientes()));
            cbRecetaPlatillo.setItems(FXCollections.observableArrayList(db.getIdsPlatillos()));
            cbRecetaIngrediente.setItems(FXCollections.observableArrayList(db.getIdsIngredientes()));
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los catálogos de ingredientes y recetas", "Error al cargar datos", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void guardarIngrediente() {
        try {
            String nombre = txtIngredienteNombre.getText().trim();
            String codigoTipo = cbIngredienteTipo.getValue();

            if (nombre.isEmpty()) {
                mostrarAlerta("Debe ingresar el nombre del ingrediente", "Dato requerido", Alert.AlertType.WARNING);
                txtIngredienteNombre.requestFocus();
                return;
            }
            if (codigoTipo == null || codigoTipo.isBlank()) {
                mostrarAlerta("Debe seleccionar un tipo de ingrediente", "Dato requerido", Alert.AlertType.WARNING);
                cbIngredienteTipo.requestFocus();
                return;
            }

            ConexionDB db = new ConexionDB();
            int resultado;

            if (ingredienteSeleccionado == null) {
                Ingrediente nuevo = new Ingrediente(0, codigoTipo, nombre);
                resultado = db.insertarIngrediente(nuevo);
            } else {
                Ingrediente actualizado = new Ingrediente(ingredienteSeleccionado.getId(), codigoTipo, nombre);
                resultado = db.actualizarIngrediente(actualizado);
            }

            if (resultado > 0) {
                cargarTblIngredientes();
                cargarCombosIngredientes();
                ingredienteSeleccionado = null;
                txtIngredienteNombre.clear();
                cbIngredienteTipo.setValue(null);
                tblIngredientes.getSelectionModel().clearSelection();
                mostrarAlerta("Ingrediente guardado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el ingrediente: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarIngrediente() {
        Ingrediente seleccionado = (ingredienteSeleccionado != null)
                ? ingredienteSeleccionado
                : tblIngredientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Seleccione un ingrediente de la tabla para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarIngrediente(seleccionado.getId());

            if (filasEliminadas > 0) {
                cargarTblIngredientes();
                cargarCombosIngredientes();
                ingredienteSeleccionado = null;
                txtIngredienteNombre.clear();
                cbIngredienteTipo.setValue(null);
                tblIngredientes.getSelectionModel().clearSelection();
                mostrarAlerta("Ingrediente eliminado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se puede eliminar el ingrediente (puede estar en recetas): " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    private void seleccionarIngrediente(Ingrediente ingrediente) {
        ingredienteSeleccionado = ingrediente;

        if (ingrediente == null) {
            return;
        }

        txtIngredienteNombre.setText(ingrediente.getNombre() != null ? ingrediente.getNombre() : "");
        cbIngredienteTipo.setValue(ingrediente.getCodigoTipo());    }

    @FXML
    private void guardarIngredienteTipo() {
        try {
            String codigo = txtIngredienteTipoCodigo.getText().trim();
            String descripcion = txtIngredienteTipoDescripcion.getText().trim();

            if (codigo.isEmpty()) {
                mostrarAlerta("Debe ingresar el código del tipo de ingrediente", "Dato requerido", Alert.AlertType.WARNING);
                txtIngredienteTipoCodigo.requestFocus();
                return;
            }
            if (codigo.length() > 10) {
                mostrarAlerta("El código no puede exceder 10 caracteres", "Dato no válido", Alert.AlertType.WARNING);
                txtIngredienteTipoCodigo.requestFocus();
                return;
            }
            if (descripcion.isEmpty()) {
                mostrarAlerta("Debe ingresar la descripción del tipo de ingrediente", "Dato requerido", Alert.AlertType.WARNING);
                txtIngredienteTipoDescripcion.requestFocus();
                return;
            }

            ConexionDB db = new ConexionDB();
            int resultado;

            if (tipoIngredienteSeleccionado == null) {
                TipoIngrediente nuevo = new TipoIngrediente(codigo, descripcion);
                resultado = db.insertarTipoIngrediente(nuevo);
            } else {
                TipoIngrediente actualizado = new TipoIngrediente(tipoIngredienteSeleccionado.getCodigo(), descripcion);
                resultado = db.actualizarTipoIngrediente(actualizado);
            }

            if (resultado > 0) {
                cargarTblTipoIngredientes();
                cargarCombosIngredientes();
                tipoIngredienteSeleccionado = null;
                txtIngredienteTipoCodigo.clear();
                txtIngredienteTipoCodigo.setDisable(false);
                txtIngredienteTipoDescripcion.clear();
                tblIngredienteTipo.getSelectionModel().clearSelection();
                mostrarAlerta("Tipo de ingrediente guardado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el tipo de ingrediente: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarIngredienteTipo() {
        TipoIngrediente seleccionado = (tipoIngredienteSeleccionado != null)
                ? tipoIngredienteSeleccionado
                : tblIngredienteTipo.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Seleccione un tipo de ingrediente para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarTipoIngrediente(seleccionado.getCodigo());

            if (filasEliminadas > 0) {
                cargarTblTipoIngredientes();
                cargarCombosIngredientes();
                tipoIngredienteSeleccionado = null;
                txtIngredienteTipoCodigo.clear();
                txtIngredienteTipoCodigo.setDisable(false);
                txtIngredienteTipoDescripcion.clear();
                tblIngredienteTipo.getSelectionModel().clearSelection();
                mostrarAlerta("Tipo de ingrediente eliminado correctamente", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se puede eliminar el tipo (puede tener ingredientes asociados): " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }


    @FXML
    private void guardarReceta() {
        try {
            Integer idPlatillo = cbRecetaPlatillo.getValue();
            Integer idIngrediente = cbRecetaIngrediente.getValue();
            String cantidadTexto = txtRecetaCantidad.getText().trim();

            if (idPlatillo == null) {
                mostrarAlerta("Debe seleccionar un platillo", "Dato requerido", Alert.AlertType.WARNING);
                cbRecetaPlatillo.requestFocus();
                return;
            }
            if (idIngrediente == null) {
                mostrarAlerta("Debe seleccionar un ingrediente", "Dato requerido", Alert.AlertType.WARNING);
                cbRecetaIngrediente.requestFocus();
                return;
            }
            if (cantidadTexto.isEmpty()) {
                mostrarAlerta("Debe ingresar la cantidad", "Dato requerido", Alert.AlertType.WARNING);
                txtRecetaCantidad.requestFocus();
                return;
            }

            double cantidad = Double.parseDouble(cantidadTexto);
            if (cantidad <= 0) { // CHECK (item_quantity > 0)
                mostrarAlerta("La cantidad debe ser mayor a 0", "Dato no válido", Alert.AlertType.WARNING);
                txtRecetaCantidad.requestFocus();
                return;
            }

            Receta nuevaReceta = new Receta(0, idPlatillo, idIngrediente, cantidad);
            ConexionDB db = new ConexionDB();
            int filasInsertadas = db.insertarReceta(nuevaReceta);

            if (filasInsertadas > 0) {
                cargarTblRecetas();
                cbRecetaPlatillo.setValue(null);
                cbRecetaIngrediente.setValue(null);
                txtRecetaCantidad.clear();
                mostrarAlerta("Ingrediente agregado a la receta", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("La cantidad debe ser un valor numérico válido", "Dato no válido", Alert.AlertType.WARNING);
            txtRecetaCantidad.requestFocus();
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al agregar ingrediente a la receta: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
    }

    private void seleccionarTipoIngrediente(TipoIngrediente tipo) {
        tipoIngredienteSeleccionado = tipo;

        if (tipo == null) {
            return;
        }

        txtIngredienteTipoCodigo.setText(tipo.getCodigo());
        txtIngredienteTipoCodigo.setDisable(true);
        txtIngredienteTipoDescripcion.setText(tipo.getDescripcion() != null ? tipo.getDescripcion() : "");
    }

    @FXML
    private void eliminarReceta() {
        Receta seleccionada = tblReceta.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta("Seleccione un registro de receta para eliminar", "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        try {
            ConexionDB db = new ConexionDB();
            int filasEliminadas = db.eliminarReceta(seleccionada.getId());
            if (filasEliminadas > 0) {
                cargarTblRecetas();
                mostrarAlerta("Registro de receta eliminado", "Operación exitosa", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al eliminar el registro de receta: " + e.getMessage(), "Error SQL", Alert.AlertType.ERROR);
        }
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

        cargarCombosOrden();
        cargarCombosReservacion();
        cargarCombosStaff();
        cargarCombosMenu();
        cargarCombosIngredientes();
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
    @FXML
    private Button btnInformeReservaciones;
    @FXML
    private Button btnInformeClientes;
    @FXML
    private Button btnInformeStaff;

    @FXML
    private void generarInformeReservaciones() {
        try {
            ConexionDB db = new ConexionDB();
            File archivo = ExportadorInformes.exportarReservaciones(db);
            mostrarAlerta("Informe de reservaciones generado en:\n" + archivo.getAbsolutePath(),
                    "Informe generado", Alert.AlertType.INFORMATION);
        } catch (SQLException | IOException e) {
            e.printStackTrace();
            mostrarAlerta("Error al generar el informe de reservaciones: " + e.getMessage(),
                    "Error al exportar", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void generarInformeClientes() {
        try {
            ConexionDB db = new ConexionDB();
            File archivo = ExportadorInformes.exportarClientes(db);
            mostrarAlerta("Informe de clientes generado en:\n" + archivo.getAbsolutePath(),
                    "Informe generado", Alert.AlertType.INFORMATION);
        } catch (SQLException | IOException e) {
            e.printStackTrace();
            mostrarAlerta("Error al generar el informe de clientes: " + e.getMessage(),
                    "Error al exportar", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void generarInformeStaff() {
        try {
            ConexionDB db = new ConexionDB();
            File archivo = ExportadorInformes.exportarStaff(db);
            mostrarAlerta("Informe de staff generado en:\n" + archivo.getAbsolutePath(),
                    "Informe generado", Alert.AlertType.INFORMATION);
        } catch (SQLException | IOException e) {
            e.printStackTrace();
            mostrarAlerta("Error al generar el informe de staff: " + e.getMessage(),
                    "Error al exportar", Alert.AlertType.ERROR);
        }
    }
}