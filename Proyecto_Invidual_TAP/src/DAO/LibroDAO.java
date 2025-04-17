package DAO;

import modelo.Libro;
import repositorio.LibroRepositorio;
import Exepciones.DAOException;
import java.util.List;

public class LibroDAO {
    
    public Libro buscarPorTitulo(String titulo) throws DAOException {
        return LibroRepositorio.obtenerLibros().stream()
            
            .findFirst()
            .orElseThrow(() -> new DAOException("Libro no encontrado"));
    }

    public List<Libro> obtenerDisponibles() {
        return LibroRepositorio.obtenerLibros().stream()
            .filter(l -> !l.isPrestado())
            .toList();
    }

    public void actualizarEstado(Libro libro) {
        LibroRepositorio.actualizarEstadoLibro((String) libro.getTitulo(), libro.isPrestado());
    }
}