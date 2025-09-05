
public class Ficha {

    private final String simbolo;      // Emoji
    private EstadoFicha estado;

    public Ficha(String simbolo) {
        if (simbolo == null || simbolo.isEmpty()) {
            throw new IllegalArgumentException("El símbolo no puede ser vacío.");
        }
        this.simbolo = simbolo;
        this.estado = EstadoFicha.OCULTA;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public EstadoFicha getEstado() {
        return estado;
    }

    public void revelar() {
        if (estado == EstadoFicha.OCULTA) {
            estado = EstadoFicha.REVELADA;
        }
    }

    public void ocultar() {
        if (estado == EstadoFicha.REVELADA) {
            estado = EstadoFicha.OCULTA;
        }
    }

    public void emparejar() {
        estado = EstadoFicha.EMPAREJADA;
    }
}
