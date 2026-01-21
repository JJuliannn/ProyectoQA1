package javaFX;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class mainFX extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("menuBienvenida.fxml"));
        stage.setTitle("Simulacion NeoUrbe");
        stage.setFullScreen(true);
        stage.setScene(new Scene(root));
        stage.show();
    }

    controladorAjustes controlador = new controladorAjustes();
}