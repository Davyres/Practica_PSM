package ahorcado;

/**
 * Gestiona una competición del juego del ahorcado entre dos jugadores,
 * alternando los roles de proponente y adivinador en cada ronda.
 */
public class CompetenciaDosJugadores {

    private final String jugador1;
    private final String jugador2;
    private int rondaActual;

    public CompetenciaDosJugadores(String jugador1, String jugador2) {
        this.jugador1 = normalizarNombre(jugador1, "Jugador 1");
        this.jugador2 = normalizarNombre(jugador2, "Jugador 2");
        this.rondaActual = 1;
    }

    private static String normalizarNombre(String nombre, String porDefecto) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return porDefecto;
        }
        return nombre.trim();
    }

    public String obtenerProponente() {
        return (rondaActual % 2 == 1) ? jugador1 : jugador2;
    }

    public String obtenerAdivinador() {
        return (rondaActual % 2 == 1) ? jugador2 : jugador1;
    }

    public void avanzarRonda() {
        rondaActual++;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    public String getJugador1() {
        return jugador1;
    }

    public String getJugador2() {
        return jugador2;
    }
}
