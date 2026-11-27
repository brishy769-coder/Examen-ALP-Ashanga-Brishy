import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * Guarda y recupera los estudiantes en datos/estudiantes.txt
 * con el formato: CODIGO;NOMBRE;NOTA1;NOTA2;NOTA3
 */
public class GestorArchivos {

    public static final String RUTA_CARPETA = "datos";
    public static final String RUTA_ARCHIVO = RUTA_CARPETA + "/estudiantes.txt";
    private static final String SEPARADOR = ";";

    /**
     * Sobrescribe el archivo completo con la lista actual,
     * asi nunca se duplican registros.
     */
    public boolean guardar(ArrayList<Estudiante> lista) {
        File carpeta = new File(RUTA_CARPETA);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        // false = no agregar al final, reemplazar todo el contenido
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(RUTA_ARCHIVO, StandardCharsets.UTF_8, false))) {
            for (Estudiante e : lista) {
                bw.write(e.aLineaArchivo());
                bw.newLine();
            }
            return true;
        } catch (IOException ex) {
            System.out.println("Error al guardar el archivo: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Lee el archivo y reconstruye los objetos Estudiante.
     * El promedio y el estado se recalculan desde las notas.
     */
    public ArrayList<Estudiante> leer() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("No existe " + RUTA_ARCHIVO + ". Se iniciara sin registros.");
            return lista;
        }

        try (BufferedReader br = new BufferedReader(
                new FileReader(archivo, StandardCharsets.UTF_8))) {
            String linea;
            int numeroLinea = 0;
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();
                if (linea.isEmpty()) {
                    continue;
                }
                Estudiante e = convertirLinea(linea);
                if (e != null) {
                    lista.add(e);
                } else {
                    System.out.println("Linea " + numeroLinea + " ignorada por formato incorrecto: " + linea);
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Archivo no encontrado: " + ex.getMessage());
        } catch (IOException ex) {
            System.out.println("Error al leer el archivo: " + ex.getMessage());
        }
        return lista;
    }

    /** Convierte "E001;Ana Torres;15;18;12" en un objeto. Devuelve null si la linea es invalida. */
    private Estudiante convertirLinea(String linea) {
        String[] partes = linea.split(SEPARADOR);
        if (partes.length != 2 + Estudiante.CANTIDAD_NOTAS) {
            return null;
        }
        String codigo = partes[0].trim();
        String nombre = partes[1].trim();
        if (!GestionAcademica.esTextoValido(codigo) || !GestionAcademica.esTextoValido(nombre)) {
            return null;
        }
        try {
            int[] notas = new int[Estudiante.CANTIDAD_NOTAS];
            for (int i = 0; i < notas.length; i++) {
                notas[i] = Integer.parseInt(partes[i + 2].trim());
                if (!GestionAcademica.esNotaValida(notas[i])) {
                    return null;
                }
            }
            return new Estudiante(codigo, nombre, notas);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
