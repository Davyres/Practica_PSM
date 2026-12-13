package ahorcado;

/**
 * Representa el estado y las reglas de una partida del juego del ahorcado.
 */
public class PartidaAhorcado {

    private final String palabraSecreta;
    private final char[] progreso;

    public PartidaAhorcado(String palabraSecreta) {
        if (!BancoPalabras.esPalabraValida(palabraSecreta)) {
            throw new IllegalArgumentException("La palabra secreta debe contener solo letras.");
        }
        this.palabraSecreta = BancoPalabras.normalizarPalabra(palabraSecreta);
        this.progreso = new char[this.palabraSecreta.length()];
        inicializarGuiones();
    }

    private void inicializarGuiones() {
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
    }

    public String obtenerPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < progreso.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(progreso[i]);
        }
        return sb.toString();
    }

    public int getLongitudPalabra() {
        return palabraSecreta.length();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}
