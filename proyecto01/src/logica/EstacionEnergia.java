package logica;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * La estación de energía se encarga de recargar los elementos que lo necesiten,
 * esta tiene una capacidad máxima y un registro de los elementos que entran
 */
public class EstacionEnergia {
    private int id;
    private String estado;
    private String descripcion;
    private String ubicacion;
    private int capacidad;
    private int robotsCargando;
    private int dronesCargando;
    private ArrayList<String> registro = new ArrayList<>();
    private ArrayList<String> drones = new ArrayList<>();
    private ArrayList<String> robots = new ArrayList<>();
    private double serviciosUltimaHora = 0;


    public static final int capacidadMax = 5;

    /**
     * id indica la serie de números/letras que identifican a la estación de energía
     * estado indica si la estación está en mal estado, mantenimiento o disponible
     * descripcion //
     * ubicacion indica el sector en el que se haya la estación
     * capacidad indica el número de dispositivos que se permiten en la estación a la vez
     * robotsCargando indican la cantidad de robots que se cargan en ese momento
     * dronesCargando indican la cantidad de drones que se cargan en ese momento
     */
    public EstacionEnergia(int id,String ubicacion) {
    /** constructor de la clase*/
        this.id = id;
        this.estado = "disponible";
        this.descripcion = "";
        this.ubicacion = ubicacion;
        this.capacidad = 5;
        this.robotsCargando = 0;
        this.dronesCargando = 0;
    }
    //   public void registros(tipo, procesador) {}
    //datos de cada recarga

    /**
     * @param anadir boolean se añade o se elimina
     * AnadirEliminar maneja la capacidad de la estación dependiendo de si el elemento se elimina o se agrega
     */
    public void AnadirEliminar(boolean anadir){
        /** Se encarga de añadir y eliminar dispositivos que se encuentran cargando en la estación*/
        if (anadir) {
                capacidad --;
                System.out.println("Elemento añadido. Capacidad actual: " + capacidad);
        } else {
                capacidad++;
                System.out.println("Elemento eliminado. Capacidad actual: " + capacidad);
        }
    }
    /** Se encarga de indicar disponibilidad/espacio en la estación*/
    public boolean disponibilidad(){

        return capacidad <= capacidadMax && capacidad> 0;

    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getCapacidadMax(){return capacidadMax;}

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getRobotsCargando() {
        return robotsCargando;
    }

    public void setRobotsCargando(int robotsCargando) {
        this.robotsCargando = robotsCargando;
    }

    public int getDronesCargando() {
        return dronesCargando;
    }

    public void setDronesCargando(int dronesCargando) {
        this.dronesCargando = dronesCargando;
    }

    /**
     * @param tipo si es dron o robot
     * @param idProcesador procesador del elemento
     * @param hora hora actual de la simulación
     * @return boolean exito
     * recargarDispositivo recibe y recarga los dispositivos que fueron ingresados
     */
    public boolean recargarDispositivo(String tipo, int idProcesador, int hora) {

        if (!disponibilidad()) {
            System.out.println("Estación " + id + " no disponible o llena.");
            return false;
        }
        if (tipo.equalsIgnoreCase("dron")){
            drones.add(String.valueOf(idProcesador));
        }
        else if (tipo.equalsIgnoreCase("robot")){
            robots.add(String.valueOf(idProcesador));
        }

        AnadirEliminar(true);
        registro.add(tipo + " " + idProcesador + " hora: " + hora + ":00 "+ LocalDate.now());
        serviciosUltimaHora += 1;
        if (tipo.equalsIgnoreCase("dron")) {
            dronesCargando++;
        } else if (tipo.equalsIgnoreCase("robot")) {
            robotsCargando++;
        }

        // registros(tipo, idProcesador);
        return true;
    }

    @Override
    public String toString() {
        return "Id: " + id + ", Ubicacion: " + ubicacion + ", Estado: " + estado + ", Descripcion: " +
                descripcion + ", Capacidad: " + capacidad + "\n" + "Registro: " + registro;
    }
    public ArrayList<String> getDrones(){
        return drones;
    }
    public ArrayList<String> getRobots(){
        return robots;
    }
    public ArrayList<String> getRegistro(){
        return registro;
    }
    public double getServiciosUltimaHora(){return serviciosUltimaHora;}
    public void setServiciosUltimaHora(double serviciosUltimaHora){
        this.serviciosUltimaHora = serviciosUltimaHora;
    }
}
