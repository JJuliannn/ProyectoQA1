package javaFX;
import javafx.scene.control.Button;
import logica.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

import logica.Parametros;


public class controladorAjustes implements Initializable {
    Random random = new Random();
    private Stage stage;
    private Scene scene;
    private Parent root;
    AdmClases admClases = AdmClases.getInstance();

    public void switchMenuBienvenida(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("menuBienvenida.fxml"));
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void habilitar(ActionEvent event) throws IOException{
        if ((RandomEdificios.isSelected() || Edificios.getValue() != null) &&
                (RandomEstaciones.isSelected() || Estaciones.getValue() != null)){
            boton1.setDisable(false);
        }
    }

    public void switchMenuAjustes1_5(ActionEvent event) throws IOException{
        for (int i = 0; i < Parametros.get().cantEdificios; i++) {
            EdificioInteligente nuevoEdificio = new EdificioInteligente(random.nextInt(20) + 1, admClases.nombresEdicicios.get(i % 18), admClases.idEdificioActual);
            admClases.listaEdificios.add(nuevoEdificio);
            nuevoEdificio.setUbicacion("Calle" + admClases.listaEdificios.size() + "-Avenida" + admClases.listaEdificios.size());
            admClases.listaCalles.add("Calle" + admClases.listaEdificios.size() + "-Avenida" + admClases.listaEdificios.size());
            admClases.idEdificioActual += 1;
        }
        for (EdificioInteligente edificio : admClases.listaEdificios) {
            System.out.println(edificio.getNombre());
        }
        for (int i = 0; i < Parametros.get().cantEstaciones; i++) {
            EstacionEnergia estacion = new EstacionEnergia(admClases.idEstacionActual+=1, admClases.listaCalles.get(i % admClases.listaCalles.size()));
            AdmClases.listaEstaciones.add(estacion);
        }
        for (EstacionEnergia estacion: AdmClases.listaEstaciones){
            System.out.println(estacion.toString());
        }
        root = FXMLLoader.load(getClass().getResource("menuAjustes1_5.fxml"));
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    private CheckBox RandomEdificios;
    @FXML
    private ChoiceBox<Integer> Edificios;
    private Integer[] CantidadEdificios = {3,4,5,6,7,8,9,10};

    @FXML
    private CheckBox RandomEstaciones;
    @FXML
    private ChoiceBox<Integer> Estaciones;
    private Integer[] CantidadEstaciones = {5,6,7,8};

    @FXML
    private Button boton1;

    @FXML
    public void initialize(URL arg0, ResourceBundle arg1) {
        Edificios.getItems().addAll(CantidadEdificios);
        Estaciones.getItems().addAll(CantidadEstaciones);
        boton1.setDisable(true);
    }

    public void setRandomEdificios(ActionEvent event) throws IOException {
        if (RandomEdificios.isSelected()){
            Edificios.setDisable(true);
            Parametros.get().cantEdificios = (int)(Math.random()* (10 - 3 + 1)) + 3;
            habilitar(event);
        }else {
            Edificios.setDisable(false);
            Parametros.get().cantEdificios = Edificios.getValue();
            habilitar(event);
        }
    }

    public void setRandomEstaciones(ActionEvent event) throws IOException {
        if (RandomEstaciones.isSelected()){
            Estaciones.setDisable(true);
            Parametros.get().cantEstaciones = random.nextInt((8 - 5) + 1) + 5;
            System.out.println("Estaciones random: " + Parametros.get().cantEstaciones);
            habilitar(event);
        } else {
            Estaciones.setDisable(false);
            if (Estaciones.getValue() != null) {
                Parametros.get().cantEstaciones = Estaciones.getValue();
            }
            habilitar(event);
        }
    }
}

