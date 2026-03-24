package pe.edu.upeu.errors;

public class EscuelaNotFoundException extends RuntimeException {
    public EscuelaNotFoundException(Integer id) {
        super("No existe la escuela con el id: " + id);
    }
}
