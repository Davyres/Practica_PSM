# Checklist de Calidad Pre-Compilación y Pre-Pruebas (`v1.1`)

Acción de mejora **M1** derivada del análisis cuantitativo de `v1.0` (Entrega E2), donde `%Retrabajo = 17,14 %` (*Vigilancia*) y el 60 % de los defectos se detectaron tardíamente en `Test` (con predominio de defectos `Checking` en validación de entradas y límites).

Aplicar obligatoriamente antes de compilar y antes de cerrar cada Issue de la Iteración 2 (`#6`, `#7`, `#8`, `#9`):

1. **Validación de entradas de consola y EOF:** comprobar entradas vacías, espacios, valores nulos, caracteres no alfabéticos, tildes/mayúsculas y cierre limpio ante `EOF` (`!hasNextLine()`).
2. **Protección de límites y contadores:** verificar cotas de rondas (mejor de 5 partidas, victoria anticipada al alcanzar 3 puntos), índices de jugadores (`0`/`1`), máximo de 6 fallos e índices del dibujo ASCII.
3. **Regla de letras repetidas (`#8`):** comprobar que introducir una letra ya intentada (acertada o fallada) **no** incrementa `errores`, **no** duplica el registro y muestra aviso informativo claro al jugador.
4. **Revisión estática rápida antes de compilar:** verificar importaciones (`java.util.*`, `java.io.Console`), firmas de métodos, tipos de retorno y visibilidad antes de invocar `javac`.
5. **Verificación inmediata de regresión (`#9`):** ejecutar `java -cp bin ahorcado.PruebasAhorcado` tras cada cambio para garantizar `0` fallos de regresión sobre las funcionalidades de `v1.0`.
