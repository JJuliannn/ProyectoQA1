package logica;

import java.util.ArrayList;

/**
 * Clase Parámetros llevará los números y listas necesarios para que la comunicación entre clases y
 * el usuario sea correcta
 */
public class Parametros {
//
    private static Parametros instance =  new Parametros();

    public int cantEdificios = 4;
    public int cantEstaciones = 5;
    public int cantDrones = 4;
    public ArrayList<String> listaEventos = new ArrayList<>();
    public int bateriaMinRobot;
    public int bateriaMinDrone;
    public int gestColision = 1;
    public int gestCongestion = 2;
    public int gestObraPub = 3;
    public int gestDerrame = 4;
    public int gestIncendio = 1;
    public int gestHumo = 2;
    public int gestGases = 3;
    public int gestAccidente = 4;
    public int gestAmbulancias = 1;
    public int umbralPorcentaje = 25;
/**
 * cantEdificios contiene la cantidad de edificios que se deben crear al principio de la simulación
 * cantEstaciones contiene la cantidad de estaciones que se deben crear al principio de la simulación
 * listaEventos contiene la lista de los eventos que pueden suceder
 * bateriaMinRobot contiene la batería mínima que pueden tener los robots
 * bateriaMinDrone contiene la batería mínima que pueden tener los drones
 * gestColision, gestCongestion, gestObraPub, gestDerrame, gestIncendio, gestHumo, gestGases,
 * gestAccidente, gestAmbulancias contienen la acción que debe realizarse con respecto a cada evento
 */



    /**
     * Constructor de Parametros
     */
    public Parametros() {}
    public static Parametros get() {
        return instance;
    }
}