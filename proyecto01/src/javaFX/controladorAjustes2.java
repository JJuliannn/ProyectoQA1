package javaFX;
import javafx.scene.control.Button;
import logica.Parametros;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import logica.AdmClases;

public class controladorAjustes2 implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;
    AdmClases admClases = AdmClases.getInstance();

    @FXML private ChoiceBox<String> colisionVehicular;
    @FXML private ChoiceBox<String> congestionVehicular;
    @FXML private ChoiceBox<String> obraPublica;
    @FXML private ChoiceBox<String> derrameSustancias;
    @FXML private ChoiceBox<String> incendio;
    @FXML private ChoiceBox<String> presenciaHumo;
    @FXML private ChoiceBox<String> presenciaGases;
    @FXML private ChoiceBox<String> accidenteGrave;
    @FXML private ChoiceBox<String> ambulanciasEmergencia;
    @FXML private ChoiceBox<Integer> cantDrones;
    @FXML private Button btnContinuar;

    private final String[] opcionesGestion = {
            "Contactar a los bomberos",
            "Contactar a oficiales de tránsito",
            "Llamar al 911",
            "Convocar ambulancias"
    };

    public void switchMenuAjustes(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("menuAjustes.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        admClases.listaEdificios.clear();
        admClases.listaEstaciones.clear();
    }

    public void switchMenuAjustes3(ActionEvent event) throws IOException {
        if(cantDrones.getValue() != null) {
            Parametros.get().cantDrones = cantDrones.getValue();
        } else {
            Parametros.get().cantDrones = Parametros.get().cantEdificios;
        }

        guardarConfiguracion();

        root = FXMLLoader.load(getClass().getResource("menuAjustes3.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    private void guardarConfiguracion() {
        Parametros.get().listaEventos.clear();

        Parametros.get().gestColision = 0;
        Parametros.get().gestCongestion = 0;
        Parametros.get().gestObraPub = 0;
        Parametros.get().gestDerrame = 0;
        Parametros.get().gestIncendio = 0;
        Parametros.get().gestHumo = 0;
        Parametros.get().gestGases = 0;
        Parametros.get().gestAccidente = 0;
        Parametros.get().gestAmbulancias = 0;

        if (colisionVehicular.getValue() != null) {
            Parametros.get().listaEventos.add("Colisión vehicular");
            Parametros.get().gestColision = obtenerNumeroAccion(colisionVehicular.getValue());
            System.out.println("Colisión vehicular -> Acción: " + colisionVehicular.getValue() + " (Código: " + Parametros.get().gestColision + ")");
        }

        if (congestionVehicular.getValue() != null) {
            Parametros.get().listaEventos.add("Congestión vehicular");
            Parametros.get().gestCongestion = obtenerNumeroAccion(congestionVehicular.getValue());
            System.out.println("Congestión vehicular -> Acción: " + congestionVehicular.getValue() + " (Código: " + Parametros.get().gestCongestion + ")");
        }

        if (obraPublica.getValue() != null) {
            Parametros.get().listaEventos.add("Desarrollo de obra pública");
            Parametros.get().gestObraPub = obtenerNumeroAccion(obraPublica.getValue());
            System.out.println("Obra pública -> Acción: " + obraPublica.getValue() + " (Código: " + Parametros.get().gestObraPub + ")");
        }

        if (derrameSustancias.getValue() != null) {
            Parametros.get().listaEventos.add("Derrames en carretera");
            Parametros.get().gestDerrame = obtenerNumeroAccion(derrameSustancias.getValue());
            System.out.println("Derrame -> Acción: " + derrameSustancias.getValue() + " (Código: " + Parametros.get().gestDerrame + ")");
        }

        if (incendio.getValue() != null) {
            Parametros.get().listaEventos.add("Incendio");
            Parametros.get().gestIncendio = obtenerNumeroAccion(incendio.getValue());
            System.out.println("Incendio -> Acción: " + incendio.getValue() + " (Código: " + Parametros.get().gestIncendio + ")");
        }

        if (presenciaHumo.getValue() != null) {
            Parametros.get().listaEventos.add("Presencia de humo");
            Parametros.get().gestHumo = obtenerNumeroAccion(presenciaHumo.getValue());
            System.out.println("Humo -> Acción: " + presenciaHumo.getValue() + " (Código: " + Parametros.get().gestHumo + ")");
        }

        if (presenciaGases.getValue() != null) {
            Parametros.get().listaEventos.add("Presencia de gases");
            Parametros.get().gestGases = obtenerNumeroAccion(presenciaGases.getValue());
            System.out.println("Gases -> Acción: " + presenciaGases.getValue() + " (Código: " + Parametros.get().gestGases + ")");
        }

        if (accidenteGrave.getValue() != null) {
            Parametros.get().listaEventos.add("Accidente grave");
            Parametros.get().gestAccidente = obtenerNumeroAccion(accidenteGrave.getValue());
            System.out.println("Accidente grave -> Acción: " + accidenteGrave.getValue() + " (Código: " + Parametros.get().gestAccidente + ")");
        }

        if (ambulanciasEmergencia.getValue() != null) {
            Parametros.get().listaEventos.add("Ambulancias en emergencia");
            Parametros.get().gestAmbulancias = obtenerNumeroAccion(ambulanciasEmergencia.getValue());
            System.out.println("Ambulancias -> Acción: " + ambulanciasEmergencia.getValue() + " (Código: " + Parametros.get().gestAmbulancias + ")");
        }
    }

    private int obtenerNumeroAccion(String accion) {
        if (accion == null) return 0;

        switch (accion) {
            case "Contactar a los bomberos":
                return 1;
            case "Contactar a oficiales de tránsito":
                return 2;
            case "Llamar al 911":
                return 3;
            case "Convocar ambulancias":
                return 4;
            default:
                System.err.println("Acción desconocida: " + accion);
                return 0;
        }
    }


    @FXML
    public void verificarBoton() {
        boolean alMenosUno = colisionVehicular.getValue() != null ||
                congestionVehicular.getValue() != null ||
                obraPublica.getValue() != null ||
                derrameSustancias.getValue() != null ||
                incendio.getValue() != null ||
                presenciaHumo.getValue() != null ||
                presenciaGases.getValue() != null ||
                accidenteGrave.getValue() != null ||
                ambulanciasEmergencia.getValue() != null;

        btnContinuar.setDisable(!alMenosUno);
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        colisionVehicular.getItems().addAll(opcionesGestion);
        congestionVehicular.getItems().addAll(opcionesGestion);
        obraPublica.getItems().addAll(opcionesGestion);
        derrameSustancias.getItems().addAll(opcionesGestion);
        incendio.getItems().addAll(opcionesGestion);
        presenciaHumo.getItems().addAll(opcionesGestion);
        presenciaGases.getItems().addAll(opcionesGestion);
        accidenteGrave.getItems().addAll(opcionesGestion);
        ambulanciasEmergencia.getItems().addAll(opcionesGestion);

        colisionVehicular.setOnAction(e -> verificarBoton());
        congestionVehicular.setOnAction(e -> verificarBoton());
        obraPublica.setOnAction(e -> verificarBoton());
        derrameSustancias.setOnAction(e -> verificarBoton());
        incendio.setOnAction(e -> verificarBoton());
        presenciaHumo.setOnAction(e -> verificarBoton());
        presenciaGases.setOnAction(e -> verificarBoton());
        accidenteGrave.setOnAction(e -> verificarBoton());
        ambulanciasEmergencia.setOnAction(e -> verificarBoton());

        for(int i = Parametros.get().cantEdificios; i <= Parametros.get().cantEdificios * 2; i++) {
            cantDrones.getItems().add(i);
        }

        btnContinuar.setDisable(true);
    }
}