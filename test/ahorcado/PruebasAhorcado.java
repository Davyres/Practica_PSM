package ahorcado;

import java.util.Random;

/**
 * Batería de pruebas funcionales y de regresión para v1.0 y v1.1.
 * Incluye las 10 pruebas originales de v1.0 (regresión, Issue #9) y
 * 10 pruebas nuevas para las funcionalidades de v1.1 (Issues #6, #7 y #8).
 */
public class PruebasAhorcado {

    private static int superadas = 0;
    private static int fallidas = 0;
    private static int regresionSuperadas = 0;
    private static int regresionFallidas = 0;

    public static void main(String[] args) {
        System.out.println("--- BLOQUE 1: REGRESIÓN DE v1.0 (10 casos) ---");
        probarSeleccionPalabraYGuiones();
        probarAciertosMultiplesPosiciones();
        probarNormalizacionMayusculasYTildes();
        probarRegistroErroresYLetrasFalladas();
        probarDibujoProgresivoYLimites();
        probarVictoriaCompleta();
        probarDerrotaTrasSeisFallos();
        probarVictoriaEnUltimoIntento();
        probarBloqueoTrasFinDePartida();
        probarValidacionEntradasInvalidas();

        System.out.println("\n--- BLOQUE 2: FUNCIONALIDADES DE v1.1 (10 casos) ---");
        probarAlternanciaRolesEntreRondas();
        probarNormalizacionPalabraPropuestaConTildes();
        probarVictoriaAnticipadaMejorDeCinco();
        probarVictoriaEnQuintaRonda();
        probarPuntuacionConNombresIguales();
        probarBloqueoTrasFinDeCompetencia();
        probarLetraFalladaRepetidaNoConsumeIntento();
        probarLetraAcertadaRepetidaNoConsumeIntento();
        probarLetraRepetidaConTildeOMinuscula();
        probarYaFueIntentada();

        System.out.println("\n==========================================");
        System.out.println("Regresión v1.0: " + regresionSuperadas + "/10 superadas ("
                + regresionFallidas + " fallos)");
        System.out.println("Total pruebas:  " + superadas + "/" + (superadas + fallidas)
                + " superadas | Fallidas: " + fallidas);
        System.out.println("==========================================");
        if (fallidas > 0) {
            System.exit(1);
        }
    }

    private static void comprobar(String nombre, boolean condicion, boolean esRegresion) {
        if (condicion) {
            superadas++;
            if (esRegresion) {
                regresionSuperadas++;
            }
            System.out.println("[OK] " + nombre);
        } else {
            fallidas++;
            if (esRegresion) {
                regresionFallidas++;
            }
            System.out.println("[FAIL] " + nombre);
        }
    }

    // ==================== REGRESIÓN v1.0 ====================

    private static void probarSeleccionPalabraYGuiones() {
        BancoPalabras banco = new BancoPalabras(new Random(42));
        String palabra = banco.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        boolean valida = banco.obtenerCatalogo().contains(palabra)
                && partida.getLongitudPalabra() == palabra.length()
                && partida.obtenerPalabraOculta().replace(" ", "").length() == palabra.length()
                && partida.contarLetrasDescubiertas() == 0;
        comprobar("HU-#2 Selección aleatoria y representación inicial con guiones", valida, true);
    }

    private static void probarAciertosMultiplesPosiciones() {
        PartidaAhorcado partida = new PartidaAhorcado("PROGRAMACION");
        boolean acierto = partida.intentarLetra('a');
        boolean ok = acierto
                && "_ _ _ _ _ A _ A _ _ _ _".equals(partida.obtenerPalabraOculta())
                && partida.contarLetrasDescubiertas() == 2
                && partida.getErrores() == 0;
        comprobar("HU-#3 Revelado simultáneo de letra acertada en todas sus posiciones", ok, true);
    }

    private static void probarNormalizacionMayusculasYTildes() {
        PartidaAhorcado partida = new PartidaAhorcado("METRICA");
        boolean aciertoE = partida.intentarLetra('é');
        boolean aciertoI = partida.intentarLetra('Í');
        boolean ok = aciertoE && aciertoI
                && "_ E _ _ I _ _".equals(partida.obtenerPalabraOculta());
        comprobar("HU-#3 Normalización de minúsculas y vocales acentuadas", ok, true);
    }

    private static void probarRegistroErroresYLetrasFalladas() {
        PartidaAhorcado partida = new PartidaAhorcado("CLASE");
        boolean f1 = partida.intentarLetra('Z');
        boolean f2 = partida.intentarLetra('X');
        boolean ok = !f1 && !f2
                && partida.getErrores() == 2
                && partida.getIntentosRestantes() == 4
                && partida.getLetrasFalladas().size() == 2
                && partida.getLetrasFalladas().contains('Z')
                && partida.getLetrasFalladas().contains('X');
        comprobar("HU-#4 Registro de errores, letras falladas e intentos restantes", ok, true);
    }

    private static void probarDibujoProgresivoYLimites() {
        DibujoAhorcado dibujo = new DibujoAhorcado();
        boolean distintos = !dibujo.obtenerDibujo(0).equals(dibujo.obtenerDibujo(1))
                && !dibujo.obtenerDibujo(5).equals(dibujo.obtenerDibujo(6));
        boolean limites = dibujo.obtenerDibujo(-1).equals(dibujo.obtenerDibujo(0))
                && dibujo.obtenerDibujo(9).equals(dibujo.obtenerDibujo(6));
        comprobar("HU-#4 Dibujo progresivo de 0 a 6 fallos y protección de índices",
                distintos && limites, true);
    }

    private static void probarVictoriaCompleta() {
        PartidaAhorcado partida = new PartidaAhorcado("CLASE");
        partida.intentarLetra('c');
        partida.intentarLetra('l');
        partida.intentarLetra('a');
        partida.intentarLetra('s');
        partida.intentarLetra('e');
        boolean ok = partida.estaAdivinada()
                && !partida.estaDerrotada()
                && partida.estaFinalizada()
                && partida.getEstado() == PartidaAhorcado.EstadoPartida.VICTORIA
                && "C L A S E".equals(partida.obtenerPalabraOculta());
        comprobar("HU-#5 Detección de victoria al completar la palabra", ok, true);
    }

    private static void probarDerrotaTrasSeisFallos() {
        PartidaAhorcado partida = new PartidaAhorcado("CLASE");
        char[] fallos = {'Z', 'X', 'W', 'Q', 'K', 'J'};
        for (char c : fallos) {
            partida.intentarLetra(c);
        }
        boolean ok = partida.estaDerrotada()
                && !partida.estaAdivinada()
                && partida.estaFinalizada()
                && partida.getErrores() == 6
                && partida.getIntentosRestantes() == 0
                && partida.getEstado() == PartidaAhorcado.EstadoPartida.DERROTA;
        comprobar("HU-#5 Detección de derrota al alcanzar 6 intentos fallidos", ok, true);
    }

    private static void probarVictoriaEnUltimoIntento() {
        PartidaAhorcado partida = new PartidaAhorcado("SOL");
        char[] fallos = {'Z', 'X', 'W', 'Q', 'K'};
        for (char c : fallos) {
            partida.intentarLetra(c);
        }
        partida.intentarLetra('S');
        partida.intentarLetra('O');
        partida.intentarLetra('L');
        boolean ok = partida.getErrores() == 5
                && partida.estaAdivinada()
                && partida.getEstado() == PartidaAhorcado.EstadoPartida.VICTORIA;
        comprobar("HU-#5 Victoria válida con 5 fallos previos (último intento)", ok, true);
    }

    private static void probarBloqueoTrasFinDePartida() {
        PartidaAhorcado partida = new PartidaAhorcado("OK");
        partida.intentarLetra('O');
        partida.intentarLetra('K');
        boolean lanzo = false;
        try {
            partida.intentarLetra('A');
        } catch (IllegalStateException ex) {
            lanzo = true;
        }
        comprobar("HU-#5 Bloqueo de nuevos intentos tras finalizar la partida", lanzo, true);
    }

    private static void probarValidacionEntradasInvalidas() {
        boolean palabraInvalida = !BancoPalabras.esPalabraValida("")
                && !BancoPalabras.esPalabraValida("JAVA123");
        boolean letraInvalida = !PartidaAhorcado.esLetraValida('5')
                && !PartidaAhorcado.esLetraValida(' ');
        comprobar("Validación de palabras y caracteres no alfabéticos",
                palabraInvalida && letraInvalida, true);
    }

    // ==================== FUNCIONALIDADES v1.1 ====================

    private static void probarAlternanciaRolesEntreRondas() {
        CompetenciaDosJugadores comp = new CompetenciaDosJugadores("Ana", "Luis");
        boolean r1 = "Ana".equals(comp.obtenerProponente()) && "Luis".equals(comp.obtenerAdivinador());
        comp.registrarResultadoRonda(true);
        boolean r2 = "Luis".equals(comp.obtenerProponente()) && "Ana".equals(comp.obtenerAdivinador());
        comp.registrarResultadoRonda(true);
        boolean r3 = "Ana".equals(comp.obtenerProponente()) && "Luis".equals(comp.obtenerAdivinador());
        comprobar("HU-#6 Alternancia de roles entre rondas consecutivas", r1 && r2 && r3, false);
    }

    private static void probarNormalizacionPalabraPropuestaConTildes() {
        PartidaAhorcado partida = new PartidaAhorcado("INFORMACIÓN");
        boolean ok = "INFORMACION".equals(partida.getPalabraSecreta())
                && partida.intentarLetra('o')
                && partida.contarLetrasDescubiertas() == 2;
        comprobar("HU-#6 Normalización de tildes en palabra propuesta por jugador", ok, false);
    }

    private static void probarVictoriaAnticipadaMejorDeCinco() {
        CompetenciaDosJugadores comp = new CompetenciaDosJugadores("Ana", "Luis");
        comp.registrarResultadoRonda(true);   // R1: Luis adivina -> Luis 1
        comp.registrarResultadoRonda(false);  // R2: Ana falla -> Luis 2
        comp.registrarResultadoRonda(true);   // R3: Luis adivina -> Luis 3 (gana 0-3)
        boolean ok = comp.haTerminado()
                && "Luis".equals(comp.obtenerGanador())
                && comp.getPuntosJugador1() == 0
                && comp.getPuntosJugador2() == 3
                && comp.getRondasJugadas() == 3;
        comprobar("HU-#7 Victoria anticipada (3-0) en competición al mejor de cinco", ok, false);
    }

    private static void probarVictoriaEnQuintaRonda() {
        CompetenciaDosJugadores comp = new CompetenciaDosJugadores("Ana", "Luis");
        comp.registrarResultadoRonda(false);  // R1: Ana 1-0
        comp.registrarResultadoRonda(true);   // R2: Ana 2-0
        comp.registrarResultadoRonda(true);   // R3: Luis 2-1
        comp.registrarResultadoRonda(false);  // R4: Luis 2-2
        boolean sigueEnR4 = !comp.haTerminado();
        comp.registrarResultadoRonda(false);  // R5: Ana 3-2
        boolean ok = sigueEnR4 && comp.haTerminado()
                && "Ana".equals(comp.obtenerGanador())
                && comp.getRondasJugadas() == 5
                && comp.getPuntosJugador1() == 3
                && comp.getPuntosJugador2() == 2;
        comprobar("HU-#7 Resolución en quinta ronda (3-2) con acumulación exacta", ok, false);
    }

    private static void probarPuntuacionConNombresIguales() {
        CompetenciaDosJugadores comp = new CompetenciaDosJugadores("David", "David");
        comp.registrarResultadoRonda(true);   // R1: adivinador es J2 -> J2 suma 1
        comp.registrarResultadoRonda(false);  // R2: proponente es J2 -> J2 suma 2
        boolean ok = comp.getPuntosJugador1() == 0 && comp.getPuntosJugador2() == 2;
        comprobar("HU-#7 Puntuación exacta por paridad incluso con nombres iguales", ok, false);
    }

    private static void probarBloqueoTrasFinDeCompetencia() {
        CompetenciaDosJugadores comp = new CompetenciaDosJugadores("A", "B");
        comp.registrarResultadoRonda(true);
        comp.registrarResultadoRonda(false);
        comp.registrarResultadoRonda(true);
        boolean lanzo = false;
        try {
            comp.registrarResultadoRonda(true);
        } catch (IllegalStateException ex) {
            lanzo = true;
        }
        comprobar("HU-#7 Bloqueo de nuevas rondas tras determinar el ganador", lanzo, false);
    }

    private static void probarLetraFalladaRepetidaNoConsumeIntento() {
        PartidaAhorcado partida = new PartidaAhorcado("CLASE");
        PartidaAhorcado.ResultadoIntento r1 = partida.evaluarLetra('Z');
        PartidaAhorcado.ResultadoIntento r2 = partida.evaluarLetra('Z');
        PartidaAhorcado.ResultadoIntento r3 = partida.evaluarLetra('z');
        boolean ok = r1 == PartidaAhorcado.ResultadoIntento.FALLO
                && r2 == PartidaAhorcado.ResultadoIntento.REPETIDA
                && r3 == PartidaAhorcado.ResultadoIntento.REPETIDA
                && partida.getErrores() == 1
                && partida.getIntentosRestantes() == 5
                && partida.getLetrasFalladas().size() == 1
                && partida.getTotalIntentos() == 1;
        comprobar("HU-#8 Repetir letra fallada no consume intento ni duplica error", ok, false);
    }

    private static void probarLetraAcertadaRepetidaNoConsumeIntento() {
        PartidaAhorcado partida = new PartidaAhorcado("CLASE");
        PartidaAhorcado.ResultadoIntento r1 = partida.evaluarLetra('A');
        PartidaAhorcado.ResultadoIntento r2 = partida.evaluarLetra('A');
        boolean ok = r1 == PartidaAhorcado.ResultadoIntento.ACIERTO
                && r2 == PartidaAhorcado.ResultadoIntento.REPETIDA
                && partida.getErrores() == 0
                && partida.getTotalIntentos() == 1;
        comprobar("HU-#8 Repetir letra acertada no consume intento ni altera progreso", ok, false);
    }

    private static void probarLetraRepetidaConTildeOMinuscula() {
        PartidaAhorcado partida = new PartidaAhorcado("SOL");
        partida.evaluarLetra('a');
        PartidaAhorcado.ResultadoIntento r2 = partida.evaluarLetra('Á');
        boolean ok = r2 == PartidaAhorcado.ResultadoIntento.REPETIDA
                && partida.getErrores() == 1;
        comprobar("HU-#8 Detección de repetición equivalente entre 'a' y 'Á'", ok, false);
    }

    private static void probarYaFueIntentada() {
        PartidaAhorcado partida = new PartidaAhorcado("SOL");
        boolean antes = !partida.yaFueIntentada('S');
        partida.evaluarLetra('s');
        boolean despues = partida.yaFueIntentada('S') && partida.yaFueIntentada('s');
        comprobar("HU-#8 Consulta yaFueIntentada() coherente antes y después", antes && despues, false);
    }
}
