// AlumnoControlador.java
package Controlador;

import modelo.Alumno;

import Exepciones.SesionNoIniciadaException;
import DAO.AlumnoDAO;
import Exepciones.DAOException;
import vo.AlumnoVO;

public class AlumnoControlador {
    private AlumnoDAO alumnoDAO = new AlumnoDAO();
    
    public AlumnoVO validarAlumno(String numeroControl, String nombre) throws SesionNoIniciadaException, DAOException {
        Alumno alumno = alumnoDAO.buscarPorNumeroControl(numeroControl);
        if(alumno != null && alumno.getNombre().equalsIgnoreCase(nombre)) {
            return convertirAVO(alumno);
        }
        throw new SesionNoIniciadaException("Credenciales inválidas");
    }
    
    public AlumnoVO obtenerDatosCompletos(String numeroControl) throws DAOException {
        Alumno alumno = alumnoDAO.buscarPorNumeroControl(numeroControl);
        return alumno != null ? convertirAVO(alumno) : null;
    }
    
    private AlumnoVO convertirAVO(Alumno alumno) {
        return new AlumnoVO(
            alumno.getNumeroControl(),
            alumno.getNombre(),
            alumno.getCarrera(),
            alumno.getSemestre(),
            alumno.getCorreo(),
            alumno.getTelefono()
        );
    }
}