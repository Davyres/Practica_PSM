package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada por consola para el juego del ahorcado (v1.0 - jugador contra sistema).
 */
public class AhorcadoApp {

    private final BancoPalabras bancoPalabras;
    private final DibujoAhorcado dibujoAhorcado;
    private final Scanner entrada;
    private int partidasJugadas;
    private int partidasGanadas;

    public AhorcadoApp() {
        this.bancoPalabras = new BancoPalabras();
        this.dibujoAhorcado = new DibujoAhorcado();
        this.entrada = new Scanner(System.in);
        this.partidasJugadas = 0;
        this.partidasGanadas = 0;
    }

    public void iniciar() {
        mostrarCabecera();
        boolean continuar = true;
        while (continuar) {
            jugarPartidaIndividual();
            continuar = preguntarNuevaPartida();
        }
        mostrarResumenSesion();
    }

    private void jugarPartidaIndividual() {
        String palabra = bancoPalabras.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        ejecutarTurnos(partida);
        if (partida.estaFinalizada()) {
            mostrarResultadoFinal(partida);
            actualizarEstadisticas(partida);
        }
    }

    private void ejecutarTurnos(PartidaAhorcado partida) {
        while (!partida.estaFinalizada()) {
            mostrarEstadoTablero(partida);
            Character letra = leerLetra();
            if (letra == null) {
                return;
            }
            boolean acierto = partida.intentarLetra(letra);
            mostrarMensajeTurno(letra, acierto);
        }
        mostrarEstadoTablero(partida);
    }

    private void mostrarEstadoTablero(PartidaAhorcado partida) {
        System.out.println();
        System.out.println(dibujoAhorcado.obtenerDibujo(partida.getErrores()));
        System.out.println("Palabra (" + partida.getLongitudPalabra() + " letras): "
                + partida.obtenerPalabraOculta());
        System.out.println(dibujoAhorcado.formatearEstadoIntentos(
                partida.getErrores(), PartidaAhorcado.MAX_ERRORES));
        System.out.println("Letras falladas: "
                + dibujoAhorcado.formatearLetrasFalladas(partida.getLetrasFalladas()));
    }

    private Character leerLetra() {
        while (true) {
            System.out.print("Introduce una letra: ");
            if (!entrada.hasNextLine()) {
                return null;
            }
            String linea = entrada.nextLine().trim();
            if (linea.length() == 1 && PartidaAhorcado.esLetraValida(linea.charAt(0))) {
                return PartidaAhorcado.normalizarLetra(linea.charAt(0));
            }
            System.out.println("Entrada no válida. Introduce exactamente una letra (A-Z).");
        }
    }

    private void mostrarMensajeTurno(char letra, boolean acierto) {
        if (acierto) {
            System.out.println("Acierto: la letra '" + letra + "' aparece en la palabra.");
        } else {
            System.out.println("Fallo: la letra '" + letra + "' no está en la palabra.");
        }
    }

    private void mostrarResultadoFinal(PartidaAhorcado partida) {
        System.out.println();
        System.out.println("------------------------------------------");
        if (partida.estaAdivinada()) {
            System.out.println("¡VICTORIA! Has adivinado la palabra: " + partida.getPalabraSecreta());
        } else {
            System.out.println("DERROTA. Has agotado los " + PartidaAhorcado.MAX_ERRORES + " intentos fallidos.");
            System.out.println("La palabra secreta era: " + partida.getPalabraSecreta());
        }
        System.out.println(partida.obtenerResumenFinal());
        System.out.println("------------------------------------------");
    }

    private void actualizarEstadisticas(PartidaAhorcado partida) {
        partidasJugadas++;
        if (partida.estaAdivinada()) {
            partidasGanadas++;
        }
    }

    private boolean preguntarNuevaPartida() {
        while (true) {
            System.out.print("¿Deseas jugar otra partida? (S/N): ");
            if (!entrada.hasNextLine()) {
                return false;
            }
            String respuesta = entrada.nextLine().trim().toUpperCase();
            if (respuesta.equals("S") || respuesta.equals("SI")) {
                return true;
            }
            if (respuesta.equals("N") || respuesta.equals("NO")) {
                return false;
            }
            System.out.println("Por favor, responde con 'S' o 'N'.");
        }
    }

    private void mostrarResumenSesion() {
        int perdidas = partidasJugadas - partidasGanadas;
        System.out.println();
        System.out.println("Fin de la sesión. Partidas jugadas: " + partidasJugadas
                + " | Ganadas: " + partidasGanadas
                + " | Perdidas: " + perdidas);
    }

    private void mostrarCabecera() {
        System.out.println("==========================================");
        System.out.println("       JUEGO DEL AHORCADO - v1.0          ");
        System.out.println("   Modo individual (jugador vs sistema)   ");
        System.out.println("==========================================");
        System.out.println("Diccionario cargado: " + bancoPalabras.obtenerTotalPalabras() + " palabras.");
    }

    public static void main(String[] args) {
        AhorcadoApp app = new AhorcadoApp();
        app.iniciar();
    }
}
