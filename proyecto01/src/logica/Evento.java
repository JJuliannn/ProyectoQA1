package logica;

import java.util.ArrayList;
import java.util.Random;

/**
 * Clase Evento son los diferentes tipos de incidentes que pueden suceder en las calles de la ciudad
 * estos tienen una ubicación y un índice que representa qué incidente es en términos del código
 */
public class Evento {
    private String tipoEvento;
    private int index;
    private String calle;
    private int hora;

    /**
     * Constructor del Evento
     * @param calle - calle donde ocurre el evento
     * @param hora - hora del evento
     */
    public Evento(String calle, int hora) {
        ArrayList<String> listaEventos = Parametros.get().listaEventos;

        if (listaEventos.isEmpty()) {
            System.err.println("ERROR: No hay eventos configurados en Parametros");
            this.tipoEvento = "Colisión vehicular";
            this.index = 0;
        } else {
            // Seleccionar un evento aleatorio de los configurados
            String[] eventos = listaEventos.toArray(new String[listaEventos.size()]);
            int posicionAleatoria = new Random().nextInt(eventos.length);
            this.tipoEvento = eventos[posicionAleatoria];

            // CRÍTICO: Convertir el nombre del evento al índice correcto
            this.index = convertirEventoAIndice(this.tipoEvento);

            System.out.println("Evento creado: " + tipoEvento +
                    " (índice: " + index + ") en " + calle +
                    " a las " + hora + ":00");
        }

        this.calle = calle;
        this.hora = hora;
    }

    /**
     * Convierte el nombre del evento al índice que espera ConsejoInteligencia.seleccionarAccion()
     * debe coincidir exactamente con el switch en ConsejoInteligencia
     */
    private int convertirEventoAIndice(String nombreEvento) {
        // Normalizar el nombre para evitar problemas de codificación
        String eventoNormalizado = nombreEvento.trim();

        System.out.println("DEBUG: Convirtiendo evento: '" + eventoNormalizado + "'");

        // Usar contains() en lugar de equals() para ser más robusto
        if (eventoNormalizado.contains("olisi") || eventoNormalizado.contains("Colisi")) {
            System.out.println("  -> Índice: 0 (Colisión vehicular)");
            return 0;
        } else if (eventoNormalizado.contains("ongesti") || eventoNormalizado.contains("Congesti")) {
            System.out.println("  -> Índice: 1 (Congestión vehicular)");
            return 1;
        } else if (eventoNormalizado.contains("obra") || eventoNormalizado.contains("blica")) {
            System.out.println("  -> Índice: 2 (Obra pública)");
            return 2;
        } else if (eventoNormalizado.contains("errame") || eventoNormalizado.contains("Derrame")) {
            System.out.println("  -> Índice: 3 (Derrame)");
            return 3;
        } else if (eventoNormalizado.contains("ncendio") || eventoNormalizado.contains("Incendio")) {
            System.out.println("  -> Índice: 4 (Incendio)");
            return 4;
        } else if (eventoNormalizado.contains("humo")) {
            System.out.println("  -> Índice: 5 (Presencia de humo)");
            return 5;
        } else if (eventoNormalizado.contains("gases")) {
            System.out.println("  -> Índice: 6 (Presencia de gases)");
            return 6;
        } else if (eventoNormalizado.contains("ccidente") || eventoNormalizado.contains("grave")) {
            System.out.println("  -> Índice: 7 (Accidente grave)");
            return 7;
        } else if (eventoNormalizado.contains("mbulancia") || eventoNormalizado.contains("Ambulancia")) {
            System.out.println("  -> Índice: 8 (Ambulancias)");
            return 8;
        } else {
            System.err.println("ERROR: Tipo de evento no reconocido: '" + eventoNormalizado + "'");
            System.err.println("  Bytes: " + java.util.Arrays.toString(eventoNormalizado.getBytes()));
            return 0; // Por defecto colisión vehicular
        }
    }

    public String getCalle(){
        return calle;
    }

    public int getIndex(){
        return index;
    }

    public String getTipoEvento(){
        return tipoEvento;
    }

    public int getHora(){
        return hora;
    }

    public String toString(){
        return tipoEvento + " en " + calle + " (índice: " + index + ")";
    }

    /**
     * @return String acción ejecutada
     * getAccionEjecutada retorna un string con la solución correspontiente al evento
     * con respecto a el consejo inteligencia y los parámetros
     */
    public String getAccionEjecutada(){
        ConsejoInteligencia consejo = new ConsejoInteligencia();
        int num = consejo.seleccionarAccion( index);

        System.out.println("Acción ejecutada para " + tipoEvento + ": código " + num);

        String accion;
        switch (num) {
            case 1:
                System.out.println("Contactando bomberos");
                accion = "Se contactaron bomberos";
                break;
            case 2:
                System.out.println("Contactando oficiales de tránsito");
                accion = "Se contactaron oficiales de tránsito";
                break;
            case 3:
                System.out.println("Llamando al 911");
                accion = "Se contactó al 911";
                break;
            case 4:
                System.out.println("Convocando ambulancias");
                accion = "Se convocaron ambulancias";
                break;
            default:
                System.err.println("ERROR: Código de acción inválido: " + num);
                accion = "Acción desconocida (código: " + num + ")";
                break;
        }
        return accion;
    }

    public EdificioInteligente getEdificio() {
        AdmClases adm = AdmClases.getInstance();

        for (EdificioInteligente e : adm.listaEdificios) {
            if (e.getUbicacion().equals(this.calle)) {
                return e;
            }
        }
        return null;
    }

    /**
     * @return boolean está resuelto
     * isResuelto retorna si el evento todavía existe en el contexto de la simulación
     */
    public boolean isResuelto(){
        AdmClases admClases = AdmClases.getInstance();
        return !admClases.listaEventos.contains(this);
    }
}
