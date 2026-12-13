package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada por consola para el juego del ahorcado (v1.0).
 */
public class AhorcadoApp {

    private final BancoPalabras bancoPalabras;
    private final DibujoAhorcado dibujoAhorcado;
    private final Scanner entrada;

    public AhorcadoApp() {
        this.bancoPalabras = new BancoPalabras();
        this.dibujoAhorcado = new DibujoAhorcado();
        this.entrada = new Scanner(System.in);
    }

    public void iniciar() {
        mostrarCabecera();
        String palabra = bancoPalabras.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        ejecutarTurnos(partida);
    }

    private void ejecutarTurnos(PartidaAhorcado partida) {
        while (partida.contarLetrasDescubiertas() < partida.getLongitudPalabra()
                && partida.getErrores() < PartidaAhorcado.MAX_ERRORES) {
            mostrarEstadoTablero(partida);
            char letra = leerLetra();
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

    private char leerLetra() {
        while (true) {
            System.out.print("Introduce una letra: ");
            if (!entrada.hasNextLine()) {
                return 'A';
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

    private void mostrarCabecera() {
        System.out.println("==========================================");
        System.out.println("       JUEGO DEL AHORCADO - v1.0          ");
        System.out.println("==========================================");
    }

    public static void main(String[] args) {
        AhorcadoApp app = new AhorcadoApp();
        app.iniciar();
    }
}
