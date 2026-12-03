module com.example.restaurantconceptual {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.desktop;

    opens com.example.restaurantconceptual to javafx.fxml;
    exports com.example.restaurantconceptual;
}