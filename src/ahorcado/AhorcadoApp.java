package ahorcado;

import java.io.Console;
import java.util.Scanner;

/**
 * Punto de entrada por consola para el juego del ahorcado (v1.1).
 * Soporta modo individual (jugador contra sistema) y modo competición
 * entre dos jugadores alternando roles.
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
        int modo = seleccionarModo();
        if (modo == 2) {
            iniciarModoDosJugadores();
        } else if (modo == 1) {
            iniciarModoIndividual();
        }
    }

    private int seleccionarModo() {
        while (true) {
            System.out.println("Selecciona modo de juego:");
            System.out.println("  1. Modo individual (jugador contra sistema)");
            System.out.println("  2. Competición entre dos jugadores");
            System.out.print("Opción (1/2): ");
            if (!entrada.hasNextLine()) {
                return 0;
            }
            String opcion = entrada.nextLine().trim();
            if (opcion.equals("1") || opcion.equals("2")) {
                return Integer.parseInt(opcion);
            }
            System.out.println("Opción no válida. Introduce 1 o 2.");
        }
    }

    private void iniciarModoIndividual() {
        System.out.println("Diccionario cargado: " + bancoPalabras.obtenerTotalPalabras() + " palabras.");
        boolean continuar = true;
        while (continuar) {
            jugarPartidaIndividual();
            continuar = preguntarNuevaPartida();
        }
        mostrarResumenSesion();
    }

    private void iniciarModoDosJugadores() {
        System.out.println("\n--- Competición entre dos jugadores (al mejor de "
                + CompetenciaDosJugadores.MAX_PARTIDAS + " partidas) ---");
        String j1 = leerNombreJugador("Jugador 1");
        String j2 = leerNombreJugador("Jugador 2");
        CompetenciaDosJugadores competencia = new CompetenciaDosJugadores(j1, j2);
        while (!competencia.haTerminado()) {
            if (!jugarRondaCompetencia(competencia)) {
                return;
            }
        }
        mostrarResultadoCompetencia(competencia);
    }

    private boolean jugarRondaCompetencia(CompetenciaDosJugadores competencia) {
        String proponente = competencia.obtenerProponente();
        String adivinador = competencia.obtenerAdivinador();
        System.out.println("\n=== RONDA " + competencia.getRondaActual() + "/"
                + CompetenciaDosJugadores.MAX_PARTIDAS
                + " | Marcador: " + competencia.obtenerMarcador() + " ===");
        System.out.println("Propone palabra: " + proponente + " | Adivina: " + adivinador);
        String palabraSecreta = leerPalabraSecretaOculta(proponente);
        if (palabraSecreta == null) {
            return false;
        }
        PartidaAhorcado partida = new PartidaAhorcado(palabraSecreta);
        ejecutarTurnos(partida);
        if (!partida.estaFinalizada()) {
            return false;
        }
        mostrarResultadoFinal(partida);
        String ganadorRonda = competencia.registrarResultadoRonda(partida.estaAdivinada());
        System.out.println("Punto de la ronda para: " + ganadorRonda
                + " | Marcador actual: " + competencia.obtenerMarcador());
        return true;
    }

    private void mostrarResultadoCompetencia(CompetenciaDosJugadores competencia) {
        System.out.println("\n==========================================");
        System.out.println("     FIN DE LA COMPETICIÓN (MEJOR DE 5)   ");
        System.out.println("  ¡GANADOR: " + competencia.obtenerGanador() + "!");
        System.out.println("  " + competencia.obtenerResumenCompetencia());
        System.out.println("==========================================");
    }

    private String leerNombreJugador(String defecto) {
        System.out.print("Nombre de " + defecto + " (Enter para '" + defecto + "'): ");
        if (!entrada.hasNextLine()) {
            return defecto;
        }
        String nombre = entrada.nextLine().trim();
        return nombre.isEmpty() ? defecto : nombre;
    }

    private String leerPalabraSecretaOculta(String proponente) {
        Console consola = System.console();
        while (true) {
            String palabra;
            if (consola != null) {
                char[] chars = consola.readPassword(
                        proponente + ", introduce la palabra secreta (oculta): ");
                if (chars == null) {
                    return null;
                }
                palabra = new String(chars);
            } else {
                System.out.print(proponente + ", introduce la palabra secreta (sin que mire el rival): ");
                if (!entrada.hasNextLine()) {
                    return null;
                }
                palabra = entrada.nextLine();
                limpiarPantallaConsola();
            }
            if (BancoPalabras.esPalabraValida(palabra)) {
                return BancoPalabras.normalizarPalabra(palabra);
            }
            System.out.println("Palabra no válida. Debe contener solo letras alfabéticas.");
        }
    }

    private void limpiarPantallaConsola() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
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
            PartidaAhorcado.ResultadoIntento resultado = partida.evaluarLetra(letra);
            mostrarMensajeTurno(letra, resultado);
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

    private void mostrarMensajeTurno(char letra, PartidaAhorcado.ResultadoIntento resultado) {
        switch (resultado) {
            case ACIERTO:
                System.out.println("Acierto: la letra '" + letra + "' aparece en la palabra.");
                break;
            case FALLO:
                System.out.println("Fallo: la letra '" + letra + "' no está en la palabra.");
                break;
            case REPETIDA:
                System.out.println("Aviso: la letra '" + letra
                        + "' ya fue introducida anteriormente. No consume intento.");
                break;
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
        System.out.println("       JUEGO DEL AHORCADO - v1.1          ");
        System.out.println("  Individual (vs sistema) y 2 Jugadores   ");
        System.out.println("==========================================");
    }

    public static void main(String[] args) {
        AhorcadoApp app = new AhorcadoApp();
        app.iniciar();
    }
}
