package logica;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase logica.RobotAsistente creada por Damian Barrantes
 * Esta clase va a contener los atributos, metodos, setters y getters necesarios
 * para el funcionamiento de el logica.RobotAsistente y su interaccion con las demas clases
 */

public class RobotAsistente {
    /**
     * Enumeration Tarea que contien los atributos y metodos para las distintas tareas
     * El atributo procesador va a definir el id unico del robot
     * El atributo nivelBateria va a verificar el nivel de bateria
     * El atributo ciudadano va a verificar si ya esta asignado
     * El atributo ciudadanoAsignado va a poner el nombre del ciudadano
     * El atributo tarea va a poner la tarea actual del robot
     * El atributo estadoAlerta va a verificar si el robot se encuentra en dicho estado
     */
    public enum Tareas {
        //Constructor con parametros
        agendarCita("Agendar una cita medica", 5),
        asearDormitorio("Asear el dormitorio", 15),
        elaborarLista("Elaborar una lista de alimentos para comprar", 10),
        regarPlantas("Regar las plantas", 5),
        darPaseo("Dar paseo con el ciudadano en el exterior", 20),
        reunionCiudadano("Asistir con el ciudadano a una reunion en otro edificio inteligente", 25);

        //Atributos
        private String tipoTarea;
        private int consumoBateria;

        //Constructor
        Tareas(String tipoTarea, int consumoBateria){
            this.tipoTarea = tipoTarea;
            this.consumoBateria = consumoBateria;
        }

        public String getTipoTarea() {
            return tipoTarea;
        }
        public int getConsumoBateria() {
            return consumoBateria;
        }

    }

    private int procesador;
    private int nivelBateria;
    private boolean ciudadano;
    private int ciudadanoAsignado;
    private Tareas tarea;
    private boolean estadoAlerta;
    private ArrayList<String> registro = new ArrayList<>();
    private Parametros parametros = Parametros.get();
    private int rango;
    private static boolean regla = true;

    /**
     * El metodo asignarCiudadano va a asignar el robot a dicho ciudadano.
     * El metodo obtenerBateria va a devolver el nivel de bateria
     * El metodo estaAsignado va a verificar si el robot esta asignado
     * El metodo ejecutarTarea va a verificar la tarea y el nivel de bateria para ver ejecutar la tarea
     */

    public void asignarCiudadano(Ciudadano residente){
        if(ciudadano){
            System.out.println("El robot ya se encuentra asigando");
        }else {
            ciudadano = true;
            ciudadanoAsignado = residente.getId();
            System.out.println("Se asigno correctamente el robot asistente numero " + procesador);
        }
    }

    /**
     * @param hora hora actual de la simulación
     * @param estaciones lista de estaciones
     * ejecutarTarea si la batería está encima del mínimo ejecuta la tarea que tiene asignada, bajando la batería,
     * si la batería está debajo del mínimo busca una estación en estaciones y si encuentra una estación, recarga
     */
    public void ejecutarTarea(int hora, List<EstacionEnergia> estaciones){
        if (nivelBateria >= parametros.bateriaMinRobot || !regla){
            estadoAlerta = false;
            nivelBateria = nivelBateria - tarea.getConsumoBateria();//Aqui va el valor de cada una de las tareas;
            registro.add(tarea + " " + hora +":00 " + LocalDate.now());
            if(nivelBateria < parametros.bateriaMinRobot && regla){
                estadoAlerta = true;
                EstacionEnergia e = buscarEstacionDisponible(estaciones);
                if (e != null) {
                    irAEstacionYRecargar(e,hora);
                }
            }
        }
        else{
            estadoAlerta = true;
            EstacionEnergia e = buscarEstacionDisponible(estaciones);
            if (e != null) {
                irAEstacionYRecargar(e,hora);
            }
        }
    }

    /**
     * puedeEjecutar retorna si el robot puede ejecutar la tarea que tiene asignada
     * @return boolean se pueje ejecutar
     */
    public boolean puedeEjecutar(){
        return tarea != null && nivelBateria >= tarea.getConsumoBateria() || !regla;
    }
    /**
     * @param estaciones lista de estaciones
     * @return Estacion que está disponible
     * buscarEstacionDisponible retorna una estacion de la lista estaciones
     * si la misma retorna true en estacion.disponibilidad()
     */
    public EstacionEnergia buscarEstacionDisponible(List<EstacionEnergia> estaciones) {
        /**Se encarga de buscar una estación de energía disponible cuando el drone requiera de carga*/
        for (EstacionEnergia e : estaciones) {
            if (e.getEstado().equalsIgnoreCase("disponible") && e.disponibilidad()) {
                return e;
            }
        }
        return null;
    }

    /**
     * @param e estación para recargar
     * @param hora hora actual de la simulación
     * irAestacionYRecargar llama a la funcion recargarDispositivo de la estación E y le envía la hora,
     * el tipo y el id del robot
     */
    public void irAEstacionYRecargar(EstacionEnergia e,int hora) {
        /**Se encarga de enviar el drone a la estación de energía disponible y de recargar respectivamente*/
        boolean exito = e.recargarDispositivo("robot", procesador,hora);
    }

    /**
     * @param lista lista de estaciones
     *retirar busca en lista si el robot está en una estación de energía, si lo está, lo retira de ella
     */
    public void retirar(List<EstacionEnergia> lista){
        for (EstacionEnergia estacion : lista){
            for(int j = estacion.getRobots().size() - 1; j >= 0; j--){
                if (estacion.getRobots().get(j).equals(String.valueOf(procesador))){
                    setNivelBateria(100);
                    estacion.AnadirEliminar(false);
                    estacion.setRobotsCargando(estacion.getDronesCargando() - 1);
                    estadoAlerta = false;
                    System.out.println("Robot " + procesador + " recargado correctamente.");
                    estacion.getRobots().remove(j);
                    return;
                }
            }
        }
    }
    /** Constructores del robot */
    public RobotAsistente() {
    }
    public RobotAsistente(int procesador, int nivelBateria, int rango) {
        this.procesador = procesador;
        this.nivelBateria = nivelBateria;
        this.rango = rango;
    }

    public int getProcesador() {return procesador;}
    public int getNivelBateria() {return nivelBateria;}
    public boolean isCiudadano() {return ciudadano;}
    public int getCiudadanoAsignado() {return ciudadanoAsignado;}
    public Tareas getTarea() {return tarea;}
    public int getRango(){return rango;}
    public boolean isEstadoAlerta() {return estadoAlerta;}


    public void setProcesador(int procesador) {this.procesador = procesador;}
    public void setNivelBateria(int nivelBateria) {this.nivelBateria = nivelBateria;}
    public void setCiudadano(boolean ciudadano) {this.ciudadano = ciudadano;}
    public void setCiudadanoAsignado(int ciudadanoAsignado) {this.ciudadanoAsignado = ciudadanoAsignado;}

    public void setTarea(Tareas tarea) {this.tarea = tarea;}

    public void setEstadoAlerta(boolean estadoAlerta) {this.estadoAlerta = estadoAlerta;}

    /**
     * @param tarea
     * asignarTareaAleatoria cambia la tarea asignada del robot con respecto a el int tarea
     */
    public void asignarTareaAleatoria(int tarea){
        if (tarea == 0){
            setTarea(Tareas.asearDormitorio);
        }
        else if(tarea == 1){
            setTarea(Tareas.agendarCita);
        }
        else if(tarea == 2){
            setTarea(Tareas.darPaseo);
        }
        else if(tarea == 3){
            setTarea(Tareas.elaborarLista);
        }
        else if(tarea == 4){
            setTarea(Tareas.regarPlantas);
        }
        else if (tarea == 5){
            setTarea(Tareas.reunionCiudadano);
        }
    }

    public String toString() {
        return "Robot Asistente #" + procesador + ", Id ciudadano: " + ciudadanoAsignado + ", Nivel de bateria: " + nivelBateria + "% , Tarea: " + tarea + ", Estado alerta: " + estadoAlerta
                + "\n" + registro;
    }
    public static void setRegla(boolean regla1){
        regla = regla1;
    }
}
