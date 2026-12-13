package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada por consola para el juego del ahorcado (v1.0).
 */
public class AhorcadoApp {

    private final BancoPalabras bancoPalabras;
    private final Scanner entrada;

    public AhorcadoApp() {
        this.bancoPalabras = new BancoPalabras();
        this.entrada = new Scanner(System.in);
    }

    public void iniciar() {
        mostrarCabecera();
        String palabra = bancoPalabras.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        ejecutarTurnos(partida);
    }

    private void ejecutarTurnos(PartidaAhorcado partida) {
        System.out.println("Palabra (" + partida.getLongitudPalabra() + " letras): "
                + partida.obtenerPalabraOculta());
        while (partida.contarLetrasDescubiertas() < partida.getLongitudPalabra()) {
            char letra = leerLetra();
            boolean acierto = partida.intentarLetra(letra);
            mostrarResultadoTurno(letra, acierto, partida);
        }
    }

    private char leerLetra() {
        System.out.print("Introduce una letra: ");
        String linea = entrada.nextLine().trim();
        return linea.charAt(0);
    }

    private void mostrarResultadoTurno(char letra, boolean acierto, PartidaAhorcado partida) {
        if (acierto) {
            System.out.println("Acierto: la letra '" + Character.toUpperCase(letra) + "' aparece en la palabra.");
        } else {
            System.out.println("Fallo: la letra '" + Character.toUpperCase(letra) + "' no está en la palabra.");
        }
        System.out.println("Palabra: " + partida.obtenerPalabraOculta());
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
