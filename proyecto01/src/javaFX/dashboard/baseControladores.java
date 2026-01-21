package javaFX.dashboard;

import javafx.fxml.FXML;


public abstract class baseControladores {


    @FXML
    public void initialize() {
        inicializarSeccion();
    }

    protected abstract void inicializarSeccion();


    protected abstract void setupCharts();


    protected abstract void updateData();
}