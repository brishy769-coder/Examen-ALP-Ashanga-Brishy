/**
 * Representa a un estudiante con su codigo, nombre y sus tres calificaciones.
 */
public class Estudiante {

    // Variante A: promedio minimo de aprobacion = 11
    public static final double LIMITE_APROBACION = 11.0;
    public static final int CANTIDAD_NOTAS = 3;
    public static final int NOTA_MINIMA = 0;
    public static final int NOTA_MAXIMA = 20;

    private String codigo;
    private String nombre;
    private int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        // Se copia el arreglo para que nadie pueda modificarlo desde afuera
        this.notas = new int[CANTIDAD_NOTAS];
        for (int i = 0; i < CANTIDAD_NOTAS; i++) {
            this.notas[i] = notas[i];
        }
    }

    // ----------------- Metodos de acceso -----------------

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        int[] copia = new int[notas.length];
        for (int i = 0; i < notas.length; i++) {
            copia[i] = notas[i];
        }
        return copia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // ----------------- Procesamiento -----------------

    /** Promedio real (no division entera). */
    public double calcularPromedio() {
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return (double) suma / notas.length;
    }

    public int obtenerNotaMaxima() {
        int max = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
        }
        return max;
    }

    public int obtenerNotaMinima() {
        int min = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < min) {
                min = notas[i];
            }
        }
        return min;
    }

    public String obtenerEstado() {
        if (calcularPromedio() >= LIMITE_APROBACION) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }

    public boolean estaAprobado() {
        return calcularPromedio() >= LIMITE_APROBACION;
    }

    /** Linea con el formato obligatorio del archivo: E001;Ana Torres;15;18;12 */
    public String aLineaArchivo() {
        return codigo + ";" + nombre + ";" + notas[0] + ";" + notas[1] + ";" + notas[2];
    }

    /** Fila corta para el listado general. */
    public String aFilaTabla() {
        return String.format("%-8s %-25s %4d %4d %4d %8.2f  %s",
                codigo, nombre, notas[0], notas[1], notas[2],
                calcularPromedio(), obtenerEstado());
    }

    /** Detalle completo para la busqueda. */
    public String aDetalle() {
        return "Codigo        : " + codigo + "\n"
             + "Nombre        : " + nombre + "\n"
             + "Calificaciones: " + notas[0] + " - " + notas[1] + " - " + notas[2] + "\n"
             + "Promedio      : " + String.format("%.2f", calcularPromedio()) + "\n"
             + "Nota maxima   : " + obtenerNotaMaxima() + "\n"
             + "Nota minima   : " + obtenerNotaMinima() + "\n"
             + "Estado        : " + obtenerEstado();
    }
}
