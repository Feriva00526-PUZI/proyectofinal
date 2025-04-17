package modelo;

import java.time.LocalDate;

public class Prestamo {
    private String alumno;
    private Libro libro;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Prestamo(String alumno, Libro libro, LocalDate fechaInicio, LocalDate fechaFin) {
        this.alumno = alumno;
        this.libro = libro;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public String getAlumno() { return alumno; }
    public Libro getLibro() { return libro; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }

    public boolean estaEnProceso() {
        return LocalDate.now().isBefore(fechaFin);
    }

    public Object getNumeroControlAlumno() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
