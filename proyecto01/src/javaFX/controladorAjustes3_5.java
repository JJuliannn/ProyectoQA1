package javaFX;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.stage.Stage;
import logica.Parametros;
import logica.AdmClases;
import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;


    public class controladorAjustes3_5 implements Initializable {
        private Stage stage;
        private Scene scene;
        private Parent root;
        int bateriaMinRobot = 0;
        int bateriaMinDrone = 0;
        int umbralMinRobot = 0;
        AdmClases admClases = AdmClases.getInstance();
        Parametros parametros = Parametros.get();



        public void setBateriaMinRobot(ActionEvent event) throws IOException{
            if(Robot0Per.isSelected()){
                bateriaMinRobot = 0;
            }else {
                bateriaMinRobot = bateriaRobot.getValue();
                System.out.println(bateriaMinRobot);
            }
            Parametros.get().bateriaMinRobot=bateriaMinRobot;
            System.out.println("bateriaMinRobot="+bateriaMinRobot);
        }

        public void setBateriaMinDrone(ActionEvent event) throws IOException{
            if(Drone0Per.isSelected()){
                bateriaMinDrone = 0;
            }else {
                bateriaMinDrone = bateriaDrone.getValue();
            }
            Parametros.get().bateriaMinDrone=bateriaMinDrone;
            System.out.println("bateriaMinDrone "+bateriaMinDrone);
        }

        public void setUmbralMinRobot(ActionEvent event) throws IOException{
            if (Umbral0Per.isSelected()) {
                umbralMinRobot = 25;
            } else {
                umbralMinRobot = umbralRobot.getValue();
            }
            Parametros.get().umbralPorcentaje=umbralMinRobot;
            System.out.println("umbralMinRobot "+umbralMinRobot);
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
        private CheckBox Umbral0Per;
        @FXML
        private Spinner<Integer> umbralRobot;

        @FXML
        public void initialize(URL arg0, ResourceBundle arg1) {
            bateriaRobot.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
            bateriaDrone.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
            umbralRobot.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));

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

            umbralRobot.valueProperty().addListener((obs, oldValue, newValue) -> {
                if (newValue != null) {
                    umbralMinRobot = newValue;
                    Parametros.get().umbralPorcentaje = umbralMinRobot;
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

