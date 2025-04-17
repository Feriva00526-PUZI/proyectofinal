// PrestamoVO.java
package VO;

public class PrestamoVO {
    private String libro;
    private String alumno;
    private String fechaInicio;
    private String fechaFin;

    public PrestamoVO(String libro, String alumno, String fechaInicio, String fechaFin) {
        this.libro = libro;
        this.alumno = alumno;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // Getters
    public String getLibro() { return libro; }
    public String getAlumno() { return alumno; }
    public String getFechaInicio() { return fechaInicio; }
    public String getFechaFin() { return fechaFin; }
}