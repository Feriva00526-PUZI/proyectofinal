package DAO;

import modelo.Alumno;
import repositorio.AlumnoRepositorio;
import Exepciones.DAOException;
import java.util.List;

public class AlumnoDAO {
    
    public Alumno buscarPorNumeroControl(String numeroControl) throws DAOException {
        return AlumnoRepositorio.obtenerAlumnos().stream()
            .filter(a -> a.getNumeroControl().equals(numeroControl))
            .findFirst()
            .orElseThrow(() -> new DAOException("Alumno no registrado"));
    }

    public List<Alumno> obtenerTodos() {
        return AlumnoRepositorio.obtenerAlumnos();
    }

    public void guardar(Alumno alumno) {
        // Simplemente agregamos al repositorio
        AlumnoRepositorio.agregarAlumno(alumno);
    }
}