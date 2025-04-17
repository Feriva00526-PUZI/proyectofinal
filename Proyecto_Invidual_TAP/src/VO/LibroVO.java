// LibroVO.java
package VO;

public class LibroVO {
    private String nombre;
    private String genero;
    private String editorial;
    private String autor;
    private boolean prestado;

    public LibroVO(String nombre, String genero, String editorial, String autor, boolean prestado) {
        this.nombre = nombre;
        this.genero = genero;
        this.editorial = editorial;
        this.autor = autor;
        this.prestado = prestado;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getGenero() { return genero; }
    public String getEditorial() { return editorial; }
    public String getAutor() { return autor; }
    public boolean isPrestado() { return prestado; }
}