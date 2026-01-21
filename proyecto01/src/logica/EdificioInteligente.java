package logica;

import java.util.ArrayList;

/**
 * EdificioIngeligente será el lugar donde residan los ciudadanos y que sirven como referencia
 * para recolección de datos
 */
public class EdificioInteligente {
    private ArrayList<Ciudadano> inquilinos = new ArrayList<>();
    private int espacioMax;
    private String nombre;
    private int id;
    private String ubicacion;


    /**
     * espaciosDisponibles indica los espacios disponilbles para ciudadanos
     * espacioMax indica el espacio máximo en el edificio
     * nombre indica el nombre del edificio
     * id indica el id del edificio
     * ubicacion indica la ubicación del hotel Avenida-calle
     */
    /**
     * Constructores de la clase
     */
    public EdificioInteligente(){

    }
    /** constructor de la clase*/
    public EdificioInteligente(int espacioMax, String nombre, int id){
        this.espacioMax = espacioMax;
        this.nombre = nombre;
        this.id = id;
    }

    /**
     * asignarCiudadano le da la vivienda al ciudadano y reduce la cantidad de espacio disponible
     * @param ciudadano Ciudadano a asignar
     * @return boolean exito
     */
    public boolean asignarCiudadano(Ciudadano ciudadano){
        if (inquilinos.size() < espacioMax){
            ciudadano.setVivienda(true);
            inquilinos.add(ciudadano);
            return true;
        }
        return false;
    }

    /**
     * retirarCiudadano elimina la vivienda del ciudadano y aumenta la cantidad de espacio disponible
     * @param ciudadano Ciudadano a retirar
     * @return boolean exito
     */
    public boolean retirarCiudadano(Ciudadano ciudadano){
        if(ciudadano.dondeReside().equals(this.nombre)){
            ciudadano.setVivienda(false);
            inquilinos.remove(ciudadano);
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * @return booleano está lleno
     * retorna booleano que indica si el edificio está lleno
     */
    public boolean isFull(){
        if (espacioMax <= inquilinos.size()){
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * @return int espacios disponibles
     * retorna la cantidad de espacios disponibles
     */
    public int espacioDisponibles(){
        return espacioMax - inquilinos.size();
    }

    /**
     * @return String inquilinos
     * retorna la información de los inquilinos
     */
    public String inquilinosViviendo(){
        String inquilino = "";
        if (inquilinos.isEmpty()){
            inquilino = "No tiene inquilinos";
        }
        else{
            for (Ciudadano c : inquilinos){
                inquilino += c.getNombre() + ", ";
            }
        }
        return inquilino;
    }

    public String getNombre(){
        return nombre;
    }
    public void setUbicacion(String ubicacion){
        this.ubicacion = ubicacion;
    }

    //Get
    public int getId(){return id;}

    public String getUbicacion(){
        return ubicacion;
    }

    @Override
    public String toString() {
        return "Nombre del edificio: " + nombre + ", Ubicacion: " + ubicacion + ", Espacio disponible: " +
                espacioDisponibles() + ", Personas viviendo: " + inquilinosViviendo();
    }

    /**
     * @return int cantidad de robots
     * getRobotsTotales retorna la cantidad de robots que hay en el edificio
     */
    public int getRobotsTotales(){
        int robotsTotales = 0;
        for(Ciudadano c: inquilinos){
            for(RobotAsistente r :c.getRobotsAsignados()){
                robotsTotales += 1;
            }
        }
        return robotsTotales;
    }

    /**
     * @return int robots en alerta
     * getRobotsEnAlerta retorna la cantidad de robots en estado de alerta en el edificio
     */
    public int getRobotsEnAlerta(){
        int robotsTotales = 0;
        for(Ciudadano c: inquilinos){
            for(RobotAsistente r :c.getRobotsAsignados()){
                if(r.isEstadoAlerta()){
                    robotsTotales += 1;
                }
            }
        }
        return robotsTotales;
    }

    /**
     * @return int porcentaje en alerta
     * getPorcentajeAlerta retorna el porcentaje de robots en alerta en el edificio
     */
    public int getPorcentajeAlerta(){
        int totales = getRobotsTotales();
        int alertas = getRobotsEnAlerta();
        if (totales >0) {
            return alertas * 100 / totales;
        }
        else{
            return 0;
        }
    }
    public int getCapacidad(){
        return espacioMax;
    }
    public ArrayList<Ciudadano> getInquilinos(){
        return inquilinos;
    }

    /**
     * @return int ciudadanos con robot
     * getCiudadanoConRobot retorna la cantidad de ciudadanos que tienen al menos un robot en el edificio
     */
    public int getCiudadanosConRobot(){
        int totales = 0;
        for (Ciudadano c: inquilinos) {
            if (!c.getRobotsAsignados().isEmpty()){
                totales++;
            }
        }
        return totales;
    }
}

