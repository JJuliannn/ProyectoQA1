package javaFX;

import javaFX.dashboard.busEventos;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

import java.io.IOException;
import java.net.URL;
import java.util.*;

import javafx.stage.Stage;
import logica.*;
import logica.Parametros;
import logica.ConsejoInteligencia;

public class controladorSimulacion implements Initializable {

    private int hora = 0;
    AdmClases adm = AdmClases.getInstance();
    Parametros parametros = new Parametros();
    ConsejoInteligencia consejoInteligencia = new ConsejoInteligencia();
    Random random = new Random();
    private static ArrayList<Evento> eventosRecientes = new ArrayList<>();
    private Map<String, Ciudadano> mapaCiudadanos = new HashMap<>();

    private static controladorSimulacion instance;
    public static controladorSimulacion getInstance() {
        return instance;
    }
    public ArrayList<Evento> getEventosRecientes(){ return  eventosRecientes;}

    public int getHora(){
        return hora;
    }

    public controladorSimulacion() {
        instance = this;
    }
    @FXML
    private AnchorPane pestanna;
    @FXML
    private MenuItem MudarCiudadano;
    @FXML
    private MenuItem AgregarCiudadano;
    @FXML
    private MenuItem AgregarCiudadanos;
    @FXML
    private MenuItem VisualizarCiudadano;
    @FXML
    private MenuItem AgregarRobot;
    @FXML
    private MenuItem VisualizarRobot;
    @FXML
    private MenuItem VisualizarDrone;
    @FXML
    private MenuItem VisualizarEdificios;
    @FXML
    private MenuItem VisualizarEstaciones;
    @FXML
    private Button pasarHora;
    @FXML
    private MenuItem DestruirCiudadano;
    @FXML
    private MenuItem VisualizarRegistroConsejo;



    @FXML
    private Pane mostrarFormCiudadano;
    @FXML
    private Pane mostrarFormCiudadanos;
    @FXML
    private Pane mostrarCiudadanosVisual;
    @FXML
    private Pane mostrarFormRobot;
    @FXML
    private Pane mostrarRobotsVisual;
    @FXML
    private Pane mostrarDroneVisual;
    @FXML
    private Pane mostrarEdificiosVisual;
    @FXML
    private Pane mostrarEstacionesVisual;
    @FXML
    private Pane mostrarPasarHora;
    @FXML
    private Pane mostrarDestruirCiudadano;
    @FXML
    private Pane mostrarDestruirRobot;
    @FXML
    private Pane mostrarRegistroConsejoVisual;

    @FXML
    private TextField nombreCiudadano;
    @FXML
    private ChoiceBox<String> residencia;
    @FXML
    private Button cancelar;
    @FXML
    private Button crear;
    @FXML
    private TextArea mostrarCiudadanos;
    @FXML
    private Spinner<Integer> numCiudadanos;
    @FXML
    private ChoiceBox<String> ciudadano;
    @FXML
    private TextArea mostrarRobots;
    @FXML
    private TextArea mostrarDrone;
    @FXML
    private TextArea mostrarEdificios;
    @FXML
    private TextArea mostrarEstaciones;
    @FXML
    private Label textoPasadoHora;
    @FXML
    private TextArea mostrarHora;
    @FXML
    private Button destruir;
    @FXML
    private ChoiceBox<String> ciudadano1;
    @FXML
    private Pane mostrarMudarCiudadano;
    @FXML
    private ChoiceBox<String> edificios;
    @FXML
    private ChoiceBox<String> ciudadano2;
    @FXML
    private Button mudar;
    @FXML
    private Button destruir1;
    @FXML
    private ChoiceBox<String> robots1;
    @FXML
    private MenuItem DestruirRobot;
    @FXML
    private MenuItem ReasignarRobot;
    @FXML
    private Pane mostrarReasignarRobot;
    @FXML
    private Button reasignar;
    @FXML
    private ChoiceBox<String> ciudadano3;
    @FXML
    private ChoiceBox<String> robots2;
    @FXML
    private TextArea mostrarRegistroConsejo;


    @FXML
    private void cancelar(ActionEvent event){
        if(mostrarFormCiudadano != null) {
            mostrarFormCiudadano.setVisible(false);
        }
        if(mostrarFormCiudadanos != null) {
            mostrarFormCiudadanos.setVisible(false);
        }
        if(mostrarCiudadanosVisual != null){
            mostrarCiudadanosVisual.setVisible(false);
        }
        if(mostrarFormRobot != null) {
            mostrarFormRobot.setVisible(false);
        }
        if(mostrarDestruirRobot != null){
            mostrarDestruirRobot.setVisible(false);
        }
        if(mostrarRobotsVisual != null) {
            mostrarRobotsVisual.setVisible(false);
        }
        if(mostrarDroneVisual != null) {
            mostrarDroneVisual.setVisible(false);
        }
        if(mostrarEdificiosVisual != null) {
            mostrarEdificiosVisual.setVisible(false);
        }
        if (mostrarEstacionesVisual != null) {
            mostrarEstacionesVisual.setVisible(false);
        }
        if (mostrarDestruirCiudadano != null){
            mostrarDestruirCiudadano.setVisible(false);
        }
        if (mostrarMudarCiudadano != null){
            mostrarMudarCiudadano.setVisible(false);
        }
        if(mostrarReasignarRobot != null){
            mostrarReasignarRobot.setVisible(false);
        }
        if(pasarHora != null) {
            pasarHora.setVisible(true);
            pasarHora.setDisable(false);
            mostrarHora.setVisible(true);
            mostrarHora.setDisable(false);
        }
        if(mostrarRegistroConsejoVisual != null) {
            mostrarRegistroConsejoVisual.setVisible(false);
        }
    }



    @FXML
    private void agregarCiudadano(ActionEvent event){
        crear.setVisible(false);
        if(nombreCiudadano != null && residencia != null){
            String nombre = nombreCiudadano.getText();
            String tipoResidencia = residencia.getValue();
            adm.nuevoCiudadano(nombre, tipoResidencia);
            nombreCiudadano.clear();
            residencia.getSelectionModel().clearSelection();
            crear.setVisible(true);
        }
        mostrarFormCiudadano.setVisible(false);
        mostrarFormCiudadanos.setVisible(false);
        pasarHora.setVisible(true);
        pasarHora.setDisable(false);
        mostrarHora.setVisible(true);
        mostrarHora.setDisable(false);
    }
    @FXML
    private void agregarCiudadanos(ActionEvent event){
        if(numCiudadanos != null){
            int num = numCiudadanos.getValue();
            adm.nuevoCiudadanos(num);
        }
        mostrarFormCiudadanos.setVisible(false);
        mostrarFormCiudadanos.setVisible(false);
        pasarHora.setVisible(true);
        pasarHora.setDisable(false);
        mostrarHora.setVisible(true);
        mostrarHora.setDisable(false);
    }
    @FXML
    private void agregarRobot(ActionEvent event){
        if (ciudadano != null && ciudadano.getValue() != null) {
            String nombreCiudadano = ciudadano.getValue();
            Ciudadano ciudadanoADestruir = mapaCiudadanos.get(nombreCiudadano);

            if (ciudadanoADestruir != null) {

                cargarPersonas();
                adm.nuevoRobot(ciudadanoADestruir);
                mostrarFormRobot.setVisible(false);
                pasarHora.setVisible(true);
                pasarHora.setDisable(false);
                mostrarHora.setVisible(true);
                mostrarHora.setDisable(false);

                ciudadano.getSelectionModel().clearSelection();
            }
        }
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        if(residencia != null) {
            cargarEdificios();
        }
        if(mostrarFormCiudadano != null) {
            mostrarFormCiudadano.setVisible(false);
        }
        if(nombreCiudadano != null) {
            nombreCiudadano.clear();
            nombreCiudadano.setPromptText("Insertar nombre del ciudadano:");
        }
        if(mostrarFormCiudadanos != null) {
            mostrarFormCiudadanos.setVisible(false);
        }
        numCiudadanos.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));

        if(mostrarCiudadanosVisual != null){
            mostrarCiudadanosVisual.setVisible(false);
        }
        if (mostrarFormRobot != null) {
            mostrarFormRobot.setVisible(false);
        }
        if (ciudadano != null) {
            cargarPersonas();
        }
        if(mostrarRobotsVisual != null) {
            mostrarRobotsVisual.setVisible(false);
        }
        if(mostrarDroneVisual != null) {
            mostrarDroneVisual.setVisible(false);
        }
        if(mostrarEdificiosVisual != null) {
            mostrarEdificiosVisual.setVisible(false);
        }
        if(mostrarEstacionesVisual != null) {
            mostrarEstacionesVisual.setVisible(false);
        }
        if(mostrarPasarHora != null) {
            mostrarPasarHora.setVisible(false);
        }
        if(mostrarHora != null) {
            mostrarHora.setText("00:00");
        }
        if (ciudadano1 != null) {
            cargarPersonasParaDestruir();
        }
        if (ciudadano2 != null){
            cargarPersonasParaMudar();
        }
        if (edificios != null){
            cargarEdificiosParaMudar();
        }
        if(robots1 != null){
            cargarRobotsParaDestruir();
        }
        if (robots2 != null){
            cargarRobotsParaReasignar();
        }
        if(ciudadano3 != null){
            cargarPersonasParaReasignar();
        }
        if(mostrarDestruirCiudadano != null) {
            mostrarDestruirCiudadano.setVisible(false);
        }
        if (mostrarMudarCiudadano != null) {
            mostrarMudarCiudadano.setVisible(false);
        }
        if(mostrarDestruirRobot != null){
            mostrarDestruirRobot.setVisible(false);
        }
        if(mostrarReasignarRobot != null){
            mostrarReasignarRobot.setVisible(false);
        }
        if(mostrarRegistroConsejoVisual != null){
            mostrarRegistroConsejoVisual.setVisible(false);
        }
    }

    @FXML
    private void mostrarRegistroConsejo(ActionEvent event) {
        String registro ="";
        if (mostrarRegistroConsejoVisual != null) {
            mostrarRegistroConsejoVisual.setVisible(true);
        }
        pasarHora.setDisable(true);
        pasarHora.setVisible(false);
        mostrarHora.setDisable(true);
        mostrarHora.setVisible(false);

        if(consejoInteligencia.getRegistro().isEmpty()){
            registro = "No hay registros del Consejo";
        } else {
            for(String entrada : consejoInteligencia.getRegistro()){
                registro += entrada + "\n";
            }
        }
        mostrarRegistroConsejo.setText(registro);
    }

    private void cargarPersonasParaDestruir() {
        if(ciudadano1 != null) {
            ciudadano1.getItems().clear();
            mapaCiudadanos.clear();

            for (Ciudadano c : adm.listaCiudadanos) {
                String nombre = c.toString2();
                ciudadano1.getItems().add(nombre);
                mapaCiudadanos.put(nombre, c);
            }
        }
    }

    @FXML
    private void mostrarFormCiudadano(ActionEvent event){
        if(mostrarFormCiudadano != null) {
            mostrarFormCiudadano.setVisible(true);
            pasarHora.setDisable(true);
            pasarHora.setVisible(false);
            if(nombreCiudadano != null) {
                nombreCiudadano.clear();
            }
            if(residencia != null) {
                residencia.getSelectionModel().clearSelection();
            }
        }
        cargarPersonas();
    }

    @FXML
    private void mostrarFormCiudadanos(ActionEvent event){
        if(mostrarFormCiudadanos != null) {
            mostrarFormCiudadanos.setVisible(true);
            pasarHora.setDisable(true);
            pasarHora.setVisible(false);
            mostrarHora.setDisable(true);
            mostrarHora.setVisible(false);
            if (numCiudadanos != null){
                numCiudadanos.getValueFactory().setValue(1);
            }
        }
        cargarPersonas();
    }

    @FXML
    private void mostrarCiudadanosVisual(ActionEvent event){
        String ciudadanos = "";
        if(mostrarCiudadanosVisual != null) {
            mostrarCiudadanosVisual.setVisible(true);
        }
        pasarHora.setDisable(true);
        pasarHora.setVisible(false);
        mostrarHora.setDisable(true);
        mostrarHora.setVisible(false);
        if(adm.listaCiudadanos.isEmpty()){
            ciudadanos = "No hay ciudadanos";
        }else {
            for (int i = 0; i < adm.listaCiudadanos.size(); i++) {
                Ciudadano ciudadano = adm.listaCiudadanos.get(i);
                ciudadanos += ciudadano + "\n";
            }
        }
        mostrarCiudadanos.setText(ciudadanos);
    }

    @FXML
    private void mostrarFormRobot(ActionEvent event){
        if(mostrarFormRobot != null) {
            mostrarFormRobot.setVisible(true);
            pasarHora.setDisable(true);
            pasarHora.setVisible(false);
            mostrarHora.setDisable(true);
            mostrarHora.setVisible(false);
            cargarPersonas();
            if(ciudadano != null) {
                ciudadano.getSelectionModel().clearSelection();
            }
        }
    }
    @FXML
    private void mostrarRobotsVisual(ActionEvent event){
        String robots = "";
        if(mostrarRobotsVisual != null) {
            mostrarRobotsVisual.setVisible(true);
        }
        pasarHora.setDisable(true);
        pasarHora.setVisible(false);
        mostrarHora.setDisable(true);
        mostrarHora.setVisible(false);
        if(adm.listaRobots.isEmpty()){
            robots = "No hay robots";
        }else {
            for (int i = 0; i < adm.listaRobots.size(); i++) {
                RobotAsistente robot = adm.listaRobots.get(i);
                robots += robot + "\n";
            }
        }
        mostrarRobots.setText(robots);
    }
    @FXML
    private void mostrarDroneVisual(ActionEvent event){
        String drones = "";
        if(mostrarDroneVisual != null) {
            mostrarDroneVisual.setVisible(true);
        }
        pasarHora.setDisable(true);
        pasarHora.setVisible(false);
        mostrarHora.setDisable(true);
        mostrarHora.setVisible(false);
        if(adm.listaDrones.isEmpty()){
            drones = "No hay drones";
        }else{
            for(int i = 0; i < adm.listaDrones.size(); i++){
                DroneVigilancia drone = adm.listaDrones.get(i);
                drones += drone + "\n";
            }
        }
        mostrarDrone.setText(drones);
    }

    @FXML
    private void mostrarEdificiosVisual(ActionEvent event){
        String edificios = "";
        if(mostrarEdificiosVisual != null) {
            mostrarEdificiosVisual.setVisible(true);
        }
        pasarHora.setDisable(true);
        pasarHora.setVisible(false);
        mostrarHora.setDisable(true);
        mostrarHora.setVisible(false);
        if(adm.listaEdificios.isEmpty()){
            edificios = "No hay edificios";
        } else{
            for(int i = 0; i < adm.listaEdificios.size(); i++){
                EdificioInteligente edificio = adm.listaEdificios.get(i);
                edificios += edificio + "\n";
            }
        }
        mostrarEdificios.setText(edificios);
    }

    @FXML
    private void mostrarEstacionesVisual(ActionEvent event){
        String estaciones = "";
        if(mostrarEstacionesVisual != null) {
            mostrarEstacionesVisual.setVisible(true);
        }
        pasarHora.setDisable(true);
        pasarHora.setVisible(false);
        mostrarHora.setDisable(true);
        mostrarHora.setVisible(false);
        if(adm.listaEstaciones.isEmpty()){
            estaciones = "No hay estaciones";
        }else{
            for(int i = 0; i < adm.listaEstaciones.size(); i++){
                EstacionEnergia estacion = adm.listaEstaciones.get(i);
                estaciones += estacion + "\n";
            }
        }
        mostrarEstaciones.setText(estaciones);
    }

    @FXML
    private void pasarUnaHorar(ActionEvent event){
        textoPasadoHora.setVisible(false);
        if (mostrarPasarHora != null) {
            mostrarPasarHora.setVisible(true);
        }
        textoPasadoHora.setVisible(true);
        pasarHora.setDisable(true);
        pasarHora.setVisible(false);
        mostrarHora.setDisable(true);
        mostrarHora.setVisible(false);
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            public void run() {
                javafx.application.Platform.runLater(() -> {
                textoPasadoHora.setVisible(false);
                    if (mostrarPasarHora != null) {
                        mostrarPasarHora.setVisible(false);
                    }
                pasarHora.setDisable(false);
                pasarHora.setVisible(true);
                mostrarHora.setDisable(false);
                mostrarHora.setVisible(true);

                for(EstacionEnergia e: adm.listaEstaciones){
                    e.setServiciosUltimaHora(0);
                }
                for(int i = 0;i<adm.listaDrones.size();i++){
                    adm.listaDrones.get(i).retirar(adm.listaEstaciones);
                }
                for(int i = 0;i<adm.listaRobots.size();i++){
                    adm.listaRobots.get(i).retirar(adm.listaEstaciones);
                   }

                if (hora == 0 ){
                    eventosRecientes.clear();
                }

                for (int i = 0; i < adm.listaRobots.size(); i++) {
                    int asignarTarea = random.nextInt(2);
                    if (asignarTarea == 1) {
                        adm.listaRobots.get(i).asignarTareaAleatoria(random.nextInt(adm.listaRobots.get(i).getRango() +1));
                        adm.listaRobots.get(i).ejecutarTarea(hora,adm.listaEstaciones);
                    }
                }
                for (int i = 0; i < adm.listaCalles.size(); i++) {
                    int crearEvento = random.nextInt(2);
                    if (crearEvento == 1) {
                        Evento nuevoEvento = new Evento(adm.listaCalles.get(i), hora);
                        adm.listaEventos.add(nuevoEvento);
                        eventosRecientes.add(nuevoEvento);
                    }
                }
                    javafx.application.Platform.runLater(() -> {
                        busEventos.publish(busEventos.datosActuliazados, "SimulacionHora");
                    });

                for (int i = 0; i < adm.listaDrones.size(); i++) {
                    if (adm.listaDrones.get(i).patrullaje(adm.listaEstaciones,hora)) {
                        for (int j = 0; j < adm.listaEventos.size(); j++) {
                            if (adm.listaEventos.get(j).getCalle().equals(adm.listaDrones.get(i).getCalle())) {
                                consejoInteligencia.gestionarEvento(adm.listaDrones.get(i).getProcesador(),
                                        consejoInteligencia.seleccionarAccion(adm.listaEventos.get(j).getIndex()), adm.listaEventos.get(j).getTipoEvento(), hora);
                                adm.listaEventos.remove(adm.listaEventos.get(j));
                            }
                        }
                    }
                }
                hora = (hora + 1) % 24;
                StringBuilder sb = new StringBuilder();
                sb.append("Hora: " + hora + ":00");
                mostrarHora.setText(sb.toString());
                busEventos.publish(busEventos.datosActuliazados, "SimulacionHora");
            });
            }
        };
        timer.schedule(task, 3000);
    }





    private void cargarEdificios() {
        if(residencia != null) {
            residencia.getItems().clear();
            for (EdificioInteligente e : adm.listaEdificios) {
                residencia.getItems().add(e.getNombre());
            }
        }
    }
    private void cargarPersonas() {
        if(ciudadano != null) {
            ciudadano.getItems().clear();
            mapaCiudadanos.clear();

            for (Ciudadano c : adm.listaCiudadanos) {
                String nombre = c.toString2();
                ciudadano.getItems().add(nombre);
                mapaCiudadanos.put(nombre, c);
            }
        }
    }
    @FXML
    private void abrirDashboard(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/javaFX/dashboard/dashboard.fxml"));
            Parent root = loader.load();

            Stage dashboardStage = new Stage();
            dashboardStage.setTitle("Dashboard de Monitoreo - NeoUrbe");
            dashboardStage.setScene(new Scene(root, 1200, 800));
            dashboardStage.setMaximized(true);

            dashboardStage.show();

            System.out.println("Dashboard abierto correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlertaError("Error al abrir el dashboard: " + e.getMessage());
        }
    }
    private void mostrarAlertaError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    @FXML
    private void destruirCiudadano(Ciudadano ciudadano){
        adm.destruirCiudadano(ciudadano);
    }
    @FXML
    private void reasignarRobot(RobotAsistente robot, Ciudadano ciudadano){
        adm.reasignarRobot(robot,ciudadano);
    }
    @FXML
    public void mostrarDestruirCiudadano(ActionEvent actionEvent) {
        if(mostrarDestruirCiudadano != null) {
            mostrarDestruirCiudadano.setVisible(true);
            pasarHora.setDisable(true);
            pasarHora.setVisible(false);
            mostrarHora.setDisable(true);
            mostrarHora.setVisible(false);
            cargarPersonasParaDestruir();
            if(ciudadano1 != null) {
                ciudadano1.getSelectionModel().clearSelection();
            }
        }
    }

    public void destruirCiudadano(ActionEvent actionEvent) {
        if (ciudadano1 != null && ciudadano1.getValue() != null) {
            String nombreCiudadano = ciudadano1.getValue();

            Ciudadano ciudadanoADestruir = mapaCiudadanos.get(nombreCiudadano);

            if (ciudadanoADestruir != null) {

                cargarPersonasParaDestruir();
                adm.destruirCiudadano(ciudadanoADestruir);
                mostrarDestruirCiudadano.setVisible(false);
                pasarHora.setVisible(true);
                pasarHora.setDisable(false);
                mostrarHora.setVisible(true);
                mostrarHora.setDisable(false);

                ciudadano1.getSelectionModel().clearSelection();
            }
        }
    }

    public void mostrarMudarCiudadano(ActionEvent actionEvent) {
        if(mostrarMudarCiudadano != null) {
            mostrarMudarCiudadano.setVisible(true);
            pasarHora.setDisable(true);
            pasarHora.setVisible(false);
            mostrarHora.setDisable(true);
            mostrarHora.setVisible(false);
            cargarPersonasParaMudar();
            cargarEdificiosParaMudar();
            if(ciudadano2 != null) {
                ciudadano2.getSelectionModel().clearSelection();
            }
            if (edificios != null){
                edificios.getSelectionModel().clearSelection();
            }
        }
    }

    public void cargarEdificiosParaMudar(){
        if( edificios != null) {
            edificios.getItems().clear();

            for (EdificioInteligente e : adm.listaEdificios) {
                String nombre = e.getNombre();
                edificios.getItems().add(nombre);
            }
        }
    }

    public void mudarCiudadano(ActionEvent actionEvent){
        if (edificios != null && edificios.getValue() != null &&ciudadano2 != null && ciudadano2.getValue() != null ) {
            String nombreEdificio = edificios.getValue();
            String nombreCiudadano = ciudadano2.getValue();
            Ciudadano ciudadanoADestruir = mapaCiudadanos.get(nombreCiudadano);
            if(nombreEdificio != null && ciudadanoADestruir != null) {
                cargarPersonasParaMudar();
                cargarEdificiosParaMudar();
                adm.mudarCiudadano(ciudadanoADestruir, adm.localizarEdificio(nombreEdificio));
                mostrarMudarCiudadano.setVisible(false);
                pasarHora.setVisible(true);
                pasarHora.setDisable(false);
                mostrarHora.setVisible(true);
                mostrarHora.setDisable(false);
            }
        }
    }
    private void cargarPersonasParaMudar() {
        if(ciudadano2 != null) {
            ciudadano2.getItems().clear();
            mapaCiudadanos.clear();

            for (Ciudadano c : adm.listaCiudadanos) {
                String nombre = c.toString2();
                ciudadano2.getItems().add(nombre);
                mapaCiudadanos.put(nombre, c);
            }
        }
    }
    private void cargarRobotsParaDestruir(){
        if(robots1 != null){
            robots1.getItems().clear();
            for(RobotAsistente r: adm.listaRobots){
                robots1.getItems().add(String.valueOf(r.getProcesador()));
            }
        }
    }

    @FXML
    public void destruirRobot(ActionEvent actionEvent) {
        if (robots1 != null && robots1.getValue() != null) {
            String procRobot = robots1.getValue();

            RobotAsistente robot = adm.localizarRobot((Integer.parseInt(procRobot)));

            if (robot != null) {
                cargarRobotsParaDestruir();
                adm.destruirRobot(robot);
                mostrarDestruirRobot.setVisible(false);
                pasarHora.setVisible(true);
                pasarHora.setDisable(false);
                mostrarHora.setVisible(true);
                mostrarHora.setDisable(false);

                // Limpiar selección
                ciudadano1.getSelectionModel().clearSelection();
            }
        }
    }
    @FXML
    public void mostrarDestruirRobot(ActionEvent actionEvent) {
        if(mostrarDestruirRobot != null) {
            mostrarDestruirRobot.setVisible(true);
            pasarHora.setDisable(true);
            pasarHora.setVisible(false);
            mostrarHora.setDisable(true);
            mostrarHora.setVisible(false);
            cargarRobotsParaDestruir();
            if(robots1 != null) {
                robots1.getSelectionModel().clearSelection();
            }
        }
    }

    public void mostrarReasignarRobot(ActionEvent actionEvent) {
        if(mostrarReasignarRobot != null) {
            mostrarReasignarRobot.setVisible(true);
            pasarHora.setDisable(true);
            pasarHora.setVisible(false);
            mostrarHora.setDisable(true);
            mostrarHora.setVisible(false);
            cargarRobotsParaReasignar();
            cargarPersonasParaReasignar();
            if(ciudadano3 != null) {
                ciudadano3.getSelectionModel().clearSelection();
            }
            if(robots2 != null){
                robots2.getSelectionModel().clearSelection();
            }
        }
    }

    public void reasignarRobot(ActionEvent actionEvent) {
        if (robots2 != null && robots2.getValue() != null &&ciudadano3 != null && ciudadano3.getValue() != null ) {
            String procRobot = robots2.getValue();
            String nombreCiudadano = ciudadano3.getValue();
            Ciudadano ciudadanoADestruir = mapaCiudadanos.get(nombreCiudadano);
            RobotAsistente robot = adm.localizarRobot(Integer.parseInt(procRobot));
            if(robot != null && ciudadanoADestruir != null) {
                cargarPersonasParaReasignar();
                cargarRobotsParaReasignar();
                adm.reasignarRobot(robot,ciudadanoADestruir);
                mostrarReasignarRobot.setVisible(false);
                pasarHora.setVisible(true);
                pasarHora.setDisable(false);
                mostrarHora.setVisible(true);
                mostrarHora.setDisable(false);

                if(ciudadano3 != null) {
                    ciudadano3.getSelectionModel().clearSelection();
                }
                if(robots2 != null){
                    robots2.getSelectionModel().clearSelection();
                }
            }
        }
    }
    public void cargarRobotsParaReasignar(){
        if(robots2 != null){
            robots2.getItems().clear();
            for(RobotAsistente r: adm.listaRobots){
                robots2.getItems().add(String.valueOf(r.getProcesador()));
            }
        }
    }
    public void cargarPersonasParaReasignar(){
        if(ciudadano3 != null) {
            ciudadano3.getItems().clear();
            mapaCiudadanos.clear();

            for (Ciudadano c : adm.listaCiudadanos) {
                String nombre = c.toString2();
                ciudadano3.getItems().add(nombre);
                mapaCiudadanos.put(nombre, c);
            }
        }
    }

    @FXML
    private void abrirAjustes3_5(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("menuAjustes3_5.fxml"));
            Parent root = loader.load();

            Stage ajustesdStage = new Stage();
            ajustesdStage.setTitle("Ajustes - NeoUrbe");
            ajustesdStage.setScene(new Scene(root, 800, 600));

            ajustesdStage.show();

            System.out.println("Ajustes abierto correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlertaError("Error al abrir ajustes: " + e.getMessage());
        }
    }

}