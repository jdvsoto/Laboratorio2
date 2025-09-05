
import java.util.*;

public class JuegoController {

    private Tablero tablero;
    private Jugador[] jugadores;
    private int turnoActual; // 0 o 1

    // Para la fase de "revelar y mostrar"
    private int f1 = -1, c1 = -1, f2 = -1, c2 = -1;
    private Boolean aciertoTemporal = null;

    public void iniciarNuevaPartida(int dimension, String nombreJ1, String nombreJ2) {
        tablero = new Tablero();
        tablero.inicializar(dimension, catalogoEmojis());
        jugadores = new Jugador[]{new Jugador(nombreJ1), new Jugador(nombreJ2)};
        turnoActual = 0;
        limpiarSeleccion();
    }

    // 1) Revela ambas fichas y devuelve true/false si coinciden (AÚN NO resuelve turno)
    public boolean revelarParaVista(int f1, int c1, int f2, int c2) {
        validarEntrada(f1, c1, f2, c2);

        this.f1 = f1;
        this.c1 = c1;
        this.f2 = f2;
        this.c2 = c2;

        Ficha a = tablero.obtenerFicha(f1, c1);
        Ficha b = tablero.obtenerFicha(f2, c2);
        a.revelar();
        b.revelar();

        aciertoTemporal = a.getSimbolo().equals(b.getSimbolo());
        return aciertoTemporal;
    }

    // 2) Resuelve la ronda: si acierta -> empareja y mantiene turno; si no -> oculta y cambia turno
    public boolean resolverRonda() {
        if (aciertoTemporal == null) {
            throw new IllegalStateException("Nada que resolver.");
        }
        Ficha a = tablero.obtenerFicha(f1, c1);
        Ficha b = tablero.obtenerFicha(f2, c2);

        boolean acierto = aciertoTemporal;
        if (acierto) {
            a.emparejar();
            b.emparejar();
            jugadores[turnoActual].incrementarPuntaje();
        } else {
            a.ocultar();
            b.ocultar();
            cambiarTurno();
        }
        limpiarSeleccion();
        return acierto;
    }

    private void validarEntrada(int f1, int c1, int f2, int c2) {
        if (!tablero.posicionValida(f1, c1) || !tablero.posicionValida(f2, c2)) {
            throw new IndexOutOfBoundsException("Coordenadas fuera del tablero.");
        }
        if (f1 == f2 && c1 == c2) {
            throw new IllegalArgumentException("Debes elegir dos casillas distintas.");
        }
        if (tablero.obtenerFicha(f1, c1).getEstado() == EstadoFicha.EMPAREJADA
                || tablero.obtenerFicha(f2, c2).getEstado() == EstadoFicha.EMPAREJADA) {
            throw new IllegalStateException("No puedes elegir fichas ya emparejadas.");
        }
    }

    private void cambiarTurno() {
        turnoActual = (turnoActual == 0) ? 1 : 0;
    }

    private void limpiarSeleccion() {
        f1 = c1 = f2 = c2 = -1;
        aciertoTemporal = null;
    }

    public boolean esFinDeJuego() {
        return !tablero.quedanParesPorEncontrar();
    }

    public Jugador getJugadorActual() {
        return jugadores[turnoActual];
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }

    public Tablero getTablero() {
        return tablero;
    }

    private List<String> catalogoEmojis() {
        return Arrays.asList(
                "🐶", "🐱", "🐭", "🐹", "🐰", "🦊", "🐻", "🐼", "🐨", "🐯",
                "🦁", "🐮", "🐷", "🐸", "🐵", "🐔", "🐧", "🐦", "🦄", "🐙",
                "🍎", "🍊", "🍌", "🍉", "🍇", "🍓", "🥝", "🍍", "🍑", "🥥",
                "⚽", "🏀", "🏈", "🎾", "🎲", "🎯", "🎹", "🎸", "🥁", "🎮"
        );
    }
}
