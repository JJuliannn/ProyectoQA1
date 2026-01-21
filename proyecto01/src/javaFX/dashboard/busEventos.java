package javaFX.dashboard;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;


public class busEventos {

    public static class Evento {
        private final String tipo;
        private final String fuente;

        public Evento(String tipo, String fuente) {
            this.tipo = tipo;
            this.fuente = fuente;
        }
        public String getType() { return tipo; }
        public String getSource() { return fuente; }

    }

    private static final ConcurrentHashMap<String, CopyOnWriteArrayList<Consumer<Evento>>> listeners =
            new ConcurrentHashMap<>();

    public static final String datosActuliazados = "datosActuliazados";
    public static final String alertaCreada = "alertaCreada";


    public static void subscribe(String tipo, Consumer<Evento> listener) {
        listeners.computeIfAbsent(tipo, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    public static void publish(String tipo, String origen) {
        Evento evento = new Evento(tipo, origen);
        CopyOnWriteArrayList<Consumer<Evento>> eventListeners = listeners.get(tipo);

        if (eventListeners != null) {
            eventListeners.forEach(listener -> listener.accept(evento));
        }
    }
}
