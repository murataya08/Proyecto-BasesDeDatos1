package com.example.restaurantconceptual;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;


public class RestaurantController {

    @FXML
    private TextField ordenesIdText;
    @FXML
    private TextField ordenesFechayhoraText;
    @FXML
    private TextField ordenesMesaText;
    @FXML
    private TextField ordenesStaffText;
    @FXML
    private ChoiceBox ordenesEstadoChoiceBox;
    @FXML
    private TableView tablaOrdenes;
    @FXML
    private Button ordenesActualizarBoton;
    @FXML
    private Button ordenesFiltrarBoton;
    @FXML
    private Button ordenesLimpiarBoton;

}
