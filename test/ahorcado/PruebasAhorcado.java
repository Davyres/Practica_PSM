package ahorcado;

import java.util.Random;

/**
 * Batería de pruebas funcionales para el Incremento 1 (v1.0).
 * Verifica las 4 historias de usuario (#2 a #5) y sirve de base para
 * las pruebas de regresión del Incremento 2 (Issue #9).
 */
public class PruebasAhorcado {

    private static int superadas = 0;
    private static int fallidas = 0;

    public static void main(String[] args) {
        probarSeleccionPalabraYGuiones();
        probarAciertosMultiplesPosiciones();
        probarNormalizacionMayusculasYTildes();
        probarRegistroErroresYLetrasFalladas();
        probarDibujoProgresivoYLímites();
        probarVictoriaCompleta();
        probarDerrotaTrasSeisFallos();
        probarVictoriaEnUltimoIntento();
        probarBloqueoTrasFinDePartida();
        probarValidacionEntradasInvalidas();

        System.out.println("==========================================");
        System.out.println("Pruebas ejecutadas: " + (superadas + fallidas)
                + " | Superadas: " + superadas + " | Fallidas: " + fallidas);
        System.out.println("==========================================");
        if (fallidas > 0) {
            System.exit(1);
        }
    }

    private static void comprobar(String nombre, boolean condicion) {
        if (condicion) {
            superadas++;
            System.out.println("[OK] " + nombre);
        } else {
            fallidas++;
            System.out.println("[FAIL] " + nombre);
        }
    }

    private static void probarSeleccionPalabraYGuiones() {
        BancoPalabras banco = new BancoPalabras(new Random(42));
        String palabra = banco.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        boolean valida = banco.obtenerCatalogo().contains(palabra)
                && partida.getLongitudPalabra() == palabra.length()
                && partida.obtenerPalabraOculta().replace(" ", "").length() == palabra.length()
                && partida.contarLetrasDescubiertas() == 0;
        comprobar("HU-#2 Selección aleatoria y representación inicial con guiones", valida);
    }

    private static void probarAciertosMultiplesPosiciones() {
        PartidaAhorcado partida = new PartidaAhorcado("PROGRAMACION");
        boolean acierto = partida.intentarLetra('a');
        boolean ok = acierto
                && " _ _ _ _ _ A _ A _ _ _ _".trim().equals(partida.obtenerPalabraOculta())
                && partida.contarLetrasDescubiertas() == 2
                && partida.getErrores() == 0;
        comprobar("HU-#3 Revelado simultáneo de letra acertada en todas sus posiciones", ok);
    }

    private static void probarNormalizacionMayusculasYTildes() {
        PartidaAhorcado partida = new PartidaAhorcado("METRICA");
        boolean aciertoE = partida.intentarLetra('é');
        boolean aciertoI = partida.intentarLetra('Í');
        boolean ok = aciertoE && aciertoI
                && "_ E _ _ I _ _".equals(partida.obtenerPalabraOculta());
        comprobar("HU-#3 Normalización de minúsculas y vocales acentuadas", ok);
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
        comprobar("HU-#4 Registro de errores, letras falladas e intentos restantes", ok);
    }

    private static void probarDibujoProgresivoYLímites() {
        DibujoAhorcado dibujo = new DibujoAhorcado();
        boolean distintos = !dibujo.obtenerDibujo(0).equals(dibujo.obtenerDibujo(1))
                && !dibujo.obtenerDibujo(5).equals(dibujo.obtenerDibujo(6));
        boolean limites = dibujo.obtenerDibujo(-1).equals(dibujo.obtenerDibujo(0))
                && dibujo.obtenerDibujo(9).equals(dibujo.obtenerDibujo(6));
        comprobar("HU-#4 Dibujo progresivo de 0 a 6 fallos y protección de índices", distintos && limites);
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
        comprobar("HU-#5 Detección de victoria al completar la palabra", ok);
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
        comprobar("HU-#5 Detección de derrota al alcanzar 6 intentos fallidos", ok);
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
        comprobar("HU-#5 Victoria válida con 5 fallos previos (último intento)", ok);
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
        comprobar("HU-#5 Bloqueo de nuevos intentos tras finalizar la partida", lanzo);
    }

    private static void probarValidacionEntradasInvalidas() {
        boolean palabraInvalida = !BancoPalabras.esPalabraValida("")
                && !BancoPalabras.esPalabraValida("JAVA123");
        boolean letraInvalida = !PartidaAhorcado.esLetraValida('5')
                && !PartidaAhorcado.esLetraValida(' ');
        comprobar("Validación de palabras y caracteres no alfabéticos", palabraInvalida && letraInvalida);
    }
}
