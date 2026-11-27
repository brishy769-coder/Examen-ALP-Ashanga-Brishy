# Matriz de casos de prueba — AulaLogic

**Variante:** A (límite de aprobación = 11)

**Datos de prueba iniciales** (`datos/estudiantes.txt`):

```
E001;Ana Torres;15;18;12     -> 15.00 APROBADO
E002;Luis Pérez;8;10;12      -> 10.00 REPROBADO
E003;Marta Ruiz;20;18;19     -> 19.00 APROBADO
E004;Pedro Gómez;10;11;12    -> 11.00 APROBADO  (igual al límite)
E005;Sofía Mena;9;7;10       ->  8.67 REPROBADO
```

| Caso | Situación | Entrada | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|---|
| CP01 | Registro correcto | Opción 1 → `E006`, `Carlos Vega`, `14`, `16`, `15` | Se registra; promedio 15.00, APROBADO | "Estudiante registrado correctamente. Promedio: 15.00 -> APROBADO" | ✅ Aprobado |
| CP02 | Código duplicado | Opción 1 → código `E001` | Rechaza el código y lo vuelve a pedir | "El codigo E001 ya existe. Ingrese otro." | ✅ Aprobado |
| CP03 | Calificación fuera de rango | Calificación 1 = `25`, luego `-1` | Rechaza ambas y vuelve a pedir la nota | "Calificacion fuera de rango. Debe estar entre 0 y 20." (dos veces), luego acepta `14` | ✅ Aprobado |
| CP04 | Promedio igual al límite | E004: `10`, `11`, `12` → (33 / 3.0) = 11.00 | APROBADO (se usa `>=`) | "E004 Pedro Gómez … 11.00 APROBADO" | ✅ Aprobado |
| CP05 | Búsqueda existente | Opción 3 → `e003` (en minúsculas) | Muestra todos los datos de Marta Ruiz | Código, nombre, 20-18-19, promedio 19.00, máx 20, mín 18, APROBADO | ✅ Aprobado |
| CP06 | Búsqueda inexistente | Opción 3 → `X999` | Mensaje informativo, sin error | "No existe un estudiante con el codigo X999." | ✅ Aprobado |
| CP07 | Reporte sin estudiantes | Ejecutar en carpeta sin archivo → opción 4 | Mensaje sin división entre cero | "No existe datos/estudiantes.txt. Se iniciara sin registros." / "No existen estudiantes registrados. No se puede generar el reporte." | ✅ Aprobado |
| CP08 | Guardado y recuperación | Registrar E006 → opción 6 (guarda) → volver a ejecutar | Al iniciar se recuperan 6 registros sin duplicados | "Registros recuperados: 6"; el archivo tiene 6 líneas | ✅ Aprobado |

## Pruebas adicionales

| Situación | Entrada | Resultado obtenido | Estado |
|---|---|---|---|
| Opción no numérica | `abc` | "Debe ingresar un numero entero." y el menú continúa | ✅ |
| Opción fuera de rango | `9` | "Opcion incorrecta. Ingrese un numero del 1 al 6." | ✅ |
| Nombre vacío | (Enter) | "No puede estar vacio ni contener punto y coma (;)." | ✅ |
| Nombre con `;` | `Carlos;Vega` | Rechazado con el mismo mensaje | ✅ |

## Prueba de escritorio — reporte con los 6 estudiantes

| Indicador | Cálculo | Resultado |
|---|---|---|
| Total | 6 registros | 6 |
| Aprobados | E001, E003, E004, E006 | 4 |
| Reprobados | 6 − 4 | 2 |
| Promedio general | (15 + 10 + 19 + 11 + 8.67 + 15) / 6 | 13.11 |
| % aprobados | 4 × 100 / 6 | 66.67 % |
| Mayor promedio | E003 | 19.00 |
| Menor promedio | E005 | 8.67 |
| Bajo el promedio general | promedio < 13.11 | E002, E004, E005 |
| Orden descendente | burbuja (E001 antes que E006 en empate) | E003, E001, E006, E004, E002, E005 |
