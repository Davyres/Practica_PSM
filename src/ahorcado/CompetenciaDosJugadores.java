package ahorcado;

/**
 * Gestiona una competición del juego del ahorcado entre dos jugadores al mejor
 * de cinco partidas, alternando los roles de proponente y adivinador y
 * acumulando los resultados hasta determinar el ganador.
 */
public class CompetenciaDosJugadores {

    public static final int MAX_PARTIDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = 3;

    private final String jugador1;
    private final String jugador2;
    private int rondaActual;
    private int rondasJugadas;
    private int puntosJugador1;
    private int puntosJugador2;

    public CompetenciaDosJugadores(String jugador1, String jugador2) {
        this.jugador1 = normalizarNombre(jugador1, "Jugador 1");
        this.jugador2 = normalizarNombre(jugador2, "Jugador 2");
        this.rondaActual = 1;
        this.rondasJugadas = 0;
        this.puntosJugador1 = 0;
        this.puntosJugador2 = 0;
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

    public String registrarResultadoRonda(boolean adivinadaPorAdivinador) {
        if (haTerminado()) {
            throw new IllegalStateException("La competición al mejor de cinco ya ha finalizado.");
        }
        boolean proponeJugador1 = (rondaActual % 2 == 1);
        boolean ganaJugador1 = proponeJugador1 ? !adivinadaPorAdivinador : adivinadaPorAdivinador;
        String ganadorRonda;
        if (ganaJugador1) {
            puntosJugador1++;
            ganadorRonda = jugador1;
        } else {
            puntosJugador2++;
            ganadorRonda = jugador2;
        }
        rondasJugadas++;
        if (!haTerminado()) {
            rondaActual++;
        }
        return ganadorRonda;
    }

    public boolean haTerminado() {
        return puntosJugador1 >= VICTORIAS_PARA_GANAR
                || puntosJugador2 >= VICTORIAS_PARA_GANAR
                || rondasJugadas >= MAX_PARTIDAS;
    }

    public String obtenerGanador() {
        if (!haTerminado()) {
            return null;
        }
        if (puntosJugador1 > puntosJugador2) {
            return jugador1;
        }
        if (puntosJugador2 > puntosJugador1) {
            return jugador2;
        }
        return null;
    }

    public String obtenerMarcador() {
        return jugador1 + " " + puntosJugador1 + " - " + puntosJugador2 + " " + jugador2;
    }

    public String obtenerResumenCompetencia() {
        String ganador = obtenerGanador();
        String estado = (ganador != null) ? "Ganador: " + ganador : "En curso";
        return estado + " | Marcador: " + obtenerMarcador()
                + " | Rondas jugadas: " + rondasJugadas + "/" + MAX_PARTIDAS;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    public int getRondasJugadas() {
        return rondasJugadas;
    }

    public int getPuntosJugador1() {
        return puntosJugador1;
    }

    public int getPuntosJugador2() {
        return puntosJugador2;
    }

    public String getJugador1() {
        return jugador1;
    }

    public String getJugador2() {
        return jugador2;
    }
}
