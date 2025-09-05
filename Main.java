
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Configura la salida estándar para UTF-8 (emojis)
        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (Exception e) {
            // Si falla, continúa con la salida estándar
        }
        Scanner sc = new Scanner(System.in);
        ConsolaView view = new ConsolaView();
        JuegoController controller = new JuegoController();

        int dimension = 4;
        boolean ejecutando = true;

        System.out.print(view.titulo());

        while (ejecutando) {
            System.out.print(view.menuPrincipal());
            String op = sc.nextLine().trim();

            switch (op) {
                case "1" -> {
                    // nombres
                    System.out.print(view.pedirNombres());
                    String[] p = sc.nextLine().split(",");
                    String j1 = (p.length > 0 ? p[0].trim() : "Jugador 1");
                    String j2 = (p.length > 1 ? p[1].trim() : "Jugador 2");

                    try {
                        controller.iniciarNuevaPartida(dimension, j1, j2);
                        jugar(sc, view, controller);
                    } catch (Exception e) {
                        System.out.print(view.mensaje("Error: " + e.getMessage()));
                    }
                }
                case "2" -> {
                    System.out.print(view.pedirDimensionActual(dimension));
                    String s = sc.nextLine().trim();
                    try {
                        int n = Integer.parseInt(s);
                        if (n > 0 && (n * n) % 2 == 0) {
                            dimension = n;
                            System.out.print(view.mensaje("Dimensión actualizada a " + n + "x" + n));
                        } else {
                            System.out.print(view.mensaje("Debe ser un entero positivo con casillas pares."));
                        }
                    } catch (NumberFormatException ex) {
                        System.out.print(view.mensaje("Ingresa un número válido."));
                    }
                }
                case "3" -> {
                    ejecutando = false;
                    System.out.print(view.mensaje("¡Nos vemos!"));
                }
                default ->
                    System.out.print(view.mensaje("Opción inválida."));
            }
        }
        sc.close();
    }

    private static void jugar(Scanner sc, ConsolaView view, JuegoController controller) {
        boolean enCurso = true;
        while (enCurso) {
            System.out.print(view.renderizarTablero(controller.getTablero()));
            System.out.print(view.mensaje("Turno de: " + controller.getJugadorActual().getNombre()));

            int[] a = leerCoords(sc, view, controller, "1");
            int[] b = leerCoords(sc, view, controller, "2");

            try {
                // Fase 1: revelar y mostrar emojis
                boolean coincide = controller.revelarParaVista(a[0], a[1], b[0], b[1]);
                System.out.print(view.renderizarTablero(controller.getTablero()));
                System.out.print(view.mensaje(coincide ? "¡Coinciden! (ENTER para continuar)"
                        : "No coinciden (ENTER para continuar)"));
                sc.nextLine(); // Pausa para que el jugador vea las dos cartas

                // Fase 2: resolver ronda (emparejar u ocultar y cambiar turno)
                controller.resolverRonda();

                if (controller.esFinDeJuego()) {
                    Jugador[] js = controller.getJugadores();
                    System.out.print(view.renderizarTablero(controller.getTablero()));
                    System.out.print(view.resultadoFinal(js[0], js[1]));
                    enCurso = false;
                }
            } catch (Exception ex) {
                System.out.print(view.mensaje("Error: " + ex.getMessage()));
            }
        }
    }

    private static int[] leerCoords(Scanner sc, ConsolaView view, JuegoController controller, String etiqueta) {
        int n = controller.getTablero().getDimension();
        for (int intentos = 0; intentos < 100; intentos++) { // bucle controlado
            System.out.print(view.pedirCoordenadas(controller.getJugadorActual().getNombre(), etiqueta));
            String s = sc.nextLine().trim();
            String[] p = s.split(",");
            if (p.length == 2) {
                try {
                    int f = Integer.parseInt(p[0].trim());
                    int c = Integer.parseInt(p[1].trim());
                    if (controller.getTablero().posicionValida(f, c)) {
                        if (controller.getTablero().obtenerFicha(f, c).getEstado() != EstadoFicha.EMPAREJADA) {
                            return new int[]{f, c};
                        } else {
                            System.out.print(view.mensaje("Esa casilla ya está emparejada."));
                        }
                    } else {
                        System.out.print(view.mensaje("Rango válido: 0.." + (n - 1)));
                    }
                } catch (NumberFormatException e) {
                    System.out.print(view.mensaje("Usa formato fila,col (ej. 1,2)."));
                }
            } else {
                System.out.print(view.mensaje("Usa formato fila,col (ej. 1,2)."));
            }
        }
        // fallback para evitar retornar inválido
        return new int[]{0, 0};
    }
}
