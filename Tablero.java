
import java.util.*;

public class Tablero {

    private Ficha[][] fichas;
    private int dimension;
    private List<String> emojisDisponibles;

    public void inicializar(int dimension, List<String> emojis) {
        if (dimension <= 0 || (dimension * dimension) % 2 != 0) {
            throw new IllegalArgumentException("Dimensión n×n debe dar número PAR de casillas.");
        }
        if (emojis == null || emojis.isEmpty()) {
            throw new IllegalArgumentException("Se requieren emojis.");
        }

        this.dimension = dimension;
        this.emojisDisponibles = new ArrayList<>(emojis);

        int total = dimension * dimension;
        int parejas = total / 2;

        // armar bolsa: cada emoji dos veces
        List<String> bolsa = new ArrayList<>(total);
        int i = 0;
        for (int k = 0; k < parejas; k++) {
            String e = emojisDisponibles.get(i);
            bolsa.add(e);
            bolsa.add(e);
            i = (i + 1) % emojisDisponibles.size();
        }
        Collections.shuffle(bolsa, new Random());

        fichas = new Ficha[dimension][dimension];
        Iterator<String> it = bolsa.iterator();
        for (int r = 0; r < dimension; r++) {
            for (int c = 0; c < dimension; c++) {
                fichas[r][c] = new Ficha(it.next());
            }
        }
    }

    public int getDimension() {
        return dimension;
    }

    public boolean posicionValida(int f, int c) {
        return f >= 0 && f < dimension && c >= 0 && c < dimension;
    }

    public Ficha obtenerFicha(int f, int c) {
        if (!posicionValida(f, c)) {
            throw new IndexOutOfBoundsException("Fuera de rango.");
        }
        return fichas[f][c];
    }

    // ¿Aún quedan fichas sin emparejar?
    public boolean quedanParesPorEncontrar() {
        for (int r = 0; r < dimension; r++) {
            for (int c = 0; c < dimension; c++) {
                if (fichas[r][c].getEstado() != EstadoFicha.EMPAREJADA) {
                    return true;
                }
            }
        }
        return false;
    }
}
