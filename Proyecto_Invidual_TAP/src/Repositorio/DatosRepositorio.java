package repositorio;

import modelo.Prestamo;
import java.io.*;
import java.util.List;

public class DatosRepositorio {
    private static final String ARCHIVO = "prestamos.txt";

    public static void guardarPrestamos(List<Prestamo> prestamos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Prestamo prestamo : prestamos) {
                writer.write(prestamo.getAlumno() + "," +
                             prestamo.getLibro().getNombre() + "," +
                             prestamo.getLibro().getGenero() + "," +
                             prestamo.getLibro().getEditorial() + "," +
                             prestamo.getLibro().getAutor() + "," +
                             prestamo.getFechaInicio() + "," +
                             prestamo.getFechaFin());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar los préstamos: " + e.getMessage());
        }
    }

    public static void cargarPrestamos(List<Prestamo> prestamos) {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 7) {
                    Prestamo prestamo = new Prestamo(
                        datos[0], // Alumno
                        new modelo.Libro(datos[1], datos[2], datos[3], datos[4], true), // Libro
                        java.time.LocalDate.parse(datos[5]), // Fecha inicio
                        java.time.LocalDate.parse(datos[6])  // Fecha fin
                    );
                    prestamos.add(prestamo);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar los préstamos: " + e.getMessage());
        }
    }
}
