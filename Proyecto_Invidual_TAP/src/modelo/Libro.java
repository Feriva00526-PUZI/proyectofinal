package modelo;

public class Libro {
    private String nombre;
    private String genero;
    private String editorial;
    private String autor;
    private boolean prestado;

    public Libro(String nombre, String genero, String editorial, String autor, boolean prestado) {
        this.nombre = nombre;
        this.genero = genero;
        this.editorial = editorial;
        this.autor = autor;
        this.prestado = prestado;
    }

    public String getNombre() { return nombre; }
    public String getGenero() { return genero; }
    public String getEditorial() { return editorial; }
    public String getAutor() { return autor; }
    public boolean isPrestado() { return prestado; }

    public void setPrestado(boolean prestado) { this.prestado = prestado; }

    public Object getTitulo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
