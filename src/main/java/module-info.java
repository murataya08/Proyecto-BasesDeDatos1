module com.example.restaurantconceptual {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.sql;
    requires java.management;

    opens com.example.restaurantconceptual to javafx.fxml;
    exports com.example.restaurantconceptual;
}