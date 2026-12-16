package ahorcado;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa el estado y las reglas de una partida del juego del ahorcado.
 */
public class PartidaAhorcado {

    public static final int MAX_ERRORES = 6;

    public enum EstadoPartida {
        EN_CURSO,
        VICTORIA,
        DERROTA
    }

    public enum ResultadoIntento {
        ACIERTO,
        FALLO,
        REPETIDA
    }

    private final String palabraSecreta;
    private final char[] progreso;
    private final List<Character> letrasIntentadas;
    private final List<Character> letrasFalladas;
    private int errores;

    public PartidaAhorcado(String palabraSecreta) {
        if (!BancoPalabras.esPalabraValida(palabraSecreta)) {
            throw new IllegalArgumentException("La palabra secreta debe contener solo letras.");
        }
        this.palabraSecreta = BancoPalabras.normalizarPalabra(palabraSecreta);
        this.progreso = new char[this.palabraSecreta.length()];
        this.letrasIntentadas = new ArrayList<>();
        this.letrasFalladas = new ArrayList<>();
        this.errores = 0;
        inicializarGuiones();
    }

    private void inicializarGuiones() {
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
    }

    public boolean intentarLetra(char letra) {
        return evaluarLetra(letra) == ResultadoIntento.ACIERTO;
    }

    public ResultadoIntento evaluarLetra(char letra) {
        if (estaFinalizada()) {
            throw new IllegalStateException("La partida ya ha finalizado.");
        }
        if (!esLetraValida(letra)) {
            throw new IllegalArgumentException("Debe introducir una letra alfabética válida.");
        }
        char normalizada = normalizarLetra(letra);
        if (yaFueIntentada(normalizada)) {
            return ResultadoIntento.REPETIDA;
        }
        letrasIntentadas.add(normalizada);
        int coincidencias = revelarPosiciones(normalizada);
        if (coincidencias == 0) {
            errores++;
            letrasFalladas.add(normalizada);
            return ResultadoIntento.FALLO;
        }
        return ResultadoIntento.ACIERTO;
    }

    public boolean yaFueIntentada(char letra) {
        if (!esLetraValida(letra)) {
            return false;
        }
        return letrasIntentadas.contains(normalizarLetra(letra));
    }

    public static boolean esLetraValida(char letra) {
        return Character.isLetter(letra);
    }

    public static char normalizarLetra(char letra) {
        char mayuscula = Character.toUpperCase(letra);
        switch (mayuscula) {
            case 'Á': return 'A';
            case 'É': return 'E';
            case 'Í': return 'I';
            case 'Ó': return 'O';
            case 'Ú':
            case 'Ü': return 'U';
            default: return mayuscula;
        }
    }

    private int revelarPosiciones(char letra) {
        int coincidencias = 0;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                coincidencias++;
            }
        }
        return coincidencias;
    }

    public int contarLetrasDescubiertas() {
        int total = 0;
        for (char c : progreso) {
            if (c != '_') {
                total++;
            }
        }
        return total;
    }

    public boolean estaAdivinada() {
        return contarLetrasDescubiertas() == palabraSecreta.length();
    }

    public boolean estaDerrotada() {
        return errores >= MAX_ERRORES && !estaAdivinada();
    }

    public boolean estaFinalizada() {
        return estaAdivinada() || estaDerrotada();
    }

    public EstadoPartida getEstado() {
        if (estaAdivinada()) {
            return EstadoPartida.VICTORIA;
        }
        if (estaDerrotada()) {
            return EstadoPartida.DERROTA;
        }
        return EstadoPartida.EN_CURSO;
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

    public String obtenerResumenFinal() {
        String resultado = estaAdivinada() ? "VICTORIA" : "DERROTA";
        return "Resultado: " + resultado
                + " | Palabra: " + palabraSecreta
                + " | Intentos totales: " + getTotalIntentos()
                + " | Errores: " + errores + "/" + MAX_ERRORES;
    }

    public int getTotalIntentos() {
        return letrasIntentadas.size();
    }

    public int getErrores() {
        return errores;
    }

    public int getIntentosRestantes() {
        return Math.max(0, MAX_ERRORES - errores);
    }

    public List<Character> getLetrasFalladas() {
        return Collections.unmodifiableList(letrasFalladas);
    }

    public List<Character> getLetrasIntentadas() {
        return Collections.unmodifiableList(letrasIntentadas);
    }

    public int getLongitudPalabra() {
        return palabraSecreta.length();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}
