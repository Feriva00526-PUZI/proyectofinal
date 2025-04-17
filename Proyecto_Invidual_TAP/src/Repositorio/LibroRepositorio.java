package repositorio;

import modelo.Libro;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LibroRepositorio {
    private static final String ARCHIVO_LIBROS = "libros.txt";
    private static List<Libro> libros = new ArrayList<>();

    static {
        cargarLibros(); // Cargar datos al iniciar
    }

    public static void cargarLibros() {
        File archivo = new File(ARCHIVO_LIBROS);
        if (!archivo.exists()) {
            inicializarLibros(); // Si no existe, crea los libros iniciales
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_LIBROS))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    boolean prestado = Boolean.parseBoolean(datos[4]);
                    libros.add(new Libro(datos[0], datos[1], datos[2], datos[3], prestado));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar los libros: " + e.getMessage());
        }
    }

    private static void inicializarLibros() {
        libros.add(new Libro("El Quijote", "Novela", "Santillana", "Cervantes", false));
        libros.add(new Libro("1984", "Ciencia Ficción", "Planeta", "Orwell", false));
        libros.add(new Libro("Harry Potter", "Fantasía", "Bloomsbury", "Rowling", false));
        libros.add(new Libro("El Principito", "Infantil", "Reynal", "Saint-Exupéry", false));
        libros.add(new Libro("Cien Años de Soledad", "Realismo Mágico", "Sudamericana", "García Márquez", false));
        libros.add(new Libro("Moby Dick", "Aventura", "Harper", "Melville", false));
        libros.add(new Libro("Drácula", "Terror", "Penguin", "Bram Stoker", false));
        libros.add(new Libro("Orgullo y Prejuicio", "Romance", "Penguin", "Jane Austen", false));
        libros.add(new Libro("Crimen y Castigo", "Drama", "Alianza", "Dostoyevski", false));
        libros.add(new Libro("El Hobbit", "Fantasía", "Minotauro", "Tolkien", false));
        libros.add(new Libro("Los Miserables", "Histórico", "Garnier Frères", "Victor Hugo", false));
        libros.add(new Libro("Don Juan Tenorio", "Teatro", "Espasa", "José Zorrilla", false));
        libros.add(new Libro("La Odisea", "Épico", "Alianza", "Homero", false));
        libros.add(new Libro("Fausto", "Filosófico", "Reclam", "Goethe", false));
        libros.add(new Libro("Hamlet", "Tragedia", "Oxford", "Shakespeare", false));

        guardarLibros(); // Guardar los libros iniciales en el archivo
    }

    public static void guardarLibros() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_LIBROS))) {
            for (Libro libro : libros) {
                writer.write(libro.getNombre() + "," +
                             libro.getGenero() + "," +
                             libro.getEditorial() + "," +
                             libro.getAutor() + "," +
                             libro.isPrestado());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar los libros: " + e.getMessage());
        }
    }

    public static List<Libro> obtenerLibros() {
        return libros;
    }

    public static boolean estaPrestado(String nombreLibro) {
        return libros.stream().anyMatch(libro -> libro.getNombre().equalsIgnoreCase(nombreLibro) && libro.isPrestado());
    }

    public static void actualizarEstadoLibro(String nombreLibro, boolean prestado) {
        for (Libro libro : libros) {
            if (libro.getNombre().equalsIgnoreCase(nombreLibro)) {
                libro.setPrestado(prestado);
                guardarLibros(); // Guardar cambios en el archivo
                break;
            }
        }
    }
}
