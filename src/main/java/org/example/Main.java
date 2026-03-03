package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public void start (Stage escenario) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/PantallaPrincipal.fxml"));
        Parent root = loader.load();

        PantallaPrincipal controller = loader.getController();
        controller.setStagePrincipal(escenario);

        Scene escena = new Scene(root);
        escenario.setScene(escena);
        escenario.setTitle("Selector de gestores de disposicion");
        escenario.show();
    }
    public static void main(String[] args){
        launch(args);
    }

}
