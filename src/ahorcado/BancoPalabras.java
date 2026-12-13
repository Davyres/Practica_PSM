package ahorcado;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Gestiona el conjunto predefinido de palabras disponibles para el modo
 * individual (jugador contra el sistema) del juego del ahorcado.
 */
public class BancoPalabras {

    private static final List<String> PALABRAS_PREDEFINIDAS = Collections.unmodifiableList(
        Arrays.asList(
            "ALGORITMO",
            "COMPILADOR",
            "PROGRAMACION",
            "ESTRUCTURA",
            "METRICA",
            "CALIDAD",
            "PROCESO",
            "ESTIMACION",
            "REPOSITORIO",
            "ITERACION",
            "SOFTWARE",
            "ARQUITECTURA",
            "HERENCIA",
            "INTERFAZ",
            "EXCEPCION",
            "PAQUETE",
            "VARIABLE",
            "CONSTANTE",
            "DEPURACION",
            "PRUEBAS",
            "DEFECTO",
            "MODULO",
            "OBJETO",
            "CLASE",
            "METODO"
        )
    );

    private final Random generador;

    public BancoPalabras() {
        this(new Random());
    }

    public BancoPalabras(Random generador) {
        if (generador == null) {
            throw new IllegalArgumentException("El generador aleatorio no puede ser nulo.");
        }
        this.generador = generador;
    }

    public String seleccionarPalabraAleatoria() {
        int indice = generador.nextInt(PALABRAS_PREDEFINIDAS.size());
        return PALABRAS_PREDEFINIDAS.get(indice);
    }

    public int obtenerTotalPalabras() {
        return PALABRAS_PREDEFINIDAS.size();
    }

    public List<String> obtenerCatalogo() {
        return PALABRAS_PREDEFINIDAS;
    }

    public static String normalizarPalabra(String palabra) {
        if (palabra == null) {
            return "";
        }
        return palabra.trim().toUpperCase();
    }

    public static boolean esPalabraValida(String palabra) {
        String limpia = normalizarPalabra(palabra);
        if (limpia.isEmpty()) {
            return false;
        }
        for (int i = 0; i < limpia.length(); i++) {
            char c = limpia.charAt(i);
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }
}
