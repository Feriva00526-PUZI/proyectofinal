package repositorio;

import modelo.Prestamo;
import java.util.ArrayList;
import java.util.List;

public class PrestamoRepositorio {
    private static List<Prestamo> prestamos = new ArrayList<>();

    static {
        DatosRepositorio.cargarPrestamos(prestamos); // Cargar datos al iniciar
    }

    public static void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
        DatosRepositorio.guardarPrestamos(prestamos);
    }

    public static List<Prestamo> obtenerPrestamos() {
        return prestamos;
    }

    public static boolean tienePrestamoActivo(String alumno) {
        return prestamos.stream().anyMatch(p -> p.getAlumno().equals(alumno) && p.estaEnProceso());
    }

    public static boolean devolverLibro(String nombreLibro) {
        boolean eliminado = prestamos.removeIf(prestamo -> prestamo.getLibro().getNombre().equals(nombreLibro));
        if (eliminado) {
            DatosRepositorio.guardarPrestamos(prestamos);
        }
        return eliminado;
    }

    public static void marcarComoDevuelto(String bnLibro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

