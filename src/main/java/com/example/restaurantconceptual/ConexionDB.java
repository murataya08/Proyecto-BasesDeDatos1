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
        String query = "SELECT * FROM customer_order";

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
        String query = "SELECT * FROM order_menu_item WHERE order_id = "+idOrden;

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

    public ArrayList<Reservacion> getReservaciones() throws SQLException {
        reservaciones = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM booking";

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

    public ArrayList<Mesa> getMesas() throws SQLException {
        mesas = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM restaurant_table";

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

    public ArrayList<Cliente> getClientes() throws SQLException {
        clientes = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM customer";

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
    public ArrayList<Staff> getStaff() throws SQLException {
        staff = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM staff";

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
        String query = "SELECT * FROM staff_role";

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
    public ArrayList<Platillo> getPlatillos() throws SQLException {
        platillos = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM menu_item";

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
    public ArrayList<Ingrediente> getIngredientes() throws SQLException {
        ingredientes = new ArrayList<>();
        //Definir la consulta
        String query = "SELECT * FROM ingredients";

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
        String query = "SELECT * FROM ingredient_type";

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
        String query = "SELECT * FROM menu_item_ingredient";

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
}