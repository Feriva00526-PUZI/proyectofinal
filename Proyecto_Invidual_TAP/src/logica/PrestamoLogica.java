package logica;

import modelo.Libro;
import modelo.Prestamo;
import repositorio.PrestamoRepositorio;
import repositorio.LibroRepositorio;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PrestamoLogica {

    public boolean puedePrestar(String alumno, String nombreLibro) {
        return !PrestamoRepositorio.tienePrestamoActivo(alumno) && !LibroRepositorio.estaPrestado(nombreLibro);
    }

    public boolean realizarPrestamo(String alumno, Libro libro, LocalDate inicio, LocalDate fin) {
        if (!puedePrestar(alumno, libro.getNombre())) {
            return false;
        }

        LibroRepositorio.actualizarEstadoLibro(libro.getNombre(), true); // Guardar como prestado
        PrestamoRepositorio.agregarPrestamo(new Prestamo(alumno, libro, inicio, fin));
        return true;
    }

    public boolean devolverLibro(String nombreLibro) {
        boolean devuelto = PrestamoRepositorio.devolverLibro(nombreLibro);
        if (devuelto) {
            LibroRepositorio.actualizarEstadoLibro(nombreLibro, false); // Marcar como disponible
        }
        return devuelto;
    }

    public List<Prestamo> obtenerPrestamosPorAlumno(String alumno) {
        return PrestamoRepositorio.obtenerPrestamos().stream()
                .filter(prestamo -> prestamo.getAlumno().equals(alumno))
                .collect(Collectors.toList());
    }
}


