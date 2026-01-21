package javaFX.dashboard;

import javaFX.controladorSimulacion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;

import logica.*;

import java.util.HashMap;
import java.util.Map;

public class manejoClases {
    private final AdmClases adm = AdmClases.getInstance();
    private final ObservableList<Evento> eventos = FXCollections.observableArrayList();
    private final ObservableList<DroneVigilancia> drones = FXCollections.observableArrayList();
    private final ObservableList<RobotAsistente> robots = FXCollections.observableArrayList();
    private final ObservableList<EdificioInteligente> edificios = FXCollections.observableArrayList();
    private final ObservableList<EstacionEnergia> estaciones = FXCollections.observableArrayList();

    private final FilteredList<RobotAsistente> robotsEnAlerta;
    private final FilteredList<DroneVigilancia> dronesEnAlerta;
    private final FilteredList<Evento> eventosNoResueltos;
    private final FilteredList<EdificioInteligente> edificiosCapacidad;
    private final FilteredList<EstacionEnergia> estacionesDisponibles;

    public manejoClases() {
        robotsEnAlerta = new FilteredList<>(robots, robot -> robot.isEstadoAlerta());

        dronesEnAlerta = new FilteredList<>(drones, dron -> dron.isEstadoAlerta());

        eventosNoResueltos = new FilteredList<>(eventos, evento -> !evento.isResuelto());

        edificiosCapacidad = new FilteredList<>(edificios, edificio ->
                edificio.getCapacidad() > 0
        );
        estacionesDisponibles = new FilteredList<>(estaciones, estacion ->
                estacion.disponibilidad()
        );
    }

    public IntegerBinding getTotalRobotsBinding() {
        return Bindings.size(robots);
    }

    public IntegerBinding getRobotsEnAlertaBinding() {
        return Bindings.size(robotsEnAlerta);
    }

    public IntegerBinding getTotalDronesBinding() {
        return Bindings.size(drones);
    }

    public IntegerBinding getTotalEdificiosBinding() {
        return Bindings.size(edificios);
    }

    public IntegerBinding getEventosBinding(){return Bindings.size(eventos);}

    public IntegerBinding getEventosNoResueltosBinding() {
        return Bindings.size(eventosNoResueltos);
    }

    public IntegerBinding getTotalEstacionesBinding() {
        return Bindings.size(estaciones);
    }

    public IntegerBinding estacionesDisponiblesBinding() {
        return Bindings.size(estacionesDisponibles);
    }

    public ObservableList<Evento> getEventos() {
        return eventos;
    }

    public ObservableList<DroneVigilancia> getDrones() {
        return drones;
    }

    public ObservableList<RobotAsistente> getRobots() {
        return robots;
    }

    public ObservableList<EdificioInteligente> getEdificios() {
        return edificios;
    }

    public ObservableList<EstacionEnergia> getEstaciones() {
        return estaciones;
    }

    public FilteredList<RobotAsistente> getRobotsEnAlerta() {
        return robotsEnAlerta;
    }

    public FilteredList<DroneVigilancia> getDronesEnAlerta() {
        return dronesEnAlerta;
    }

    public FilteredList<Evento> getEventosNoResueltos() {
        return eventosNoResueltos;
    }

    public FilteredList<EdificioInteligente> getEdificiosCapacidad() {
        return edificiosCapacidad;
    }

    public FilteredList<EstacionEnergia> getEstacionesDisponibles() {
        return estacionesDisponibles;
    }

    public void cargarDatosIniciales() {
        cargaRobots();
        cargaEdificios();
        cargaDrones();
        cargaEstaciones();
        cargaEventos();
    }

    public void cargaRobots() {
        if (adm.listaRobots != null) {
            robots.addAll(adm.listaRobots);
        }
    }

    public void cargaEdificios() {
        if (adm.listaEdificios != null) {
            edificios.addAll(adm.listaEdificios);
        }
    }

    public void cargaDrones() {
        if (adm.listaDrones != null) {
            drones.addAll(adm.listaDrones);
        }
    }

    public void cargaEstaciones() {
        if (adm.listaEstaciones != null) {
            estaciones.addAll(adm.listaEstaciones);
        }
    }

    public void cargaEventos() {
        controladorSimulacion cont = controladorSimulacion.getInstance();
        if (cont.getEventosRecientes() != null) {
            eventos.clear();
            eventos.addAll(cont.getEventosRecientes());
        }
    }

    public void reiniciarDatos() {
        robots.clear();
        edificios.clear();
        drones.clear();
        eventos.clear();
        estaciones.clear();

        cargarDatosIniciales();
    }

    public int contarEventosPorEdificio(EdificioInteligente edificio) {
        return (int) eventos.stream()
                .filter(evento -> evento.getEdificio() != null &&
                        evento.getEdificio().equals(edificio))
                .count();
    }

    public Map<String, Integer> calcularRechazoPorTarea() {
        Map<String, Integer> rechazosPorTarea = new HashMap<>();

        for (RobotAsistente.Tareas tarea : RobotAsistente.Tareas.values()) {
            rechazosPorTarea.put(tarea.getTipoTarea(), 0);
        }

        for (RobotAsistente robot : robots) {
            if (robot.getTarea() != null && !robot.puedeEjecutar()) {
                String tipoTarea = robot.getTarea().getTipoTarea();
                rechazosPorTarea.put(tipoTarea, rechazosPorTarea.get(tipoTarea) + 1);
            }
        }

        return rechazosPorTarea;
    }

}