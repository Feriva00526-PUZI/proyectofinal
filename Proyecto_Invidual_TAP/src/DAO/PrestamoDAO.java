package DAO;

import modelo.Prestamo;
import repositorio.PrestamoRepositorio;
import Exepciones.DAOException;
import java.util.List;

public class PrestamoDAO {
    
    public List<Prestamo> obtenerPorAlumno(String numeroControl) {
        return PrestamoRepositorio.obtenerPrestamos().stream()
            .filter(p -> p.getNumeroControlAlumno().equals(numeroControl))
            .toList();
    }

    public void registrar(Prestamo prestamo) {
        PrestamoRepositorio.agregarPrestamo(prestamo);
    }

    public void marcarComoDevuelto(String isbnLibro) {
        PrestamoRepositorio.marcarComoDevuelto(isbnLibro);
    }

    public boolean registrarPrestamo(Prestamo prestamo) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}