package javaFX;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.stage.Stage;
import logica.AdmClases;
import logica.EstacionEnergia;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class controladorAjustes1_5 implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private TableView<EstacionEnergia> tablaEstaciones;
    @FXML
    private TableColumn<EstacionEnergia, String> colId;
    @FXML
    private TableColumn<EstacionEnergia, String> colUbicacion;
    @FXML
    private TableColumn<EstacionEnergia, String> colEstado;
    @FXML
    private Button btnAtras;
    @FXML
    private Button btnContinuar;
    @FXML
    private Label lblInfo;

    private ObservableList<EstacionEnergia> estaciones;
    private final String[] estadosPosibles = {"disponible", "mantenimiento", "mal estado"};

    public void switchMenuAjustes(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("menuAjustes.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        guardarEstados();

    }

    public void switchMenuAjustes2(ActionEvent event) throws IOException {
        guardarEstados();

        root = FXMLLoader.load(getClass().getResource("menuAjustes2.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    private void guardarEstados() {
        System.out.println("Estados de estaciones guardados:");
        for (EstacionEnergia estacion : AdmClases.listaEstaciones) {
            System.out.println("Estación " + estacion.getId() + ": " + estacion.getEstado());
        }
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        estaciones = FXCollections.observableArrayList(AdmClases.listaEstaciones);

        colId.setCellValueFactory(data ->
                new SimpleStringProperty("Estación " + data.getValue().getId())
        );

        colUbicacion.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getUbicacion())
        );

        colEstado.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEstado())
        );

        colEstado.setCellFactory(ComboBoxTableCell.forTableColumn(estadosPosibles));

        colEstado.setOnEditCommit(event -> {
            EstacionEnergia estacion = event.getRowValue();
            String nuevoEstado = event.getNewValue();
            estacion.setEstado(nuevoEstado);

            lblInfo.setText("Estado de Estación " + estacion.getId() +
                    " cambiado a: " + nuevoEstado);
        });

        tablaEstaciones.setEditable(true);
        tablaEstaciones.setItems(estaciones);

        lblInfo.setText("Haz clic en el estado de una estación para cambiarlo. " +
                "Total de estaciones: " + estaciones.size());


    }
    public void actualizarEstaciones() {
        estaciones = FXCollections.observableArrayList(AdmClases.listaEstaciones);
        tablaEstaciones.setItems(estaciones);
        tablaEstaciones.refresh();
    }

}