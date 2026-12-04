package com.example.restaurantconceptual;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;

public class ExportadorInformes {

    public static File exportarReservaciones(ConexionDB db) throws SQLException, IOException {
        ArrayList<Reservacion> lista = db.getReservaciones();
        StringBuilder sb = new StringBuilder();
        sb.append("INFORME DE RESERVACIONES\n");
        sb.append("============================================================\n");
        sb.append("ID | Cliente | Mesa | Fecha y Hora | Personas\n");
        sb.append("------------------------------------------------------------\n");
        int totalPersonas = 0;
        for (Reservacion r : lista) {
            sb.append(r.getId()).append(" | ")
                    .append(r.getIdCliente()).append(" | ")
                    .append(r.getNumeroMesa()).append(" | ")
                    .append(r.getFechaReservacion()).append(" | ")
                    .append(r.getCantidadPersonas()).append("\n");
            totalPersonas += r.getCantidadPersonas();
        }
        sb.append("------------------------------------------------------------\n");
        sb.append("Total reservaciones: ").append(lista.size()).append("\n");
        sb.append("Total personas: ").append(totalPersonas).append("\n");
        return escribirArchivo("informe_reservaciones.txt", sb.toString());
    }

    public static File exportarClientes(ConexionDB db) throws SQLException, IOException {
        ArrayList<Cliente> lista = db.getClientes();
        StringBuilder sb = new StringBuilder();
        sb.append("INFORME DE CLIENTES\n");
        sb.append("============================================================\n");
        sb.append("ID | Nombre | Apellido | Telefono | Celular | Correo | Detalles\n");
        sb.append("------------------------------------------------------------\n");
        for (Cliente c : lista) {
            sb.append(c.getId()).append(" | ")
                    .append(nuloSeguro(c.getNombre())).append(" | ")
                    .append(nuloSeguro(c.getApellidos())).append(" | ")
                    .append(nuloSeguro(c.getPhoneNumber())).append(" | ")
                    .append(nuloSeguro(c.getCellphoneNumber())).append(" | ")
                    .append(nuloSeguro(c.getEmail())).append(" | ")
                    .append(nuloSeguro(c.getClienteDetalles())).append("\n");
        }
        sb.append("------------------------------------------------------------\n");
        sb.append("Total clientes: ").append(lista.size()).append("\n");
        return escribirArchivo("informe_clientes.txt", sb.toString());
    }

    public static File exportarStaff(ConexionDB db) throws SQLException, IOException {
        ArrayList<Staff> lista = db.getStaff();
        StringBuilder sb = new StringBuilder();
        sb.append("INFORME DE PERSONAL (STAFF)\n");
        sb.append("============================================================\n");
        sb.append("ID | Nombre | Apellido | Rol\n");
        sb.append("------------------------------------------------------------\n");
        for (Staff s : lista) {
            sb.append(s.getId()).append(" | ")
                    .append(nuloSeguro(s.getNombre())).append(" | ")
                    .append(nuloSeguro(s.getApellidos())).append(" | ")
                    .append(nuloSeguro(s.getCodigoRol())).append("\n");
        }
        sb.append("------------------------------------------------------------\n");
        sb.append("Total empleados: ").append(lista.size()).append("\n");
        return escribirArchivo("informe_staff.txt", sb.toString());
    }

    private static File escribirArchivo(String nombreArchivo, String contenido) throws IOException {
        File carpeta = new File("docs/E11_Evidencia_Informes");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        File archivo = new File(carpeta, nombreArchivo);
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(archivo, StandardCharsets.UTF_8))) {
            bw.write(contenido);
        }
        return archivo;
    }

    private static String nuloSeguro(String valor) {
        return (valor == null || valor.isBlank()) ? "N/A" : valor;
    }
}