package com.example.restaurantconceptual;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

public class LoginController {

    private static final String urlPredeterminada = "jdbc:postgresql://localhost:5432/restaurant";

    @FXML
    private TextField urlTextfield;
    @FXML
    private TextField usuarioTextfield;
    @FXML
    private TextField passwordTextfield;

    @FXML
    private Label welcomeText;

    @FXML
    private void initialize() {
        urlTextfield.setText(urlPredeterminada);
    }


    @FXML
    public void ingresar() {
        String usuario = usuarioTextfield.getText() == null
                ? "" : usuarioTextfield.getText().trim();
        String password = passwordTextfield.getText() == null
                ? "" : passwordTextfield.getText();
        String url = urlTextfield.getText() == null
                ? "" : urlTextfield.getText().trim();

        if (usuario.isEmpty()) {
            mostrarAlerta("Datos incompletos", "Error", Alert.AlertType.ERROR);
            usuarioTextfield.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            mostrarAlerta("Datos incompletos", "Error", Alert.AlertType.ERROR);
            passwordTextfield.requestFocus();
            return;
        }
        if (url.isEmpty()) {
            mostrarAlerta("Datos incompletos", "Error", Alert.AlertType.ERROR);
            passwordTextfield.requestFocus();
            return;
        }
            ConexionDB.configurar(url, usuario, password);

            try (Connection conexion = ConexionDB.abrirConexion()) {

                if (conexion.isValid(2)) {

                    mostrarAlerta(
                            "Conexión establecida correctamente.",
                            "Conexión exitosa",
                            Alert.AlertType.INFORMATION

                    );
                    System.out.println("Conexion exitosa ");
                    System.out.println("Base de datos: " + conexion.getCatalog());

                    FXMLLoader loader = new FXMLLoader(
                            getClass().getResource("RestaurantApplication-view.fxml")
                    );

                    Scene scene = new Scene(loader.load());

                    Stage ventanaPrincipal = new Stage();
                    ventanaPrincipal.setTitle("Restaurant Conceptual - Equipo 08");
                    ventanaPrincipal.setScene(scene);
                    ventanaPrincipal.show();

                    Stage ventanaLogin = (Stage) welcomeText.getScene().getWindow();
                    ventanaLogin.close();
                }

            } catch (SQLException | IOException e) {

                mostrarAlerta(
                        "No se pudo conectar a PostgreSQL:\n" + e.getMessage(),
                        "Error de conexion",
                        Alert.AlertType.ERROR
                );
            }
        }


        private void mostrarAlerta (String mensaje, String titulo, Alert.AlertType tipo){
            Alert alerta = new Alert(tipo);
            alerta.setTitle(titulo);
            alerta.setHeaderText(null);
            alerta.setContentText(mensaje);
            Stage stage = null;

            if (welcomeText.getScene() != null) {
                stage = (Stage) welcomeText.getScene().getWindow();
            }

            if (stage != null) {
                alerta.initOwner(stage);

            }
            alerta.showAndWait();
        }
    }

