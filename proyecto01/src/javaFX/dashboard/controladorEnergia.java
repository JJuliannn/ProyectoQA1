package javaFX.dashboard;

import javaFX.dashboard.alertas;
import javaFX.dashboard.KPIs;
import logica.*;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyDoubleWrapper;

import java.util.HashMap;
import java.util.Map;


public class controladorEnergia extends baseControladores {



    AdmClases adm = AdmClases.getInstance();

    @FXML private GridPane kpiGrid;
    @FXML private TableView<EdificioInteligente> edificiosTable;
    @FXML private BarChart<String, Number> robotsChart;
    @FXML private VBox contenedorAlertas;
    @FXML private TableView<Map.Entry<String, Integer>> tareaRechazosTable;

    private KPIs totalRobotsKpi;
    private KPIs robotsEnAlertaKpi;
    private KPIs porcentajeAlertaKpi;

    private manejoClases manejoClases;
    private ObservableList<EdificioInteligente> edificiosEnergia;
    private alertas panelAlertas;

    protected void inicializarSeccion() {
        manejoClases = new manejoClases();
        manejoClases.cargarDatosIniciales();

        edificiosEnergia = FXCollections.observableArrayList();
        panelAlertas = new alertas();

        if (contenedorAlertas != null) {
            contenedorAlertas.getChildren().add(panelAlertas);
        }

        setupKPIs();
        setupTable();
        setupTablaTareas();
        setupCharts();
        setupEventBus();
        updateData();
    }

    private void setupKPIs() {
        totalRobotsKpi = new KPIs("Total Robots", "0", "robots", KPIs.Tipo.INFO);
        robotsEnAlertaKpi = new KPIs("En Alerta", "0", "robots", KPIs.Tipo.PELIGRO);
        porcentajeAlertaKpi = new KPIs("% en Alerta", "0", "%", KPIs.Tipo.ADVERTENCIA);

        kpiGrid.add(totalRobotsKpi, 0, 0);
        kpiGrid.add(robotsEnAlertaKpi, 1, 0);
        kpiGrid.add(porcentajeAlertaKpi, 2, 0);

        totalRobotsKpi.valorProperty().bind(
                manejoClases.getTotalRobotsBinding().asString()
        );
        robotsEnAlertaKpi.valorProperty().bind(
                manejoClases.getRobotsEnAlertaBinding().asString()
        );
    }

    private void setupTable() {
        TableColumn<EdificioInteligente, String> nombreCol = new TableColumn<>("Edificio");
        nombreCol.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getNombre())
        );

        TableColumn<EdificioInteligente, Integer> totalCol = new TableColumn<>("Robots Totales");
        totalCol.setCellValueFactory(data ->
                new ReadOnlyIntegerWrapper(data.getValue().getRobotsTotales()).asObject()
        );

        TableColumn<EdificioInteligente, Integer> alertaCol = new TableColumn<>("En Alerta");
        alertaCol.setCellValueFactory(data ->
                new ReadOnlyIntegerWrapper(data.getValue().getRobotsEnAlerta()).asObject()
        );

        TableColumn<EdificioInteligente, Double> porcentajeCol = new TableColumn<>("% Alerta");
        porcentajeCol.setCellValueFactory(data ->
                new ReadOnlyDoubleWrapper(data.getValue().getPorcentajeAlerta()).asObject()
        );

        edificiosTable.getColumns().addAll(nombreCol, totalCol, alertaCol, porcentajeCol);
        edificiosTable.setItems(edificiosEnergia);
    }


    private void setupTablaTareas() {
        TableColumn<Map.Entry<String, Integer>, String> tareaCol = new TableColumn<>("Tipo de Tarea");
        tareaCol.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getKey())
        );

        TableColumn<Map.Entry<String, Integer>, Integer> rechazosCol = new TableColumn<>("Rechazos");
        rechazosCol.setCellValueFactory(data ->
                new ReadOnlyIntegerWrapper(data.getValue().getValue()).asObject()
        );

        TableColumn<Map.Entry<String, Integer>, Double> tasaCol = new TableColumn<>("Tasa %");
        tasaCol.setCellValueFactory(data -> {
            int rechazos = data.getValue().getValue();
            int totalRobots = manejoClases.getRobots().size();
            double tasa = totalRobots > 0 ? (rechazos * 100.0 / totalRobots) : 0;
            return new ReadOnlyDoubleWrapper(tasa).asObject();
        });

        tareaRechazosTable.getColumns().addAll(tareaCol, rechazosCol, tasaCol);

    }
    @Override
    protected void setupCharts() {
        robotsChart.setTitle("Estado de Robots por Edificio");
        robotsChart.setLegendVisible(true);
    }

    private void updateChart() {
        XYChart.Series<String, Number> serieAlerta = new XYChart.Series<>();
        serieAlerta.setName("En Alerta");

        XYChart.Series<String, Number> serieOK = new XYChart.Series<>();
        serieOK.setName("Funcionando");

        for (EdificioInteligente edificio : edificiosEnergia) {
            serieAlerta.getData().add(new XYChart.Data<>(
                    edificio.getNombre(),
                    edificio.getRobotsEnAlerta()
            ));

            serieOK.getData().add(new XYChart.Data<>(
                    edificio.getNombre(),
                    edificio.getRobotsTotales() - edificio.getRobotsEnAlerta()
            ));

            Map<String, Integer> rechazos = manejoClases.calcularRechazoPorTarea();
            ObservableList<Map.Entry<String, Integer>> rechazosData =
                    FXCollections.observableArrayList(rechazos.entrySet());
            tareaRechazosTable.setItems(rechazosData);
        }

        robotsChart.getData().clear();
        robotsChart.getData().addAll(serieAlerta, serieOK);
    }

    @Override
    protected void updateData() {
        edificiosEnergia.clear();
        edificiosEnergia.addAll(manejoClases.getEdificios());


        int totalRobots = manejoClases.getRobots().size();
        int robotsAlerta = manejoClases.getRobotsEnAlerta().size();
        double porcentaje = totalRobots > 0 ? (robotsAlerta * 100.0 / totalRobots) : 0;
        porcentajeAlertaKpi.setValor(String.format("%.1f", porcentaje));

        updateChart();

        checkAlertas();
    }

    private void checkAlertas() {

      Parametros parametros = new Parametros();
      double umbralPorcentaje = parametros.umbralPorcentaje;


        for (EdificioInteligente edificio : edificiosEnergia) {

            if ((double) edificio.getPorcentajeAlerta() > umbralPorcentaje) {

                String mensaje = String.format(
                        "%.1f%% robots en alerta (%d de %d)",
                        (double) edificio.getPorcentajeAlerta(),
                        edificio.getRobotsEnAlerta(),
                        edificio.getRobotsTotales()
                );

                alertas.Alerta alerta = new alertas.Alerta(
                        alertas.Alerta.Gravedad.ALTO,
                        edificio.getNombre(),
                        mensaje
                );


                panelAlertas.anadirAlerta(alerta);

                busEventos.publish(busEventos.alertaCreada, "Energia");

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
        busEventos.publish(busEventos.datosActuliazados, "ControladorEnergia");
    }
}

