package javaFX.dashboard;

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
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyDoubleWrapper;
import logica.EdificioInteligente;

import java.util.concurrent.atomic.AtomicInteger;

public class controladorOcupacion extends baseControladores {

    @FXML private GridPane kpiGrid;
    @FXML private TableView<EdificioInteligente> edificiosTable;
    @FXML private BarChart<String, Number> ocupacionChart;
    @FXML private VBox contenedorAlertas;
    @FXML private TableView topEdificiosTable;

    private KPIs totalEdificios;
    private KPIs edificiosCriticos;
    private KPIs ocupacionPromedio;

    private manejoClases manejoClases;
    private ObservableList<EdificioInteligente> edificios;
    private ObservableList<EdificioInteligente> topEdificios;
    private alertas panelAlertas;

    @Override
    protected void inicializarSeccion() {
        manejoClases = new manejoClases();
        manejoClases.cargarDatosIniciales();

        edificios = FXCollections.observableArrayList();
        topEdificios = FXCollections.observableArrayList();
        panelAlertas = new alertas();

        if (contenedorAlertas != null) {
            contenedorAlertas.getChildren().add(panelAlertas);
        }

        setupKPIs();
        setupTable();
        setupCharts();
        setupEventBus();
        updateData();
        updateTopEdificios();
        setupTopEdificiosTable();
        updateTopEdificios();
    }

    private void setupKPIs() {
        totalEdificios = new KPIs("Total Edificios", "0", "edificios", KPIs.Tipo.INFO);
        edificiosCriticos = new KPIs("Edificios al 90%+", "0", "edificios", KPIs.Tipo.PELIGRO);
        ocupacionPromedio = new KPIs("Ocupación Promedio", "0", "%", KPIs.Tipo.INFO);

        kpiGrid.add(totalEdificios, 0, 0);
        kpiGrid.add(edificiosCriticos, 1, 0);
        kpiGrid.add(ocupacionPromedio, 2, 0);

        totalEdificios.valorProperty().bind(
                manejoClases.getTotalEdificiosBinding().asString()
        );
    }

    private void setupTable() {
        TableColumn<EdificioInteligente, String> nombreCol = new TableColumn<>("Edificio");
        nombreCol.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getNombre())
        );

        TableColumn<EdificioInteligente, Integer> capacidadCol = new TableColumn<>("Capacidad");
        capacidadCol.setCellValueFactory(data ->
                new ReadOnlyIntegerWrapper(data.getValue().getCapacidad()).asObject()
        );

        TableColumn<EdificioInteligente, Integer> residentesCol = new TableColumn<>("Residentes");
        residentesCol.setCellValueFactory(data ->
                new ReadOnlyIntegerWrapper(data.getValue().getInquilinos().size()).asObject()
        );

        TableColumn<EdificioInteligente, Double> ocupacionCol = new TableColumn<>("Ocupación %");
        ocupacionCol.setCellValueFactory(data -> {
            EdificioInteligente edificio = data.getValue();
            double ocupacion = edificio.getCapacidad() > 0 ?
                    (edificio.getInquilinos().size() * 100.0 / edificio.getCapacidad()) : 0;
            return new ReadOnlyDoubleWrapper(ocupacion).asObject();
        });

        edificiosTable.getColumns().addAll(nombreCol, capacidadCol, residentesCol, ocupacionCol);
        edificiosTable.setItems(edificios);
    }

    @Override
    protected void setupCharts() {
        ocupacionChart.setTitle("Ocupación por Edificio");
        ocupacionChart.setLegendVisible(false);
    }

    private void updateChart() {
        XYChart.Series<String, Number> serieOcupacion = new XYChart.Series<>();
        serieOcupacion.setName("Ocupación %");

        for (EdificioInteligente edificio : edificios) {
            double ocupacion = edificio.getCapacidad() > 0 ?
                    (edificio.getInquilinos().size() * 100.0 / edificio.getCapacidad()) : 0;

            serieOcupacion.getData().add(new XYChart.Data<>(
                    edificio.getNombre(),
                    ocupacion
            ));
        }

        ocupacionChart.getData().clear();
        ocupacionChart.getData().add(serieOcupacion);
    }

    @Override
    protected void updateData() {
        edificios.clear();
        edificios.addAll(manejoClases.getEdificios());

        int edificiosCriticosCount = 0;
        double sumaOcupacion = 0;

        for (EdificioInteligente edificio : edificios) {
            double ocupacion = edificio.getCapacidad() > 0 ?
                    (edificio.getInquilinos().size() * 100.0 / edificio.getCapacidad()) : 0;

            if (ocupacion >= 90.0) {
                edificiosCriticosCount++;
            }

            sumaOcupacion += ocupacion;
        }

        edificiosCriticos.setValor(String.valueOf(edificiosCriticosCount));

        double promedio = edificios.size() > 0 ? (sumaOcupacion / edificios.size()) : 0;
        ocupacionPromedio.setValor(String.format("%.1f", promedio));

        updateChart();
        checkAlertas();
    }

    private void checkAlertas() {
        double umbralCobertura = 60.0;

        for (EdificioInteligente edificio : edificios) {
            double cobertura = !edificio.getInquilinos().isEmpty() ?
                    (edificio.getCiudadanosConRobot() * 100.0 / edificio.getInquilinos().size()) : 0;

            if (cobertura < umbralCobertura) {
                String mensaje = String.format(
                        "Cobertura baja: %.1f%% de ciudadanos con robot",
                        cobertura
                );

                alertas.Alerta alerta = new alertas.Alerta(
                        alertas.Alerta.Gravedad.ALTO,
                        edificio.getNombre(),
                        mensaje
                );

                panelAlertas.anadirAlerta(alerta);
                busEventos.publish(busEventos.alertaCreada, "Ocupacion");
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
        busEventos.publish(busEventos.datosActuliazados, "ControladorOcupacion");
    }
    private void updateTopEdificios() {
        topEdificios.clear();

        // Ordenar edificios por ocupación (mayor a menor)
        edificios.stream()
                .sorted((e1, e2) -> {
                    double ocup1 = e1.getCapacidad() > 0 ?
                            (e1.getInquilinos().size() * 100.0 / e1.getCapacidad()) : 0;
                    double ocup2 = e2.getCapacidad() > 0 ?
                            (e2.getInquilinos().size() * 100.0 / e2.getCapacidad()) : 0;
                    return Double.compare(ocup2, ocup1);
                })
                .forEach(topEdificios::add);
    }
    private void setupTopEdificiosTable() {
        TableColumn<EdificioInteligente, String> topCol = new TableColumn<>("Top");
        topCol.setCellValueFactory(data->
                new ReadOnlyStringWrapper(String.valueOf(data.getTableView().getItems().indexOf(data.getValue()) + 1)));

        TableColumn<EdificioInteligente, String> nombreCol = new TableColumn<>("Edificio");
        nombreCol.setCellValueFactory(data ->
                new ReadOnlyStringWrapper(data.getValue().getNombre())
        );

        TableColumn<EdificioInteligente, String> ocupacionCol = new TableColumn<>("Ocupación");
        ocupacionCol.setCellValueFactory(data -> {
            EdificioInteligente edificio = data.getValue();
            double ocupacion = edificio.getCapacidad() > 0 ?
                    (edificio.getInquilinos().size() * 100.0 / edificio.getCapacidad()) : 0;
            return new ReadOnlyStringWrapper(String.format("%.1f%%", ocupacion));
        });

        topEdificiosTable.getColumns().addAll(topCol,nombreCol, ocupacionCol);
        topEdificiosTable.setItems(topEdificios);
    }
}