package logica;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

/**
 * Clase AdmClases
 * Esta clase se encargará de tener las listas de los diferentes objetos, llevar el id de la última instancia
 * creada, construirá algunos objetos
 * y tendrá la lista de los nombres que se utilizarán en la parte de creación automática
 */
public class AdmClases {
    private static AdmClases instance;
    Random random = new Random();
    public ArrayList<Ciudadano> listaCiudadanos = new ArrayList<>();
    public ArrayList<EdificioInteligente> listaEdificios = new ArrayList<>();
    public static ArrayList<EstacionEnergia> listaEstaciones = new ArrayList<>();
    public ArrayList<DroneVigilancia> listaDrones = new ArrayList<>();
    public ArrayList<RobotAsistente> listaRobots = new ArrayList<>();
    public ArrayList<String> nombresCiudadanos = new ArrayList<>();
    public ArrayList<String> nombresEdicicios = new ArrayList<>();
    public ArrayList<String> listaCalles = new ArrayList<>();
    public ArrayList<Evento> listaEventos = new ArrayList<>();
    public int identificacionActual = 100;
    public int procesadorActualDron = 100;
    public int idEdificioActual = 100;
    public int idEstacionActual = 100;
    public int procesadorActualRobot = 100;

    /**
     * Constructor de la clase con los nombres a utilizar
     */
    public AdmClases() {
        this.nombresCiudadanos.add("Santiago Ramírez");
        this.nombresCiudadanos.add("Damián Barrantes");
        this.nombresCiudadanos.add("Morelia Ramírez");
        this.nombresCiudadanos.add("Juan Jaime Jimenez");
        this.nombresCiudadanos.add("Robert Smith");
        this.nombresCiudadanos.add("Johnny Marr");
        this.nombresCiudadanos.add("Joseph Stalin");
        this.nombresCiudadanos.add("Juana de Arco");
        this.nombresCiudadanos.add("Napoleón Bonaparte");
        this.nombresCiudadanos.add("Jaime de Asturias");
        this.nombresCiudadanos.add("Darrow Andromedus");
        this.nombresCiudadanos.add("William Walker");
        this.nombresCiudadanos.add("Arthur Morgan");
        this.nombresCiudadanos.add("Ana Lisa Melano");
        this.nombresCiudadanos.add("Robert Deniro");
        this.nombresCiudadanos.add("Armando Paredes");
        this.nombresCiudadanos.add("Viktor Tsoi");
        this.nombresCiudadanos.add("Ewan McGregor");
        this.nombresCiudadanos.add("Thom Yorke");
        this.nombresCiudadanos.add("Dutch VanDerline");
        this.nombresCiudadanos.add("Francisco Ramírez");
        this.nombresCiudadanos.add("Joshua Baito");
        this.nombresCiudadanos.add("Akira Yamaoka");
        this.nombresCiudadanos.add("Armando Mendoza");
        this.nombresCiudadanos.add("Scott Wozniak");
        this.nombresCiudadanos.add("Solaire de Astora");
        this.nombresCiudadanos.add("Siegward of Catarina");
        this.nombresCiudadanos.add("Siegmeyer of Catarina");
        this.nombresCiudadanos.add("Gordon Ramsay");
        this.nombresCiudadanos.add("Cassius Felonious");
        this.nombresCiudadanos.add("Ada Lovelace");
        this.nombresCiudadanos.add("Rodia Raskolnikov");
        this.nombresCiudadanos.add("Yuri Razumikin");
        this.nombresCiudadanos.add("Mary Sunderland");
        this.nombresCiudadanos.add("James Sunderland");
        this.nombresCiudadanos.add("Jimmy Hopkins");

        this.nombresEdicicios.add("Amazon");
        this.nombresEdicicios.add("EvilCorp");
        this.nombresEdicicios.add("HotelDSabana");
        this.nombresEdicicios.add("Sleep in");
        this.nombresEdicicios.add("New Balance");
        this.nombresEdicicios.add("Tuna Can");
        this.nombresEdicicios.add("Joseph Stalin Hotel");
        this.nombresEdicicios.add("Juana de Arco Hotel");
        this.nombresEdicicios.add("Hotel Bonaparte");
        this.nombresEdicicios.add("Hotel Asturias");
        this.nombresEdicicios.add("Hotel Mars");
        this.nombresEdicicios.add("Hotel Fiodor");
        this.nombresEdicicios.add("Hotel Smiths");
        this.nombresEdicicios.add("Hotel Ramones");
        this.nombresEdicicios.add("Hotel Antarctica");
        this.nombresEdicicios.add("Hotel Kino");
        this.nombresEdicicios.add("Hotel Estado");
        this.nombresEdicicios.add("Hotel la Cura");

    }

    /**
     * Retorna la instancia de admClases
     * @return
     */
    public static AdmClases getInstance() {
        if (instance == null) {
            instance = new AdmClases();
        }
        return instance;
    }

    /**
     * @param nombreCiudadano nombre del ciudadano nuevo
     * @param nombreVivienda nombre de la vivienda del ciudadano nuevo
     * nuevoCiudadano crea un ciudadano con los parámetros que determinan su nombre y el de su vivienda
     */
    public void nuevoCiudadano(String nombreCiudadano, String nombreVivienda) {
        boolean tieneVivienda = false;
        EdificioInteligente edificio = null;
        for (EdificioInteligente e : listaEdificios) {
            if (e.getNombre().equals(nombreVivienda)) {
                tieneVivienda = true;
                edificio = e;
            }
        }
        Ciudadano ciudadano = new Ciudadano(nombreVivienda, nombreCiudadano, tieneVivienda, identificacionActual += 1);
        listaCiudadanos.add(ciudadano);
        if (edificio != null) {
            edificio.asignarCiudadano(ciudadano);
        }

    }

    /**
     * @param num número de ciudadanos a crear
     * nuevoCiudadanos crea num cantidad de ciudadanos automáticamente
     */
    public void nuevoCiudadanos(int num) {
        for (int i = 0; i < num; i++) {
            String nombreVivienda;
            Ciudadano nuevoCiudadano = new Ciudadano();
            for (int j = 0; j < listaEdificios.size(); j++) {
                if (!listaEdificios.get(j).isFull()) {
                    nombreVivienda = listaEdificios.get(j).getNombre();
                    listaEdificios.get(j).asignarCiudadano(nuevoCiudadano);
                    nuevoCiudadano.setVivienda(true);
                    nuevoCiudadano.setNombreVivienda(nombreVivienda);
                    nuevoCiudadano.setNombre(nombresCiudadanos.get(i % nombresCiudadanos.size()));
                    listaCiudadanos.add(nuevoCiudadano);
                    nuevoCiudadano.setId(identificacionActual += 1);
                    j = listaEdificios.size();
                } else {
                    System.out.println("No se pudo crear el ciudadano porque no hay espacio");
                }
            }
        }
    }

    /**
     * @param persona persona a asignar el robot
     * nuevoRobot crea un nuevo robot y lo asigna a persona
     */
    public void nuevoRobot(Ciudadano persona) {
        int bateria = random.nextInt(80) + 20;
        RobotAsistente nuevoRobot = new RobotAsistente(procesadorActualRobot, bateria, random.nextInt(6));
        listaRobots.add(nuevoRobot);
        procesadorActualRobot++;
        for (Ciudadano c : listaCiudadanos) {
            if (c.getId() == persona.getId()) {
                nuevoRobot.asignarCiudadano(c);
                if (c.getRobotsAsignados() == null) {
                    c.setRobotsAsignados(new ArrayList<>());
                }
                c.getRobotsAsignados().add(nuevoRobot);
            }
        }
    }

    /**
     * @param ciudadano ciudadano a destruir
     * destruirCiudadano recibe un ciudadano y lo elimina
     */
    public void destruirCiudadano(Ciudadano ciudadano){
        listaCiudadanos.remove(ciudadano);
        for (EdificioInteligente e: listaEdificios){
            e.retirarCiudadano(ciudadano);
        }
        if (!ciudadano.getRobotsAsignados().isEmpty()) {
            for (RobotAsistente r : ciudadano.getRobotsAsignados()) {
                r.setCiudadanoAsignado(0);
            }
        }
    }

    /**
     * @param nombre nombre del edificio a localizar
     * @return EdificioInteligente
     * localizarEdificio retorna el edificio con el nombre "nombre"
     */
    public EdificioInteligente localizarEdificio(String nombre){
        for (EdificioInteligente e: listaEdificios){
            if (e.getNombre().equalsIgnoreCase(nombre)){
                return e;
            }
        }
        return null;
    }

    /**
     * @param id id del ciudadano a localizar
     * @return Ciudadano
     * localizarCiudadano retorna el ciudadano con el id "id"
     */
    public Ciudadano localizarCiudadano(int id){
        for (Ciudadano c:listaCiudadanos){
            if(c.getId() == id){
                return c;
            }
        }
        return null;
    }

    /**
     * @param id procesador del robot a localizar
     * @return RobotAsistente
     * localizarRobot retorna el robot con el procesador "id"
     */
    public RobotAsistente localizarRobot(int id){
        for(RobotAsistente r:listaRobots){
            if(r.getProcesador() == id){
                return r;
            }
        }
        return null;
    }

    /**
     * @param ciudadano ciudadano a mudar
     * @param edificio edificio a mudar al ciudadano
     * mudarCiudadano mueve el ciudadano "ciudadano" al edificio inteligente "edificio"
     */
    public void mudarCiudadano(Ciudadano ciudadano, EdificioInteligente edificio){
        if (!edificio.isFull() && !edificio.getInquilinos().contains(ciudadano)){
            localizarEdificio(ciudadano.getNombreVivienda()).getInquilinos().remove(ciudadano);
            ciudadano.setNombreVivienda(edificio.getNombre());
            edificio.getInquilinos().add(ciudadano);
        }
    }

    /**
     * @param robot robot a eliminar
     * destruirRobot elimina el robot "robot" y lo saca de las listas correspondientes
     */
    public void destruirRobot(RobotAsistente robot){
        listaRobots.remove(robot);
        for (Ciudadano c:listaCiudadanos){
            if(c.getRobotsAsignados().contains(robot)){
                c.getRobotsAsignados().remove(robot);
            }
        }
    }

    /**
     * @param robot robot a reasignar
     * @param ciudadano ciudadano a reasignar al robot
     * reasignarRobot cambia el propietario del robot asistente "robot" al ciudadano "ciudadano"
     */
    public void reasignarRobot(RobotAsistente robot, Ciudadano ciudadano){
        localizarCiudadano(robot.getCiudadanoAsignado()).getRobotsAsignados().remove(robot);
        ciudadano.getRobotsAsignados().add(robot);
    }
}