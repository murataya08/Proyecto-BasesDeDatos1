package com.example.restaurantconceptual;

import javax.management.relation.Role;
import java.sql.*;
import java.util.ArrayList;

public class ConexionDB {

    private static String url;
    private static String usuario;
    private static String password;

    private ArrayList<Orden> ordenes;
    private ArrayList<DetalleOrden> detallesOrdenes;
    private ArrayList<Reservacion> reservaciones;
    private ArrayList<Mesa> mesas;
    private ArrayList<Cliente> clientes;
    private ArrayList<Staff> staff;
    private ArrayList<StaffRol> roles;
    private ArrayList<Platillo> platillos;
    private ArrayList<Ingrediente> ingredientes;
    private ArrayList<TipoIngrediente> tiposIngredientes;
    private ArrayList<Receta> recetas;



    public static void configurar(String u, String user, String p) {
        url = u;
        usuario = user;
        password = p;
    }


    public static Connection abrirConexion() {
        try {
            DriverManager.setLoginTimeout(10); //espera maximo 10 segundos
            return DriverManager.getConnection(url, usuario, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    public ArrayList<Orden> getOrdenes() throws SQLException {
        ordenes = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM customer_order ORDER BY order_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("order_id");
                int idStaff = rs.getInt("staff_id");
                int numeroMesa = rs.getInt("table_number");
                Timestamp fechaHora = rs.getTimestamp("order_date_time");
                String estado = rs.getString("status");

                ordenes.add(new Orden(id, idStaff, numeroMesa, fechaHora, estado));
            }
        }
        return ordenes;
    }

    public ArrayList<DetalleOrden> getDetallesOrdenes(int idOrden) throws SQLException {
        detallesOrdenes = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM order_menu_item WHERE order_id = "+idOrden+" ORDER BY order_menu_item_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("order_menu_item_id");
                int idPlatillo = rs.getInt("order_menu_item_id");
                int cantidad = rs.getInt("order_menu_item_quantity");
                String comentarios = rs.getString("order_menu_item_comments");

                detallesOrdenes.add(new DetalleOrden(id, idPlatillo, idOrden, cantidad, comentarios));
            }
        }
        return detallesOrdenes;
    }

    public int insertarOrden(Orden orden) throws SQLException {
        String sql = "INSERT INTO customer_order (staff_id, table_number, order_date_time, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orden.getIdStaff());
            ps.setInt(2, orden.getNumeroMesa());
            ps.setTimestamp(3, orden.getFechaHora());
            ps.setString(4, orden.getEstado());
            return ps.executeUpdate();
        }
    }

    public ArrayList<Orden> filtrarOrdenes(Integer numeroMesa, Integer idStaff, String estado) throws SQLException {
        ordenes = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM customer_order WHERE 1=1");
        if (numeroMesa != null) {
            query.append(" AND table_number = ?");
        }
        if (idStaff != null) {
            query.append(" AND staff_id = ?");
        }
        if (estado != null && !estado.isBlank()) {
            query.append(" AND status = ?");
        }
        query.append(" ORDER BY order_id");

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query.toString())) {
            int idx = 1;
            if (numeroMesa != null) {
                ps.setInt(idx++, numeroMesa);
            }
            if (idStaff != null) {
                ps.setInt(idx++, idStaff);
            }
            if (estado != null && !estado.isBlank()) {
                ps.setString(idx++, estado);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ordenes.add(new Orden(
                            rs.getInt("order_id"),
                            rs.getInt("staff_id"),
                            rs.getInt("table_number"),
                            rs.getTimestamp("order_date_time"),
                            rs.getString("status")
                    ));
                }
            }
        }
        return ordenes;
    }

    public int insertarDetalleOrden(DetalleOrden detalle) throws SQLException {
        String sql = "INSERT INTO order_menu_item (menu_item_id, order_id, order_menu_item_quantity, order_menu_item_comments) VALUES (?, ?, ?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, detalle.getIdPlatillo());
            ps.setInt(2, detalle.getIdOrden());
            ps.setInt(3, detalle.getCantidad());
            ps.setString(4, detalle.getComentarios());
            return ps.executeUpdate();
        }
    }

    public int eliminarDetalleOrden(int idDetalleOrden) throws SQLException {
        String sql = "DELETE FROM order_menu_item WHERE order_menu_item_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDetalleOrden);
            return ps.executeUpdate();
        }
    }

    public ArrayList<Integer> getNumerosMesa() throws SQLException {
        ArrayList<Integer> numeros = new ArrayList<>();
        String query = "SELECT table_number FROM restaurant_table ORDER BY table_number";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                numeros.add(rs.getInt("table_number"));
            }
        }
        return numeros;
    }

    public ArrayList<Integer> getIdsStaff() throws SQLException {
        ArrayList<Integer> ids = new ArrayList<>();
        String query = "SELECT staff_id FROM staff ORDER BY staff_id";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("staff_id"));
            }
        }
        return ids;
    }

    public ArrayList<Integer> getIdsPlatillos() throws SQLException {
        ArrayList<Integer> ids = new ArrayList<>();
        String query = "SELECT menu_item_id FROM menu_item ORDER BY menu_item_id";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("menu_item_id"));
            }
        }
        return ids;
    }

    public int actualizarOrden(Orden orden) throws SQLException {
        String sql = "UPDATE customer_order SET staff_id = ?, table_number = ?, order_date_time = ?, status = ? WHERE order_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orden.getIdStaff());
            ps.setInt(2, orden.getNumeroMesa());
            ps.setTimestamp(3, orden.getFechaHora());
            ps.setString(4, orden.getEstado());
            ps.setInt(5, orden.getId());
            return ps.executeUpdate();
        }
    }

    public ArrayList<Reservacion> getReservaciones() throws SQLException {
        reservaciones = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM booking ORDER BY booking_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("booking_id");
                Timestamp fechaReservacion = rs.getTimestamp("date_of_booking");
                int cantidadPersonas = rs.getInt("number_in_party");
                int numeroMesa = rs.getInt("table_number");
                int idCliente = rs.getInt("customer_id");

                reservaciones.add(new Reservacion(id, fechaReservacion, cantidadPersonas, numeroMesa, idCliente));
            }
        }
        return reservaciones;
    }

    public ArrayList<Integer> getIdsClientes() throws SQLException {
        ArrayList<Integer> ids = new ArrayList<>();
        String query = "SELECT customer_id FROM customer ORDER BY customer_id";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("customer_id"));
            }
        }
        return ids;
    }

    public int insertarReservacion(Reservacion reservacion) throws SQLException {
        String sql = "INSERT INTO booking (date_of_booking, number_in_party, table_number, customer_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, reservacion.getFechaReservacion());
            ps.setInt(2, reservacion.getCantidadPersonas());
            ps.setInt(3, reservacion.getNumeroMesa());
            ps.setInt(4, reservacion.getIdCliente());
            return ps.executeUpdate();
        }
    }

    public int actualizarReservacion(Reservacion reservacion) throws SQLException {
        String sql = "UPDATE booking SET date_of_booking = ?, number_in_party = ?, table_number = ?, customer_id = ? WHERE booking_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, reservacion.getFechaReservacion());
            ps.setInt(2, reservacion.getCantidadPersonas());
            ps.setInt(3, reservacion.getNumeroMesa());
            ps.setInt(4, reservacion.getIdCliente());
            ps.setInt(5, reservacion.getId());
            return ps.executeUpdate();
        }
    }

    public int eliminarReservacion(int idReservacion) throws SQLException {
        String sql = "DELETE FROM booking WHERE booking_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idReservacion);
            return ps.executeUpdate();
        }
    }

    public ArrayList<Mesa> getMesas() throws SQLException {
        mesas = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM restaurant_table ORDER BY table_number";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int numero = rs.getInt("table_number");
                String detalles = rs.getString("table_details");

                mesas.add(new Mesa(numero, detalles));
            }
        }
        return mesas;
    }

    public int insertarMesa(Mesa mesa) throws SQLException {
        String sql = "INSERT INTO restaurant_table (table_number, table_details) VALUES (?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, mesa.getNumero());
            ps.setString(2, mesa.getDetalles());
            return ps.executeUpdate();
        }
    }

    public int actualizarMesa(Mesa mesa) throws SQLException {
        String sql = "UPDATE restaurant_table SET table_details = ? WHERE table_number = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mesa.getDetalles());
            ps.setInt(2, mesa.getNumero());
            return ps.executeUpdate();
        }
    }

    public int eliminarMesa(int numeroMesa) throws SQLException {
        String sql = "DELETE FROM restaurant_table WHERE table_number = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numeroMesa);
            return ps.executeUpdate();
        }
    }

    public ArrayList<Cliente> getClientes() throws SQLException {
        clientes = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM customer ORDER BY customer_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("customer_id");
                String nombre = rs.getString("customer_first_name");
                String apellidos = rs.getString("customer_surname");
                String phoneNumber = rs.getString("phone_number");
                String cellphoneNumber = rs.getString("cellphone_number");
                String email = rs.getString("email_address");
                String clienteDetalles = rs.getString("other_customer_details");

                clientes.add(new Cliente(id, nombre, apellidos, phoneNumber, cellphoneNumber, email, clienteDetalles));
            }
        }
        return clientes;
    }

    public int insertarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO customer (customer_first_name, customer_surname, phone_number, cellphone_number, email_address, other_customer_details) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getPhoneNumber());
            ps.setString(4, cliente.getCellphoneNumber());
            ps.setString(5, cliente.getEmail());
            ps.setString(6, cliente.getClienteDetalles());
            return ps.executeUpdate();
        }
    }

    public int actualizarCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE customer SET customer_first_name = ?, customer_surname = ?, phone_number = ?, cellphone_number = ?, email_address = ?, other_customer_details = ? WHERE customer_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getPhoneNumber());
            ps.setString(4, cliente.getCellphoneNumber());
            ps.setString(5, cliente.getEmail());
            ps.setString(6, cliente.getClienteDetalles());
            ps.setInt(7, cliente.getId());
            return ps.executeUpdate();
        }
    }

    public int eliminarCliente(int idCliente) throws SQLException {
        String sql = "DELETE FROM customer WHERE customer_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            return ps.executeUpdate();
        }
    }

    public ArrayList<Staff> getStaff() throws SQLException {
        staff = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM staff ORDER BY staff_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("staff_id");
                String codigoRol = rs.getString("staff_role_code");
                String nombre = rs.getString("staff_first_name");
                String apellidos = rs.getString("staff_last_name");

                staff.add(new Staff(id, codigoRol, nombre, apellidos));
            }
        }
        return staff;
    }
    public ArrayList<StaffRol> getRoles() throws SQLException {
        roles = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM staff_role ORDER BY staff_role_code";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                String codigo = rs.getString("staff_role_code");
                String descripcion = rs.getString("staff_role_description");

                roles.add(new StaffRol(codigo, descripcion));
            }
        }
        return roles;
    }

    public ArrayList<String> getCodigosRoles() throws SQLException {
        ArrayList<String> codigos = new ArrayList<>();
        String query = "SELECT staff_role_code FROM staff_role ORDER BY staff_role_code";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                codigos.add(rs.getString("staff_role_code"));
            }
        }
        return codigos;
    }

    public int insertarStaff(Staff empleado) throws SQLException {
        String sql = "INSERT INTO staff (staff_role_code, staff_first_name, staff_last_name) VALUES (?, ?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empleado.getCodigoRol());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getApellidos());
            return ps.executeUpdate();
        }
    }

    public int actualizarStaff(Staff empleado) throws SQLException {
        String sql = "UPDATE staff SET staff_role_code = ?, staff_first_name = ?, staff_last_name = ? WHERE staff_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empleado.getCodigoRol());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getApellidos());
            ps.setInt(4, empleado.getId());
            return ps.executeUpdate();
        }
    }

    public int eliminarStaff(int idStaff) throws SQLException {
        String sql = "DELETE FROM staff WHERE staff_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idStaff);
            return ps.executeUpdate();
        }
    }

    public int insertarRol(StaffRol rol) throws SQLException {
        String sql = "INSERT INTO staff_role (staff_role_code, staff_role_description) VALUES (?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rol.getCodigo());
            ps.setString(2, rol.getDescripcion());
            return ps.executeUpdate();
        }
    }

    public int eliminarRol(String codigoRol) throws SQLException {
        String sql = "DELETE FROM staff_role WHERE staff_role_code = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoRol);
            return ps.executeUpdate();
        }
    }

    public ArrayList<Platillo> getPlatillos() throws SQLException {
        platillos = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM menu_item ORDER BY menu_item_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("menu_item_id");
                String descripcion = rs.getString("menu_item_description");
                Double precio = rs.getDouble("menu_item_price");
                int idMenu = rs.getInt("menu_id");

                platillos.add(new Platillo(id, descripcion, precio, idMenu));
            }
        }
        return platillos;
    }

    public ArrayList<Integer> getIdsMenus() throws SQLException {
        ArrayList<Integer> ids = new ArrayList<>();
        String query = "SELECT menu_id FROM menu ORDER BY menu_id";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("menu_id"));
            }
        }
        return ids;
    }

    public int insertarMenu(Menu menu) throws SQLException {
        String sql = "INSERT INTO menu (date_of_menu) VALUES (?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, menu.getFechaCreacion());
            return ps.executeUpdate();
        }
    }

    public int insertarPlatillo(Platillo platillo) throws SQLException {
        String sql = "INSERT INTO menu_item (menu_item_description, menu_item_price, menu_id) VALUES (?, ?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, platillo.getDescripcion());
            ps.setDouble(2, platillo.getPrecio());
            ps.setInt(3, platillo.getIdMenu());
            return ps.executeUpdate();
        }
    }

    public int actualizarPlatillo(Platillo platillo) throws SQLException {
        String sql = "UPDATE menu_item SET menu_item_description = ?, menu_item_price = ?, menu_id = ? WHERE menu_item_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, platillo.getDescripcion());
            ps.setDouble(2, platillo.getPrecio());
            ps.setInt(3, platillo.getIdMenu());
            ps.setInt(4, platillo.getId());
            return ps.executeUpdate();
        }
    }

    public int eliminarPlatillo(int idPlatillo) throws SQLException {
        String sql = "DELETE FROM menu_item WHERE menu_item_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPlatillo);
            return ps.executeUpdate();
        }
    }

    public ArrayList<Ingrediente> getIngredientes() throws SQLException {
        ingredientes = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM ingredients ORDER BY ingredient_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("ingredient_id");
                String codigoTipo = rs.getString("ingredient_type_code");
                String nombre = rs.getString("ingredient_name");

                ingredientes.add(new Ingrediente(id, codigoTipo, nombre));
            }
        }
        return ingredientes;
    }

    public ArrayList<TipoIngrediente> getTiposIngredientes() throws SQLException {
        tiposIngredientes = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM ingredient_type ORDER BY ingredient_type_code";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                String codigo = rs.getString("ingredient_type_code");
                String descripcion = rs.getString("ingredient_type_description");

                tiposIngredientes.add(new TipoIngrediente(codigo, descripcion));
            }
        }
        return tiposIngredientes;
    }

    public ArrayList<Receta> getRecetas() throws SQLException {
        recetas = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM menu_item_ingredient ORDER BY menu_item_ingredient_id";

        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { //Recorre cada línea del ResultSet hasta encontrar una vacía
                int id = rs.getInt("menu_item_ingredient_id");
                int idPlatillo = rs.getInt("menu_item_id");
                int idIngrediente = rs.getInt("ingredient_id");
                Double cantidad = rs.getDouble("item_quantity");

                recetas.add(new Receta(id, idPlatillo, idIngrediente, cantidad));
            }
        }
        return recetas;
    }

    public ArrayList<String> getCodigosTiposIngredientes() throws SQLException {
        ArrayList<String> codigos = new ArrayList<>();
        String query = "SELECT ingredient_type_code FROM ingredient_type ORDER BY ingredient_type_code";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                codigos.add(rs.getString("ingredient_type_code"));
            }
        }
        return codigos;
    }

    public ArrayList<Integer> getIdsIngredientes() throws SQLException {
        ArrayList<Integer> ids = new ArrayList<>();
        String query = "SELECT ingredient_id FROM ingredients ORDER BY ingredient_id";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("ingredient_id"));
            }
        }
        return ids;
    }

    public int insertarIngrediente(Ingrediente ingrediente) throws SQLException {
        String sql = "INSERT INTO ingredients (ingredient_type_code, ingredient_name) VALUES (?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ingrediente.getCodigoTipo());
            ps.setString(2, ingrediente.getNombre());
            return ps.executeUpdate();
        }
    }

    public int actualizarIngrediente(Ingrediente ingrediente) throws SQLException {
        String sql = "UPDATE ingredients SET ingredient_type_code = ?, ingredient_name = ? WHERE ingredient_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ingrediente.getCodigoTipo());
            ps.setString(2, ingrediente.getNombre());
            ps.setInt(3, ingrediente.getId());
            return ps.executeUpdate();
        }
    }

    public int eliminarIngrediente(int idIngrediente) throws SQLException {
        String sql = "DELETE FROM ingredients WHERE ingredient_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idIngrediente);
            return ps.executeUpdate();
        }
    }

    public int insertarTipoIngrediente(TipoIngrediente tipo) throws SQLException {
        String sql = "INSERT INTO ingredient_type (ingredient_type_code, ingredient_type_description) VALUES (?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipo.getCodigo());
            ps.setString(2, tipo.getDescripcion());
            return ps.executeUpdate();
        }
    }

    public int actualizarTipoIngrediente(TipoIngrediente tipo) throws SQLException {
        String sql = "UPDATE ingredient_type SET ingredient_type_description = ? WHERE ingredient_type_code = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipo.getDescripcion());
            ps.setString(2, tipo.getCodigo());
            return ps.executeUpdate();
        }
    }

    public int eliminarTipoIngrediente(String codigoTipo) throws SQLException {
        String sql = "DELETE FROM ingredient_type WHERE ingredient_type_code = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoTipo);
            return ps.executeUpdate();
        }
    }

    public int insertarReceta(Receta receta) throws SQLException {
        String sql = "INSERT INTO menu_item_ingredient (menu_item_id, ingredient_id, item_quantity) VALUES (?, ?, ?)";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, receta.getIdPlatillo());
            ps.setInt(2, receta.getIdIngrediente());
            ps.setDouble(3, receta.getCantidad());
            return ps.executeUpdate();
        }
    }

    public int eliminarReceta(int idReceta) throws SQLException {
        String sql = "DELETE FROM menu_item_ingredient WHERE menu_item_ingredient_id = ?";
        try (Connection conn = abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idReceta);
            return ps.executeUpdate();
        }
    }


}