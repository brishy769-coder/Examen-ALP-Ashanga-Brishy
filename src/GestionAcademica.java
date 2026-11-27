import java.util.ArrayList;

/**
 * Administra la lista de estudiantes: registro, busqueda,
 * indicadores academicos y ordenamiento.
 */
public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes;

    public GestionAcademica() {
        estudiantes = new ArrayList<>();
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public int cantidad() {
        return estudiantes.size();
    }

    public boolean estaVacia() {
        return estudiantes.isEmpty();
    }

    // ----------------- Validacion -----------------

    /** Un texto es valido si no esta vacio y no tiene punto y coma. */
    public static boolean esTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty() && !texto.contains(";");
    }

    public static boolean esNotaValida(int nota) {
        return nota >= Estudiante.NOTA_MINIMA && nota <= Estudiante.NOTA_MAXIMA;
    }

    public boolean existeCodigo(String codigo) {
        return buscar(codigo) != null;
    }

    // ----------------- Registro y busqueda -----------------

    /** Agrega el estudiante solo si su codigo no esta repetido. */
    public boolean registrar(Estudiante e) {
        if (e == null || existeCodigo(e.getCodigo())) {
            return false;
        }
        estudiantes.add(e);
        return true;
    }

    /** Busqueda lineal por codigo (sin distinguir mayusculas). Devuelve null si no existe. */
    public Estudiante buscar(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return e;
            }
        }
        return null;
    }

    // ----------------- Indicadores -----------------

    public int contarAprobados() {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (e.estaAprobado()) {
                contador++;
            }
        }
        return contador;
    }

    public int contarReprobados() {
        return estudiantes.size() - contarAprobados();
    }

    public double calcularPromedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0;               // evita division entre cero
        }
        double acumulador = 0;
        for (Estudiante e : estudiantes) {
            acumulador += e.calcularPromedio();
        }
        return acumulador / estudiantes.size();
    }

    public double calcularPorcentajeAprobados() {
        if (estudiantes.isEmpty()) {
            return 0;               // evita division entre cero
        }
        return contarAprobados() * 100.0 / estudiantes.size();
    }

    /** En caso de empate se queda el primero registrado (comparacion estricta). */
    public Estudiante obtenerMejorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }
        Estudiante mejor = estudiantes.get(0);
        for (int i = 1; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).calcularPromedio() > mejor.calcularPromedio()) {
                mejor = estudiantes.get(i);
            }
        }
        return mejor;
    }

    public Estudiante obtenerPeorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }
        Estudiante peor = estudiantes.get(0);
        for (int i = 1; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).calcularPromedio() < peor.calcularPromedio()) {
                peor = estudiantes.get(i);
            }
        }
        return peor;
    }

    public ArrayList<Estudiante> obtenerBajoPromedioGeneral() {
        ArrayList<Estudiante> resultado = new ArrayList<>();
        double general = calcularPromedioGeneral();
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < general) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    /**
     * Devuelve una COPIA ordenada de mayor a menor promedio (metodo burbuja).
     * La lista original conserva el orden de registro.
     */
    public ArrayList<Estudiante> ordenarPorPromedio() {
        ArrayList<Estudiante> copia = new ArrayList<>(estudiantes);
        int n = copia.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (copia.get(j).calcularPromedio() < copia.get(j + 1).calcularPromedio()) {
                    Estudiante aux = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, aux);
                }
            }
        }
        return copia;
    }
}
