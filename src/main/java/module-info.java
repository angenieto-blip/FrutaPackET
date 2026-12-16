module cl.empresa.frutapackett {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.empresa.frutapackett to javafx.fxml;
    exports cl.empresa.frutapackett;
}