// LibroControlador.java
package Controlador;

import modelo.Libro;
import VO.LibroVO;
import java.util.List;

public class LibroControlador {
    public List<LibroVO> obtenerTodosLosLibros() {
        // Simulación de obtención de libros
        return List.of(
            new LibroVO("NOMBRE", "GENERO", "Editorial", "AUTOR", false)
        );
    }
    
    public LibroVO buscarLibro(String nombre) {
        // Simulación de búsqueda
        return new LibroVO(nombre, "genero", "editorial", "autor", false);
    }
}