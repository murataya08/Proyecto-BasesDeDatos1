package com.example.restaurantconceptual;

import java.sql.*;
import java.util.ArrayList;

public class ConexionDB {

    private static String url;
    private static String usuario;
    private static String password;

    private ArrayList<Orden> ordenes;
    private ArrayList<DetalleOrden> detallesOrdenes;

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
}