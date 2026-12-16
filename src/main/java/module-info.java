module cl.empresa.frutapackett {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.empresa.frutapackett to javafx.fxml;
    opens cl.empresa.frutapackett.controller to javafx.fxml;
    opens cl.empresa.frutapackett.model to javafx.base;

    exports cl.empresa.frutapackett;
}