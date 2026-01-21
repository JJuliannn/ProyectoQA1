package javaFX.dashboard;

import javaFX.dashboard.alertas;
import javaFX.dashboard.KPIs;
import javafx.application.Platform;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.VBox;
import logica.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.layout.GridPane;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyDoubleWrapper;

public class controladorInfraestructura extends baseControladores{

    @FXML private GridPane kpiGrid;
    @FXML private TableView<EstacionEnergia> estacionesTable;
    @FXML private BarChart<String, Number> estacionesChart;
    @FXML private VBox contenedorAlertas;

    private KPIs totalEstaciones;
    private KPIs estacionesDisponibles;
    private KPIs porcentajeDisponible;

    private manejoClases manejoClases;
    private ObservableList<EstacionEnergia> estaciones;
    private alertas panelAlertas;

    @Override
    protected void inicializarSeccion() {
        manejoClases = new manejoClases();
        manejoClases.cargarDatosIniciales();

        estaciones = FXCollections.observableArrayList();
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
        totalEstaciones = new KPIs("Total Estaciones", "0", "estaciones");
        estacionesDisponibles = new KPIs("Estaciones disponible", "0", "estaciones");
        porcentajeDisponible = new KPIs("Porcentaje disponible", "0", "estaciones");

        kpiGrid.add(totalEstaciones, 0, 0);
        kpiGrid.add(estacionesDisponibles, 1, 0);
        kpiGrid.add(porcentajeDisponible, 2, 0);

        totalEstaciones.valorProperty().bind(manejoClases.getTotalEstacionesBinding().asString());
        estacionesDisponibles.valorProperty().bind(manejoClases.estacionesDisponiblesBinding().asString());
    }

    private void setupTable() {

        TableColumn<EstacionEnergia, String> totalCol = new TableColumn<>("Estado estación");
        totalCol.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getEstado())
        );

        TableColumn<EstacionEnergia, Integer> capacidadCol = new TableColumn<>("Capacidad estación");
        capacidadCol.setCellValueFactory(data ->
                new ReadOnlyIntegerWrapper(data.getValue().getCapacidad()).asObject()
        );

        TableColumn<EstacionEnergia, Double> ocupacionCol = new TableColumn<>("Ocupación %");
        ocupacionCol.setCellValueFactory(data -> {
            EstacionEnergia estacion = data.getValue();
            int conectados = estacion.getRobotsCargando() + estacion.getDronesCargando();
            double ocupacion = (conectados * 100.0) / EstacionEnergia.capacidadMax;
            return new ReadOnlyDoubleWrapper(ocupacion).asObject();
        });

        TableColumn<EstacionEnergia, Double> serviciosCol = new TableColumn<>("Servicios última hora");
        serviciosCol.setCellValueFactory(data ->
                new ReadOnlyDoubleWrapper(data.getValue().getServiciosUltimaHora()).asObject()
        );
        estacionesTable.getColumns().addAll(totalCol, capacidadCol, ocupacionCol, serviciosCol);
        estacionesTable.setItems(estaciones);
    }

    @Override
    protected void setupCharts() {
        estacionesChart.setTitle("Disponibilidad de Estaciones");
        estacionesChart.setLegendVisible(true);
    }

    private void updateChart() {
        estacionesChart.getData().clear();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Ocupación %");

        for (EstacionEnergia estacion : estaciones) {
            int conectados = estacion.getRobotsCargando() + estacion.getDronesCargando();
            double ocupacionPorcentaje = (conectados * 100.0) / EstacionEnergia.capacidadMax;

            String nombreEstacion = "Est-" + estacion.getId();
            XYChart.Data<String, Number> dataPoint = new XYChart.Data<>(nombreEstacion, ocupacionPorcentaje);
            String estado = estacion.getEstado().toLowerCase();
            String color;

            if (estado.contains("disponible")) {
                color = "#4CAF50";
            } else if (estado.contains("mantenimiento")) {
                color = "#FF9800";
            } else {
                color = "#F44336";
            }

            dataPoint.nodeProperty().addListener((obs, oldNode, newNode) -> {
                if (newNode != null) {
                    newNode.setStyle("-fx-bar-fill: " + color + ";");
                }
            });

            serie.getData().add(dataPoint);
        }

        estacionesChart.getData().add(serie);
    }

    @Override
    protected void updateData() {
        estaciones.clear();
        estaciones.addAll(manejoClases.getEstaciones());

        int totalEstaciones = estaciones.size();
        int disponibles = (int) estaciones.stream()
                .filter(e -> e.getEstado().equalsIgnoreCase("disponible"))
                .count();

        double porcentaje = totalEstaciones > 0 ? (manejoClases.getEstacionesDisponibles().size() * 100.0 / totalEstaciones) : 0;
        porcentajeDisponible.setValor(String.format("%.1f", porcentaje));

        updateChart();
        checkAlertas();
    }


    private void checkAlertas() {
        for (EstacionEnergia estacion : estaciones) {
            int conectados = estacion.getCapacidadMax() - estacion.getCapacidad();

            if (estacion.getEstado().equals("mantenimiento") && conectados > 0) {
                alertas.Alerta alerta = new alertas.Alerta(
                        alertas.Alerta.Gravedad.ALTO,
                        "Estación " + estacion.getId(),
                        "En mantenimiento con " + conectados + " dispositivos"
                );
                panelAlertas.anadirAlerta(alerta);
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
        busEventos.publish(busEventos.datosActuliazados, "ControladorInfraestructura");
    }
}


