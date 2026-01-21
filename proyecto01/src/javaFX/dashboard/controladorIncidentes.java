package javaFX.dashboard;

import javaFX.controladorSimulacion;
import javaFX.dashboard.alertas;
import javaFX.dashboard.KPIs;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.beans.property.ReadOnlyStringWrapper;
import logica.ConsejoInteligencia;
import logica.Evento;
import logica.EdificioInteligente;
import logica.Parametros;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class controladorIncidentes extends baseControladores {


    @FXML private GridPane kpiGrid;
    @FXML private TableView<Evento> eventosTable;
    @FXML private BarChart<String, Number> tipoIncidenteChart;
    @FXML private VBox contenedorAlertas;

    private KPIs totalIncidentes;
    private KPIs incidentesSinAccion;
    private KPIs edificiosImpactados;

    private manejoClases manejoClases;
    private ObservableList<Evento> eventos;
    private alertas panelAlertas;

    @Override
    protected void inicializarSeccion() {
        manejoClases = new manejoClases();
        manejoClases.cargarDatosIniciales();

        eventos = FXCollections.observableArrayList();
        panelAlertas = new alertas();

        if (contenedorAlertas != null) {
            contenedorAlertas.getChildren().add(panelAlertas);
        }

        setupKPIs();
        setupTable();
        setupCharts();
        setupEventBus();
        updateData();
    }

    private void setupKPIs() {
        totalIncidentes = new KPIs("Incidentes 24h", "0", "eventos", KPIs.Tipo.INFO);
        incidentesSinAccion = new KPIs("Sin Acción", "0", "eventos", KPIs.Tipo.PELIGRO);
        edificiosImpactados = new KPIs("Edificios Impactados", "0", "edificios", KPIs.Tipo.ADVERTENCIA);

        kpiGrid.add(totalIncidentes, 0, 0);
        kpiGrid.add(incidentesSinAccion, 1, 0);
        kpiGrid.add(edificiosImpactados, 2, 0);

        incidentesSinAccion.valorProperty().bind(
                manejoClases.getEventosNoResueltosBinding().asString()
        );
    }

    private void setupTable() {
        TableColumn<Evento, String> tipoCol = new TableColumn<>("Tipo Incidente");
        tipoCol.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getTipoEvento())
        );

        TableColumn<Evento, String> edificioCol = new TableColumn<>("Edificio");
        edificioCol.setCellValueFactory(data -> {
            EdificioInteligente edificio = data.getValue().getEdificio();
            String nombre = edificio != null ? edificio.getNombre() : "N/A";
            return new ReadOnlyStringWrapper(nombre);
        });

        TableColumn<Evento, String> accionCol = new TableColumn<>("Acción");
        accionCol.setCellValueFactory(data -> {
            String accion = data.getValue().getAccionEjecutada();
            return new ReadOnlyStringWrapper(accion != null ? accion : "Sin acción");
        });

        TableColumn<Evento, String> horaCol = new TableColumn<>("Hora");
        horaCol.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(String.valueOf(data.getValue().getHora()) + ":00")
        );

        eventosTable.getColumns().addAll(tipoCol, edificioCol, accionCol, horaCol);
        eventosTable.setItems(eventos);
    }

    @Override
    protected void setupCharts() {
        tipoIncidenteChart.setTitle("Incidentes por Tipo (24h)");
        tipoIncidenteChart.setLegendVisible(false);
    }

    private void updateChart() {
        Map<String, Integer> conteoPorTipo = new HashMap<>();

        for (Evento evento : eventos) {
            String tipo = evento.getTipoEvento();
            conteoPorTipo.put(tipo, conteoPorTipo.getOrDefault(tipo, 0) + 1);
        }

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Cantidad");

        for (Map.Entry<String, Integer> entry : conteoPorTipo.entrySet()) {
            serie.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }


        tipoIncidenteChart.getData().clear();

        if (!serie.getData().isEmpty()) {
            tipoIncidenteChart.getData().add(serie);
        }

    }

    @Override
    protected void updateData() {
        eventos.clear();

        if (manejoClases.getEventos() != null) {
            eventos.addAll(manejoClases.getEventos());
        }


        totalIncidentes.setValor(String.valueOf(eventos.size()));

        long edificiosUnicos = eventos.stream()
                .map(Evento::getEdificio)
                .filter(edificio -> edificio != null)
                .distinct()
                .count();

        edificiosImpactados.setValor(String.valueOf(edificiosUnicos));

        updateChart();
        checkAlertas();
    }

    private void checkAlertas() {
        Map<EdificioInteligente, Integer> incidentesPorEdificio = new HashMap<>();

        for (Evento evento : eventos) {
            EdificioInteligente edificio = evento.getEdificio();
            if (edificio != null) {
                incidentesPorEdificio.put(
                        edificio,
                        incidentesPorEdificio.getOrDefault(edificio, 0) + 1
                );
            }
        }

        int umbralReincidencia = 2;

        for (Map.Entry<EdificioInteligente, Integer> entry : incidentesPorEdificio.entrySet()) {
            if (entry.getValue() >= umbralReincidencia) {
                String mensaje = String.format(
                        "%d incidentes registrados en 24h",
                        entry.getValue()
                );

                alertas.Alerta alerta = new alertas.Alerta(
                        alertas.Alerta.Gravedad.CRITICO,
                        entry.getKey().getNombre(),
                        mensaje
                );

                panelAlertas.anadirAlerta(alerta);
                busEventos.publish(busEventos.alertaCreada, "Incidentes");
            }
        }
    }

    private void setupEventBus() {
        busEventos.subscribe(busEventos.datosActuliazados, evento -> {
            Platform.runLater(() -> {
                manejoClases.reiniciarDatos();
                updateData();
            });
        });
    }

    @FXML
    private void handleRefresh() {
        busEventos.publish(busEventos.datosActuliazados, "ControladorIncidentes");
    }

}