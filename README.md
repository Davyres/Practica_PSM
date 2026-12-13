# Practica_PSM — Juego del Ahorcado en Java

Práctica individual de medición del software con **PSM**, **PSM-CID**, **Process Dashboard (`PSP0.1`)** y **GitHub** — *Calidad, Medición y Estimación de Productos y Procesos Software (CMEPPS · Curso 2026/2027 · Universidad de Huelva)*.

- **Estudiante:** David Flores Díaz (`Davyres`)
- **Plan de Medición (E1):** [`Plan_Medicion_PSM.pdf`](./Plan_Medicion_PSM.pdf)
- **GitHub Project:** [`Practica PSM 2026`](https://github.com/users/Davyres/projects/1)

---

## Versión actual: `v1.0` (Incremento 1 — Entrega E2)

Implementa una partida del **juego del ahorcado contra el sistema** ejecutable en consola:

1. **Selección aleatoria y representación oculta (`#2`):** elige una palabra de un catálogo predefinido de 25 términos técnicos y la muestra mediante guiones (`_ _ _ _`).
2. **Introducción de letras y aciertos (`#3`):** permite introducir letras por consola con validación y normalización (mayúsculas/minúsculas y vocales acentuadas), revelando la letra acertada en todas sus posiciones.
3. **Registro de errores y dibujo progresivo (`#4`):** contabiliza los fallos hasta un máximo de **6 intentos fallidos**, muestra las letras falladas y dibuja progresivamente el ahorcado en consola.
4. **Fin de partida (`#5`):** detecta automáticamente la **victoria** al descubrir toda la palabra o la **derrota** al agotar los 6 fallos, muestra el resumen de la partida y permite iniciar nuevas partidas.

---

## Estructura del proyecto

```text
Practica_PSM/
├── Plan_Medicion_PSM.pdf              # Entregable E1: Plan de Medición PSM
├── src/
│   └── ahorcado/
│       ├── AhorcadoApp.java           # Interfaz de consola y flujo de sesión
│       ├── BancoPalabras.java         # Catálogo predefinido y selección aleatoria
│       ├── DibujoAhorcado.java        # Arte ASCII progresivo (0..6 fallos) y formato
│       └── PartidaAhorcado.java       # Lógica y estado de una partida
├── test/
│   └── ahorcado/
│       └── PruebasAhorcado.java       # Batería de 10 pruebas funcionales de v1.0
└── docs/
    └── E2/                            # Entregables E2 (respaldo PSP .zip, resumen HTML/Excel e informe intermedio)
```

---

## Compilación y ejecución

Requiere **JDK 17 o superior** (compilado y probado con JDK 27).

### Compilar la aplicación

```bash
mkdir -p bin
javac -d bin src/ahorcado/*.java
```

### Ejecutar el juego (`v1.0`)

```bash
java -cp bin ahorcado.AhorcadoApp
```

### Compilar y ejecutar la batería de pruebas funcionales (`v1.0`)

```bash
javac -d bin src/ahorcado/*.java test/ahorcado/PruebasAhorcado.java
java -cp bin ahorcado.PruebasAhorcado
```
