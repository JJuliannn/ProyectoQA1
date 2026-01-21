package javaFX.dashboard;

import javafx.beans.property.*;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class KPIs extends VBox {

    public enum Tipo {
        INFO, EXITO, ADVERTENCIA, PELIGRO
    }

    private final StringProperty titulo = new SimpleStringProperty();
    private final StringProperty valor = new SimpleStringProperty();
    private final StringProperty seccion = new SimpleStringProperty();
    private final ObjectProperty<Tipo> tipo = new SimpleObjectProperty<>(Tipo.INFO);

    private Label tituloLabel;
    private Label valorLabel;
    private Label seccionLabel;

    public KPIs(String titulo, String valor, String seccion) {
        this(titulo, valor, seccion, Tipo.INFO);
    }

    public KPIs(String titulo, String valor, String seccion, Tipo tipo) {
        setTitulo(titulo);
        setValor(valor);
        setSeccion(seccion);
        setTipo(tipo);

        inicializarKPI();
        setupBindings();
        aplicarEstilo();
    }

    private void inicializarKPI() {
        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPrefSize(180, 140);
        getStyleClass().add("kpi");

        tituloLabel = new Label();
        tituloLabel.getStyleClass().add("kpi-titulo");

        valorLabel = new Label();
        valorLabel.getStyleClass().add("kpi-valor");

        seccionLabel = new Label();
        seccionLabel.getStyleClass().add("kpi-seccion");

        getChildren().addAll(tituloLabel, valorLabel, seccionLabel);
    }

    private void setupBindings() {
        tituloLabel.textProperty().bind(titulo);
        valorLabel.textProperty().bind(valor);
        seccionLabel.textProperty().bind(seccion);

        tipo.addListener((obs, tipoViejo, tipoNuevo) -> {
            getStyleClass().removeAll("kpi-info", "kpi-exito",
                    "kpi-advertencia", "kpi-peligro");
            getStyleClass().add("kpi-" + tipoNuevo.name().toLowerCase());
        });
    }

    private void aplicarEstilo() {
        getStyleClass().add("kpi-" + getTipo().name().toLowerCase());
    }

    public String getTitulo() {
        return titulo.get();
    }

    public void setTitulo(String title) {
        this.titulo.set(title);
    }

    public StringProperty tituloProperty() {
        return titulo;
    }

    public String getValor() {
        return valor.get();
    }

    public void setValor(String value) {
        this.valor.set(value);
    }

    public StringProperty valorProperty() {
        return valor;
    }

    public String getSeccion() {
        return seccion.get();
    }

    public void setSeccion(String unit) {
        this.seccion.set(unit);
    }

    public StringProperty seccionProperty() {
        return seccion;
    }

    public Tipo getTipo() {
        return tipo.get();
    }

    public void setTipo(Tipo type) {
        this.tipo.set(type);
    }

    public ObjectProperty<Tipo> tipoProperty() {
        return tipo;
    }
}