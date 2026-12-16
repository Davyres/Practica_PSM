# Practica_PSM — Juego del Ahorcado en Java

Práctica individual de medición del software con **PSM**, **PSM-CID**, **Process Dashboard (`PSP0.1`)** y **GitHub** — *Calidad, Medición y Estimación de Productos y Procesos Software (CMEPPS · Curso 2026/2027 · Universidad de Huelva)*.

- **Estudiante:** David Flores Díaz (`Davyres`)
- **Plan de Medición (E1):** [`Plan_Medicion_PSM.pdf`](./Plan_Medicion_PSM.pdf)
- **GitHub Project:** [`Practica PSM 2026`](https://github.com/users/Davyres/projects/1)

---

## Evolución de versiones

### Versión `v1.1` (Incremento 2 — Entrega E3)
Partiendo de `v1.0`, incorpora el **modo de competición entre dos jugadores al mejor de cinco partidas** y aplica las acciones de mejora definidas tras E2 (`docs/E3/Checklist_Calidad_v1.1.md`):

1. **Alternancia de roles y palabra oculta (`#6`, PR `#17`):** alterna en cada ronda quién propone la palabra secreta y quién la adivina, ocultando la entrada al adversario (`Console.readPassword()` con respaldo de limpieza en consola) y normalizando tildes.
2. **Competición al mejor de 5 y marcador acumulado (`#7`, PR `#18`):** `CompetenciaDosJugadores` mantiene las reglas de aciertos y fallos, acumula el marcador tras cada ronda y proclama ganador al primero en alcanzar **3 victorias** (máximo 5 rondas).
3. **Control de letras repetidas (`#8`, PR `#19`):** introducir una letra ya intentada (acertada o fallada, sin distinguir mayúsculas ni tildes) muestra un aviso informativo y **no consume un nuevo intento**.
4. **Verificación de regresión (`#9`, PR `#20`):** batería ampliada a **20 pruebas automatizadas** (`10/10` de regresión sobre `v1.0` + `10/10` funcionales sobre `v1.1`, 0 fallos).
5. **Mediciones de ambas iteraciones (`#10`):** respaldo actualizado de Process Dashboard (`Incremento1_v1.0` + `Incremento2_v1.1`), exportaciones PSP0.1/LOC y archivo JSON estructurado oficial (`PSM-CMEPPS-2026-E3`).

### Versión `v1.0` (Incremento 1 — Entrega E2)
Modo individual del **juego del ahorcado contra el sistema** (Issues `#2`–`#5`, PRs `#13`–`#16`): selección aleatoria de un catálogo de 25 palabras, representación por guiones, validación/revelado de letras en todas sus posiciones, registro de hasta 6 errores con dibujo progresivo ASCII y cierre por victoria/derrota.

---

## Estructura del proyecto

```text
Practica_PSM/
├── Plan_Medicion_PSM.pdf                      # Entregable E1: Plan de Medición PSM
├── src/
│   └── ahorcado/
│       ├── AhorcadoApp.java                   # Interfaz de consola (modo 1P y modo 2P)
│       ├── BancoPalabras.java                 # Catálogo predefinido, selección y normalización
│       ├── CompetenciaDosJugadores.java       # Competición 2P al mejor de 5 y alternancia de roles
│       ├── DibujoAhorcado.java                # Arte ASCII progresivo (0..6 fallos) y formato
│       └── PartidaAhorcado.java               # Lógica de partida, aciertos, fallos y letras repetidas
├── test/
│   └── ahorcado/
│       └── PruebasAhorcado.java               # 20 pruebas automatizadas (10 regresión v1.0 + 10 v1.1)
└── docs/
    ├── E2/                                    # Evidencias E2 (v1.0): respaldo PSP, HTML/LOC e informe intermedio
    └── E3/                                    # Evidencias E3 (v1.1): checklist M1, respaldo PSP, HTML/LOC y JSON oficial
```

---

## Compilación y ejecución

Requiere **JDK 17 o superior** (compilado y probado con JDK 27).

### Compilar la aplicación

```bash
mkdir -p bin
javac -d bin src/ahorcado/*.java
```

### Ejecutar el juego (`v1.1` — selector de modo individual o 2 jugadores)

```bash
java -cp bin ahorcado.AhorcadoApp
```

### Compilar y ejecutar las 20 pruebas (regresión `v1.0` + funcionales `v1.1`)

```bash
javac -d bin src/ahorcado/*.java test/ahorcado/PruebasAhorcado.java
java -cp bin ahorcado.PruebasAhorcado
```
