package Exepciones;

public class DAOException extends Exception {
    public DAOException(String mensaje) {
        super("[ERROR DAO] " + mensaje);
    }
}