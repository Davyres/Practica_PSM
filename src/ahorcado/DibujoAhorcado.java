package ahorcado;

import java.util.List;

/**
 * Genera la representación progresiva en texto (arte ASCII) del ahorcado
 * desde 0 hasta 6 intentos fallidos.
 */
public class DibujoAhorcado {

    public static final int MAX_FALLOS = 6;

    private static final String[] ESTADOS = {
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    public String obtenerDibujo(int errores) {
        int indice = Math.max(0, Math.min(errores, MAX_FALLOS));
        return ESTADOS[indice];
    }

    public String formatearEstadoIntentos(int errores, int maxErrores) {
        int restantes = Math.max(0, maxErrores - errores);
        return "Errores: " + errores + "/" + maxErrores + " | Intentos restantes: " + restantes;
    }

    public String formatearLetrasFalladas(List<Character> letrasFalladas) {
        if (letrasFalladas == null || letrasFalladas.isEmpty()) {
            return "Ninguna";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < letrasFalladas.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(letrasFalladas.get(i));
        }
        return sb.toString();
    }
}
