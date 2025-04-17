package logica;

import modelo.Alumno;
import repositorio.AlumnoRepositorio;
import java.util.List;

public class AlumnoLogica {
    private static List<Alumno> alumnos = AlumnoRepositorio.obtenerAlumnos();

    public boolean validarAlumno(String numeroControl, String nombre) {
        for (Alumno alumno : alumnos) {
            if (alumno.getNumeroControl().equals(numeroControl) && 
                alumno.getNombre().equalsIgnoreCase(nombre)) {
                Alumno.iniciarSesion(alumno);
                return true;
            }
        }
        return false;
    }

    public String obtenerNombre(String numeroControl) {
        for (Alumno alumno : alumnos) {
            if (alumno.getNumeroControl().equals(numeroControl)) {
                return alumno.getNombre();
            }
        }
        return null;
    }

    // Método adicional para obtener todos los datos del alumno
    public Alumno obtenerAlumnoCompleto(String numeroControl) {
        for (Alumno alumno : alumnos) {
            if (alumno.getNumeroControl().equals(numeroControl)) {
                return alumno;
            }
        }
        return null;
    }
}