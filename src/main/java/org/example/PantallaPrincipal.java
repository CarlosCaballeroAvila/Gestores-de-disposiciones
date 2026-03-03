package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;

public class PantallaPrincipal {
    private Stage stagePrincipal;
    public void setStagePrincipal(Stage stage) {
        this.stagePrincipal = stage;
    }

    @FXML
    private Button BotonAceptarPP;

    @FXML
    private ComboBox<String> Combobox;

    @FXML
    private void initialize(){
        if (Combobox != null) {
            Combobox.getItems().addAll("Border Pane", "Dialog Pane", "Flow Pane", "Pane", "Grid Pane");

        }
    }

    @FXML
    private void AbrirVentanaElegida(ActionEvent event) {
        String OpcionSeleccionada = Combobox.getValue();

        if (OpcionSeleccionada != null){
            AbrirVentadaOpcion(OpcionSeleccionada);
        }

    }
    private void AbrirVentadaOpcion (String opcion){
        try {
            String archivoFXML = "";
            switch (opcion){
                case "Border Pane":
                    archivoFXML = "/BorderPane.fxml";
                    break;
                case "Flow Pane":
                    archivoFXML = "/FlowPane.fxml";
                    break;
                case "Grid Pane":
                    archivoFXML = "/GridPane.fxml";
                    break;
                case "Pane":
                    archivoFXML = "/Pane.fxml";
                    break;
                case "Dialog Pane":
                    archivoFXML = "/DialogPane.fxml";
                    break;

            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource((archivoFXML)));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Ventana " + opcion);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e){
            e.printStackTrace();
            System.out.println("Error al abrir ventana: " + e.getMessage());
        }
    }


}
