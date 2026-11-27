# Examen-ALP-Ashanga-Brishy

> Solución de referencia elaborada para practicar antes de la prueba.

## Identificación

| | |
|---|---|
| **Estudiante** | Brishy Ashanga |
| **Universidad** | Universidad Técnica de Ambato — FISEI |
| **Carrera** | Ingeniería de Software |
| **Asignatura** | Algoritmos y Lógica de Programación |
| **Variante asignada** | **A** — promedio mínimo de aprobación: **11** |

## Descripción del problema

**AulaLogic** es un sistema de consola en Java para registrar, consultar,
procesar y almacenar las calificaciones de los estudiantes de una asignatura.
Cada estudiante tiene un código, un nombre y tres calificaciones (0–20). El
sistema calcula el promedio, la nota máxima y la mínima, y el estado académico.
Genera un reporte del curso y guarda los registros en `datos/estudiantes.txt`
para recuperarlos en la siguiente ejecución.

## Estructura

```
Examen-ALP-Ashanga-Brishy/
|-- README.md
|-- src/
|   |-- Main.java              -> menú y flujo principal
|   |-- Estudiante.java        -> datos y cálculos de un estudiante
|   |-- GestionAcademica.java  -> lista, búsqueda, indicadores, ordenamiento
|   `-- GestorArchivos.java    -> lectura/escritura del archivo
|-- datos/
|   `-- estudiantes.txt
|-- docs/
|   |-- Analisis.md
|   `-- CasosDePrueba.md
`-- evidencias/
    `-- Ejecucion.png
```

## Compilación y ejecución

Requisito: JDK 11 o superior. Los comandos se ejecutan **desde la carpeta raíz
del proyecto** para que el programa encuentre `datos/estudiantes.txt`.

```bash
javac -d out src/*.java
java -cp out Main
```

En NetBeans o IntelliJ, el directorio de trabajo debe ser la carpeta raíz del proyecto.

## Funcionalidades implementadas

- **RF01** Registro con validaciones: código único, código y nombre no vacíos
  y sin `;`, notas entre 0 y 20 (se vuelven a pedir si están mal). Las notas se
  guardan en un `int[]` y los estudiantes en un `ArrayList<Estudiante>`.
- **RF02** Promedio real (`suma / 3.0`), nota máxima, nota mínima y estado
  (APROBADO si el promedio es ≥ 11).
- **RF03** Búsqueda por código (no distingue mayúsculas) con el detalle completo,
  o un mensaje si no existe.
- **RF04** Reporte: total, aprobados, reprobados, promedio general,
  % de aprobados, mayor y menor promedio (en empate, el primero registrado),
  estudiantes bajo el promedio general y listado ordenado de mayor a menor
  (método burbuja). Controla la lista vacía y la división entre cero.
- **RF05** Persistencia con `FileWriter` + `BufferedWriter` y
  `FileReader` + `BufferedReader` en UTF-8, recuperación automática al iniciar,
  `try-catch`, manejo del archivo inexistente, sobrescritura completa sin
  duplicados. El promedio y el estado se recalculan desde las notas.
- Menú repetitivo hasta la opción 6, que guarda antes de salir. Tolera opciones
  no numéricas o fuera de rango.

## Limitaciones

- No se puede editar ni eliminar un estudiante (no lo pide el enunciado).
- Si el archivo tiene líneas con formato incorrecto, esas líneas se ignoran y
  se avisa en pantalla.
- Para cambiar de variante se modifica la constante `LIMITE_APROBACION` en
  `Estudiante.java`.

## Documentación

- [Análisis del problema](docs/Analisis.md)
- [Casos de prueba](docs/CasosDePrueba.md)
