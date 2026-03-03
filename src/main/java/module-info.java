module GestoresDeDisposicion {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example to javafx.fxml,javafx.controls, javafx.graphics;
}