package Exepciones;

public class SesionNoIniciadaException extends Exception {
    public SesionNoIniciadaException(String mensaje) {
        super(mensaje);
    }
}