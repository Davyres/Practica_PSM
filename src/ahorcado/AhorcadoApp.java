package ahorcado;

/**
 * Punto de entrada por consola para el juego del ahorcado (v1.0).
 */
public class AhorcadoApp {

    private final BancoPalabras bancoPalabras;

    public AhorcadoApp() {
        this.bancoPalabras = new BancoPalabras();
    }

    public void iniciar() {
        mostrarCabecera();
        String palabra = bancoPalabras.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        System.out.println("Palabra seleccionada (" + partida.getLongitudPalabra() + " letras):");
        System.out.println(partida.obtenerPalabraOculta());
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
