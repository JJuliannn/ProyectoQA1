package javaFX.dashboard;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class alertas extends VBox {

    public static class Alerta {
        public enum Gravedad {
            BAJO, MEDIO, ALTO, CRITICO
        }

        private final Gravedad gravedad;
        private final String area;
        private final String mensaje;

        public Alerta(Gravedad gravedad, String area, String mensaje) {
            this.gravedad = gravedad;
            this.area = area;
            this.mensaje = mensaje;
        }

        public Gravedad getGravedad() {
            return gravedad;
        }

        public String getArea() {
            return area;
        }

        public String getMensaje() {
            return mensaje;
        }

        @Override
        public String toString() {
            return String.format("[%s] %s: %s",
                    gravedad.name(), area, mensaje);
        }
    }

    private Label tituloLabel;
    private ListView<Alerta> listaAlertas;
    private ObservableList<Alerta> alertas = FXCollections.observableArrayList();

    public alertas() {
        iniciarAlertas();
    }

    private void iniciarAlertas() {
        setSpacing(12);
        setAlignment(Pos.CENTER);
        setPrefSize(300, 400);

        getStyleClass().add("alertas");

        tituloLabel = new Label("Alertas");
        tituloLabel.getStyleClass().add("alert-title");

        listaAlertas = new ListView<>(alertas);
        listaAlertas.getStyleClass().add("alertas-lista");

        listaAlertas.setCellFactory(param -> new javafx.scene.control.ListCell<Alerta>() {
            @Override
            protected void updateItem(Alerta alerta, boolean empty) {
                super.updateItem(alerta, empty);
                if (empty || alerta == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(alerta.toString());
                }
            }
        });

        getChildren().addAll(tituloLabel, listaAlertas);
    }

    public void anadirAlerta(Alerta alerta) {

        alertas.add(0, alerta);

        if (alertas.size() > 10) {
            alertas.remove(alertas.size() - 1);
        }


    }

    public void eliminarAlertas() {
        alertas.clear();
    }

    public ObservableList<Alerta> getAlertas() {
        return alertas;
    }
}