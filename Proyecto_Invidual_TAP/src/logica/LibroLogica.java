package logica;

import modelo.Libro;
import repositorio.LibroRepositorio;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LibroLogica {

    public List<Libro> obtenerTodos() {
        return LibroRepositorio.obtenerLibros();
    }

    public List<Libro> buscarPorNombre(String nombre) {
        return LibroRepositorio.obtenerLibros().stream()
                .filter(libro -> libro.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Libro> ordenarPorNombre() {
        return LibroRepositorio.obtenerLibros().stream()
                .sorted(Comparator.comparing(Libro::getNombre))
                .collect(Collectors.toList());
    }

    public List<Libro> ordenarPorAutor() {
        return LibroRepositorio.obtenerLibros().stream()
                .sorted(Comparator.comparing(Libro::getAutor))
                .collect(Collectors.toList());
    }

    public List<Libro> ordenarPorGenero() {
        return LibroRepositorio.obtenerLibros().stream()
                .sorted(Comparator.comparing(Libro::getGenero))
                .collect(Collectors.toList());
    }

    public List<Libro> filtrarPorDisponibilidad() {
        return LibroRepositorio.obtenerLibros().stream()
                .filter(libro -> !libro.isPrestado())
                .collect(Collectors.toList());
    }
    
   public Libro obtenerLibro(String nombreLibro) {
    return LibroRepositorio.obtenerLibros().stream()
            .filter(libro -> libro.getNombre().equalsIgnoreCase(nombreLibro))
            .findFirst()
            .orElse(null);
}
     
}
