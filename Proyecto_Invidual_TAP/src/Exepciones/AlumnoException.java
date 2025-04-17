package Exepciones;

public class AlumnoException extends Exception {
    public AlumnoException(String mensaje) {
        super("[ERROR DE ALUMNO] " + mensaje);
    }
}