// PrestamoControlador.java
package Controlador;

import modelo.Prestamo;
import VO.PrestamoVO;
import Exepciones.PrestamoException;
import DAO.PrestamoDAO;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import modelo.Libro;

public class PrestamoControlador {
    private PrestamoDAO prestamoDAO = new PrestamoDAO();

    public void realizarPrestamo(String alumno, String libro, LocalDate inicio, LocalDate fin) 
            throws PrestamoException {
        Prestamo prestamo = new Prestamo(alumno, obtenerLibro(libro), inicio, fin);
        if(!prestamoDAO.registrarPrestamo(prestamo)) {
            throw new PrestamoException("No se pudo registrar el préstamo");
        }
    }
    
    public List<PrestamoVO> obtenerPrestamosAlumno(String alumno) {
        return prestamoDAO.obtenerPorAlumno(alumno).stream()
            .map(this::convertirAVO)
            .collect(Collectors.toList());
    }
    
    private PrestamoVO convertirAVO(Prestamo prestamo) {
        return new PrestamoVO(
            prestamo.getLibro().getNombre(),
            prestamo.getAlumno(),
            prestamo.getFechaInicio().toString(),
            prestamo.getFechaFin().toString()
        );
    }
    
    private Libro obtenerLibro(String nombreLibro) {
        // Simulación - en realidad debería usar LibroDAO
        return new Libro(nombreLibro, "", "", "", false);
    }
}