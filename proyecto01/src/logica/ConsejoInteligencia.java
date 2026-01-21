package logica;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

/**
 * Clase Consejo Inteligencia se encargará de recibir los eventos que pudieron ser detectados por los drones
 * decidirá la solución a realizar y llevará el registro de eventos ocurridos y solucionados
 */
public class ConsejoInteligencia {

    private List<String> registro = new ArrayList<>();

    public ConsejoInteligencia(){}
/**registro es la lista que lleva el registro de actividades del logica.ConsejoInteligencia*/
    /**gestionarEvento recibe un número que indica la acción que debe realizar, realiza el registro*/
    public void gestionarEvento(int procesador,int evento, String anomalia,int hora){
        String accion;
        if (evento == 1){
            System.out.println("Contactando bomberos");
            accion = " Se contactaron bomberos";
        }
        else if(evento == 2){
            System.out.println("Contactando oficiales de transito");
            accion = " Se contactaron oficiales de transito";
        }
        else if(evento == 3){
            System.out.println("Llamando al 911");
            accion = " Se contacto al 911";
        }
        else {
            System.out.println("Convocando ambulancias");
            accion = " Se convocaron ambulancias";
        }
        String fecha = (LocalDate.now()).toString();
        registro.add(fecha +" "+"Hora: " + hora+" "+ anomalia + " " + procesador +" "+ accion+"\n");
    }
    public List<String> getRegistro(){
        /**getRegistro devuelve la lista con el registro de actividad*/
        return this.registro;
    }

    /**
     * @param evento int indice de evento
     * @return
     * seleccionarAccion elige qué solución se aplicará al evento que se le envíe con respecto a los parámetros
     */
    public int seleccionarAccion(int evento){
        if (evento == 0){
            return Parametros.get().gestColision;
        }
        else if(evento == 1){
            return Parametros.get().gestCongestion;
        }
        else if(evento == 2){
            return Parametros.get().gestObraPub;
        }
        else if(evento == 3){
            return Parametros.get().gestDerrame;
        }
        else if(evento == 4){
            return Parametros.get().gestIncendio;
        }
        else if(evento == 5){
            return Parametros.get().gestHumo;
        }
        else if(evento == 6){
            return Parametros.get().gestGases;
        }
        else if(evento == 7){
            return Parametros.get().gestAccidente;
        }
        else{
            return Parametros.get().gestAmbulancias;
        }
    }
}
