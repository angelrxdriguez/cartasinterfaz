module com.cartas.cartasinterfaz {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.mysql.cj;

    opens com.cartas.cartasinterfaz to javafx.fxml;
    exports com.cartas.cartasinterfaz;
}