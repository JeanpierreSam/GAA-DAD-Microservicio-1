package pe.edu.upeu.errors;

public class AlumnoNotFoundException extends RuntimeException {
    public AlumnoNotFoundException(Integer id) {
        super("No existe el alumno con el id: " + id);
    }
}
