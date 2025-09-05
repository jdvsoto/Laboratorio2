
public class Jugador {

    private final String nombre;
    private int puntaje;

    public Jugador(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre vacío.");
        }
        this.nombre = nombre.trim();
        this.puntaje = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void incrementarPuntaje() {
        puntaje++;
    }
}
