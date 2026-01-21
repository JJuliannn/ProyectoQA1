package javaFX;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.stage.Stage;
import logica.DroneVigilancia;
import logica.Parametros;
import logica.AdmClases;
import logica.RobotAsistente;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class controladorAjustes3 implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;
    int bateriaMinRobot = 0;
    int bateriaMinDrone = 0;
    AdmClases admClases = AdmClases.getInstance();
    Parametros parametros = Parametros.get();

    public void switchMenuAjustes2(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("menuAjustes2.fxml"));
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void switchMenuSimulacion(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("menuSimulacion.fxml"));
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        for (int i = 0; i < parametros.cantDrones; i++) {
            DroneVigilancia dron = new DroneVigilancia(admClases.procesadorActualDron, bateriaMinRandom());
            admClases.procesadorActualDron += 1;
            admClases.listaDrones.add(dron);
            dron.setPatrulla(true);
            dron.setCalle(admClases.listaCalles.get(i % admClases.listaCalles.size()));
        }
    }

    public void setBateriaMinRobot(ActionEvent event) throws IOException{
        if(Robot0Per.isSelected()){
            bateriaMinRobot = 0;
            RobotAsistente.setRegla(false);
        }else {
            bateriaMinRobot = bateriaRobot.getValue();
            RobotAsistente.setRegla(true);
            System.out.println(bateriaMinRobot);
        }
        Parametros.get().bateriaMinRobot=bateriaMinRobot;
        System.out.println("bateriaMinRobot="+bateriaMinRobot);
    }

    public void setBateriaMinDrone(ActionEvent event) throws IOException{
        if(Drone0Per.isSelected()){
            bateriaMinDrone = 0;
            DroneVigilancia.setRegla(false) ;
        }else {
            bateriaMinDrone = bateriaDrone.getValue();
            DroneVigilancia.setRegla(true);
        }
        Parametros.get().bateriaMinDrone=bateriaMinDrone;
        System.out.println("bateriaMinDrone "+bateriaMinDrone);
    }

    @FXML
    private CheckBox Robot0Per;
    @FXML
    private Spinner<Integer> bateriaRobot;

    @FXML
    private CheckBox Drone0Per;
    @FXML
    private Spinner<Integer> bateriaDrone;

    @FXML
    public void initialize(URL arg0, ResourceBundle arg1) {
        bateriaRobot.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
        bateriaDrone.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));

        bateriaRobot.valueProperty().addListener((obs, oldValue, newValue) -> {
            if(newValue != null) {
                bateriaMinRobot = newValue;
                Parametros.get().bateriaMinRobot = bateriaMinRobot;
            }
        });
        bateriaDrone.valueProperty().addListener((obs, oldValue, newValue) -> {
            if(newValue != null) {
                bateriaMinDrone = newValue;
                Parametros.get().bateriaMinDrone = bateriaMinDrone;
            }
        });
    }

    public int bateriaMinRandom(){
        Random random = new Random();
        int aleatorio = random.nextInt(4);
        int bateria = 0;
        if(aleatorio==0){
            bateria = 25;
        }else if(aleatorio==1) {
            bateria = 50;
        }else if(aleatorio==2) {
            bateria = 75;
        }else{
            bateria = 100;
        }
        return bateria;
    }
}