package modelo;

public class Alumno {
    private String numeroControl;
    private String nombre;
    private String carrera;
    private int semestre;
    private String correo;
    private String telefono;
    private static Alumno usuarioEnSesion;

    public Alumno(String numeroControl, String nombre, String carrera, int semestre, String correo, String telefono) {
        this.numeroControl = numeroControl;
        this.nombre = nombre;
        this.carrera = carrera;
        this.semestre = semestre;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Getters
    public String getNumeroControl() { return numeroControl; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }
    public int getSemestre() { return semestre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }

    // Métodos estáticos para manejar la sesión
    public static void iniciarSesion(Alumno alumno) {
        usuarioEnSesion = alumno;
    }

    public static Alumno obtenerUsuarioEnSesion() {
        return usuarioEnSesion;
    }
}