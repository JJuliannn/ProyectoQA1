package logica; /**
 * Clase logica.Ciudadano creada por Damian Barrantes
 * Esta clase va a contener los atributos, metodos, setters y getters necesarios
 * para el funcionamiento de el logica.Ciudadano y su interaccion con las demas clases
 */
import java.util.ArrayList;
public class Ciudadano {
    /**
     * El atributo nombre va a definir el nombre unico del ciudadano
     * El atributo vivienda va a verificar que el ciudadano tenga vivienda
     * El atributo nombreVivienda va a devolver el nombre de la vivienda
     */
    private String nombre;
    private boolean vivienda;
    private int id;
    private String nombreVivienda;
    private ArrayList<RobotAsistente> robotsAsignados = new ArrayList<>();

    /**
     * El metodo dondeReside va a devolver el nombre del edificio en el que reside si tieneVivienda es true
     * El metodo setVivienda va a poner el ciudadano en una vivienda solo si el atributo de vivienda es False
     * El metodo quitarVivienda va a remover el ciudadano de la vivienda y cambiar su estatus a false
     */

    public String dondeReside(){
        if(vivienda){
            return nombreVivienda;
        }else
            return "El ciudadano no reside en ningun edificio en este momento.";
    }

    /**
     * @return String
     * robots retorna un String con los robots que pertenecen al ciudadano
     */
    public String robots(){
        StringBuilder sb = new StringBuilder();
        if(robotsAsignados != null){
            for(RobotAsistente robot: robotsAsignados){
                sb.append(robot.getProcesador()).append(", ");
            }
        }else{
            sb.append("No hay robots asignados");
        }
        return sb.toString();
    }


    public void setVivienda(boolean vivienda) {
        this.vivienda = vivienda;
    }
    /** Constructores del ciudadano */
    public Ciudadano() {
    }
    public Ciudadano(String nombreVivienda, String nombre, boolean vivienda,int id) {
        this.nombreVivienda = nombreVivienda;
        this.nombre = nombre;
        this.vivienda = vivienda;
        this.id = id;
    }

    public String getNombre() {return nombre;}
    public String getNombreVivienda() {return nombreVivienda;}
    public int getId(){return id;}
    public ArrayList<RobotAsistente> getRobotsAsignados(){return robotsAsignados;}

    public void setNombre(String nombre){this.nombre = nombre;}
    public void setNombreVivienda(String nombreVivienda) {this.nombreVivienda = nombreVivienda;}
    public void setId(int id){this.id = id;}
    public void setRobotsAsignados(ArrayList<RobotAsistente> robotsAsignados) {this.robotsAsignados = robotsAsignados;}

    public String toString(){
        return id + " Nombre: " + nombre + " Lugar de residencia: " + nombreVivienda + " " + robots();
    }
    public String toString2(){
        return id + " " + nombre;
    }
}
