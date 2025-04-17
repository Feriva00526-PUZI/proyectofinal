package vo;

public class AlumnoVO {

    public AlumnoVO(String numeroControl1, String nombre1, String carrera1, int semestre1, String correo1, String telefono1) {
    }
    private String numeroControl;
    private String nombre;
    private String carrera;
    private int semestre;
    private String correo;
    private String telefono;

    // Getters y Setters
    public String getNumeroControl() { return numeroControl; }
    public void setNumeroControl(String numeroControl) { this.numeroControl = numeroControl; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    
    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }
    
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}