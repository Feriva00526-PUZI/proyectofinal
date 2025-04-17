package repositorio;

import modelo.Alumno;
import java.util.ArrayList;
import java.util.List;

public class AlumnoRepositorio {
    private static final List<Alumno> alumnos = new ArrayList<>();

    static {
        // Datos iniciales
        alumnos.add(new Alumno("23550321", "Fernando Delgado", "Ingeniería en Sistemas", 6, "23550321@tecnm.mx", "5551234567"));
        alumnos.add(new Alumno("23550322", "Carlos Villalobos", "Ingeniería en Sistemas", 6, "23550322@tecnm.mx", "5552345678"));
        alumnos.add(new Alumno("23550323", "Edwin Morales", "Ingeniería en Sistemas", 6, "23550323@tecnm.mx", "5553456789"));
        alumnos.add(new Alumno("23550348", "Carlos Cerda", "Ingeniería en Sistemas", 6, "23550348@tecnm.mx", "5554567890"));
        alumnos.add(new Alumno("23550791", "Kevin Gonzales", "Ingeniería en Sistemas", 6, "23550791@tecnm.mx", "5555678901"));
        alumnos.add(new Alumno("23550666", "Raul Torres", "Ingeniería en Sistemas", 6, "23550666@tecnm.mx", "5556789012"));
    }

    public static List<Alumno> obtenerAlumnos() {
        return new ArrayList<>(alumnos);
    }

    public static Alumno buscarPorNumeroControl(String numeroControl) {
        for (Alumno alumno : alumnos) {
            if (alumno.getNumeroControl().equals(numeroControl)) {
                return alumno;
            }
        }
        return null;
    }

    public static boolean validarAlumno(String numeroControl, String nombre) {
        for (Alumno alumno : alumnos) {
            if (alumno.getNumeroControl().equals(numeroControl) && 
                alumno.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    public static void agregarAlumno(Alumno alumno) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}