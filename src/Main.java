import java.util.ArrayList;
import java.util.Scanner;

/**
 * Menu principal del sistema AulaLogic. Coordina las demas clases.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final GestionAcademica gestion = new GestionAcademica();
    private static final GestorArchivos archivos = new GestorArchivos();

    public static void main(String[] args) {
        cargarDatos();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    listarEstudiantes();
                    break;
                case 3:
                    buscarEstudiante();
                    break;
                case 4:
                    generarReporte();
                    break;
                case 5:
                    guardarDatos();
                    break;
                case 6:
                    guardarDatos();
                    System.out.println("Gracias por usar AulaLogic. Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion incorrecta. Ingrese un numero del 1 al 6.");
            }
        } while (opcion != 6);
    }

    // ----------------- Menu y lectura de datos -----------------

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=====================================");
        System.out.println("SISTEMA AULALOGIC");
        System.out.println("=====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("=====================================");
    }

    /** Lee un entero; si el usuario escribe letras, vuelve a pedirlo. */
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (!sc.hasNextLine()) {      // fin de la entrada (Ctrl+D / Ctrl+Z)
                return 6;
            }
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException ex) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    private static String leerTextoValido(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.hasNextLine() ? sc.nextLine().trim() : "";
            if (!GestionAcademica.esTextoValido(texto)) {
                System.out.println("No puede estar vacio ni contener punto y coma (;).");
            }
        } while (!GestionAcademica.esTextoValido(texto));
        return texto;
    }

    private static int leerNota(int numero) {
        int nota = leerEntero("Calificacion " + numero + " (0-20): ");
        while (!GestionAcademica.esNotaValida(nota)) {
            System.out.println("Calificacion fuera de rango. Debe estar entre 0 y 20.");
            nota = leerEntero("Calificacion " + numero + " (0-20): ");
        }
        return nota;
    }

    // ----------------- Opciones del menu -----------------

    private static void registrarEstudiante() {
        System.out.println("\n--- REGISTRAR ESTUDIANTE ---");

        String codigo = leerTextoValido("Codigo: ").toUpperCase();
        while (gestion.existeCodigo(codigo)) {
            System.out.println("El codigo " + codigo + " ya existe. Ingrese otro.");
            codigo = leerTextoValido("Codigo: ").toUpperCase();
        }

        String nombre = leerTextoValido("Nombre completo: ");

        int[] notas = new int[Estudiante.CANTIDAD_NOTAS];
        for (int i = 0; i < notas.length; i++) {
            notas[i] = leerNota(i + 1);
        }

        Estudiante nuevo = new Estudiante(codigo, nombre, notas);
        if (gestion.registrar(nuevo)) {
            System.out.println("Estudiante registrado correctamente.");
            System.out.printf("Promedio: %.2f  ->  %s%n", nuevo.calcularPromedio(), nuevo.obtenerEstado());
        } else {
            System.out.println("No se pudo registrar el estudiante.");
        }
    }

    private static void listarEstudiantes() {
        System.out.println("\n--- LISTADO DE ESTUDIANTES ---");
        if (gestion.estaVacia()) {
            System.out.println("No existen estudiantes registrados.");
            return;
        }
        imprimirTabla(gestion.getEstudiantes());
    }

    private static void buscarEstudiante() {
        System.out.println("\n--- BUSCAR ESTUDIANTE ---");
        String codigo = leerTextoValido("Codigo a buscar: ");
        Estudiante e = gestion.buscar(codigo);
        if (e == null) {
            System.out.println("No existe un estudiante con el codigo " + codigo.toUpperCase() + ".");
        } else {
            System.out.println(e.aDetalle());
        }
    }

    private static void generarReporte() {
        System.out.println("\n=========== REPORTE ACADEMICO ===========");
        if (gestion.estaVacia()) {
            System.out.println("No existen estudiantes registrados. No se puede generar el reporte.");
            return;
        }

        System.out.printf("Limite de aprobacion (Variante A): %.0f%n", Estudiante.LIMITE_APROBACION);
        System.out.println("Total de estudiantes : " + gestion.cantidad());
        System.out.println("Aprobados            : " + gestion.contarAprobados());
        System.out.println("Reprobados           : " + gestion.contarReprobados());
        System.out.printf("Promedio general     : %.2f%n", gestion.calcularPromedioGeneral());
        System.out.printf("Porcentaje aprobados : %.2f %%%n", gestion.calcularPorcentajeAprobados());

        Estudiante mejor = gestion.obtenerMejorPromedio();
        Estudiante peor = gestion.obtenerPeorPromedio();
        System.out.printf("Mayor promedio       : %s - %s (%.2f)%n",
                mejor.getCodigo(), mejor.getNombre(), mejor.calcularPromedio());
        System.out.printf("Menor promedio       : %s - %s (%.2f)%n",
                peor.getCodigo(), peor.getNombre(), peor.calcularPromedio());

        System.out.println("\nEstudiantes bajo el promedio general:");
        ArrayList<Estudiante> bajos = gestion.obtenerBajoPromedioGeneral();
        if (bajos.isEmpty()) {
            System.out.println("  Ninguno.");
        } else {
            for (Estudiante e : bajos) {
                System.out.printf("  %s - %s (%.2f)%n", e.getCodigo(), e.getNombre(), e.calcularPromedio());
            }
        }

        System.out.println("\nListado ordenado de mayor a menor promedio:");
        imprimirTabla(gestion.ordenarPorPromedio());
    }

    private static void imprimirTabla(ArrayList<Estudiante> lista) {
        System.out.println(String.format("%-8s %-25s %4s %4s %4s %8s  %s",
                "CODIGO", "NOMBRE", "N1", "N2", "N3", "PROMEDIO", "ESTADO"));
        System.out.println("-----------------------------------------------------------------------");
        for (Estudiante e : lista) {
            System.out.println(e.aFilaTabla());
        }
    }

    // ----------------- Persistencia -----------------

    private static void cargarDatos() {
        ArrayList<Estudiante> recuperados = archivos.leer();
        int cargados = 0;
        for (Estudiante e : recuperados) {
            if (gestion.registrar(e)) {   // descarta codigos repetidos del archivo
                cargados++;
            }
        }
        System.out.println("Registros recuperados: " + cargados);
    }

    private static void guardarDatos() {
        if (archivos.guardar(gestion.getEstudiantes())) {
            System.out.println("Registros guardados en " + GestorArchivos.RUTA_ARCHIVO
                    + " (" + gestion.cantidad() + " estudiantes).");
        }
    }
}
