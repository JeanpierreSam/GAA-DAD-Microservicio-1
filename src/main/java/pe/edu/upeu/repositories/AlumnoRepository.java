package pe.edu.upeu.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entities.AlumnoEntity;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AlumnoRepository implements PanacheRepositoryBase<AlumnoEntity, Integer> {

    public List<AlumnoEntity> listarTodos() {
        return listAll();
    }

    public Optional<AlumnoEntity> buscarPorId(Integer id) {
        return findByIdOptional(id);
    }

    public List<AlumnoEntity> buscarPorEscuela(Integer escuelaId) {
        return list("escuela.id", escuelaId);
    }

    public List<AlumnoEntity> buscarPorApellidos(String apellidos) {
        return find("lower(apellidos) like lower(?1)", "%" + apellidos + "%").list();
    }

    public boolean existsByDni(String dni) {
        return count("dni", dni) > 0;
    }

    public boolean existsByCorreo(String correo) {
        return count("correo", correo) > 0;
    }
}
