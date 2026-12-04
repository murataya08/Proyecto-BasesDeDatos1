package com.example.restaurantconceptual;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

public class LoginController {


    @FXML
    private TextField usuarioTextfield;
    @FXML
    private PasswordField passwordPasswordfield;

    @FXML
    private Label welcomeText;

    @FXML
    public void initialize(){
        usuarioTextfield.requestFocus();
        usuarioTextfield.setOnAction(e -> passwordPasswordfield.requestFocus());
        passwordPasswordfield.setOnAction(event -> ingresar());
    }
    @FXML
    public void ingresar() {
        String usuario = usuarioTextfield.getText() == null
                ? "" : usuarioTextfield.getText().trim();
        String password = passwordPasswordfield.getText() == null
                ? "" : passwordPasswordfield.getText();

        if (usuario.isEmpty()) {
            mostrarAlerta("Datos incompletos", "Error", Alert.AlertType.ERROR);
            usuarioTextfield.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            mostrarAlerta("Datos incompletos", "Error", Alert.AlertType.ERROR);
            passwordPasswordfield.requestFocus();
            return;
        }


            ConexionDB.configurar("jdbc:postgresql://localhost:5432/restaurant", usuario, password);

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

