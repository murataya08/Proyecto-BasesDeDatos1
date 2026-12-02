package com.example.restaurantconceptual;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static String url;
    private static String usuario;
    private static String password;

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

    public void cerrarConexion(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public boolean probarConexion() {
        Connection conn = abrirConexion();
        if (conn != null) {
            cerrarConexion(conn);
            return true;
        }
        return false;
    }
}