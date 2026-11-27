# Análisis del problema — AulaLogic

## 1. Descripción

La UTA necesita un sistema de consola para registrar, consultar, procesar y
almacenar las calificaciones de los estudiantes de una asignatura. Los datos
deben conservarse en un archivo de texto entre ejecuciones.

**Variante asignada:** A → promedio mínimo de aprobación = **11**

## 2. Entrada, proceso y salida

| Entrada | Proceso | Salida |
|---|---|---|
| Opción del menú (int 1–6) | Validar que sea número y esté en rango (`switch`) | Ejecución de la opción o mensaje de error |
| Código (String) | No vacío, sin `;`, no repetido (búsqueda lineal en el ArrayList) | Se acepta o se vuelve a pedir |
| Nombre (String) | No vacío, sin `;` | Se acepta o se vuelve a pedir |
| 3 calificaciones (int) | Validar 0–20, repetir con `while` si es incorrecta; guardar en `int[3]` | Arreglo de notas válido |
| Código a buscar | Búsqueda lineal | Datos completos o "no existe" |
| Archivo `datos/estudiantes.txt` | Leer línea por línea, `split(";")`, convertir con `Integer.parseInt` | Lista de objetos `Estudiante` recuperada |

### Cálculos

- **Promedio** = (n1 + n2 + n3) / **3.0** → división real, no entera.
- **Nota máxima / mínima** → recorrido del arreglo comparando con la primera nota.
- **Estado** → `promedio >= 11` ? `APROBADO` : `REPROBADO`.
- **Promedio general** = suma de promedios / cantidad de estudiantes (solo si cantidad > 0).
- **% aprobados** = aprobados × 100.0 / total (solo si total > 0).
- **Mayor / menor promedio** → recorrido con `>` / `<` estricto, así en empate queda el primero registrado.
- **Bajo el promedio general** → recorrido filtrando `promedio < promedioGeneral`.
- **Ordenamiento** → burbuja sobre una copia de la lista, de mayor a menor promedio.

## 3. Diseño de clases

```
+---------------------------+        +-----------------------------+
|        Estudiante         |        |      GestionAcademica       |
+---------------------------+        +-----------------------------+
| - codigo : String         |<>------| - estudiantes : ArrayList   |
| - nombre : String         |   0..* +-----------------------------+
| - notas  : int[]          |        | + registrar(e) : boolean    |
+---------------------------+        | + existeCodigo(c) : boolean |
| + calcularPromedio()      |        | + buscar(c) : Estudiante    |
| + obtenerNotaMaxima()     |        | + contarAprobados() : int   |
| + obtenerNotaMinima()     |        | + calcularPromedioGeneral() |
| + obtenerEstado()         |        | + ordenarPorPromedio()      |
| + aLineaArchivo()         |        | + ... (indicadores)         |
+---------------------------+        +-----------------------------+
              ^                                    ^
              |                                    |
+---------------------------+        +-----------------------------+
|      GestorArchivos       |        |            Main             |
+---------------------------+        +-----------------------------+
| + guardar(lista) : boolean|<-------| menú, lectura de teclado,   |
| + leer() : ArrayList      |        | coordina las otras clases   |
+---------------------------+        +-----------------------------+
```

## 4. Formato del archivo

```
CODIGO;NOMBRE;NOTA1;NOTA2;NOTA3
E001;Ana Torres;15;18;12
```

Al guardar se **sobrescribe** el archivo completo con la lista en memoria, así
nunca se duplican registros. Al leer, el promedio y el estado no se guardan:
se recalculan a partir de las notas.

## 5. Algoritmo principal (pseudocódigo)

```
INICIO
  lista ← GestorArchivos.leer()
  PARA cada e EN lista: gestion.registrar(e)   // descarta códigos duplicados
  HACER
    mostrarMenu()
    opcion ← leerEntero()
    SEGÚN opcion
      1: registrarEstudiante()
      2: listar()
      3: buscar()
      4: reporte()
      5: guardar()
      6: guardar(); mostrar "Hasta luego"
      OTRO: mostrar "Opción incorrecta"
  MIENTRAS opcion ≠ 6
FIN
```
