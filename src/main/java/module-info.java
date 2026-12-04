module com.mycompany.farmaciaventas {
    requires javafx.controls;
    requires javafx.fxml;

    opens controlador to javafx.fxml;
    exports com.mycompany.farmaciaventas;
}
