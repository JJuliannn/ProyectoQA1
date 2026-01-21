package logica;

import java.util.List;

/**
 * Clase DroneVigilancia se encargará de patrullar, en caso de que patrulle podrán detectarse los
 * eventos que suceden en sus calles asignadas, en su defecto debe recargar en una estación de energía
 */
public class DroneVigilancia {
    private int procesador;
    private int nivelBateria;
    private boolean patrulla;
    private boolean estadoAlerta;
    private String calle;
    private Parametros parametros = Parametros.get();
    private static boolean regla = true;

    /**
     * procesador es el identificador de dicho drone.
     * nivelBateria indica el nivel de batería actual del drone
     * patrulla indica si el drone se halla patrullando o no
     * estadoAlerta indica si el drone se haya en estado de Alerta/batería no lo suficientemente alta para continuar con el patrullaje
     */

    /** constructor de la clase*/
    public DroneVigilancia(int procesador, int nivelBateria) {
        this.procesador = procesador;
        this.nivelBateria = nivelBateria;
        this.patrulla = false;
        this.estadoAlerta = false;
    }
    /**
     * Rebaja el porcentaje de carga correspondiente a las horas de vuelo que lleve en patrullaje
     * */
    public boolean patrullaje(List<EstacionEnergia> estaciones,int hora) {
        boolean patrullo = false;
        if (nivelBateria >= parametros.bateriaMinDrone && nivelBateria != 0 || !regla) {
            nivelBateria -= 25;
            estadoAlerta = false;
            patrullo = true;
            if (nivelBateria < parametros.bateriaMinDrone && regla) {
                estadoAlerta = true;
                EstacionEnergia e = buscarEstacionDisponible(estaciones);
                if (e != null) {
                    irAEstacionYRecargar(e, hora);
                }
            }
        }else{
            estadoAlerta = true;
            EstacionEnergia e = buscarEstacionDisponible(estaciones);
            if (e != null) {
                irAEstacionYRecargar(e, hora);
            }
        }

        return patrullo;
    }

    /**
     * @param estaciones
     * @return
     * buscarEstacionDisponible retorna una estacion de la lista estaciones
     * si la misma retorna true en estacion.disponibilidad()
     */
    public EstacionEnergia buscarEstacionDisponible(List<EstacionEnergia> estaciones) {
        /**Se encarga de buscar una estación de energía disponible cuando el drone requiera de carga*/
        for (EstacionEnergia e : estaciones) {
            if (e.disponibilidad()) {
                return e;
            }
        }
        return null;
    }

    /**
     * @param e Estacion en la que se va a recargar
     * @param hora hora actual de la simulación
     * irAestacionYRecargar llama a la funcion recargarDispositivo de la estación E y le envía la hora,
     * el tipo y el id del dron
     */
    public void irAEstacionYRecargar(EstacionEnergia e, int hora) {
        /**Se encarga de enviar el drone a la estación de energía disponible y de recargar respectivamente*/
        boolean exito = e.recargarDispositivo("dron", procesador,hora);
    }

    /**
     * @param lista lista de estaciones de energía
     * retirar busca en lista si el dron está en una estación de energía, si lo está, lo retira de ella
     */
    public void retirar(List<EstacionEnergia> lista){
        for (EstacionEnergia estacion : lista){
            for(int j = estacion.getDrones().size() - 1; j >= 0; j--){
                if (estacion.getDrones().get(j).equals(String.valueOf(procesador))){
                    recargar();
                    estacion.AnadirEliminar(false);
                    estacion.setDronesCargando(estacion.getDronesCargando() - 1);
                    estadoAlerta = false;
                    System.out.println("Dron " + procesador + " recargado correctamente.");
                    estacion.getDrones().remove(j);
                    return;
                }
            }
        }
    }

    /**
     * recargar cambia el nivel de la batería a 100
     */
    public void recargar(){
        nivelBateria = 100;
    }



    public int getProcesador() {
        return procesador;
    }

    public void setProcesador(int procesador) {
        this.procesador = procesador;
    }

    public int getNivelBateria() {
        return nivelBateria;
    }

    public void setNivelBateria(int nivelBateria) {
        this.nivelBateria = nivelBateria;
    }

    public boolean isPatrulla() {
        return patrulla;
    }

    public void setPatrulla(boolean patrulla) {
        this.patrulla = patrulla;
    }

    public void setEstadoAlerta(boolean estadoAlerta) {
        this.estadoAlerta = estadoAlerta;
    }

    public void setCalle(String calle){
        this.calle = calle;
    }
    public String getCalle(){
        return calle;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Id ").append(procesador).append(", Bateria: ").append(nivelBateria).append(", Estado de alerta: ");
        sb.append(estadoAlerta).append(", Patrulla: ").append(patrulla);
        if (patrulla) {
            sb.append(" Patrulla en la calle: ").append(calle);
        }
        return sb.toString();
    }
    public boolean isEstadoAlerta(){
        return estadoAlerta;
    }
    public static void setRegla(boolean regla1){
        regla = regla1;
    }
}