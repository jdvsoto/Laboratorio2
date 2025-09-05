
public class ConsolaView {

    private static final String OCULTA = "🂠"; // dorso de carta

    public String titulo() {
        return "\n===== JUEGO DE MEMORIA (MVC) =====\n";
        
    }
    

    public String menuPrincipal() {
        return """
               1) Nueva partida
               2) Cambiar tamaño de tablero
               3) Salir
               Selecciona una opción: """;
    }

    public String pedirNombres() {
        return "Ingresa nombre de Jugador 1 y Jugador 2 (separados por coma): ";
    }

    public String pedirDimensionActual(int dimensionActual) {
        return "Dimensión actual: " + dimensionActual + "x" + dimensionActual
                + ". Ingresa nueva dimensión PAR (4, 6, 8, ...): ";
    }

    public String pedirCoordenadas(String jugador, String etiqueta) {
        return "Turno de " + jugador + ". Coordenadas " + etiqueta + " (fila,col): ";
    }

    // Imprime tablero con 🂠 para ocultas y emoji real para reveladas/emparejadas
    public String renderizarTablero(Tablero tablero) {
        StringBuilder sb = new StringBuilder();
        int n = tablero.getDimension();
        sb.append("\n    ");
        for (int c = 0; c < n; c++) {
            sb.append(String.format("%-3s", c));
        }
        sb.append("\n");
        for (int r = 0; r < n; r++) {
            sb.append(String.format("%-3s ", r));
            for (int c = 0; c < n; c++) {
                Ficha f = tablero.obtenerFicha(r, c);
                String celda = switch (f.getEstado()) {
                    case EMPAREJADA, REVELADA ->
                        f.getSimbolo();
                    case OCULTA ->
                        OCULTA;
                };
                // ancho flexible (emojis suelen ser doble ancho; un espacio separador ayuda)
                sb.append(celda).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String mensaje(String texto) {
        return texto + "\n";
    }

    public String resultadoFinal(Jugador j1, Jugador j2) {
        String ganador = (j1.getPuntaje() > j2.getPuntaje()) ? j1.getNombre()
                : (j2.getPuntaje() > j1.getPuntaje()) ? j2.getNombre()
                : "Empate";
        return "\n=== Resultado Final ===\n"
                + j1.getNombre() + ": " + j1.getPuntaje() + "\n"
                + j2.getNombre() + ": " + j2.getPuntaje() + "\n"
                + "Ganador: " + ganador + "\n";
    }
}
