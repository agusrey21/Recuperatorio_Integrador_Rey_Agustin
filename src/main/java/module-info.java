module com.mycompany.farmaciaventas {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.farmaciaventas to javafx.fxml;
    exports com.mycompany.farmaciaventas;
}
